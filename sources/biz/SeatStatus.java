package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum SeatStatus extends Enum<SeatStatus> implements WireEnum {
    private static final /* synthetic */ SeatStatus[] $VALUES = null;
    public static final ProtoAdapter<SeatStatus> ADAPTER = null;
    public static final SeatStatus SS_CLOSE_MIC_BY_OWNER = null;
    public static final SeatStatus SS_CLOSE_MIC_BY_SELF = null;
    public static final SeatStatus SS_CLOSE_VIDEO_BY_OWNER = null;
    public static final SeatStatus SS_CLOSE_VIDEO_BY_SELF = null;
    public static final SeatStatus SS_FREEZE = null;
    public static final SeatStatus SS_LOCKED = null;
    public static final SeatStatus SS_READY = null;
    public static final SeatStatus UNRECOGNIZED = null;
    private final int value;

    static {
        SeatStatus r0 = new SeatStatus("SS_LOCKED", 0, 0);
        SS_LOCKED = r0;
        SeatStatus r1 = new SeatStatus("SS_READY", 1, 1);
        SS_READY = r1;
        SeatStatus r3 = new SeatStatus("SS_CLOSE_MIC_BY_SELF", 2, 2);
        SS_CLOSE_MIC_BY_SELF = r3;
        SeatStatus r5 = new SeatStatus("SS_CLOSE_MIC_BY_OWNER", 3, 3);
        SS_CLOSE_MIC_BY_OWNER = r5;
        SeatStatus r7 = new SeatStatus("SS_CLOSE_VIDEO_BY_SELF", 4, 4);
        SS_CLOSE_VIDEO_BY_SELF = r7;
        SeatStatus r9 = new SeatStatus("SS_CLOSE_VIDEO_BY_OWNER", 5, 5);
        SS_CLOSE_VIDEO_BY_OWNER = r9;
        SeatStatus r11 = new SeatStatus("SS_FREEZE", 6, 6);
        SS_FREEZE = r11;
        SeatStatus r13 = new SeatStatus("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new SeatStatus[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(SeatStatus.class);
    }

    private SeatStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SeatStatus fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return SS_FREEZE;
    L8:
        return SS_CLOSE_VIDEO_BY_OWNER;
    L10:
        return SS_CLOSE_VIDEO_BY_SELF;
    L12:
        return SS_CLOSE_MIC_BY_OWNER;
    L14:
        return SS_CLOSE_MIC_BY_SELF;
    L16:
        return SS_READY;
    L18:
        return SS_LOCKED;
    }

    public static SeatStatus valueOf(String r1) {
        return (SeatStatus) Enum.valueOf(SeatStatus.class, r1);
    }

    public static SeatStatus[] values() {
        return (SeatStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
