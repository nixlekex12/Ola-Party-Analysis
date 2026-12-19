package common;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ERet extends Enum<ERet> implements WireEnum {
    private static final /* synthetic */ ERet[] $VALUES = null;
    public static final ProtoAdapter<ERet> ADAPTER = null;
    public static final ERet KRetErrBelongTeam = null;
    public static final ERet UNRECOGNIZED = null;
    public static final ERet kRetErrAlreadyExists = null;
    public static final ERet kRetErrBanned = null;
    public static final ERet kRetErrBusy = null;
    public static final ERet kRetErrCancelMatchErr = null;
    public static final ERet kRetErrChangeTemplate = null;
    public static final ERet kRetErrCookie = null;
    public static final ERet kRetErrGameFull = null;
    public static final ERet kRetErrGameHasBegun = null;
    public static final ERet kRetErrGameIdNotExist = null;
    public static final ERet kRetErrGameMaintain = null;
    public static final ERet kRetErrGameing = null;
    public static final ERet kRetErrGenPkGameUrlFailed = null;
    public static final ERet kRetErrGetGameInfoErr = null;
    public static final ERet kRetErrGlobalGateWay = null;
    public static final ERet kRetErrIdInvalid = null;
    public static final ERet kRetErrImPkCrossDistrict = null;
    public static final ERet kRetErrImPkInviteAccepted = null;
    public static final ERet kRetErrImPkInviteOutOfDate = null;
    public static final ERet kRetErrImPkRepeatedInvite = null;
    public static final ERet kRetErrImTeamCreating = null;
    public static final ERet kRetErrIncompatibleVersion = null;
    public static final ERet kRetErrInviteLeaved = null;
    public static final ERet kRetErrMoneyLow = null;
    public static final ERet kRetErrNoInMatch = null;
    public static final ERet kRetErrNotFound = null;
    public static final ERet kRetErrParameter = null;
    public static final ERet kRetErrPermissionDenied = null;
    public static final ERet kRetErrPowerLow = null;
    public static final ERet kRetErrRecommendDailyLimit = null;
    public static final ERet kRetErrRecommendNearbyNone = null;
    public static final ERet kRetErrS2SAddrlistFriendsFailed = null;
    public static final ERet kRetErrS2SFbFriendsFailed = null;
    public static final ERet kRetErrS2SGetFriendListFailed = null;
    public static final ERet kRetErrS2SGetUserStatusFailed = null;
    public static final ERet kRetErrS2SGetUsersInfoFailed = null;
    public static final ERet kRetErrSource = null;
    public static final ERet kRetErrSystem = null;
    public static final ERet kRetErrTeamFull = null;
    public static final ERet kRetErrTeamInvalid = null;
    public static final ERet kRetErrTeamMatching = null;
    public static final ERet kRetErrUnauthorized = null;
    public static final ERet kRetErrUnknowUri = null;
    public static final ERet kRetErrUserNotInRoom = null;
    public static final ERet kRetErrVersion = null;
    public static final ERet kRetErrVoiceChatCallTimeout = null;
    public static final ERet kRetErrVoiceChatHadStarted = null;
    public static final ERet kRetErrVoiceChatHadStop = null;
    public static final ERet kRetErrVoiceChatOffLine = null;
    public static final ERet kRetErrVoiceChatOtherBusy = null;
    public static final ERet kRetErrVoiceChatSelfBusy = null;
    public static final ERet kRetErrVoiceChatUserNotBeCall = null;
    public static final ERet kRetSuccess = null;
    private final int value;

    static {
        ERet r0 = new ERet("kRetSuccess", 0, 0);
        kRetSuccess = r0;
        ERet r1 = new ERet("kRetErrParameter", 1, 1);
        kRetErrParameter = r1;
        ERet r3 = new ERet("kRetErrCookie", 2, 2);
        kRetErrCookie = r3;
        ERet r5 = new ERet("kRetErrUnauthorized", 3, 3);
        kRetErrUnauthorized = r5;
        ERet r7 = new ERet("kRetErrUnknowUri", 4, 4);
        kRetErrUnknowUri = r7;
        ERet r9 = new ERet("kRetErrVersion", 5, 5);
        kRetErrVersion = r9;
        ERet r11 = new ERet("kRetErrBanned", 6, 6);
        kRetErrBanned = r11;
        ERet r13 = new ERet("kRetErrBusy", 7, 7);
        kRetErrBusy = r13;
        ERet r15 = new ERet("kRetErrNotFound", 8, 8);
        kRetErrNotFound = r15;
        ERet r14 = new ERet("kRetErrAlreadyExists", 9, 9);
        kRetErrAlreadyExists = r14;
        ERet r12 = new ERet("kRetErrPermissionDenied", 10, 10);
        kRetErrPermissionDenied = r12;
        ERet r10 = new ERet("kRetErrIncompatibleVersion", 11, 11);
        kRetErrIncompatibleVersion = r10;
        ERet r8 = new ERet("kRetErrGlobalGateWay", 12, 21);
        kRetErrGlobalGateWay = r8;
        ERet r6 = new ERet("kRetErrSystem", 13, 999);
        kRetErrSystem = r6;
        ERet r4 = new ERet("kRetErrGameIdNotExist", 14, 1001);
        kRetErrGameIdNotExist = r4;
        ERet r16 = new ERet("kRetErrImPkRepeatedInvite", 15, 1002);
        kRetErrImPkRepeatedInvite = r16;
        ERet r17 = new ERet("kRetErrImPkInviteOutOfDate", 16, 1003);
        kRetErrImPkInviteOutOfDate = r17;
        ERet r18 = new ERet("kRetErrGenPkGameUrlFailed", 17, 1004);
        kRetErrGenPkGameUrlFailed = r18;
        ERet r19 = new ERet("kRetErrS2SAddrlistFriendsFailed", 18, 1005);
        kRetErrS2SAddrlistFriendsFailed = r19;
        ERet r20 = new ERet("kRetErrS2SFbFriendsFailed", 19, 1006);
        kRetErrS2SFbFriendsFailed = r20;
        ERet r21 = new ERet("kRetErrS2SGetFriendListFailed", 20, 1007);
        kRetErrS2SGetFriendListFailed = r21;
        ERet r22 = new ERet("kRetErrS2SGetUserStatusFailed", 21, 1008);
        kRetErrS2SGetUserStatusFailed = r22;
        ERet r2 = new ERet("kRetErrS2SGetUsersInfoFailed", 22, 1009);
        kRetErrS2SGetUsersInfoFailed = r2;
        ERet r23 = new ERet("kRetErrGameMaintain", 23, 1010);
        kRetErrGameMaintain = r23;
        ERet r24 = new ERet("kRetErrGameFull", 24, 1011);
        kRetErrGameFull = r24;
        ERet r25 = new ERet("kRetErrImPkInviteAccepted", 25, 1012);
        kRetErrImPkInviteAccepted = r25;
        ERet r26 = new ERet("kRetErrIdInvalid", 26, 1013);
        kRetErrIdInvalid = r26;
        ERet r27 = new ERet("kRetErrPowerLow", 27, 1014);
        kRetErrPowerLow = r27;
        ERet r28 = new ERet("kRetErrMoneyLow", 28, 1015);
        kRetErrMoneyLow = r28;
        ERet r29 = new ERet("kRetErrSource", 29, 1016);
        kRetErrSource = r29;
        ERet r30 = new ERet("kRetErrImPkCrossDistrict", 30, 1017);
        kRetErrImPkCrossDistrict = r30;
        ERet r31 = new ERet("kRetErrRecommendDailyLimit", 31, 1051);
        kRetErrRecommendDailyLimit = r31;
        ERet r32 = new ERet("kRetErrRecommendNearbyNone", 32, 1052);
        kRetErrRecommendNearbyNone = r32;
        ERet r33 = new ERet("kRetErrTeamFull", 33, AdError.SERVER_ERROR_CODE);
        kRetErrTeamFull = r33;
        ERet r34 = new ERet("kRetErrTeamInvalid", 34, AdError.INTERNAL_ERROR_CODE);
        kRetErrTeamInvalid = r34;
        ERet r35 = new ERet("kRetErrGameHasBegun", 35, AdError.CACHE_ERROR_CODE);
        kRetErrGameHasBegun = r35;
        ERet r36 = new ERet("kRetErrGameing", 36, AdError.INTERNAL_ERROR_2003);
        kRetErrGameing = r36;
        ERet r37 = new ERet("kRetErrInviteLeaved", 37, AdError.INTERNAL_ERROR_2004);
        kRetErrInviteLeaved = r37;
        ERet r38 = new ERet("KRetErrBelongTeam", 38, 2005);
        KRetErrBelongTeam = r38;
        ERet r39 = new ERet("kRetErrGetGameInfoErr", 39, AdError.INTERNAL_ERROR_2006);
        kRetErrGetGameInfoErr = r39;
        ERet r40 = new ERet("kRetErrNoInMatch", 40, 2007);
        kRetErrNoInMatch = r40;
        ERet r41 = new ERet("kRetErrCancelMatchErr", 41, AdError.REMOTE_ADS_SERVICE_ERROR);
        kRetErrCancelMatchErr = r41;
        ERet r42 = new ERet("kRetErrUserNotInRoom", 42, AdError.INTERSTITIAL_AD_TIMEOUT);
        kRetErrUserNotInRoom = r42;
        ERet r43 = new ERet("kRetErrTeamMatching", 43, 2010);
        kRetErrTeamMatching = r43;
        ERet r44 = new ERet("kRetErrImTeamCreating", 44, 2011);
        kRetErrImTeamCreating = r44;
        ERet r45 = new ERet("kRetErrChangeTemplate", 45, 2012);
        kRetErrChangeTemplate = r45;
        ERet r46 = new ERet("kRetErrVoiceChatSelfBusy", 46, 2101);
        kRetErrVoiceChatSelfBusy = r46;
        ERet r47 = new ERet("kRetErrVoiceChatOtherBusy", 47, 2102);
        kRetErrVoiceChatOtherBusy = r47;
        ERet r48 = new ERet("kRetErrVoiceChatCallTimeout", 48, 2103);
        kRetErrVoiceChatCallTimeout = r48;
        ERet r49 = new ERet("kRetErrVoiceChatUserNotBeCall", 49, 2104);
        kRetErrVoiceChatUserNotBeCall = r49;
        ERet r50 = new ERet("kRetErrVoiceChatHadStarted", 50, 2105);
        kRetErrVoiceChatHadStarted = r50;
        ERet r51 = new ERet("kRetErrVoiceChatHadStop", 51, 2106);
        kRetErrVoiceChatHadStop = r51;
        ERet r52 = new ERet("kRetErrVoiceChatOffLine", 52, 2107);
        kRetErrVoiceChatOffLine = r52;
        ERet r53 = new ERet("UNRECOGNIZED", 53, -1);
        UNRECOGNIZED = r53;
        $VALUES = new ERet[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r16, r17, r18, r19, r20, r21, r22, r2, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERet.class);
    }

    private ERet(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERet fromValue(int r1) {
        if (r1 == 21) goto L121;
        if (r1 == 999) goto L119;
        if (r1 == 1051) goto L117;
        if (r1 == 1052) goto L115;
        switch(r1) {
            case 0: goto L113;
            case 1: goto L111;
            case 2: goto L109;
            case 3: goto L107;
            case 4: goto L105;
            case 5: goto L103;
            case 6: goto L101;
            case 7: goto L99;
            case 8: goto L97;
            case 9: goto L95;
            case 10: goto L93;
            case 11: goto L91;
            default: goto L11;
        };
    L11:
        switch(r1) {
            case 1001: goto L89;
            case 1002: goto L87;
            case 1003: goto L85;
            case 1004: goto L83;
            case 1005: goto L81;
            case 1006: goto L79;
            case 1007: goto L77;
            case 1008: goto L75;
            case 1009: goto L73;
            case 1010: goto L71;
            case 1011: goto L69;
            case 1012: goto L67;
            case 1013: goto L65;
            case 1014: goto L63;
            case 1015: goto L61;
            case 1016: goto L59;
            case 1017: goto L57;
            default: goto L12;
        };
    L12:
        switch(r1) {
            case 2000: goto L55;
            case 2001: goto L53;
            case 2002: goto L51;
            case 2003: goto L49;
            case 2004: goto L47;
            case 2005: goto L45;
            case 2006: goto L43;
            case 2007: goto L41;
            case 2008: goto L39;
            case 2009: goto L37;
            case 2010: goto L35;
            case 2011: goto L33;
            case 2012: goto L31;
            default: goto L13;
        };
    L13:
        switch(r1) {
            case 2101: goto L29;
            case 2102: goto L27;
            case 2103: goto L25;
            case 2104: goto L23;
            case 2105: goto L21;
            case 2106: goto L19;
            case 2107: goto L17;
            default: goto L15;
        };
    L15:
        return UNRECOGNIZED;
    L17:
        return kRetErrVoiceChatOffLine;
    L19:
        return kRetErrVoiceChatHadStop;
    L21:
        return kRetErrVoiceChatHadStarted;
    L23:
        return kRetErrVoiceChatUserNotBeCall;
    L25:
        return kRetErrVoiceChatCallTimeout;
    L27:
        return kRetErrVoiceChatOtherBusy;
    L29:
        return kRetErrVoiceChatSelfBusy;
    L31:
        return kRetErrChangeTemplate;
    L33:
        return kRetErrImTeamCreating;
    L35:
        return kRetErrTeamMatching;
    L37:
        return kRetErrUserNotInRoom;
    L39:
        return kRetErrCancelMatchErr;
    L41:
        return kRetErrNoInMatch;
    L43:
        return kRetErrGetGameInfoErr;
    L45:
        return KRetErrBelongTeam;
    L47:
        return kRetErrInviteLeaved;
    L49:
        return kRetErrGameing;
    L51:
        return kRetErrGameHasBegun;
    L53:
        return kRetErrTeamInvalid;
    L55:
        return kRetErrTeamFull;
    L57:
        return kRetErrImPkCrossDistrict;
    L59:
        return kRetErrSource;
    L61:
        return kRetErrMoneyLow;
    L63:
        return kRetErrPowerLow;
    L65:
        return kRetErrIdInvalid;
    L67:
        return kRetErrImPkInviteAccepted;
    L69:
        return kRetErrGameFull;
    L71:
        return kRetErrGameMaintain;
    L73:
        return kRetErrS2SGetUsersInfoFailed;
    L75:
        return kRetErrS2SGetUserStatusFailed;
    L77:
        return kRetErrS2SGetFriendListFailed;
    L79:
        return kRetErrS2SFbFriendsFailed;
    L81:
        return kRetErrS2SAddrlistFriendsFailed;
    L83:
        return kRetErrGenPkGameUrlFailed;
    L85:
        return kRetErrImPkInviteOutOfDate;
    L87:
        return kRetErrImPkRepeatedInvite;
    L89:
        return kRetErrGameIdNotExist;
    L91:
        return kRetErrIncompatibleVersion;
    L93:
        return kRetErrPermissionDenied;
    L95:
        return kRetErrAlreadyExists;
    L97:
        return kRetErrNotFound;
    L99:
        return kRetErrBusy;
    L101:
        return kRetErrBanned;
    L103:
        return kRetErrVersion;
    L105:
        return kRetErrUnknowUri;
    L107:
        return kRetErrUnauthorized;
    L109:
        return kRetErrCookie;
    L111:
        return kRetErrParameter;
    L113:
        return kRetSuccess;
    L115:
        return kRetErrRecommendNearbyNone;
    L117:
        return kRetErrRecommendDailyLimit;
    L119:
        return kRetErrSystem;
    L121:
        return kRetErrGlobalGateWay;
    }

    public static ERet valueOf(String r1) {
        return (ERet) Enum.valueOf(ERet.class, r1);
    }

    public static ERet[] values() {
        return (ERet[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
