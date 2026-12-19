package com.liskovsoft.youtubeapi.chat.gen

internal fun LiveChatResult.getActions() = continuationContents?.liveChatContinuation?.actions

internal fun LiveChatResult.getContinuation() = continuationContents?.liveChatContinuation?.continuations
    ?.firstNotNullOfOrNull { it.timedContinuationData ?: it.invalidationContinuationData ?: it.playerSeekContinuationData }

internal fun LiveChatResult.getPlayerSeekContinuation() = continuationContents?.liveChatContinuation?.continuations
    ?.firstNotNullOfOrNull { it.playerSeekContinuationData }

// Chat replay: her replay aksiyonunun içinde asıl mesajlar ve video zamanı var
internal fun LiveChatAction.getReplayOffsetMs(): Long? =
    replayChatItemAction?.videoOffsetTimeMsec?.toLongOrNull()

internal fun LiveChatAction.unwrapReplay(): List<LiveChatAction> =
    replayChatItemAction?.actions?.filterNotNull() ?: listOf(this)
