package net.ihago.room.api.rrec;

import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ELabel extends Enum<ELabel> implements WireEnum {
    private static final /* synthetic */ ELabel[] $VALUES = null;
    public static final ProtoAdapter<ELabel> ADAPTER = null;
    public static final ELabel ECardLabel_Distance = null;
    public static final ELabel ECardLabel_Follow = null;
    public static final ELabel ECardLabel_FreeSeat = null;
    public static final ELabel ECardLabel_From_Group = null;
    public static final ELabel ECardLabel_History = null;
    public static final ELabel ECardLabel_Hot_Top = null;
    public static final ELabel ECardLabel_Official_Top = null;
    public static final ELabel ECardLabel_Rank_Top = null;
    public static final ELabel ECardLabel_Ruby = null;
    public static final ELabel EDeepLinkLabel_Recommend = null;
    public static final ELabel ELABEL_Annual_Top = null;
    public static final ELabel ELNT_CEO_LOVE_U = null;
    public static final ELabel ELNT_GHOST_TALE = null;
    public static final ELabel ELNT_HAPPY_TIME = null;
    public static final ELabel ELNT_LUCKY_BAG_RAIN = null;
    public static final ELabel ELNT_MODELS = null;
    public static final ELabel ELNT_NEW_TALENT = null;
    public static final ELabel ELNT_NOVEL = null;
    public static final ELabel ELNT_PAIR = null;
    public static final ELabel ELNT_POPULAR = null;
    public static final ELabel ELNT_RELIGION = null;
    public static final ELabel ELNT_ROLE_PLAY = null;
    public static final ELabel ELNT_SONG = null;
    public static final ELabel ELNT_STATION = null;
    public static final ELabel ELNT_TALENT_JUNIOR = null;
    public static final ELabel ELNT_TALENT_LEGEND = null;
    public static final ELabel ELNT_TALENT_POPULAR = null;
    public static final ELabel ELNT_TALENT_SENIOR = null;
    public static final ELabel ELNT_TALENT_SUPER = null;
    public static final ELabel EL_CAROUSEL = null;
    public static final ELabel EL_FAMILY_PARTY = null;
    public static final ELabel ELabel_Hot = null;
    public static final ELabel ELabel_LuckyTurntable = null;
    public static final ELabel ELabel_Mora = null;
    public static final ELabel ELabel_New = null;
    public static final ELabel ELabel_None = null;
    public static final ELabel ELabel_Official = null;
    public static final ELabel ELabel_OrderBox = null;
    public static final ELabel ELabel_Paid_Game = null;
    public static final ELabel ELabel_Playmate = null;
    public static final ELabel ELabel_RedPacket = null;
    public static final ELabel EPluginLabel_Game_Not_Playing = null;
    public static final ELabel EPluginLabel_Game_Playing = null;
    public static final ELabel EPluginLabel_Game_Playing_New = null;
    public static final ELabel EPluginLabel_Ktv = null;
    public static final ELabel EPluginLabel_Video = null;
    public static final ELabel ETextLabel_Active = null;
    public static final ELabel ETextLabel_New = null;
    public static final ELabel ETextLabel_Theme = null;
    public static final ELabel UNRECOGNIZED = null;
    private final int value;

    static {
        ELabel r0 = new ELabel("ELabel_None", 0, 0);
        ELabel_None = r0;
        ELabel r1 = new ELabel("ELabel_Hot", 1, 1);
        ELabel_Hot = r1;
        ELabel r3 = new ELabel("ELabel_Official", 2, 2);
        ELabel_Official = r3;
        ELabel r5 = new ELabel("ELabel_RedPacket", 3, 3);
        ELabel_RedPacket = r5;
        ELabel r7 = new ELabel("ELabel_Mora", 4, 4);
        ELabel_Mora = r7;
        ELabel r9 = new ELabel("ELabel_New", 5, 5);
        ELabel_New = r9;
        ELabel r11 = new ELabel("ELABEL_Annual_Top", 6, 6);
        ELABEL_Annual_Top = r11;
        ELabel r13 = new ELabel("ECardLabel_Official_Top", 7, 7);
        ECardLabel_Official_Top = r13;
        ELabel r15 = new ELabel("ECardLabel_Rank_Top", 8, 8);
        ECardLabel_Rank_Top = r15;
        ELabel r14 = new ELabel("ECardLabel_Hot_Top", 9, 9);
        ECardLabel_Hot_Top = r14;
        ELabel r12 = new ELabel("ECardLabel_Follow", 10, 10);
        ECardLabel_Follow = r12;
        ELabel r10 = new ELabel("ECardLabel_Distance", 11, 11);
        ECardLabel_Distance = r10;
        ELabel r8 = new ELabel("ECardLabel_FreeSeat", 12, 12);
        ECardLabel_FreeSeat = r8;
        ELabel r6 = new ELabel("ECardLabel_History", 13, 13);
        ECardLabel_History = r6;
        ELabel r4 = new ELabel("ECardLabel_From_Group", 14, 20);
        ECardLabel_From_Group = r4;
        ELabel r2 = new ELabel("ECardLabel_Ruby", 15, 21);
        ECardLabel_Ruby = r2;
        ELabel r16 = new ELabel("EPluginLabel_Ktv", 16, 14);
        EPluginLabel_Ktv = r16;
        ELabel r17 = new ELabel("EPluginLabel_Game_Playing", 17, 15);
        EPluginLabel_Game_Playing = r17;
        ELabel r18 = new ELabel("EPluginLabel_Game_Not_Playing", 18, 16);
        EPluginLabel_Game_Not_Playing = r18;
        ELabel r19 = new ELabel("EPluginLabel_Video", 19, 17);
        EPluginLabel_Video = r19;
        ELabel r20 = new ELabel("ETextLabel_New", 20, 18);
        ETextLabel_New = r20;
        ELabel r21 = new ELabel("ETextLabel_Active", 21, 19);
        ETextLabel_Active = r21;
        ELabel r22 = new ELabel("ETextLabel_Theme", 22, 23);
        ETextLabel_Theme = r22;
        ELabel r23 = new ELabel("ELabel_OrderBox", 23, 22);
        ELabel_OrderBox = r23;
        ELabel r24 = new ELabel("EDeepLinkLabel_Recommend", 24, 24);
        EDeepLinkLabel_Recommend = r24;
        ELabel r25 = new ELabel("ELabel_LuckyTurntable", 25, 25);
        ELabel_LuckyTurntable = r25;
        ELabel r26 = new ELabel("EPluginLabel_Game_Playing_New", 26, 26);
        EPluginLabel_Game_Playing_New = r26;
        ELabel r27 = new ELabel("ELabel_Paid_Game", 27, 27);
        ELabel_Paid_Game = r27;
        ELabel r28 = new ELabel("EL_CAROUSEL", 28, 28);
        EL_CAROUSEL = r28;
        ELabel r29 = new ELabel("EL_FAMILY_PARTY", 29, 29);
        EL_FAMILY_PARTY = r29;
        ELabel r30 = new ELabel("ELabel_Playmate", 30, 30);
        ELabel_Playmate = r30;
        ELabel r31 = new ELabel("ELNT_ROLE_PLAY", 31, 101);
        ELNT_ROLE_PLAY = r31;
        ELabel r32 = new ELabel("ELNT_GHOST_TALE", 32, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        ELNT_GHOST_TALE = r32;
        ELabel r33 = new ELabel("ELNT_STATION", 33, 103);
        ELNT_STATION = r33;
        ELabel r34 = new ELabel("ELNT_SONG", 34, LocationRequest.PRIORITY_LOW_POWER);
        ELNT_SONG = r34;
        ELabel r35 = new ELabel("ELNT_CEO_LOVE_U", 35, LocationRequest.PRIORITY_NO_POWER);
        ELNT_CEO_LOVE_U = r35;
        ELabel r36 = new ELabel("ELNT_PAIR", 36, 106);
        ELNT_PAIR = r36;
        ELabel r37 = new ELabel("ELNT_NOVEL", 37, 107);
        ELNT_NOVEL = r37;
        ELabel r38 = new ELabel("ELNT_MODELS", 38, 108);
        ELNT_MODELS = r38;
        ELabel r39 = new ELabel("ELNT_POPULAR", 39, 109);
        ELNT_POPULAR = r39;
        ELabel r40 = new ELabel("ELNT_RELIGION", 40, 110);
        ELNT_RELIGION = r40;
        ELabel r41 = new ELabel("ELNT_HAPPY_TIME", 41, 111);
        ELNT_HAPPY_TIME = r41;
        ELabel r42 = new ELabel("ELNT_LUCKY_BAG_RAIN", 42, 112);
        ELNT_LUCKY_BAG_RAIN = r42;
        ELabel r43 = new ELabel("ELNT_NEW_TALENT", 43, 120);
        ELNT_NEW_TALENT = r43;
        ELabel r44 = new ELabel("ELNT_TALENT_JUNIOR", 44, 121);
        ELNT_TALENT_JUNIOR = r44;
        ELabel r45 = new ELabel("ELNT_TALENT_SENIOR", 45, 122);
        ELNT_TALENT_SENIOR = r45;
        ELabel r46 = new ELabel("ELNT_TALENT_SUPER", 46, 123);
        ELNT_TALENT_SUPER = r46;
        ELabel r47 = new ELabel("ELNT_TALENT_LEGEND", 47, 124);
        ELNT_TALENT_LEGEND = r47;
        ELabel r48 = new ELabel("ELNT_TALENT_POPULAR", 48, 125);
        ELNT_TALENT_POPULAR = r48;
        ELabel r49 = new ELabel("UNRECOGNIZED", 49, -1);
        UNRECOGNIZED = r49;
        $VALUES = new ELabel[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49};
        ADAPTER = ProtoAdapter.newEnumAdapter(ELabel.class);
    }

    private ELabel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ELabel fromValue(int r0) {
        switch(r0) {
            case 0: goto L104;
            case 1: goto L102;
            case 2: goto L100;
            case 3: goto L98;
            case 4: goto L96;
            case 5: goto L94;
            case 6: goto L92;
            case 7: goto L90;
            case 8: goto L88;
            case 9: goto L86;
            case 10: goto L84;
            case 11: goto L82;
            case 12: goto L80;
            case 13: goto L78;
            case 14: goto L76;
            case 15: goto L74;
            case 16: goto L72;
            case 17: goto L70;
            case 18: goto L68;
            case 19: goto L66;
            case 20: goto L64;
            case 21: goto L62;
            case 22: goto L60;
            case 23: goto L58;
            case 24: goto L56;
            case 25: goto L54;
            case 26: goto L52;
            case 27: goto L50;
            case 28: goto L48;
            case 29: goto L46;
            case 30: goto L44;
            default: goto L3;
        };
    L3:
        switch(r0) {
            case 101: goto L42;
            case 102: goto L40;
            case 103: goto L38;
            case 104: goto L36;
            case 105: goto L34;
            case 106: goto L32;
            case 107: goto L30;
            case 108: goto L28;
            case 109: goto L26;
            case 110: goto L24;
            case 111: goto L22;
            case 112: goto L20;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 120: goto L18;
            case 121: goto L16;
            case 122: goto L14;
            case 123: goto L12;
            case 124: goto L10;
            case 125: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return ELNT_TALENT_POPULAR;
    L10:
        return ELNT_TALENT_LEGEND;
    L12:
        return ELNT_TALENT_SUPER;
    L14:
        return ELNT_TALENT_SENIOR;
    L16:
        return ELNT_TALENT_JUNIOR;
    L18:
        return ELNT_NEW_TALENT;
    L20:
        return ELNT_LUCKY_BAG_RAIN;
    L22:
        return ELNT_HAPPY_TIME;
    L24:
        return ELNT_RELIGION;
    L26:
        return ELNT_POPULAR;
    L28:
        return ELNT_MODELS;
    L30:
        return ELNT_NOVEL;
    L32:
        return ELNT_PAIR;
    L34:
        return ELNT_CEO_LOVE_U;
    L36:
        return ELNT_SONG;
    L38:
        return ELNT_STATION;
    L40:
        return ELNT_GHOST_TALE;
    L42:
        return ELNT_ROLE_PLAY;
    L44:
        return ELabel_Playmate;
    L46:
        return EL_FAMILY_PARTY;
    L48:
        return EL_CAROUSEL;
    L50:
        return ELabel_Paid_Game;
    L52:
        return EPluginLabel_Game_Playing_New;
    L54:
        return ELabel_LuckyTurntable;
    L56:
        return EDeepLinkLabel_Recommend;
    L58:
        return ETextLabel_Theme;
    L60:
        return ELabel_OrderBox;
    L62:
        return ECardLabel_Ruby;
    L64:
        return ECardLabel_From_Group;
    L66:
        return ETextLabel_Active;
    L68:
        return ETextLabel_New;
    L70:
        return EPluginLabel_Video;
    L72:
        return EPluginLabel_Game_Not_Playing;
    L74:
        return EPluginLabel_Game_Playing;
    L76:
        return EPluginLabel_Ktv;
    L78:
        return ECardLabel_History;
    L80:
        return ECardLabel_FreeSeat;
    L82:
        return ECardLabel_Distance;
    L84:
        return ECardLabel_Follow;
    L86:
        return ECardLabel_Hot_Top;
    L88:
        return ECardLabel_Rank_Top;
    L90:
        return ECardLabel_Official_Top;
    L92:
        return ELABEL_Annual_Top;
    L94:
        return ELabel_New;
    L96:
        return ELabel_Mora;
    L98:
        return ELabel_RedPacket;
    L100:
        return ELabel_Official;
    L102:
        return ELabel_Hot;
    L104:
        return ELabel_None;
    }

    public static ELabel valueOf(String r1) {
        return (ELabel) Enum.valueOf(ELabel.class, r1);
    }

    public static ELabel[] values() {
        return (ELabel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
