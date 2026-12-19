package tv.athena.live.api.wath;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final enum MediaType extends Enum<MediaType> {
    private static final /* synthetic */ MediaType[] $VALUES = null;
    public static final MediaType MT_AUDIO = null;
    public static final MediaType MT_AV = null;
    public static final MediaType MT_VIDEO = null;
    public static final MediaType NONE = null;

    static {
        MediaType r1 = new MediaType("MT_VIDEO", 0);
        MT_VIDEO = r1;
        MediaType r2 = new MediaType("MT_AUDIO", 1);
        MT_AUDIO = r2;
        MediaType r3 = new MediaType("MT_AV", 2);
        MT_AV = r3;
        MediaType r4 = new MediaType("NONE", 3);
        NONE = r4;
        $VALUES = new MediaType[]{r1, r2, r3, r4};
    }

    private MediaType(String r1, int r2) {
        super(r1, r2);
    }

    public static MediaType valueOf(String r1) {
        return (MediaType) Enum.valueOf(MediaType.class, r1);
    }

    public static MediaType[] values() {
        return (MediaType[]) $VALUES.clone();
    }
}
