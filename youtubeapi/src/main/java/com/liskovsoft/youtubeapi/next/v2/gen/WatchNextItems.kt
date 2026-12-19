package com.liskovsoft.youtubeapi.next.v2.gen

import com.liskovsoft.youtubeapi.browse.v2.gen.ChipItemWrapper
import com.liskovsoft.youtubeapi.browse.v2.gen.GridRenderer
import com.liskovsoft.youtubeapi.browse.v2.gen.SectionWrapper
import com.liskovsoft.youtubeapi.browse.v2.gen.Shelf
import com.liskovsoft.youtubeapi.common.models.gen.*

internal data class NextVideoItem(
    val item: Item?,
    val endpoint: Endpoint?
) {
    data class Item(val previewButtonRenderer: PreviewButtonRenderer?) {
        data class PreviewButtonRenderer(val thumbnail: ThumbnailItem?, val title: TextItem?, val byline: TextItem?)
    }

    data class Endpoint(val watchEndpoint: WatchEndpointItem?)
}

internal data class ShelfRenderer(
    val title: TextItem?,
    val content: Content?,
    val headerRenderer: HeaderRenderer?,
    val endpoint: NavigationEndpointItem?,
    val tvhtml5ShelfRendererType: String?
) {
    data class Content(
        val gridRenderer: GridRenderer?,
        val expandedShelfContentsRenderer: ExpandedShelfContentsRenderer?,
        val horizontalListRenderer: HorizontalListRenderer?
    ) {
        data class ExpandedShelfContentsRenderer(
            val items: List<ItemWrapper?>?
        )

        data class HorizontalListRenderer(
            val items: List<ItemWrapper?>?,
            val continuations: List<ContinuationItem?>?
        )
    }

    data class HeaderRenderer(
        val shelfHeaderRenderer: ShelfHeaderRenderer?,
        val chipCloudRenderer: ChipCloudRenderer?
    ) {
        data class ShelfHeaderRenderer(
                val title: TextItem?,
                val avatarLockup: AvatarLockup?,
                val buttons: List<ButtonContentWrapper?>?
        ) {
            data class AvatarLockup(
                val avatarLockupRenderer: AvatarLockupRenderer?
            ) {
                data class AvatarLockupRenderer(
                    val title: TextItem?
                )
            }
        }

        data class ChipCloudRenderer(
             val chips: List<ChipItemWrapper?>?
        )
    }
}

internal data class GridContinuationWrapper(
    val items: List<ItemWrapper?>?,
    val contents: List<ItemWrapper?>?, // TV
    val continuations: List<ContinuationItem?>?
)

internal data class TvSurfaceContentContinuation(
    val content: Content?
) {
    data class Content(
        val gridRenderer: GridContinuationWrapper?,
        val sectionListRenderer: SectionListContinuation?
    )
}

internal data class SectionListContinuation(
    val contents: List<Shelf?>?,
    val continuations: List<ContinuationItem?>?
)

internal data class ContinuationItem(
    val reloadContinuationData: ReloadContinuationData?,
    val nextContinuationData: NextContinuationData?,
    val nextRadioContinuationData: NextContinuationData?,
    val invalidationContinuationData: LiveChatContinuationData?, // live chats
    val timedContinuationData: LiveChatContinuationData?, // live chats
    val playerSeekContinuationData: LiveChatContinuationData? // chat replay
) {
    data class ReloadContinuationData(
            val continuation: String?
    )

    data class NextContinuationData(
            val continuation: String?,
            val label: TextItem?
    )

    data class LiveChatContinuationData(
            val timeoutMs: Int?,
            val continuation: String?
    )
}

internal data class VideoOwnerItem(
    val thumbnail: ThumbnailItem?,
    val title: TextItem?,
    val subscribed: Boolean?,
    val subscriberCountText: TextItem?,
    val subscriptionButton: SubscriptionButton?,
    val subscribeButton: SubscribeButton?,
    val navigationEndpoint: NavigationEndpointItem?
) {
    data class SubscriptionButton(
            val subscribed: Boolean?
    )

    data class SubscribeButton(
            val subscribeButtonRenderer: SubscribeButtonRenderer?
    )
}

internal data class VideoMetadataRenderer(
    val owner: Owner?,
    val title: TextItem?,
    val byline: TextItem?,
    val albumName: TextItem?,
    val videoId: String?,
    val description: TextItem?,
    val publishedTimeText: TextItem?,
    val publishedTime: TextItem?,
    val dateText: TextItem?,
    val viewCountText: TextItem?,
    val short
