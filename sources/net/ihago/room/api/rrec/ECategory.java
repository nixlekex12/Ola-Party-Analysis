package net.ihago.room.api.rrec;

import com.applovin.mediation.MaxErrorCodes;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.android.HwBuildEx;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECategory extends Enum<ECategory> implements WireEnum {
    private static final /* synthetic */ ECategory[] $VALUES = null;
    public static final ProtoAdapter<ECategory> ADAPTER = null;
    public static final ECategory EAmongUs = null;
    public static final ECategory EAnchorByGoldIn3Month = null;
    public static final ECategory EBBSTopic = null;
    public static final ECategory EBaijiale = null;
    public static final ECategory EBase = null;
    public static final ECategory EBigoLive = null;
    public static final ECategory ECarousel = null;
    public static final ECategory EChat = null;
    public static final ECategory ECustom = null;
    public static final ECategory ECustomModule = null;
    public static final ECategory EDaYingJia = null;
    public static final ECategory EDiscoverPeople = null;
    public static final ECategory EDominoPaid = null;
    public static final ECategory EDraft = null;
    public static final ECategory EEdgeBal = null;
    public static final ECategory EFamilyChannel = null;
    public static final ECategory EFriend = null;
    public static final ECategory EGame = null;
    public static final ECategory EGangUp = null;
    public static final ECategory EGangUpFreeFire = null;
    public static final ECategory EGangUpPUBG = null;
    public static final ECategory EGlobalChannel = null;
    public static final ECategory EGroupNew = null;
    public static final ECategory EGroupRecom = null;
    public static final ECategory EGroupSameCity = null;
    public static final ECategory EGroupTag = null;
    public static final ECategory EGroupTheme = null;
    public static final ECategory EHuaWeiVideo = null;
    public static final ECategory EIndieGame = null;
    public static final ECategory EInnerJoinMic = null;
    public static final ECategory EIntermodalGame = null;
    public static final ECategory EKTV = null;
    public static final ECategory ELudoYuYinFang = null;
    public static final ECategory ELudoYuYinFangPaid = null;
    public static final ECategory EMicup = null;
    public static final ECategory EMultiVideo = null;
    public static final ECategory EMyOwnChannel = null;
    public static final ECategory ENearby = null;
    public static final ECategory ENewLiveAnchor = null;
    public static final ECategory ENiHuaWoCai = null;
    public static final ECategory ENonBase = null;
    public static final ECategory ENovelToon = null;
    public static final ECategory EOfficialTop = null;
    public static final ECategory EPaidLive = null;
    public static final ECategory EPickMe = null;
    public static final ECategory EPkChatRoom = null;
    public static final ECategory EPremadeMLBB = null;
    public static final ECategory ERadio = null;
    public static final ECategory ERadioSound = null;
    public static final ECategory ERadioVideo = null;
    public static final ECategory ERadioVideoMicConnected = null;
    public static final ECategory ERecommend = null;
    public static final ECategory ESameCity = null;
    public static final ECategory EShowGlobalLive = null;
    public static final ECategory EShowRrecTag = null;
    public static final ECategory EShuiShiWoDi = null;
    public static final ECategory ESpecialModule = null;
    public static final ECategory ETopFamily = null;
    public static final ECategory EV525D = null;
    public static final ECategory EV52D = null;
    public static final ECategory EV53D = null;
    public static final ECategory EV5Dera3D = null;
    public static final ECategory EV5Event = null;
    public static final ECategory EV5Global = null;
    public static final ECategory EV5Hot = null;
    public static final ECategory EV5Music = null;
    public static final ECategory EV5Spinach = null;
    public static final ECategory EV5TmpEvent = null;
    public static final ECategory EYangYangXiaoChu = null;
    public static final ECategory GCC = null;
    public static final ECategory ModuleChatBoy = null;
    public static final ECategory ModuleChatGirl = null;
    public static final ECategory ModulePickMeBoy = null;
    public static final ECategory ModulePickMeGirl = null;
    public static final ECategory UNRECOGNIZED = null;
    private final int value;

    static {
        ECategory r0 = new ECategory("ERecommend", 0, 0);
        ERecommend = r0;
        ECategory r1 = new ECategory("ECustom", 1, 1);
        ECustom = r1;
        ECategory r3 = new ECategory("EGame", 2, 2);
        EGame = r3;
        ECategory r5 = new ECategory("EKTV", 3, 3);
        EKTV = r5;
        ECategory r7 = new ECategory("EMicup", 4, 4);
        EMicup = r7;
        ECategory r9 = new ECategory("EShuiShiWoDi", 5, 5);
        EShuiShiWoDi = r9;
        ECategory r11 = new ECategory("ENiHuaWoCai", 6, 6);
        ENiHuaWoCai = r11;
        ECategory r13 = new ECategory("EDaYingJia", 7, 7);
        EDaYingJia = r13;
        ECategory r15 = new ECategory("EPickMe", 8, 8);
        EPickMe = r15;
        ECategory r14 = new ECategory("EBase", 9, 9);
        EBase = r14;
        ECategory r12 = new ECategory("ENonBase", 10, 10);
        ENonBase = r12;
        ECategory r10 = new ECategory("EChat", 11, 11);
        EChat = r10;
        ECategory r8 = new ECategory("EBaijiale", 12, 12);
        EBaijiale = r8;
        ECategory r6 = new ECategory("ERadio", 13, 13);
        ERadio = r6;
        ECategory r4 = new ECategory("ERadioVideo", 14, 14);
        ERadioVideo = r4;
        ECategory r2 = new ECategory("ERadioSound", 15, 15);
        ERadioSound = r2;
        ECategory r16 = new ECategory("EYangYangXiaoChu", 16, 16);
        EYangYangXiaoChu = r16;
        ECategory r17 = new ECategory("ERadioVideoMicConnected", 17, 17);
        ERadioVideoMicConnected = r17;
        ECategory r18 = new ECategory("EMultiVideo", 18, 18);
        EMultiVideo = r18;
        ECategory r19 = new ECategory("EInnerJoinMic", 19, 19);
        EInnerJoinMic = r19;
        ECategory r20 = new ECategory("EPkChatRoom", 20, 20);
        EPkChatRoom = r20;
        ECategory r21 = new ECategory("ELudoYuYinFang", 21, 21);
        ELudoYuYinFang = r21;
        ECategory r22 = new ECategory("EAmongUs", 22, 22);
        EAmongUs = r22;
        ECategory r23 = new ECategory("ENearby", 23, 30);
        ENearby = r23;
        ECategory r24 = new ECategory("ESameCity", 24, 31);
        ESameCity = r24;
        ECategory r25 = new ECategory("EFriend", 25, 32);
        EFriend = r25;
        ECategory r26 = new ECategory("EMyOwnChannel", 26, 33);
        EMyOwnChannel = r26;
        ECategory r27 = new ECategory("EOfficialTop", 27, 34);
        EOfficialTop = r27;
        ECategory r28 = new ECategory("ETopFamily", 28, 35);
        ETopFamily = r28;
        ECategory r29 = new ECategory("EIndieGame", 29, 36);
        EIndieGame = r29;
        ECategory r30 = new ECategory("ENewLiveAnchor", 30, 37);
        ENewLiveAnchor = r30;
        ECategory r31 = new ECategory("ELudoYuYinFangPaid", 31, 38);
        ELudoYuYinFangPaid = r31;
        ECategory r32 = new ECategory("EBBSTopic", 32, 40);
        EBBSTopic = r32;
        ECategory r33 = new ECategory("GCC", 33, 50);
        GCC = r33;
        ECategory r34 = new ECategory("ESpecialModule", 34, 60);
        ESpecialModule = r34;
        ECategory r35 = new ECategory("ECustomModule", 35, 61);
        ECustomModule = r35;
        ECategory r36 = new ECategory("ModuleChatBoy", 36, 71);
        ModuleChatBoy = r36;
        ECategory r37 = new ECategory("ModuleChatGirl", 37, 72);
        ModuleChatGirl = r37;
        ECategory r38 = new ECategory("ModulePickMeBoy", 38, 73);
        ModulePickMeBoy = r38;
        ECategory r39 = new ECategory("ModulePickMeGirl", 39, 74);
        ModulePickMeGirl = r39;
        ECategory r40 = new ECategory("EGroupRecom", 40, 90);
        EGroupRecom = r40;
        ECategory r41 = new ECategory("EGroupSameCity", 41, 91);
        EGroupSameCity = r41;
        ECategory r42 = new ECategory("EGroupNew", 42, 92);
        EGroupNew = r42;
        ECategory r43 = new ECategory("EGroupTag", 43, 93);
        EGroupTag = r43;
        ECategory r44 = new ECategory("EGroupTheme", 44, 94);
        EGroupTheme = r44;
        ECategory r45 = new ECategory("EShowRrecTag", 45, 101);
        EShowRrecTag = r45;
        ECategory r46 = new ECategory("EShowGlobalLive", 46, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        EShowGlobalLive = r46;
        ECategory r47 = new ECategory("EGlobalChannel", 47, 103);
        EGlobalChannel = r47;
        ECategory r48 = new ECategory("EFamilyChannel", 48, LocationRequest.PRIORITY_LOW_POWER);
        EFamilyChannel = r48;
        ECategory r49 = new ECategory("EAnchorByGoldIn3Month", 49, 111);
        EAnchorByGoldIn3Month = r49;
        ECategory r50 = new ECategory("EDiscoverPeople", 50, 120);
        EDiscoverPeople = r50;
        ECategory r51 = new ECategory("ECarousel", 51, 130);
        ECarousel = r51;
        ECategory r52 = new ECategory("ENovelToon", 52, 140);
        ENovelToon = r52;
        ECategory r53 = new ECategory("EPremadeMLBB", 53, 141);
        EPremadeMLBB = r53;
        ECategory r54 = new ECategory("EHuaWeiVideo", 54, 142);
        EHuaWeiVideo = r54;
        ECategory r55 = new ECategory("EGangUp", 55, 150);
        EGangUp = r55;
        ECategory r56 = new ECategory("EGangUpPUBG", 56, 151);
        EGangUpPUBG = r56;
        ECategory r57 = new ECategory("EGangUpFreeFire", 57, 152);
        EGangUpFreeFire = r57;
        ECategory r58 = new ECategory("EDominoPaid", 58, 155);
        EDominoPaid = r58;
        ECategory r59 = new ECategory("EBigoLive", 59, 156);
        EBigoLive = r59;
        ECategory r60 = new ECategory("EEdgeBal", 60, 157);
        EEdgeBal = r60;
        ECategory r61 = new ECategory("EPaidLive", 61, 158);
        EPaidLive = r61;
        ECategory r62 = new ECategory("EIntermodalGame", 62, 159);
        EIntermodalGame = r62;
        ECategory r63 = new ECategory("EV5Hot", 63, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        EV5Hot = r63;
        ECategory r64 = new ECategory("EV5Global", 64, 201);
        EV5Global = r64;
        ECategory r65 = new ECategory("EV53D", 65, 202);
        EV53D = r65;
        ECategory r66 = new ECategory("EV52D", 66, 203);
        EV52D = r66;
        ECategory r67 = new ECategory("EV525D", 67, MaxErrorCodes.NO_FILL);
        EV525D = r67;
        ECategory r68 = new ECategory("EV5Music", 68, 205);
        EV5Music = r68;
        ECategory r69 = new ECategory("EV5Dera3D", 69, 250);
        EV5Dera3D = r69;
        ECategory r70 = new ECategory("EV5Spinach", 70, 251);
        EV5Spinach = r70;
        ECategory r71 = new ECategory("EV5TmpEvent", 71, 252);
        EV5TmpEvent = r71;
        ECategory r72 = new ECategory("EV5Event", 72, 253);
        EV5Event = r72;
        ECategory r73 = new ECategory("EDraft", 73, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        EDraft = r73;
        ECategory r74 = new ECategory("UNRECOGNIZED", 74, -1);
        UNRECOGNIZED = r74;
        $VALUES = new ECategory[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECategory.class);
    }

    private ECategory(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECategory fromValue(int r1) {
        if (r1 == 0) goto L179;
        if (r1 == 1) goto L177;
        if (r1 == 2) goto L175;
        if (r1 == 3) goto L173;
        if (r1 == 4) goto L171;
        if (r1 == 5) goto L169;
        if (r1 == 6) goto L167;
        if (r1 == 7) goto L165;
        if (r1 == 60) goto L163;
        if (r1 == 61) goto L161;
        switch(r1) {
            case 7: goto L165;
            case 8: goto L159;
            case 9: goto L157;
            case 10: goto L155;
            case 11: goto L153;
            case 12: goto L151;
            case 13: goto L149;
            case 14: goto L147;
            case 15: goto L145;
            case 16: goto L143;
            case 17: goto L141;
            case 18: goto L139;
            case 19: goto L137;
            case 20: goto L135;
            case 21: goto L133;
            case 22: goto L131;
            case 40: goto L129;
            case 50: goto L127;
            case 111: goto L125;
            case 120: goto L123;
            case 130: goto L121;
            case 250: goto L119;
            case 251: goto L117;
            case 252: goto L115;
            case 253: goto L113;
            case 10000: goto L111;
            default: goto L22;
        };
    L22:
        switch(r1) {
            case 30: goto L109;
            case 31: goto L107;
            case 32: goto L105;
            case 33: goto L103;
            case 34: goto L101;
            case 35: goto L99;
            case 36: goto L97;
            case 37: goto L95;
            case 38: goto L93;
            default: goto L23;
        };
    L23:
        switch(r1) {
            case 71: goto L91;
            case 72: goto L89;
            case 73: goto L87;
            case 74: goto L85;
            default: goto L24;
        };
    L24:
        switch(r1) {
            case 90: goto L83;
            case 91: goto L81;
            case 92: goto L79;
            case 93: goto L77;
            case 94: goto L75;
            default: goto L25;
        };
    L25:
        switch(r1) {
            case 101: goto L73;
            case 102: goto L71;
            case 103: goto L69;
            case 104: goto L67;
            default: goto L26;
        };
    L26:
        switch(r1) {
            case 140: goto L65;
            case 141: goto L63;
            case 142: goto L61;
            default: goto L27;
        };
    L27:
        switch(r1) {
            case 150: goto L59;
            case 151: goto L57;
            case 152: goto L55;
            default: goto L28;
        };
    L28:
        switch(r1) {
            case 155: goto L53;
            case 156: goto L51;
            case 157: goto L49;
            case 158: goto L47;
            case 159: goto L45;
            default: goto L29;
        };
    L29:
        switch(r1) {
            case 200: goto L43;
            case 201: goto L41;
            case 202: goto L39;
            case 203: goto L37;
            case 204: goto L35;
            case 205: goto L33;
            default: goto L31;
        };
    L31:
        return UNRECOGNIZED;
    L33:
        return EV5Music;
    L35:
        return EV525D;
    L37:
        return EV52D;
    L39:
        return EV53D;
    L41:
        return EV5Global;
    L43:
        return EV5Hot;
    L45:
        return EIntermodalGame;
    L47:
        return EPaidLive;
    L49:
        return EEdgeBal;
    L51:
        return EBigoLive;
    L53:
        return EDominoPaid;
    L55:
        return EGangUpFreeFire;
    L57:
        return EGangUpPUBG;
    L59:
        return EGangUp;
    L61:
        return EHuaWeiVideo;
    L63:
        return EPremadeMLBB;
    L65:
        return ENovelToon;
    L67:
        return EFamilyChannel;
    L69:
        return EGlobalChannel;
    L71:
        return EShowGlobalLive;
    L73:
        return EShowRrecTag;
    L75:
        return EGroupTheme;
    L77:
        return EGroupTag;
    L79:
        return EGroupNew;
    L81:
        return EGroupSameCity;
    L83:
        return EGroupRecom;
    L85:
        return ModulePickMeGirl;
    L87:
        return ModulePickMeBoy;
    L89:
        return ModuleChatGirl;
    L91:
        return ModuleChatBoy;
    L93:
        return ELudoYuYinFangPaid;
    L95:
        return ENewLiveAnchor;
    L97:
        return EIndieGame;
    L99:
        return ETopFamily;
    L101:
        return EOfficialTop;
    L103:
        return EMyOwnChannel;
    L105:
        return EFriend;
    L107:
        return ESameCity;
    L109:
        return ENearby;
    L111:
        return EDraft;
    L113:
        return EV5Event;
    L115:
        return EV5TmpEvent;
    L117:
        return EV5Spinach;
    L119:
        return EV5Dera3D;
    L121:
        return ECarousel;
    L123:
        return EDiscoverPeople;
    L125:
        return EAnchorByGoldIn3Month;
    L127:
        return GCC;
    L129:
        return EBBSTopic;
    L131:
        return EAmongUs;
    L133:
        return ELudoYuYinFang;
    L135:
        return EPkChatRoom;
    L137:
        return EInnerJoinMic;
    L139:
        return EMultiVideo;
    L141:
        return ERadioVideoMicConnected;
    L143:
        return EYangYangXiaoChu;
    L145:
        return ERadioSound;
    L147:
        return ERadioVideo;
    L149:
        return ERadio;
    L151:
        return EBaijiale;
    L153:
        return EChat;
    L155:
        return ENonBase;
    L157:
        return EBase;
    L159:
        return EPickMe;
    L161:
        return ECustomModule;
    L163:
        return ESpecialModule;
    L165:
        return EDaYingJia;
    L167:
        return ENiHuaWoCai;
    L169:
        return EShuiShiWoDi;
    L171:
        return EMicup;
    L173:
        return EKTV;
    L175:
        return EGame;
    L177:
        return ECustom;
    L179:
        return ERecommend;
    }

    public static ECategory valueOf(String r1) {
        return (ECategory) Enum.valueOf(ECategory.class, r1);
    }

    public static ECategory[] values() {
        return (ECategory[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
