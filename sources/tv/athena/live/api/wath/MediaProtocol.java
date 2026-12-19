package tv.athena.live.api.wath;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final enum MediaProtocol extends Enum<MediaProtocol> {
    private static final /* synthetic */ MediaProtocol[] $VALUES = null;
    public static final MediaProtocol DASH = null;
    public static final MediaProtocol FLV = null;
    public static final MediaProtocol HLS = null;
    public static final MediaProtocol RTMP = null;
    public static final MediaProtocol THUNDER_BOLOT = null;
    private final int value;

    static {
        MediaProtocol r1 = new MediaProtocol("THUNDER_BOLOT", 0, 0);
        THUNDER_BOLOT = r1;
        MediaProtocol r2 = new MediaProtocol("RTMP", 1, 1);
        RTMP = r2;
        MediaProtocol r3 = new MediaProtocol("FLV", 2, 2);
        FLV = r3;
        MediaProtocol r4 = new MediaProtocol("HLS", 3, 3);
        HLS = r4;
        MediaProtocol r5 = new MediaProtocol("DASH", 4, 4);
        DASH = r5;
        $VALUES = new MediaProtocol[]{r1, r2, r3, r4, r5};
    }

    private MediaProtocol(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MediaProtocol valueOf(String r1) {
        return (MediaProtocol) Enum.valueOf(MediaProtocol.class, r1);
    }

    public static MediaProtocol[] values() {
        return (MediaProtocol[]) $VALUES.clone();
    }

    public final int getId() {
        return this.value;
    }

    public final int getValue() {
        return this.value;
    }
}
