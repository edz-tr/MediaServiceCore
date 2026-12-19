package com.liskovsoft.youtubeapi.next.v2.gen

import com.liskovsoft.googlecommon.common.helpers.YouTubeHelper
import com.liskovsoft.youtubeapi.browse.v2.gen.PlaylistVideoListRenderer
import com.liskovsoft.youtubeapi.browse.v2.gen.Shelf
import com.liskovsoft.youtubeapi.browse.v2.gen.getContinuationToken
import com.liskovsoft.youtubeapi.browse.v2.gen.getItems
import com.liskovsoft.youtubeapi.common.models.gen.*

//////

internal fun VideoOwnerItem.isSubscribed() = subscriptionButton?.subscribed ?: subscribed ?: subscribeButton?.subscribeButtonRenderer?.subscribed
    ?: navigationEndpoint?.getOverlayToggleButton()?.isToggled ?: navigationEndpoint?.getOverlaySubscribeButton()?.subscribed
internal fun VideoOwnerItem.getChannelId() = navigationEndpoint?.getBrowseId() ?: subscribeButton?.subscribeButtonRenderer?.channelId
internal fun VideoOwnerItem.getThumbnails() = thumbnail
internal fun VideoOwnerItem.getParams() =
    navigationEndpoint?.getOverlayToggleButton()?.getParams() ?: navigationEndpoint?.getOverlaySubscribeButton()?.getParams()
    ?: subscribeButton?.subscribeButtonRenderer?.getParams()
internal fun VideoOwnerItem.getNotificationPreference() = subscribeButton?.subscribeButtonRenderer?.notificationPreferenceButton
internal fun VideoOwnerItem.getSubscriberCount() = subscriberCountText?.getText()
    ?: subscribeButton?.subscribeButtonRenderer?.longSubscriberCountText?.getText()
internal fun VideoOwnerItem.getShortSubscriberCount() = subscribeButton?.subscribeButtonRenderer?.shortSubscriberCountText?.getText()

/////

private const val MARKER_TYPE_HEATMAP = "MARKER_TYPE_HEATMAP"
private const val MARKER_TYPE_CHAPTERS = "MARKER_TYPE_CHAPTERS"
private const val ICON_TYPE_SHUFFLE = "SHUFFLE"

private fun WatchNextResult.getWatchNextResults() = contents?.singleColumnWatchNextResults
private fun WatchNextResult.getPlayerOverlays() = playerOverlays?.playerOverlayRenderer
internal fun WatchNextResult.getSuggestedSections() =
    getWatchNextResults()?.pivot?.let { it.pivot ?: it.sectionListRenderer }?.contents?.mapNotNull { it?.shelfRenderer }
internal fun WatchNextResult.getVideoMetadata() = getWatchNextResults()?.results?.results?.contents?.getOrNull(0)
    ?.itemSectionRenderer?.contents?.map { it?.videoMetadataRenderer ?: it?.musicWatchMetadataRenderer }?.firstOrNull()

internal fun WatchNextResult.getNextVideoItem() = getAutoplaySet()?.nextVideoRenderer?.getNextVideoItem()
internal fun WatchNextResult.getAutoplayVideoItem() = getAutoplaySet()?.autoplayVideoRenderer?.getNextVideoItem()
internal fun WatchNextResult.getShuffleVideoItem() =
    getWatchNextResults()?.pivot?.sectionListRenderer?.contents
        ?.firstOrNull()?.shelfRenderer?.headerRenderer?.shelfHeaderRenderer?.buttons
        ?.firstOrNull { it?.buttonRenderer?.icon?.iconType == ICON_TYPE_SHUFFLE }?.buttonRenderer?.navigationEndpoint

internal fun WatchNextResult.getVideoDetails() = getReplayItemWrapper()?.pivotVideoRenderer
internal fun WatchNextResult.getReplayItemWrapper() = getWatchNextResults()?.autoplay?.autoplay?.replayVideoRenderer
internal fun WatchNextResult.getButtonStateItem() = transportControls?.transportControlsRenderer
private fun WatchNextResult.getLiveChatContinuations() =
    getWatchNextResults()?.conversationBar?.liveChatRenderer?.continuations
