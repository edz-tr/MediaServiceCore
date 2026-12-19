package com.liskovsoft.youtubeapi.chat

import com.liskovsoft.mediaserviceinterfaces.data.ChatItem
import com.liskovsoft.sharedutils.mylogger.Log
import com.liskovsoft.youtubeapi.chat.gen.LiveChatResult
import com.liskovsoft.youtubeapi.chat.gen.getActions
import com.liskovsoft.youtubeapi.chat.gen.getContinuation
import com.liskovsoft.youtubeapi.chat.gen.getPlayerSeekContinuation
import com.liskovsoft.youtubeapi.chat.gen.getReplayOffsetMs
import com.liskovsoft.youtubeapi.chat.gen.unwrapReplay
import com.liskovsoft.youtubeapi.chat.impl.ChatItemImpl
import com.liskovsoft.googlecommon.common.helpers.RetrofitHelper
import java.io.InterruptedIOException
import java.net.SocketTimeoutException

internal object LiveChatServiceInt {
    private val TAG = LiveChatServiceInt::class.simpleName
    private val mApi = RetrofitHelper.create(LiveChatApi::class.java)

    fun openLiveChat(chatKey: String, onChatItem: OnChatItem) {
        // It's common to stream to be interrupted multiple times
        while (true) {
            try {
                openLiveChatInt(chatKey, onChatItem)
                Thread.sleep(5_000) // fix too frequent request
            } catch (e: SocketTimeoutException) {
                Log.e(TAG, "Connection hanged. Reconnecting...")
            } catch (e: InterruptedIOException) {
                Log.e(TAG, "Oops. Stopping. Listening thread interrupted.")
                break
            } catch (e: Interrupted
