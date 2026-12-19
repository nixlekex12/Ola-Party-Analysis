package net.ihago.channel.srv.carousel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ERR_ANCHOR_COUNT_LIMIT = null;
    public static final ECode ERR_DUPLICATE_ANCHOR = null;
    public static final ECode ERR_NOT_VIDEO_PERMISSION = null;
    public static final ECode ERR_QUEUE_VERSION = null;
    public static final ECode ERR_SCHEDULE_EXPIRE = null;
    public static final ECode ERR_SCHEDULE_SHOWER_CONFLICT = null;
    public static final ECode ERR_SCHEDULE_TIME_OVERLAP = null;
    public static final ECode ERR_SCHEDULE_UPDATE_CONFLICT = null;
    public static final ECode ERR_SHOWING = null;
    public static final ECode OK = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("ERR_SHOWING", 1, 1000);
        ERR_SHOWING = r1;
        ECode r3 = new ECode("ERR_QUEUE_VERSION", 2, 1002);
        ERR_QUEUE_VERSION = r3;
        ECode r5 = new ECode("ERR_NOT_VIDEO_PERMISSION", 3, 1003);
        ERR_NOT_VIDEO_PERMISSION = r5;
        ECode r7 = new ECode("ERR_ANCHOR_COUNT_LIMIT", 4, 1004);
        ERR_ANCHOR_COUNT_LIMIT = r7;
        ECode r9 = new ECode("ERR_DUPLICATE_ANCHOR", 5, 1005);
        ERR_DUPLICATE_ANCHOR = r9;
        ECode r11 = new ECode("ERR_SCHEDULE_TIME_OVERLAP", 6, 1006);
        ERR_SCHEDULE_TIME_OVERLAP = r11;
        ECode r13 = new ECode("ERR_SCHEDULE_SHOWER_CONFLICT", 7, 1007);
        ERR_SCHEDULE_SHOWER_CONFLICT = r13;
        ECode r12 = new ECode("ERR_SCHEDULE_UPDATE_CONFLICT", 8, 1008);
        ERR_SCHEDULE_UPDATE_CONFLICT = r12;
        ECode r10 = new ECode("ERR_SCHEDULE_EXPIRE", 9, 1009);
        ERR_SCHEDULE_EXPIRE = r10;
        ECode r8 = new ECode("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r8;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L27;
        if (r1 == 1000) goto L25;
        switch(r1) {
            case 1002: goto L23;
            case 1003: goto L21;
            case 1004: goto L19;
            case 1005: goto L17;
            case 1006: goto L15;
            case 1007: goto L13;
            case 1008: goto L11;
            case 1009: goto L9;
            default: goto L7;
        };
    L7:
        return UNRECOGNIZED;
    L9:
        return ERR_SCHEDULE_EXPIRE;
    L11:
        return ERR_SCHEDULE_UPDATE_CONFLICT;
    L13:
        return ERR_SCHEDULE_SHOWER_CONFLICT;
    L15:
        return ERR_SCHEDULE_TIME_OVERLAP;
    L17:
        return ERR_DUPLICATE_ANCHOR;
    L19:
        return ERR_ANCHOR_COUNT_LIMIT;
    L21:
        return ERR_NOT_VIDEO_PERMISSION;
    L23:
        return ERR_QUEUE_VERSION;
    L25:
        return ERR_SHOWING;
    L27:
        return OK;
    }

    public static ECode valueOf(String r1) {
        return (ECode) Enum.valueOf(ECode.class, r1);
    }

    public static ECode[] values() {
        return (ECode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