internal fun WatchNextResult.getLiveChatToken() =
    getLiveChatContinuations()?.firstNotNullOfOrNull {
        it?.reloadContinuationData?.continuation
            ?: it?.playerSeekContinuationData?.continuation
            ?: it?.timedContinuationData?.continuation
            ?: it?.invalidationContinuationData?.continuation
    }
internal fun WatchNextResult.isLiveChatReplay() =
    getLiveChatContinuations()?.any { it?.playerSeekContinuationData?.continuation != null } == true
internal fun WatchNextResult.getPlaylistInfo() = getWatchNextResults()?.playlist?.playlist
internal fun WatchNextResult.getChapters() = getPlayerOverlays()?.decoratedPlayerBarRenderer?.decoratedPlayerBarRenderer
    ?.playerBar?.multiMarkersPlayerBarRenderer?.markersMap?.firstOrNull()?.value?.chapters
    ?: engagementPanels?.firstNotNullOfOrNull { it?.engagementPanelSectionListRenderer?.content?.macroMarkersListRenderer?.contents }
    ?: frameworkUpdates?.entityBatchUpdate?.mutations
        ?.firstNotNullOfOrNull { it?.payload?.macroMarkersListEntity?.markersList?.takeIf { it.markerType == MARKER_TYPE_CHAPTERS }?.markers }
internal fun WatchNextResult.getCommentPanel() = engagementPanels?.firstOrNull { it?.isCommentsSection() == true }
internal fun WatchNextResult.getDescriptionPanel() = engagementPanels?.firstOrNull { it?.isDescriptionSection() == true }
internal fun WatchNextResult.getCollaboratorPanel() = engagementPanels?.firstOrNull { it?.isCollaboratorSection() == true }
internal fun WatchNextResult.isEmpty(): Boolean = getSuggestedSections()?.isEmpty() ?: true
private fun WatchNextResult.getAutoplaySet() = getWatchNextResults()?.autoplay?.autoplay?.sets?.getOrNull(0)

///////

internal fun WatchNextResultContinuation.isEmpty(): Boolean = getItems() == null
internal fun WatchNextResultContinuation.getItems(): List<ItemWrapper?>? = getGridContinuation()?.getItems()
    ?: getSectionContinuation()?.getItems()
internal fun WatchNextResultContinuation.getContinuationToken(): String? = getGridContinuation()?.getContinuationToken()
    ?: getSectionContinuation()?.getContinuationToken()
internal fun WatchNextResultContinuation.getShelves(): List<Shelf?>? = getSectionContinuation()?.getShelves()
private fun WatchNextResultContinuation.getGridContinuation() = continuationContents?.horizontalListContinuation
    ?: continuationContents?.gridContinuation
    ?: continuationContents?.playlistVideoListContinuation
    ?: continuationContents?.tvSurfaceContentContinuation?.content?.gridRenderer
private fun WatchNextResultContinuation.getSectionContinuation() = continuationContents?.sectionListContinuation
    ?: continuationContents?.tvSurfaceContentContinuation?.content?.sectionListRenderer

///////

internal fun SectionListContinuation.getItems(): List<ItemWrapper?>? = getShelves()?.getItems()
internal fun SectionListContinuation.getContinuationToken(): String? = continuations?.getContinuationToken()
    ?: getShelves()?.firstOrNull()?.getContinuationToken()
internal fun SectionListContinuation.getShelves(): List<Shelf?>? = contents

///////

internal fun GridContinuationWrapper.getItems(): List<ItemWrapper?>? = items ?: contents
internal fun GridContinuationWrapper.getContinuationToken(): String? = continuations?.getContinuationToken()

///////

const val LIKE_STATUS_LIKE = "LIKE"
const val LIKE_STATUS_DISLIKE = "DISLIKE"
const val LIKE_STATUS_INDIFFERENT = "INDIFFERENT"
internal fun VideoMetadataRenderer.getVideoOwner() = owner?.videoOwnerRenderer
internal fun VideoMetadataRenderer.getTitle() = title?.getText()
internal fun VideoMetadataRenderer.getLongViewCountText() = viewCount?.video
