package net.ihago.channel.srv.roompk;

import com.google.android.gms.common.ConnectionResult;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ERR_DO_NOT_DISTURB = null;
    public static final ECode ERR_HAS_START_SURRENDER = null;
    public static final ECode ERR_INVALID_INVITE = null;
    public static final ECode ERR_INVALID_MATCH = null;
    public static final ECode ERR_INVALID_SURRENDER = null;
    public static final ECode ERR_INVITED = null;
    public static final ECode ERR_INVITE_CHANNEL_IS_NOT_CHAT = null;
    public static final ECode ERR_INVITE_CHANNEL_IS_PKING = null;
    public static final ECode ERR_INVITE_CHANNEL_MASTER_IS_NOT_IN_ROOM = null;
    public static final ECode ERR_INVITE_USER_IN_PKING = null;
    public static final ECode ERR_INVITE_USER_IS_NOT_CHAT = null;
    public static final ECode ERR_INVITE_USER_IS_NOT_IN_CHANNEL = null;
    public static final ECode ERR_INVITE_USER_IS_NOT_MASTER = null;
    public static final ECode ERR_INVITING = null;
    public static final ECode ERR_IN_OFFICIAL_COMPETITION = null;
    public static final ECode ERR_MATCHING = null;
    public static final ECode ERR_NOT_IN_INVITE = null;
    public static final ECode ERR_NOT_IN_MATCH = null;
    public static final ECode ERR_NOT_IN_MATCH_TIME = null;
    public static final ECode ERR_NOT_IN_PKING = null;
    public static final ECode ERR_NOT_IN_SURRENDER = null;
    public static final ECode ERR_NOT_ON_SEAT = null;
    public static final ECode ERR_NO_ARROW_INVITE = null;
    public static final ECode ERR_OPPONENT_INVITED = null;
    public static final ECode ERR_OPPONENT_INVITING = null;
    public static final ECode ERR_OPPONENT_MATCHING = null;
    public static final ECode ERR_PKING = null;
    public static final ECode ERR_SENSITIVE = null;
    public static final ECode ERR_STATUS_CONFLICT = null;
    public static final ECode ERR_USER_NOT_IN_CHANNEL = null;
    public static final ECode OK = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("ERR_PKING", 1, 1000);
        ERR_PKING = r1;
        ECode r3 = new ECode("ERR_NOT_IN_PKING", 2, 1002);
        ERR_NOT_IN_PKING = r3;
        ECode r5 = new ECode("ERR_IN_OFFICIAL_COMPETITION", 3, 1003);
        ERR_IN_OFFICIAL_COMPETITION = r5;
        ECode r7 = new ECode("ERR_USER_NOT_IN_CHANNEL", 4, 1100);
        ERR_USER_NOT_IN_CHANNEL = r7;
        ECode r9 = new ECode("ERR_INVITE_USER_IS_NOT_MASTER", 5, 1101);
        ERR_INVITE_USER_IS_NOT_MASTER = r9;
        ECode r11 = new ECode("ERR_INVITE_USER_IS_NOT_CHAT", 6, 1102);
        ERR_INVITE_USER_IS_NOT_CHAT = r11;
        ECode r13 = new ECode("ERR_INVITE_USER_IN_PKING", 7, 1103);
        ERR_INVITE_USER_IN_PKING = r13;
        ECode r12 = new ECode("ERR_INVITE_USER_IS_NOT_IN_CHANNEL", 8, 1104);
        ERR_INVITE_USER_IS_NOT_IN_CHANNEL = r12;
        ECode r10 = new ECode("ERR_INVITE_CHANNEL_MASTER_IS_NOT_IN_ROOM", 9, 1105);
        ERR_INVITE_CHANNEL_MASTER_IS_NOT_IN_ROOM = r10;
        ECode r8 = new ECode("ERR_INVITE_CHANNEL_IS_NOT_CHAT", 10, 1106);
        ERR_INVITE_CHANNEL_IS_NOT_CHAT = r8;
        ECode r6 = new ECode("ERR_INVITE_CHANNEL_IS_PKING", 11, 1107);
        ERR_INVITE_CHANNEL_IS_PKING = r6;
        ECode r4 = new ECode("ERR_SENSITIVE", 12, 1108);
        ERR_SENSITIVE = r4;
        ECode r2 = new ECode("ERR_INVALID_INVITE", 13, 1200);
        ERR_INVALID_INVITE = r2;
        ECode r14 = new ECode("ERR_NOT_IN_INVITE", 14, 1201);
        ERR_NOT_IN_INVITE = r14;
        ECode r15 = new ECode("ERR_INVITING", 15, 1202);
        ERR_INVITING = r15;
        ECode r16 = new ECode("ERR_INVITED", 16, 1203);
        ERR_INVITED = r16;
        ECode r17 = new ECode("ERR_OPPONENT_INVITING", 17, 1204);
        ERR_OPPONENT_INVITING = r17;
        ECode r18 = new ECode("ERR_OPPONENT_INVITED", 18, 1205);
        ERR_OPPONENT_INVITED = r18;
        ECode r19 = new ECode("ERR_NO_ARROW_INVITE", 19, 1206);
        ERR_NO_ARROW_INVITE = r19;
        ECode r20 = new ECode("ERR_DO_NOT_DISTURB", 20, 1207);
        ERR_DO_NOT_DISTURB = r20;
        ECode r21 = new ECode("ERR_INVALID_MATCH", 21, 1300);
        ERR_INVALID_MATCH = r21;
        ECode r22 = new ECode("ERR_NOT_IN_MATCH", 22, 1301);
        ERR_NOT_IN_MATCH = r22;
        ECode r23 = new ECode("ERR_MATCHING", 23, 1302);
        ERR_MATCHING = r23;
        ECode r24 = new ECode("ERR_OPPONENT_MATCHING", 24, 1303);
        ERR_OPPONENT_MATCHING = r24;
        ECode r25 = new ECode("ERR_NOT_IN_MATCH_TIME", 25, 1304);
        ERR_NOT_IN_MATCH_TIME = r25;
        ECode r26 = new ECode("ERR_INVALID_SURRENDER", 26, 1400);
        ERR_INVALID_SURRENDER = r26;
        ECode r27 = new ECode("ERR_NOT_IN_SURRENDER", 27, 1401);
        ERR_NOT_IN_SURRENDER = r27;
        ECode r28 = new ECode("ERR_HAS_START_SURRENDER", 28, 1402);
        ERR_HAS_START_SURRENDER = r28;
        ECode r29 = new ECode("ERR_NOT_ON_SEAT", 29, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        ERR_NOT_ON_SEAT = r29;
        ECode r30 = new ECode("ERR_STATUS_CONFLICT", 30, 1600);
        ERR_STATUS_CONFLICT = r30;
        ECode r31 = new ECode("UNRECOGNIZED", 31, -1);
        UNRECOGNIZED = r31;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L80;
        if (r1 == 1000) goto L78;
        if (r1 == 1500) goto L76;
        if (r1 == 1600) goto L74;
        if (r1 == 1002) goto L72;
        if (r1 == 1003) goto L70;
        switch(r1) {
            case 1100: goto L68;
            case 1101: goto L66;
            case 1102: goto L64;
            case 1103: goto L62;
            case 1104: goto L60;
            case 1105: goto L58;
            case 1106: goto L56;
            case 1107: goto L54;
            case 1108: goto L52;
            default: goto L14;
        };
    L14:
        switch(r1) {
            case 1200: goto L50;
            case 1201: goto L48;
            case 1202: goto L46;
            case 1203: goto L44;
            case 1204: goto L42;
            case 1205: goto L40;
            case 1206: goto L38;
            case 1207: goto L36;
            default: goto L15;
        };
    L15:
        switch(r1) {
            case 1300: goto L34;
            case 1301: goto L32;
            case 1302: goto L30;
            case 1303: goto L28;
            case 1304: goto L26;
            default: goto L16;
        };
    L16:
        switch(r1) {
            case 1400: goto L24;
            case 1401: goto L22;
            case 1402: goto L20;
            default: goto L18;
        };
    L18:
        return UNRECOGNIZED;
    L20:
        return ERR_HAS_START_SURRENDER;
    L22:
        return ERR_NOT_IN_SURRENDER;
    L24:
        return ERR_INVALID_SURRENDER;
    L26:
        return ERR_NOT_IN_MATCH_TIME;
    L28:
        return ERR_OPPONENT_MATCHING;
    L30:
        return ERR_MATCHING;
    L32:
        return ERR_NOT_IN_MATCH;
    L34:
        return ERR_INVALID_MATCH;
    L36:
        return ERR_DO_NOT_DISTURB;
    L38:
        return ERR_NO_ARROW_INVITE;
    L40:
        return ERR_OPPONENT_INVITED;
    L42:
        return ERR_OPPONENT_INVITING;
    L44:
        return ERR_INVITED;
    L46:
        return ERR_INVITING;
    L48:
        return ERR_NOT_IN_INVITE;
    L50:
        return ERR_INVALID_INVITE;
    L52:
        return ERR_SENSITIVE;
    L54:
        return ERR_INVITE_CHANNEL_IS_PKING;
    L56:
        return ERR_INVITE_CHANNEL_IS_NOT_CHAT;
    L58:
        return ERR_INVITE_CHANNEL_MASTER_IS_NOT_IN_ROOM;
    L60:
        return ERR_INVITE_USER_IS_NOT_IN_CHANNEL;
    L62:
        return ERR_INVITE_USER_IN_PKING;
    L64:
        return ERR_INVITE_USER_IS_NOT_CHAT;
    L66:
        return ERR_INVITE_USER_IS_NOT_MASTER;
    L68:
        return ERR_USER_NOT_IN_CHANNEL;
    L70:
        return ERR_IN_OFFICIAL_COMPETITION;
    L72:
        return ERR_NOT_IN_PKING;
    L74:
        return ERR_STATUS_CONFLICT;
    L76:
        return ERR_NOT_ON_SEAT;
    L78:
        return ERR_PKING;
    L80:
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
