package tv.athena.live.api.wath;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final enum MicStatusV2 extends Enum<MicStatusV2> {
    private static final /* synthetic */ MicStatusV2[] $VALUES = null;
    public static final MicStatusV2 SEAT_AUDIO_CLOSE = null;
    public static final MicStatusV2 SEAT_BACKGROUND = null;
    public static final MicStatusV2 SEAT_EMPTY = null;
    public static final MicStatusV2 SEAT_FOREGROUND = null;
    public static final MicStatusV2 SEAT_LOACKED = null;
    public static final MicStatusV2 SEAT_NORMAL = null;
    public static final MicStatusV2 SEAT_USER_INFO_CHANGE = null;
    public static final MicStatusV2 SEAT_VIDEO_CLOSE = null;

    static {
        MicStatusV2 r1 = new MicStatusV2("SEAT_EMPTY", 0);
        SEAT_EMPTY = r1;
        MicStatusV2 r2 = new MicStatusV2("SEAT_NORMAL", 1);
        SEAT_NORMAL = r2;
        MicStatusV2 r3 = new MicStatusV2("SEAT_VIDEO_CLOSE", 2);
        SEAT_VIDEO_CLOSE = r3;
        MicStatusV2 r4 = new MicStatusV2("SEAT_AUDIO_CLOSE", 3);
        SEAT_AUDIO_CLOSE = r4;
        MicStatusV2 r5 = new MicStatusV2("SEAT_LOACKED", 4);
        SEAT_LOACKED = r5;
        MicStatusV2 r6 = new MicStatusV2("SEAT_BACKGROUND", 5);
        SEAT_BACKGROUND = r6;
        MicStatusV2 r7 = new MicStatusV2("SEAT_FOREGROUND", 6);
        SEAT_FOREGROUND = r7;
        MicStatusV2 r8 = new MicStatusV2("SEAT_USER_INFO_CHANGE", 7);
        SEAT_USER_INFO_CHANGE = r8;
        $VALUES = new MicStatusV2[]{r1, r2, r3, r4, r5, r6, r7, r8};
    }

    private MicStatusV2(String r1, int r2) {
        super(r1, r2);
    }

    public static MicStatusV2 valueOf(String r1) {
        return (MicStatusV2) Enum.valueOf(MicStatusV2.class, r1);
    }

    public static MicStatusV2[] values() {
        return (MicStatusV2[]) $VALUES.clone();
    }
}
