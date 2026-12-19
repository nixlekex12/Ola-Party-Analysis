package tv.athena.live.api.videoarea;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final enum LivePublishPlayType extends Enum<LivePublishPlayType> {
    private static final /* synthetic */ LivePublishPlayType[] $VALUES = null;
    public static final LivePublishPlayType LIVE_PUBLISH_INTERACT = null;
    public static final LivePublishPlayType LIVE_PUBLISH_MULTI_INTERACT = null;
    public static final LivePublishPlayType LIVE_PUBLISH_SCREENCAP = null;
    public static final LivePublishPlayType LIVE_PUBLISH_SINGLE = null;

    static {
        LivePublishPlayType r1 = new LivePublishPlayType("LIVE_PUBLISH_SINGLE", 0);
        LIVE_PUBLISH_SINGLE = r1;
        LivePublishPlayType r2 = new LivePublishPlayType("LIVE_PUBLISH_INTERACT", 1);
        LIVE_PUBLISH_INTERACT = r2;
        LivePublishPlayType r3 = new LivePublishPlayType("LIVE_PUBLISH_SCREENCAP", 2);
        LIVE_PUBLISH_SCREENCAP = r3;
        LivePublishPlayType r4 = new LivePublishPlayType("LIVE_PUBLISH_MULTI_INTERACT", 3);
        LIVE_PUBLISH_MULTI_INTERACT = r4;
        $VALUES = new LivePublishPlayType[]{r1, r2, r3, r4};
    }

    private LivePublishPlayType(String r1, int r2) {
        super(r1, r2);
    }

    public static LivePublishPlayType valueOf(String r1) {
        return (LivePublishPlayType) Enum.valueOf(LivePublishPlayType.class, r1);
    }

    public static LivePublishPlayType[] values() {
        return (LivePublishPlayType[]) $VALUES.clone();
    }
}
