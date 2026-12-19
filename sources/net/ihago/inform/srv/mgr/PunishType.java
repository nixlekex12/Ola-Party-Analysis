package net.ihago.inform.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PunishType extends Enum<PunishType> implements WireEnum {
    private static final /* synthetic */ PunishType[] $VALUES = null;
    public static final ProtoAdapter<PunishType> ADAPTER = null;
    public static final PunishType PT_BAN_DEV = null;
    public static final PunishType PT_BAN_DEV_ENTER_EXCEPT_SHOW = null;
    public static final PunishType PT_BAN_DEV_FREE_SIT_DOWN = null;
    public static final PunishType PT_BAN_Send_BIG_EMOJI = null;
    public static final PunishType PT_BAN_USER_ACTION = null;
    public static final PunishType PT_BAN_USER_ENTER_EXCEPT_SHOW = null;
    public static final PunishType PT_BAN_USER_FREE_SIT_DOWN = null;
    public static final PunishType PT_BAN_USER_LOGIN = null;
    public static final PunishType PT_BAN_USER_POST = null;
    public static final PunishType PT_CLEAN_ROOM_BULLETIN = null;
    public static final PunishType PT_CLEAN_ROOM_COVER = null;
    public static final PunishType PT_CLEAN_ROOM_NAME = null;
    public static final PunishType PT_CLEAN_USER_IMG = null;
    public static final PunishType PT_CLEAN_USER_PHOTO = null;
    public static final PunishType PT_CLEAN_USER_TXT = null;
    public static final PunishType PT_COMMON_MOD_LIMIT = null;
    public static final PunishType PT_COMMON_RESET = null;
    public static final PunishType PT_DEV_ENTER_ANY_ROOM = null;
    public static final PunishType PT_DEV_ENTER_SHOW = null;
    public static final PunishType PT_DEV_SEND_IM = null;
    public static final PunishType PT_DEV_SEND_ROOM_MSG = null;
    public static final PunishType PT_DEV_SIT_DOWN = null;
    public static final PunishType PT_ENTER_ANY_ROOM = null;
    public static final PunishType PT_ENTER_SHOW = null;
    public static final PunishType PT_LIMIT_ROOM_BULLETIN = null;
    public static final PunishType PT_LIMIT_ROOM_COVER = null;
    public static final PunishType PT_LIMIT_ROOM_NAME = null;
    public static final PunishType PT_LIMIT_USER_IMG = null;
    public static final PunishType PT_LIMIT_USER_PHOTO = null;
    public static final PunishType PT_LIMIT_USER_TXT = null;
    public static final PunishType PT_NONE = null;
    public static final PunishType PT_REVOKE_IM = null;
    public static final PunishType PT_REVOKE_ROOM_MSG = null;
    public static final PunishType PT_ROOM_PUNISH_TOAST = null;
    public static final PunishType PT_SEND_IM = null;
    public static final PunishType PT_SEND_ROOM_MSG = null;
    public static final PunishType PT_SIT_DOWN = null;
    public static final PunishType UNRECOGNIZED = null;
    private final int value;

    static {
        PunishType r0 = new PunishType("PT_NONE", 0, 0);
        PT_NONE = r0;
        PunishType r1 = new PunishType("PT_REVOKE_IM", 1, 1);
        PT_REVOKE_IM = r1;
        PunishType r3 = new PunishType("PT_REVOKE_ROOM_MSG", 2, 2);
        PT_REVOKE_ROOM_MSG = r3;
        PunishType r5 = new PunishType("PT_SEND_IM", 3, 3);
        PT_SEND_IM = r5;
        PunishType r7 = new PunishType("PT_ENTER_ANY_ROOM", 4, 4);
        PT_ENTER_ANY_ROOM = r7;
        PunishType r9 = new PunishType("PT_SIT_DOWN", 5, 5);
        PT_SIT_DOWN = r9;
        PunishType r11 = new PunishType("PT_SEND_ROOM_MSG", 6, 6);
        PT_SEND_ROOM_MSG = r11;
        PunishType r13 = new PunishType("PT_ENTER_SHOW", 7, 7);
        PT_ENTER_SHOW = r13;
        PunishType r15 = new PunishType("PT_BAN_USER_ACTION", 8, 8);
        PT_BAN_USER_ACTION = r15;
        PunishType r14 = new PunishType("PT_BAN_USER_LOGIN", 9, 9);
        PT_BAN_USER_LOGIN = r14;
        PunishType r12 = new PunishType("PT_CLEAN_ROOM_NAME", 10, 10);
        PT_CLEAN_ROOM_NAME = r12;
        PunishType r10 = new PunishType("PT_LIMIT_ROOM_NAME", 11, 11);
        PT_LIMIT_ROOM_NAME = r10;
        PunishType r8 = new PunishType("PT_CLEAN_ROOM_BULLETIN", 12, 12);
        PT_CLEAN_ROOM_BULLETIN = r8;
        PunishType r6 = new PunishType("PT_LIMIT_ROOM_BULLETIN", 13, 13);
        PT_LIMIT_ROOM_BULLETIN = r6;
        PunishType r4 = new PunishType("PT_CLEAN_ROOM_COVER", 14, 14);
        PT_CLEAN_ROOM_COVER = r4;
        PunishType r2 = new PunishType("PT_LIMIT_ROOM_COVER", 15, 15);
        PT_LIMIT_ROOM_COVER = r2;
        PunishType r16 = new PunishType("PT_LIMIT_USER_TXT", 16, 16);
        PT_LIMIT_USER_TXT = r16;
        PunishType r17 = new PunishType("PT_CLEAN_USER_TXT", 17, 17);
        PT_CLEAN_USER_TXT = r17;
        PunishType r18 = new PunishType("PT_CLEAN_USER_IMG", 18, 18);
        PT_CLEAN_USER_IMG = r18;
        PunishType r19 = new PunishType("PT_LIMIT_USER_IMG", 19, 19);
        PT_LIMIT_USER_IMG = r19;
        PunishType r20 = new PunishType("PT_CLEAN_USER_PHOTO", 20, 20);
        PT_CLEAN_USER_PHOTO = r20;
        PunishType r21 = new PunishType("PT_LIMIT_USER_PHOTO", 21, 21);
        PT_LIMIT_USER_PHOTO = r21;
        PunishType r22 = new PunishType("PT_ROOM_PUNISH_TOAST", 22, 22);
        PT_ROOM_PUNISH_TOAST = r22;
        PunishType r23 = new PunishType("PT_DEV_SEND_IM", 23, 23);
        PT_DEV_SEND_IM = r23;
        PunishType r24 = new PunishType("PT_DEV_ENTER_ANY_ROOM", 24, 24);
        PT_DEV_ENTER_ANY_ROOM = r24;
        PunishType r25 = new PunishType("PT_DEV_SIT_DOWN", 25, 25);
        PT_DEV_SIT_DOWN = r25;
        PunishType r26 = new PunishType("PT_DEV_SEND_ROOM_MSG", 26, 26);
        PT_DEV_SEND_ROOM_MSG = r26;
        PunishType r27 = new PunishType("PT_DEV_ENTER_SHOW", 27, 27);
        PT_DEV_ENTER_SHOW = r27;
        PunishType r28 = new PunishType("PT_BAN_DEV", 28, 28);
        PT_BAN_DEV = r28;
        PunishType r29 = new PunishType("PT_BAN_USER_POST", 29, 29);
        PT_BAN_USER_POST = r29;
        PunishType r30 = new PunishType("PT_BAN_USER_FREE_SIT_DOWN", 30, 30);
        PT_BAN_USER_FREE_SIT_DOWN = r30;
        PunishType r31 = new PunishType("PT_BAN_DEV_FREE_SIT_DOWN", 31, 31);
        PT_BAN_DEV_FREE_SIT_DOWN = r31;
        PunishType r32 = new PunishType("PT_BAN_USER_ENTER_EXCEPT_SHOW", 32, 32);
        PT_BAN_USER_ENTER_EXCEPT_SHOW = r32;
        PunishType r33 = new PunishType("PT_BAN_DEV_ENTER_EXCEPT_SHOW", 33, 33);
        PT_BAN_DEV_ENTER_EXCEPT_SHOW = r33;
        PunishType r34 = new PunishType("PT_BAN_Send_BIG_EMOJI", 34, 34);
        PT_BAN_Send_BIG_EMOJI = r34;
        PunishType r35 = new PunishType("PT_COMMON_RESET", 35, 100);
        PT_COMMON_RESET = r35;
        PunishType r36 = new PunishType("PT_COMMON_MOD_LIMIT", 36, 101);
        PT_COMMON_MOD_LIMIT = r36;
        PunishType r37 = new PunishType("UNRECOGNIZED", 37, -1);
        UNRECOGNIZED = r37;
        $VALUES = new PunishType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37};
        ADAPTER = ProtoAdapter.newEnumAdapter(PunishType.class);
    }

    private PunishType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PunishType fromValue(int r1) {
        if (r1 == 100) goto L82;
        if (r1 == 101) goto L80;
        switch(r1) {
            case 0: goto L78;
            case 1: goto L76;
            case 2: goto L74;
            case 3: goto L72;
            case 4: goto L70;
            case 5: goto L68;
            case 6: goto L66;
            case 7: goto L64;
            case 8: goto L62;
            case 9: goto L60;
            case 10: goto L58;
            case 11: goto L56;
            case 12: goto L54;
            case 13: goto L52;
            case 14: goto L50;
            case 15: goto L48;
            case 16: goto L46;
            case 17: goto L44;
            case 18: goto L42;
            case 19: goto L40;
            case 20: goto L38;
            case 21: goto L36;
            case 22: goto L34;
            case 23: goto L32;
            case 24: goto L30;
            case 25: goto L28;
            case 26: goto L26;
            case 27: goto L24;
            case 28: goto L22;
            case 29: goto L20;
            case 30: goto L18;
            case 31: goto L16;
            case 32: goto L14;
            case 33: goto L12;
            case 34: goto L10;
            default: goto L8;
        };
    L8:
        return UNRECOGNIZED;
    L10:
        return PT_BAN_Send_BIG_EMOJI;
    L12:
        return PT_BAN_DEV_ENTER_EXCEPT_SHOW;
    L14:
        return PT_BAN_USER_ENTER_EXCEPT_SHOW;
    L16:
        return PT_BAN_DEV_FREE_SIT_DOWN;
    L18:
        return PT_BAN_USER_FREE_SIT_DOWN;
    L20:
        return PT_BAN_USER_POST;
    L22:
        return PT_BAN_DEV;
    L24:
        return PT_DEV_ENTER_SHOW;
    L26:
        return PT_DEV_SEND_ROOM_MSG;
    L28:
        return PT_DEV_SIT_DOWN;
    L30:
        return PT_DEV_ENTER_ANY_ROOM;
    L32:
        return PT_DEV_SEND_IM;
    L34:
        return PT_ROOM_PUNISH_TOAST;
    L36:
        return PT_LIMIT_USER_PHOTO;
    L38:
        return PT_CLEAN_USER_PHOTO;
    L40:
        return PT_LIMIT_USER_IMG;
    L42:
        return PT_CLEAN_USER_IMG;
    L44:
        return PT_CLEAN_USER_TXT;
    L46:
        return PT_LIMIT_USER_TXT;
    L48:
        return PT_LIMIT_ROOM_COVER;
    L50:
        return PT_CLEAN_ROOM_COVER;
    L52:
        return PT_LIMIT_ROOM_BULLETIN;
    L54:
        return PT_CLEAN_ROOM_BULLETIN;
    L56:
        return PT_LIMIT_ROOM_NAME;
    L58:
        return PT_CLEAN_ROOM_NAME;
    L60:
        return PT_BAN_USER_LOGIN;
    L62:
        return PT_BAN_USER_ACTION;
    L64:
        return PT_ENTER_SHOW;
    L66:
        return PT_SEND_ROOM_MSG;
    L68:
        return PT_SIT_DOWN;
    L70:
        return PT_ENTER_ANY_ROOM;
    L72:
        return PT_SEND_IM;
    L74:
        return PT_REVOKE_ROOM_MSG;
    L76:
        return PT_REVOKE_IM;
    L78:
        return PT_NONE;
    L80:
        return PT_COMMON_MOD_LIMIT;
    L82:
        return PT_COMMON_RESET;
    }

    public static PunishType valueOf(String r1) {
        return (PunishType) Enum.valueOf(PunishType.class, r1);
    }

    public static PunishType[] values() {
        return (PunishType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
