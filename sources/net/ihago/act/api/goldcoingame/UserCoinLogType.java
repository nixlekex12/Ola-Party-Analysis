package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum UserCoinLogType extends Enum<UserCoinLogType> implements WireEnum {
    private static final /* synthetic */ UserCoinLogType[] $VALUES = null;
    public static final ProtoAdapter<UserCoinLogType> ADAPTER = null;
    public static final UserCoinLogType UNRECOGNIZED = null;
    public static final UserCoinLogType kActivityDecr = null;
    public static final UserCoinLogType kActivityIncr = null;
    public static final UserCoinLogType kGameDecr = null;
    public static final UserCoinLogType kGameIncr = null;
    public static final UserCoinLogType kLogCoinNotEnough = null;
    public static final UserCoinLogType kLogExchangeAvatar = null;
    public static final UserCoinLogType kLogExchangeCode = null;
    public static final UserCoinLogType kLogExchangePhoneCharge = null;
    public static final UserCoinLogType kLogFreezed = null;
    public static final UserCoinLogType kLogGameLose = null;
    public static final UserCoinLogType kLogGameTie = null;
    public static final UserCoinLogType kLogGameWin = null;
    public static final UserCoinLogType kLogGameWinButLimit = null;
    public static final UserCoinLogType kLogGuestAward = null;
    public static final UserCoinLogType kLogInit = null;
    public static final UserCoinLogType kLogLoginAward = null;
    public static final UserCoinLogType kLogLottoReward = null;
    public static final UserCoinLogType kLogLottoTicket = null;
    public static final UserCoinLogType kLogNewUserAward = null;
    public static final UserCoinLogType kLogPhoneChargeReturn = null;
    public static final UserCoinLogType kLogPlayGame = null;
    public static final UserCoinLogType kLogReturnTicket = null;
    public static final UserCoinLogType kLogSunkCoins = null;
    public static final UserCoinLogType kLogSystemAward = null;
    public static final UserCoinLogType kLogTicket = null;
    public static final UserCoinLogType kLogTreasure = null;
    public static final UserCoinLogType kLogUnFreezed = null;
    private final int value;

    static {
        UserCoinLogType r0 = new UserCoinLogType("kLogInit", 0, 0);
        kLogInit = r0;
        UserCoinLogType r1 = new UserCoinLogType("kLogLoginAward", 1, 1);
        kLogLoginAward = r1;
        UserCoinLogType r3 = new UserCoinLogType("kLogSystemAward", 2, 2);
        kLogSystemAward = r3;
        UserCoinLogType r5 = new UserCoinLogType("kLogGameWin", 3, 3);
        kLogGameWin = r5;
        UserCoinLogType r7 = new UserCoinLogType("kLogGameLose", 4, 4);
        kLogGameLose = r7;
        UserCoinLogType r9 = new UserCoinLogType("kLogGameTie", 5, 5);
        kLogGameTie = r9;
        UserCoinLogType r11 = new UserCoinLogType("kLogExchangePhoneCharge", 6, 6);
        kLogExchangePhoneCharge = r11;
        UserCoinLogType r13 = new UserCoinLogType("kLogExchangeAvatar", 7, 7);
        kLogExchangeAvatar = r13;
        UserCoinLogType r15 = new UserCoinLogType("kLogFreezed", 8, 8);
        kLogFreezed = r15;
        UserCoinLogType r14 = new UserCoinLogType("kLogUnFreezed", 9, 9);
        kLogUnFreezed = r14;
        UserCoinLogType r12 = new UserCoinLogType("kLogTicket", 10, 10);
        kLogTicket = r12;
        UserCoinLogType r10 = new UserCoinLogType("kLogGameWinButLimit", 11, 11);
        kLogGameWinButLimit = r10;
        UserCoinLogType r8 = new UserCoinLogType("kLogCoinNotEnough", 12, 12);
        kLogCoinNotEnough = r8;
        UserCoinLogType r6 = new UserCoinLogType("kLogReturnTicket", 13, 13);
        kLogReturnTicket = r6;
        UserCoinLogType r4 = new UserCoinLogType("kLogTreasure", 14, 14);
        kLogTreasure = r4;
        UserCoinLogType r2 = new UserCoinLogType("kLogPlayGame", 15, 15);
        kLogPlayGame = r2;
        UserCoinLogType r16 = new UserCoinLogType("kLogLottoTicket", 16, 16);
        kLogLottoTicket = r16;
        UserCoinLogType r17 = new UserCoinLogType("kLogLottoReward", 17, 17);
        kLogLottoReward = r17;
        UserCoinLogType r18 = new UserCoinLogType("kLogSunkCoins", 18, 18);
        kLogSunkCoins = r18;
        UserCoinLogType r19 = new UserCoinLogType("kGameIncr", 19, 19);
        kGameIncr = r19;
        UserCoinLogType r20 = new UserCoinLogType("kGameDecr", 20, 20);
        kGameDecr = r20;
        UserCoinLogType r21 = new UserCoinLogType("kLogExchangeCode", 21, 21);
        kLogExchangeCode = r21;
        UserCoinLogType r22 = new UserCoinLogType("kLogPhoneChargeReturn", 22, 22);
        kLogPhoneChargeReturn = r22;
        UserCoinLogType r23 = new UserCoinLogType("kLogGuestAward", 23, 23);
        kLogGuestAward = r23;
        UserCoinLogType r24 = new UserCoinLogType("kActivityIncr", 24, 24);
        kActivityIncr = r24;
        UserCoinLogType r25 = new UserCoinLogType("kActivityDecr", 25, 25);
        kActivityDecr = r25;
        UserCoinLogType r26 = new UserCoinLogType("kLogNewUserAward", 26, 26);
        kLogNewUserAward = r26;
        UserCoinLogType r27 = new UserCoinLogType("UNRECOGNIZED", 27, -1);
        UNRECOGNIZED = r27;
        $VALUES = new UserCoinLogType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27};
        ADAPTER = ProtoAdapter.newEnumAdapter(UserCoinLogType.class);
    }

    private UserCoinLogType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UserCoinLogType fromValue(int r0) {
        switch(r0) {
            case 0: goto L58;
            case 1: goto L56;
            case 2: goto L54;
            case 3: goto L52;
            case 4: goto L50;
            case 5: goto L48;
            case 6: goto L46;
            case 7: goto L44;
            case 8: goto L42;
            case 9: goto L40;
            case 10: goto L38;
            case 11: goto L36;
            case 12: goto L34;
            case 13: goto L32;
            case 14: goto L30;
            case 15: goto L28;
            case 16: goto L26;
            case 17: goto L24;
            case 18: goto L22;
            case 19: goto L20;
            case 20: goto L18;
            case 21: goto L16;
            case 22: goto L14;
            case 23: goto L12;
            case 24: goto L10;
            case 25: goto L8;
            case 26: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kLogNewUserAward;
    L8:
        return kActivityDecr;
    L10:
        return kActivityIncr;
    L12:
        return kLogGuestAward;
    L14:
        return kLogPhoneChargeReturn;
    L16:
        return kLogExchangeCode;
    L18:
        return kGameDecr;
    L20:
        return kGameIncr;
    L22:
        return kLogSunkCoins;
    L24:
        return kLogLottoReward;
    L26:
        return kLogLottoTicket;
    L28:
        return kLogPlayGame;
    L30:
        return kLogTreasure;
    L32:
        return kLogReturnTicket;
    L34:
        return kLogCoinNotEnough;
    L36:
        return kLogGameWinButLimit;
    L38:
        return kLogTicket;
    L40:
        return kLogUnFreezed;
    L42:
        return kLogFreezed;
    L44:
        return kLogExchangeAvatar;
    L46:
        return kLogExchangePhoneCharge;
    L48:
        return kLogGameTie;
    L50:
        return kLogGameLose;
    L52:
        return kLogGameWin;
    L54:
        return kLogSystemAward;
    L56:
        return kLogLoginAward;
    L58:
        return kLogInit;
    }

    public static UserCoinLogType valueOf(String r1) {
        return (UserCoinLogType) Enum.valueOf(UserCoinLogType.class, r1);
    }

    public static UserCoinLogType[] values() {
        return (UserCoinLogType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
