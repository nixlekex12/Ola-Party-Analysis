package net.ihago.money.api.anchorlevel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AnchorLevelRetCode extends Enum<AnchorLevelRetCode> implements WireEnum {
    private static final /* synthetic */ AnchorLevelRetCode[] $VALUES = null;
    public static final ProtoAdapter<AnchorLevelRetCode> ADAPTER = null;
    public static final AnchorLevelRetCode RoomDataAccessTokenInvalid = null;
    public static final AnchorLevelRetCode RoomDataHasNoAuthority = null;
    public static final AnchorLevelRetCode UNRECOGNIZED = null;
    public static final AnchorLevelRetCode kAnchorCodeBCError = null;
    public static final AnchorLevelRetCode kAnchorCodeBssError = null;
    public static final AnchorLevelRetCode kAnchorCodeChannelNumOverLimitError = null;
    public static final AnchorLevelRetCode kAnchorCodeChannelServiceError = null;
    public static final AnchorLevelRetCode kAnchorCodeFollowServiceError = null;
    public static final AnchorLevelRetCode kAnchorCodeGetConfigError = null;
    public static final AnchorLevelRetCode kAnchorCodeLevelNotReach = null;
    public static final AnchorLevelRetCode kAnchorCodeMoneyServiceError = null;
    public static final AnchorLevelRetCode kAnchorCodeNotAnchor = null;
    public static final AnchorLevelRetCode kAnchorCodeTotalFansLess = null;
    public static final AnchorLevelRetCode kAnchorCodeTotalJinDouLess = null;
    public static final AnchorLevelRetCode kAnchorCodeTotalLiveTimeLess = null;
    public static final AnchorLevelRetCode kAnchorCodeUidInBlackList = null;
    public static final AnchorLevelRetCode kAnchorCodeUpgradeLevelError = null;
    public static final AnchorLevelRetCode kAnchorCodeUserServiceError = null;
    public static final AnchorLevelRetCode kMySqlExecError = null;
    public static final AnchorLevelRetCode kParamError = null;
    public static final AnchorLevelRetCode kParamRequestTooMany = null;
    public static final AnchorLevelRetCode kParamRoomIDInvalid = null;
    public static final AnchorLevelRetCode kParamUidInvalid = null;
    public static final AnchorLevelRetCode kRedisError = null;
    public static final AnchorLevelRetCode kRetCodeOk = null;
    public static final AnchorLevelRetCode kTokenUidNotExist = null;
    private final int value;

    static {
        AnchorLevelRetCode r0 = new AnchorLevelRetCode("kRetCodeOk", 0, 0);
        kRetCodeOk = r0;
        AnchorLevelRetCode r1 = new AnchorLevelRetCode("kTokenUidNotExist", 1, 10001);
        kTokenUidNotExist = r1;
        AnchorLevelRetCode r3 = new AnchorLevelRetCode("kParamUidInvalid", 2, 10002);
        kParamUidInvalid = r3;
        AnchorLevelRetCode r5 = new AnchorLevelRetCode("kParamError", 3, 10003);
        kParamError = r5;
        AnchorLevelRetCode r7 = new AnchorLevelRetCode("kParamRoomIDInvalid", 4, 10004);
        kParamRoomIDInvalid = r7;
        AnchorLevelRetCode r9 = new AnchorLevelRetCode("kParamRequestTooMany", 5, 10005);
        kParamRequestTooMany = r9;
        AnchorLevelRetCode r11 = new AnchorLevelRetCode("kMySqlExecError", 6, 20001);
        kMySqlExecError = r11;
        AnchorLevelRetCode r13 = new AnchorLevelRetCode("kRedisError", 7, 20002);
        kRedisError = r13;
        AnchorLevelRetCode r12 = new AnchorLevelRetCode("kAnchorCodeBssError", 8, 30000);
        kAnchorCodeBssError = r12;
        AnchorLevelRetCode r10 = new AnchorLevelRetCode("kAnchorCodeNotAnchor", 9, 30001);
        kAnchorCodeNotAnchor = r10;
        AnchorLevelRetCode r8 = new AnchorLevelRetCode("kAnchorCodeGetConfigError", 10, 30002);
        kAnchorCodeGetConfigError = r8;
        AnchorLevelRetCode r6 = new AnchorLevelRetCode("kAnchorCodeUpgradeLevelError", 11, 30003);
        kAnchorCodeUpgradeLevelError = r6;
        AnchorLevelRetCode r4 = new AnchorLevelRetCode("kAnchorCodeLevelNotReach", 12, 30004);
        kAnchorCodeLevelNotReach = r4;
        AnchorLevelRetCode r2 = new AnchorLevelRetCode("kAnchorCodeTotalLiveTimeLess", 13, 30005);
        kAnchorCodeTotalLiveTimeLess = r2;
        AnchorLevelRetCode r14 = new AnchorLevelRetCode("kAnchorCodeTotalFansLess", 14, 30006);
        kAnchorCodeTotalFansLess = r14;
        AnchorLevelRetCode r15 = new AnchorLevelRetCode("kAnchorCodeTotalJinDouLess", 15, 30007);
        kAnchorCodeTotalJinDouLess = r15;
        AnchorLevelRetCode r16 = new AnchorLevelRetCode("kAnchorCodeUidInBlackList", 16, 30008);
        kAnchorCodeUidInBlackList = r16;
        AnchorLevelRetCode r17 = new AnchorLevelRetCode("RoomDataAccessTokenInvalid", 17, 31000);
        RoomDataAccessTokenInvalid = r17;
        AnchorLevelRetCode r18 = new AnchorLevelRetCode("RoomDataHasNoAuthority", 18, 31001);
        RoomDataHasNoAuthority = r18;
        AnchorLevelRetCode r19 = new AnchorLevelRetCode("kAnchorCodeBCError", 19, 40000);
        kAnchorCodeBCError = r19;
        AnchorLevelRetCode r20 = new AnchorLevelRetCode("kAnchorCodeUserServiceError", 20, 50000);
        kAnchorCodeUserServiceError = r20;
        AnchorLevelRetCode r21 = new AnchorLevelRetCode("kAnchorCodeChannelServiceError", 21, 50001);
        kAnchorCodeChannelServiceError = r21;
        AnchorLevelRetCode r22 = new AnchorLevelRetCode("kAnchorCodeFollowServiceError", 22, 50002);
        kAnchorCodeFollowServiceError = r22;
        AnchorLevelRetCode r23 = new AnchorLevelRetCode("kAnchorCodeMoneyServiceError", 23, 60000);
        kAnchorCodeMoneyServiceError = r23;
        AnchorLevelRetCode r24 = new AnchorLevelRetCode("kAnchorCodeChannelNumOverLimitError", 24, 1201);
        kAnchorCodeChannelNumOverLimitError = r24;
        AnchorLevelRetCode r25 = new AnchorLevelRetCode("UNRECOGNIZED", 25, -1);
        UNRECOGNIZED = r25;
        $VALUES = new AnchorLevelRetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25};
        ADAPTER = ProtoAdapter.newEnumAdapter(AnchorLevelRetCode.class);
    }

    private AnchorLevelRetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AnchorLevelRetCode fromValue(int r1) {
        if (r1 == 0) goto L71;
        if (r1 == 1201) goto L69;
        if (r1 == 40000) goto L67;
        if (r1 == 60000) goto L65;
        if (r1 == 20001) goto L63;
        if (r1 == 20002) goto L61;
        if (r1 == 31000) goto L59;
        if (r1 == 31001) goto L57;
        switch(r1) {
            case 10001: goto L55;
            case 10002: goto L53;
            case 10003: goto L51;
            case 10004: goto L49;
            case 10005: goto L47;
            default: goto L18;
        };
    L18:
        switch(r1) {
            case 30000: goto L45;
            case 30001: goto L43;
            case 30002: goto L41;
            case 30003: goto L39;
            case 30004: goto L37;
            case 30005: goto L35;
            case 30006: goto L33;
            case 30007: goto L31;
            case 30008: goto L29;
            default: goto L19;
        };
    L19:
        switch(r1) {
            case 50000: goto L27;
            case 50001: goto L25;
            case 50002: goto L23;
            default: goto L21;
        };
    L21:
        return UNRECOGNIZED;
    L23:
        return kAnchorCodeFollowServiceError;
    L25:
        return kAnchorCodeChannelServiceError;
    L27:
        return kAnchorCodeUserServiceError;
    L29:
        return kAnchorCodeUidInBlackList;
    L31:
        return kAnchorCodeTotalJinDouLess;
    L33:
        return kAnchorCodeTotalFansLess;
    L35:
        return kAnchorCodeTotalLiveTimeLess;
    L37:
        return kAnchorCodeLevelNotReach;
    L39:
        return kAnchorCodeUpgradeLevelError;
    L41:
        return kAnchorCodeGetConfigError;
    L43:
        return kAnchorCodeNotAnchor;
    L45:
        return kAnchorCodeBssError;
    L47:
        return kParamRequestTooMany;
    L49:
        return kParamRoomIDInvalid;
    L51:
        return kParamError;
    L53:
        return kParamUidInvalid;
    L55:
        return kTokenUidNotExist;
    L57:
        return RoomDataHasNoAuthority;
    L59:
        return RoomDataAccessTokenInvalid;
    L61:
        return kRedisError;
    L63:
        return kMySqlExecError;
    L65:
        return kAnchorCodeMoneyServiceError;
    L67:
        return kAnchorCodeBCError;
    L69:
        return kAnchorCodeChannelNumOverLimitError;
    L71:
        return kRetCodeOk;
    }

    public static AnchorLevelRetCode valueOf(String r1) {
        return (AnchorLevelRetCode) Enum.valueOf(AnchorLevelRetCode.class, r1);
    }

    public static AnchorLevelRetCode[] values() {
        return (AnchorLevelRetCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
