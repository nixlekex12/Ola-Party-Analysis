package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SpecialModule extends Enum<SpecialModule> implements WireEnum {
    private static final /* synthetic */ SpecialModule[] $VALUES = null;
    public static final ProtoAdapter<SpecialModule> ADAPTER = null;
    public static final SpecialModule SPECIAL_MODULE_AMONG_US = null;
    public static final SpecialModule SPECIAL_MODULE_CP = null;
    public static final SpecialModule SPECIAL_MODULE_FRIEND_BROADCAST = null;
    public static final SpecialModule SPECIAL_MODULE_GAME_TAB_AMONG_US = null;
    public static final SpecialModule SPECIAL_MODULE_GAME_TAB_LUDO = null;
    public static final SpecialModule SPECIAL_MODULE_GANGUP_HALL = null;
    public static final SpecialModule SPECIAL_MODULE_GANGUP_PLAYERS = null;
    public static final SpecialModule SPECIAL_MODULE_GANGUP_RECOM = null;
    public static final SpecialModule SPECIAL_MODULE_LISTEN_TOGETHER = null;
    public static final SpecialModule SPECIAL_MODULE_LIVE_PK_RANK = null;
    public static final SpecialModule SPECIAL_MODULE_MLBB_GANGUP = null;
    public static final SpecialModule SPECIAL_MODULE_NEARBY_PEOPLE = null;
    public static final SpecialModule SPECIAL_MODULE_NONE = null;
    public static final SpecialModule SPECIAL_MODULE_PARTY_MASTER = null;
    public static final SpecialModule SPECIAL_MODULE_PK_CHAT_ROOM = null;
    public static final SpecialModule SPECIAL_MODULE_PROBABILISTIC_GAME = null;
    public static final SpecialModule SPECIAL_MODULE_RANDOM_MATCH_CHAT = null;
    public static final SpecialModule SPECIAL_MODULE_RANDOM_MATCH_KTV = null;
    public static final SpecialModule SPECIAL_MODULE_RANDOM_MATCH_MULTIVIDEO = null;
    public static final SpecialModule SPECIAL_MODULE_RANDOM_MATCH_PICKME = null;
    public static final SpecialModule SPECIAL_MODULE_RECOM_GROUP_FOR_NEW_USER = null;
    public static final SpecialModule SPECIAL_MODULE_SECRET_CALL_MATCH = null;
    public static final SpecialModule SPECIAL_MODULE_THEME_ROOM = null;
    public static final SpecialModule SPECIAL_MODULE_VOCAL_TALENTS = null;
    public static final SpecialModule UNRECOGNIZED = null;
    private final int value;

    static {
        SpecialModule r0 = new SpecialModule("SPECIAL_MODULE_NONE", 0, 0);
        SPECIAL_MODULE_NONE = r0;
        SpecialModule r1 = new SpecialModule("SPECIAL_MODULE_NEARBY_PEOPLE", 1, 1);
        SPECIAL_MODULE_NEARBY_PEOPLE = r1;
        SpecialModule r3 = new SpecialModule("SPECIAL_MODULE_RANDOM_MATCH_PICKME", 2, 2);
        SPECIAL_MODULE_RANDOM_MATCH_PICKME = r3;
        SpecialModule r5 = new SpecialModule("SPECIAL_MODULE_RANDOM_MATCH_KTV", 3, 3);
        SPECIAL_MODULE_RANDOM_MATCH_KTV = r5;
        SpecialModule r7 = new SpecialModule("SPECIAL_MODULE_RANDOM_MATCH_CHAT", 4, 4);
        SPECIAL_MODULE_RANDOM_MATCH_CHAT = r7;
        SpecialModule r9 = new SpecialModule("SPECIAL_MODULE_RANDOM_MATCH_MULTIVIDEO", 5, 5);
        SPECIAL_MODULE_RANDOM_MATCH_MULTIVIDEO = r9;
        SpecialModule r11 = new SpecialModule("SPECIAL_MODULE_SECRET_CALL_MATCH", 6, 6);
        SPECIAL_MODULE_SECRET_CALL_MATCH = r11;
        SpecialModule r13 = new SpecialModule("SPECIAL_MODULE_PARTY_MASTER", 7, 7);
        SPECIAL_MODULE_PARTY_MASTER = r13;
        SpecialModule r15 = new SpecialModule("SPECIAL_MODULE_LISTEN_TOGETHER", 8, 8);
        SPECIAL_MODULE_LISTEN_TOGETHER = r15;
        SpecialModule r14 = new SpecialModule("SPECIAL_MODULE_PK_CHAT_ROOM", 9, 9);
        SPECIAL_MODULE_PK_CHAT_ROOM = r14;
        SpecialModule r12 = new SpecialModule("SPECIAL_MODULE_FRIEND_BROADCAST", 10, 10);
        SPECIAL_MODULE_FRIEND_BROADCAST = r12;
        SpecialModule r10 = new SpecialModule("SPECIAL_MODULE_AMONG_US", 11, 11);
        SPECIAL_MODULE_AMONG_US = r10;
        SpecialModule r8 = new SpecialModule("SPECIAL_MODULE_VOCAL_TALENTS", 12, 12);
        SPECIAL_MODULE_VOCAL_TALENTS = r8;
        SpecialModule r6 = new SpecialModule("SPECIAL_MODULE_GAME_TAB_AMONG_US", 13, 13);
        SPECIAL_MODULE_GAME_TAB_AMONG_US = r6;
        SpecialModule r4 = new SpecialModule("SPECIAL_MODULE_GAME_TAB_LUDO", 14, 14);
        SPECIAL_MODULE_GAME_TAB_LUDO = r4;
        SpecialModule r2 = new SpecialModule("SPECIAL_MODULE_LIVE_PK_RANK", 15, 15);
        SPECIAL_MODULE_LIVE_PK_RANK = r2;
        SpecialModule r16 = new SpecialModule("SPECIAL_MODULE_MLBB_GANGUP", 16, 16);
        SPECIAL_MODULE_MLBB_GANGUP = r16;
        SpecialModule r17 = new SpecialModule("SPECIAL_MODULE_GANGUP_PLAYERS", 17, 17);
        SPECIAL_MODULE_GANGUP_PLAYERS = r17;
        SpecialModule r18 = new SpecialModule("SPECIAL_MODULE_PROBABILISTIC_GAME", 18, 18);
        SPECIAL_MODULE_PROBABILISTIC_GAME = r18;
        SpecialModule r19 = new SpecialModule("SPECIAL_MODULE_THEME_ROOM", 19, 19);
        SPECIAL_MODULE_THEME_ROOM = r19;
        SpecialModule r20 = new SpecialModule("SPECIAL_MODULE_GANGUP_HALL", 20, 20);
        SPECIAL_MODULE_GANGUP_HALL = r20;
        SpecialModule r21 = new SpecialModule("SPECIAL_MODULE_GANGUP_RECOM", 21, 21);
        SPECIAL_MODULE_GANGUP_RECOM = r21;
        SpecialModule r22 = new SpecialModule("SPECIAL_MODULE_RECOM_GROUP_FOR_NEW_USER", 22, 22);
        SPECIAL_MODULE_RECOM_GROUP_FOR_NEW_USER = r22;
        SpecialModule r23 = new SpecialModule("SPECIAL_MODULE_CP", 23, 23);
        SPECIAL_MODULE_CP = r23;
        SpecialModule r24 = new SpecialModule("UNRECOGNIZED", 24, -1);
        UNRECOGNIZED = r24;
        $VALUES = new SpecialModule[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24};
        ADAPTER = ProtoAdapter.newEnumAdapter(SpecialModule.class);
    }

    private SpecialModule(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SpecialModule fromValue(int r0) {
        switch(r0) {
            case 0: goto L52;
            case 1: goto L50;
            case 2: goto L48;
            case 3: goto L46;
            case 4: goto L44;
            case 5: goto L42;
            case 6: goto L40;
            case 7: goto L38;
            case 8: goto L36;
            case 9: goto L34;
            case 10: goto L32;
            case 11: goto L30;
            case 12: goto L28;
            case 13: goto L26;
            case 14: goto L24;
            case 15: goto L22;
            case 16: goto L20;
            case 17: goto L18;
            case 18: goto L16;
            case 19: goto L14;
            case 20: goto L12;
            case 21: goto L10;
            case 22: goto L8;
            case 23: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return SPECIAL_MODULE_CP;
    L8:
        return SPECIAL_MODULE_RECOM_GROUP_FOR_NEW_USER;
    L10:
        return SPECIAL_MODULE_GANGUP_RECOM;
    L12:
        return SPECIAL_MODULE_GANGUP_HALL;
    L14:
        return SPECIAL_MODULE_THEME_ROOM;
    L16:
        return SPECIAL_MODULE_PROBABILISTIC_GAME;
    L18:
        return SPECIAL_MODULE_GANGUP_PLAYERS;
    L20:
        return SPECIAL_MODULE_MLBB_GANGUP;
    L22:
        return SPECIAL_MODULE_LIVE_PK_RANK;
    L24:
        return SPECIAL_MODULE_GAME_TAB_LUDO;
    L26:
        return SPECIAL_MODULE_GAME_TAB_AMONG_US;
    L28:
        return SPECIAL_MODULE_VOCAL_TALENTS;
    L30:
        return SPECIAL_MODULE_AMONG_US;
    L32:
        return SPECIAL_MODULE_FRIEND_BROADCAST;
    L34:
        return SPECIAL_MODULE_PK_CHAT_ROOM;
    L36:
        return SPECIAL_MODULE_LISTEN_TOGETHER;
    L38:
        return SPECIAL_MODULE_PARTY_MASTER;
    L40:
        return SPECIAL_MODULE_SECRET_CALL_MATCH;
    L42:
        return SPECIAL_MODULE_RANDOM_MATCH_MULTIVIDEO;
    L44:
        return SPECIAL_MODULE_RANDOM_MATCH_CHAT;
    L46:
        return SPECIAL_MODULE_RANDOM_MATCH_KTV;
    L48:
        return SPECIAL_MODULE_RANDOM_MATCH_PICKME;
    L50:
        return SPECIAL_MODULE_NEARBY_PEOPLE;
    L52:
        return SPECIAL_MODULE_NONE;
    }

    public static SpecialModule valueOf(String r1) {
        return (SpecialModule) Enum.valueOf(SpecialModule.class, r1);
    }

    public static SpecialModule[] values() {
        return (SpecialModule[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
