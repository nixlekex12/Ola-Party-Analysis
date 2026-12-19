package tv.athena.live.api.broadcast;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.api.broadcast.bean.LivePublishQuality;
import tv.athena.live.api.broadcast.bean.LivePublishQualityV2;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface ILivePublishQualityListener {
    void notifyLivePublishQuality(@NotNull LivePublishQuality r1);

    void notifyLivePublishQualityV2(@NotNull LivePublishQualityV2 r1);
}
