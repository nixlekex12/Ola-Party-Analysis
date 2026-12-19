package net.ihago.money.api.redpacket;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Code extends Enum<Code> implements WireEnum {
    private static final /* synthetic */ Code[] $VALUES = null;
    public static final ProtoAdapter<Code> ADAPTER = null;
    public static final Code CodeAccountIsFreezed = null;
    public static final Code CodeBlackUser = null;
    public static final Code CodeDailyLimit = null;
    public static final Code CodeFrequenceError = null;
    public static final Code CodeInQueue = null;
    public static final Code CodeIsPrivate = null;
    public static final Code CodeNotEnoughDiamonds = null;
    public static final Code CodeOk = null;
    public static final Code CodePacketIsExpired = null;
    public static final Code CodePacketNoRemain = null;
    public static final Code CodePacketNotExist = null;
    public static final Code CodeQueueLimit = null;
    public static final Code CodeRoomLocked = null;
    public static final Code CodeServerError = null;
    public static final Code UNRECOGNIZED = null;
    private final int value;

    static {
        Code r0 = new Code("CodeOk", 0, 0);
        CodeOk = r0;
        Code r1 = new Code("CodeServerError", 1, 100);
        CodeServerError = r1;
        Code r3 = new Code("CodeFrequenceError", 2, 101);
        CodeFrequenceError = r3;
        Code r5 = new Code("CodeNotEnoughDiamonds", 3, 3000);
        CodeNotEnoughDiamonds = r5;
        Code r7 = new Code("CodeInQueue", 4, AdError.MEDIATION_ERROR_CODE);
        CodeInQueue = r7;
        Code r9 = new Code("CodeRoomLocked", 5, 3002);
        CodeRoomLocked = r9;
        Code r11 = new Code("CodeDailyLimit", 6, 3003);
        CodeDailyLimit = r11;
        Code r13 = new Code("CodeQueueLimit", 7, 3004);
        CodeQueueLimit = r13;
        Code r12 = new Code("CodeIsPrivate", 8, 3005);
        CodeIsPrivate = r12;
        Code r10 = new Code("CodeAccountIsFreezed", 9, 3006);
        CodeAccountIsFreezed = r10;
        Code r8 = new Code("CodeBlackUser", 10, 3007);
        CodeBlackUser = r8;
        Code r6 = new Code("CodePacketNotExist", 11, 4000);
        CodePacketNotExist = r6;
        Code r4 = new Code("CodePacketIsExpired", 12, 4001);
        CodePacketIsExpired = r4;
        Code r2 = new Code("CodePacketNoRemain", 13, 4002);
        CodePacketNoRemain = r2;
        Code r14 = new Code("UNRECOGNIZED", 14, -1);
        UNRECOGNIZED = r14;
        $VALUES = new Code[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(Code.class);
    }

    private Code(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Code fromValue(int r1) {
        if (r1 == 0) goto L38;
        if (r1 == 100) goto L36;
        if (r1 == 101) goto L34;
        switch(r1) {
            case 3000: goto L32;
            case 3001: goto L30;
            case 3002: goto L28;
            case 3003: goto L26;
            case 3004: goto L24;
            case 3005: goto L22;
            case 3006: goto L20;
            case 3007: goto L18;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 4000: goto L16;
            case 4001: goto L14;
            case 4002: goto L12;
            default: goto L10;
        };
    L10:
        return UNRECOGNIZED;
    L12:
        return CodePacketNoRemain;
    L14:
        return CodePacketIsExpired;
    L16:
        return CodePacketNotExist;
    L18:
        return CodeBlackUser;
    L20:
        return CodeAccountIsFreezed;
    L22:
        return CodeIsPrivate;
    L24:
        return CodeQueueLimit;
    L26:
        return CodeDailyLimit;
    L28:
        return CodeRoomLocked;
    L30:
        return CodeInQueue;
    L32:
        return CodeNotEnoughDiamonds;
    L34:
        return CodeFrequenceError;
    L36:
        return CodeServerError;
    L38:
        return CodeOk;
    }

    public static Code valueOf(String r1) {
        return (Code) Enum.valueOf(Code.class, r1);
    }

    public static Code[] values() {
        return (Code[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
