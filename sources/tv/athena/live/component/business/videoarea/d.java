package tv.athena.live.component.business.videoarea;

import kotlin.Metadata;
import tv.athena.live.api.videoarea.LivePublishPlayType;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final /* synthetic */ class d {
    public static final /* synthetic */ int[] a = null;

    static {
        int[] r0 = new int[LivePublishPlayType.values().length];
        a = r0;
        r0[LivePublishPlayType.LIVE_PUBLISH_SINGLE.ordinal()] = 1;
        r0[LivePublishPlayType.LIVE_PUBLISH_INTERACT.ordinal()] = 2;
        r0[LivePublishPlayType.LIVE_PUBLISH_SCREENCAP.ordinal()] = 3;
        r0[LivePublishPlayType.LIVE_PUBLISH_MULTI_INTERACT.ordinal()] = 4;
    }
}
