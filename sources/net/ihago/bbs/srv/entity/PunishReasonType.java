package net.ihago.bbs.srv.entity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum PunishReasonType extends Enum<PunishReasonType> implements WireEnum {
    private static final /* synthetic */ PunishReasonType[] $VALUES = null;
    public static final ProtoAdapter<PunishReasonType> ADAPTER = null;
    public static final PunishReasonType PUNISH_REASON_DELETE_HUMAN = null;
    public static final PunishReasonType PUNISH_REASON_DELETE_INFRA = null;
    public static final PunishReasonType PUNISH_REASON_DELETE_OFFICIAL = null;
    public static final PunishReasonType PUNISH_REASON_DELETE_SPIDER = null;
    public static final PunishReasonType PUNISH_REASON_DELETE_USER = null;
    public static final PunishReasonType PUNISH_REASON_FOREVER_BANNED = null;
    public static final PunishReasonType PUNISH_REASON_LIMIT_AUTO = null;
    public static final PunishReasonType PUNISH_REASON_LIMIT_BLACK = null;
    public static final PunishReasonType PUNISH_REASON_LIMIT_HUMAN = null;
    public static final PunishReasonType PUNISH_REASON_LIMIT_INFRA = null;
    public static final PunishReasonType PUNISH_REASON_LIMIT_OFFICIAL = null;
    public static final PunishReasonType PUNISH_REASON_NONE = null;
    public static final PunishReasonType PUNISH_REASON_NORMAL = null;
    public static final PunishReasonType UNRECOGNIZED = null;
    private final int value;

    static {
        PunishReasonType r0 = new PunishReasonType("PUNISH_REASON_NONE", 0, 0);
        PUNISH_REASON_NONE = r0;
        PunishReasonType r1 = new PunishReasonType("PUNISH_REASON_NORMAL", 1, 1);
        PUNISH_REASON_NORMAL = r1;
        PunishReasonType r3 = new PunishReasonType("PUNISH_REASON_LIMIT_HUMAN", 2, 10);
        PUNISH_REASON_LIMIT_HUMAN = r3;
        PunishReasonType r5 = new PunishReasonType("PUNISH_REASON_LIMIT_AUTO", 3, 11);
        PUNISH_REASON_LIMIT_AUTO = r5;
        PunishReasonType r8 = new PunishReasonType("PUNISH_REASON_LIMIT_OFFICIAL", 4, 12);
        PUNISH_REASON_LIMIT_OFFICIAL = r8;
        PunishReasonType r11 = new PunishReasonType("PUNISH_REASON_LIMIT_INFRA", 5, 13);
        PUNISH_REASON_LIMIT_INFRA = r11;
        PunishReasonType r14 = new PunishReasonType("PUNISH_REASON_LIMIT_BLACK", 6, 14);
        PUNISH_REASON_LIMIT_BLACK = r14;
        PunishReasonType r15 = new PunishReasonType("PUNISH_REASON_DELETE_HUMAN", 7, 20);
        PUNISH_REASON_DELETE_HUMAN = r15;
        PunishReasonType r2 = new PunishReasonType("PUNISH_REASON_DELETE_OFFICIAL", 8, 21);
        PUNISH_REASON_DELETE_OFFICIAL = r2;
        PunishReasonType r6 = new PunishReasonType("PUNISH_REASON_DELETE_INFRA", 9, 22);
        PUNISH_REASON_DELETE_INFRA = r6;
        PunishReasonType r9 = new PunishReasonType("PUNISH_REASON_DELETE_USER", 10, 23);
        PUNISH_REASON_DELETE_USER = r9;
        PunishReasonType r4 = new PunishReasonType("PUNISH_REASON_DELETE_SPIDER", 11, 30);
        PUNISH_REASON_DELETE_SPIDER = r4;
        PunishReasonType r7 = new PunishReasonType("PUNISH_REASON_FOREVER_BANNED", 12, 100);
        PUNISH_REASON_FOREVER_BANNED = r7;
        PunishReasonType r10 = new PunishReasonType("UNRECOGNIZED", 13, -1);
        UNRECOGNIZED = r10;
        $VALUES = new PunishReasonType[]{r0, r1, r3, r5, r8, r11, r14, r15, r2, r6, r9, r4, r7, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(PunishReasonType.class);
    }

    private PunishReasonType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PunishReasonType fromValue(int r1) {
        if (r1 == 0) goto L38;
        if (r1 == 1) goto L36;
        if (r1 == 30) goto L34;
        if (r1 == 100) goto L32;
        switch(r1) {
            case 10: goto L30;
            case 11: goto L28;
            case 12: goto L26;
            case 13: goto L24;
            case 14: goto L22;
            default: goto L10;
        };
    L10:
        switch(r1) {
            case 20: goto L20;
            case 21: goto L18;
            case 22: goto L16;
            case 23: goto L14;
            default: goto L12;
        };
    L12:
        return UNRECOGNIZED;
    L14:
        return PUNISH_REASON_DELETE_USER;
    L16:
        return PUNISH_REASON_DELETE_INFRA;
    L18:
        return PUNISH_REASON_DELETE_OFFICIAL;
    L20:
        return PUNISH_REASON_DELETE_HUMAN;
    L22:
        return PUNISH_REASON_LIMIT_BLACK;
    L24:
        return PUNISH_REASON_LIMIT_INFRA;
    L26:
        return PUNISH_REASON_LIMIT_OFFICIAL;
    L28:
        return PUNISH_REASON_LIMIT_AUTO;
    L30:
        return PUNISH_REASON_LIMIT_HUMAN;
    L32:
        return PUNISH_REASON_FOREVER_BANNED;
    L34:
        return PUNISH_REASON_DELETE_SPIDER;
    L36:
        return PUNISH_REASON_NORMAL;
    L38:
        return PUNISH_REASON_NONE;
    }

    public static PunishReasonType valueOf(String r1) {
        return (PunishReasonType) Enum.valueOf(PunishReasonType.class, r1);
    }

    public static PunishReasonType[] values() {
        return (PunishReasonType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
