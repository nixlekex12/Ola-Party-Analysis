package net.ihago.channel.srv.teamBattle;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode CHALLENGER_DOWNLOADING = null;
    public static final ECode GAME_MAINTAINING = null;
    public static final ECode GAME_NOT_EXIST = null;
    public static final ECode HAS_BEGON_CHALLENGE = null;
    public static final ECode HAS_CHALLENGE_CREATED = null;
    public static final ECode HAS_JOINED_TEAM = null;
    public static final ECode HAS_OVER_CHALLENGE = null;
    public static final ECode HAS_QUIT_TEAM = null;
    public static final ECode NONE_CHALLENGE = null;
    public static final ECode OK = null;
    public static final ECode TEAM_IS_FULL = null;
    public static final ECode TEAM_NOT_FOUND = null;
    public static final ECode UNRECOGNIZED = null;
    public static final ECode USER_GAME_VERSION_NOT_MATCHED = null;
    public static final ECode USER_IN_TEAM_GAME = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("NONE_CHALLENGE", 1, -1111);
        NONE_CHALLENGE = r1;
        ECode r3 = new ECode("HAS_CHALLENGE_CREATED", 2, -1112);
        HAS_CHALLENGE_CREATED = r3;
        ECode r5 = new ECode("HAS_BEGON_CHALLENGE", 3, -1113);
        HAS_BEGON_CHALLENGE = r5;
        ECode r7 = new ECode("HAS_OVER_CHALLENGE", 4, -1114);
        HAS_OVER_CHALLENGE = r7;
        ECode r9 = new ECode("GAME_NOT_EXIST", 5, -1115);
        GAME_NOT_EXIST = r9;
        ECode r11 = new ECode("GAME_MAINTAINING", 6, -1116);
        GAME_MAINTAINING = r11;
        ECode r13 = new ECode("TEAM_NOT_FOUND", 7, -1117);
        TEAM_NOT_FOUND = r13;
        ECode r12 = new ECode("TEAM_IS_FULL", 8, -1118);
        TEAM_IS_FULL = r12;
        ECode r10 = new ECode("CHALLENGER_DOWNLOADING", 9, -1119);
        CHALLENGER_DOWNLOADING = r10;
        ECode r8 = new ECode("HAS_JOINED_TEAM", 10, -1120);
        HAS_JOINED_TEAM = r8;
        ECode r6 = new ECode("HAS_QUIT_TEAM", 11, -1121);
        HAS_QUIT_TEAM = r6;
        ECode r4 = new ECode("USER_IN_TEAM_GAME", 12, -1122);
        USER_IN_TEAM_GAME = r4;
        ECode r2 = new ECode("USER_GAME_VERSION_NOT_MATCHED", 13, -1123);
        USER_GAME_VERSION_NOT_MATCHED = r2;
        ECode r14 = new ECode("UNRECOGNIZED", 14, -1);
        UNRECOGNIZED = r14;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L33;
        switch(r0) {
            case -1123: goto L31;
            case -1122: goto L29;
            case -1121: goto L27;
            case -1120: goto L25;
            case -1119: goto L23;
            case -1118: goto L21;
            case -1117: goto L19;
            case -1116: goto L17;
            case -1115: goto L15;
            case -1114: goto L13;
            case -1113: goto L11;
            case -1112: goto L9;
            case -1111: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return NONE_CHALLENGE;
    L9:
        return HAS_CHALLENGE_CREATED;
    L11:
        return HAS_BEGON_CHALLENGE;
    L13:
        return HAS_OVER_CHALLENGE;
    L15:
        return GAME_NOT_EXIST;
    L17:
        return GAME_MAINTAINING;
    L19:
        return TEAM_NOT_FOUND;
    L21:
        return TEAM_IS_FULL;
    L23:
        return CHALLENGER_DOWNLOADING;
    L25:
        return HAS_JOINED_TEAM;
    L27:
        return HAS_QUIT_TEAM;
    L29:
        return USER_IN_TEAM_GAME;
    L31:
        return USER_GAME_VERSION_NOT_MATCHED;
    L33:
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
