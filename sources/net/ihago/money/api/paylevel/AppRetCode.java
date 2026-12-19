package net.ihago.money.api.paylevel;

import com.huawei.hms.android.HwBuildEx;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AppRetCode extends Enum<AppRetCode> implements WireEnum {
    private static final /* synthetic */ AppRetCode[] $VALUES = null;
    public static final ProtoAdapter<AppRetCode> ADAPTER = null;
    public static final AppRetCode ERR_CODE_AccessTokenInvalid = null;
    public static final AppRetCode ERR_CODE_BCError = null;
    public static final AppRetCode ERR_CODE_BssError = null;
    public static final AppRetCode ERR_CODE_ChangeNewVersionLevelHasNoPrize = null;
    public static final AppRetCode ERR_CODE_ChannelServiceError = null;
    public static final AppRetCode ERR_CODE_CurrentLevelProtectFailed = null;
    public static final AppRetCode ERR_CODE_CurrentLevelProtectNotFinished = null;
    public static final AppRetCode ERR_CODE_CurrentLevelProtectNotStarted = null;
    public static final AppRetCode ERR_CODE_CurrentLevelProtectShouldNot = null;
    public static final AppRetCode ERR_CODE_ForbiddenInterRegionOperate = null;
    public static final AppRetCode ERR_CODE_HasNoValidProtectRecord = null;
    public static final AppRetCode ERR_CODE_MySqlExecError = null;
    public static final AppRetCode ERR_CODE_Ok = null;
    public static final AppRetCode ERR_CODE_ParamError = null;
    public static final AppRetCode ERR_CODE_PrizeHasDrawShouldNotRepeatDo = null;
    public static final AppRetCode ERR_CODE_ProtectFailed = null;
    public static final AppRetCode ERR_CODE_ProtectInterimPeriodOver = null;
    public static final AppRetCode ERR_CODE_RedisError = null;
    public static final AppRetCode ERR_CODE_RoomIDInvalid = null;
    public static final AppRetCode ERR_CODE_SNameEmpty = null;
    public static final AppRetCode ERR_CODE_SignInvalid = null;
    public static final AppRetCode ERR_CODE_SourceTokenInvalid = null;
    public static final AppRetCode ERR_CODE_UidInBlackList = null;
    public static final AppRetCode ERR_CODE_UidInvalid = null;
    public static final AppRetCode ERR_CODE_UidNotExist = null;
    public static final AppRetCode ERR_CODE_UnLockLevel_NotInFrozenPeriod = null;
    public static final AppRetCode ERR_CODE_UnLockLevel_SignInvalid = null;
    public static final AppRetCode ERR_CODE_UnLockLevel_SnameNotExist = null;
    public static final AppRetCode ERR_CODE_UserServiceError = null;
    public static final AppRetCode UNRECOGNIZED = null;
    private final int value;

    static {
        AppRetCode r0 = new AppRetCode("ERR_CODE_Ok", 0, 0);
        ERR_CODE_Ok = r0;
        AppRetCode r1 = new AppRetCode("ERR_CODE_ParamError", 1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        ERR_CODE_ParamError = r1;
        AppRetCode r3 = new AppRetCode("ERR_CODE_UidNotExist", 2, 10001);
        ERR_CODE_UidNotExist = r3;
        AppRetCode r5 = new AppRetCode("ERR_CODE_UidInvalid", 3, 10002);
        ERR_CODE_UidInvalid = r5;
        AppRetCode r7 = new AppRetCode("ERR_CODE_RoomIDInvalid", 4, 10003);
        ERR_CODE_RoomIDInvalid = r7;
        AppRetCode r9 = new AppRetCode("ERR_CODE_SourceTokenInvalid", 5, 10004);
        ERR_CODE_SourceTokenInvalid = r9;
        AppRetCode r11 = new AppRetCode("ERR_CODE_SNameEmpty", 6, 10005);
        ERR_CODE_SNameEmpty = r11;
        AppRetCode r13 = new AppRetCode("ERR_CODE_MySqlExecError", 7, 20001);
        ERR_CODE_MySqlExecError = r13;
        AppRetCode r12 = new AppRetCode("ERR_CODE_RedisError", 8, 20002);
        ERR_CODE_RedisError = r12;
        AppRetCode r10 = new AppRetCode("ERR_CODE_BssError", 9, 30000);
        ERR_CODE_BssError = r10;
        AppRetCode r8 = new AppRetCode("ERR_CODE_UidInBlackList", 10, 30001);
        ERR_CODE_UidInBlackList = r8;
        AppRetCode r6 = new AppRetCode("ERR_CODE_ForbiddenInterRegionOperate", 11, 30005);
        ERR_CODE_ForbiddenInterRegionOperate = r6;
        AppRetCode r4 = new AppRetCode("ERR_CODE_AccessTokenInvalid", 12, 30006);
        ERR_CODE_AccessTokenInvalid = r4;
        AppRetCode r2 = new AppRetCode("ERR_CODE_ProtectFailed", 13, 30007);
        ERR_CODE_ProtectFailed = r2;
        AppRetCode r14 = new AppRetCode("ERR_CODE_HasNoValidProtectRecord", 14, 30008);
        ERR_CODE_HasNoValidProtectRecord = r14;
        AppRetCode r15 = new AppRetCode("ERR_CODE_ProtectInterimPeriodOver", 15, 30009);
        ERR_CODE_ProtectInterimPeriodOver = r15;
        AppRetCode r16 = new AppRetCode("ERR_CODE_CurrentLevelProtectShouldNot", 16, 30010);
        ERR_CODE_CurrentLevelProtectShouldNot = r16;
        AppRetCode r17 = new AppRetCode("ERR_CODE_CurrentLevelProtectNotStarted", 17, 30011);
        ERR_CODE_CurrentLevelProtectNotStarted = r17;
        AppRetCode r18 = new AppRetCode("ERR_CODE_CurrentLevelProtectNotFinished", 18, 30012);
        ERR_CODE_CurrentLevelProtectNotFinished = r18;
        AppRetCode r19 = new AppRetCode("ERR_CODE_CurrentLevelProtectFailed", 19, 30013);
        ERR_CODE_CurrentLevelProtectFailed = r19;
        AppRetCode r20 = new AppRetCode("ERR_CODE_ChangeNewVersionLevelHasNoPrize", 20, 30014);
        ERR_CODE_ChangeNewVersionLevelHasNoPrize = r20;
        AppRetCode r21 = new AppRetCode("ERR_CODE_PrizeHasDrawShouldNotRepeatDo", 21, 30015);
        ERR_CODE_PrizeHasDrawShouldNotRepeatDo = r21;
        AppRetCode r22 = new AppRetCode("ERR_CODE_UnLockLevel_SignInvalid", 22, 30016);
        ERR_CODE_UnLockLevel_SignInvalid = r22;
        AppRetCode r23 = new AppRetCode("ERR_CODE_UnLockLevel_NotInFrozenPeriod", 23, 30017);
        ERR_CODE_UnLockLevel_NotInFrozenPeriod = r23;
        AppRetCode r24 = new AppRetCode("ERR_CODE_SignInvalid", 24, 30018);
        ERR_CODE_SignInvalid = r24;
        AppRetCode r25 = new AppRetCode("ERR_CODE_UnLockLevel_SnameNotExist", 25, 30019);
        ERR_CODE_UnLockLevel_SnameNotExist = r25;
        AppRetCode r26 = new AppRetCode("ERR_CODE_BCError", 26, 40000);
        ERR_CODE_BCError = r26;
        AppRetCode r27 = new AppRetCode("ERR_CODE_UserServiceError", 27, 50000);
        ERR_CODE_UserServiceError = r27;
        AppRetCode r28 = new AppRetCode("ERR_CODE_ChannelServiceError", 28, 50001);
        ERR_CODE_ChannelServiceError = r28;
        AppRetCode r29 = new AppRetCode("UNRECOGNIZED", 29, -1);
        UNRECOGNIZED = r29;
        $VALUES = new AppRetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29};
        ADAPTER = ProtoAdapter.newEnumAdapter(AppRetCode.class);
    }

    private AppRetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AppRetCode fromValue(int r1) {
        if (r1 == 0) goto L75;
        if (r1 == 40000) goto L73;
        if (r1 == 20001) goto L71;
        if (r1 == 20002) goto L69;
        if (r1 == 30000) goto L67;
        if (r1 == 30001) goto L65;
        switch(r1) {
            case 10000: goto L63;
            case 10001: goto L61;
            case 10002: goto L59;
            case 10003: goto L57;
            case 10004: goto L55;
            case 10005: goto L53;
            default: goto L14;
        };
    L14:
        switch(r1) {
            case 30005: goto L51;
            case 30006: goto L49;
            case 30007: goto L47;
            case 30008: goto L45;
            case 30009: goto L43;
            case 30010: goto L41;
            case 30011: goto L39;
            case 30012: goto L37;
            case 30013: goto L35;
            case 30014: goto L33;
            case 30015: goto L31;
            case 30016: goto L29;
            case 30017: goto L27;
            case 30018: goto L25;
            case 30019: goto L23;
            default: goto L15;
        };
    L15:
        switch(r1) {
            case 50000: goto L21;
            case 50001: goto L19;
            default: goto L17;
        };
    L17:
        return UNRECOGNIZED;
    L19:
        return ERR_CODE_ChannelServiceError;
    L21:
        return ERR_CODE_UserServiceError;
    L23:
        return ERR_CODE_UnLockLevel_SnameNotExist;
    L25:
        return ERR_CODE_SignInvalid;
    L27:
        return ERR_CODE_UnLockLevel_NotInFrozenPeriod;
    L29:
        return ERR_CODE_UnLockLevel_SignInvalid;
    L31:
        return ERR_CODE_PrizeHasDrawShouldNotRepeatDo;
    L33:
        return ERR_CODE_ChangeNewVersionLevelHasNoPrize;
    L35:
        return ERR_CODE_CurrentLevelProtectFailed;
    L37:
        return ERR_CODE_CurrentLevelProtectNotFinished;
    L39:
        return ERR_CODE_CurrentLevelProtectNotStarted;
    L41:
        return ERR_CODE_CurrentLevelProtectShouldNot;
    L43:
        return ERR_CODE_ProtectInterimPeriodOver;
    L45:
        return ERR_CODE_HasNoValidProtectRecord;
    L47:
        return ERR_CODE_ProtectFailed;
    L49:
        return ERR_CODE_AccessTokenInvalid;
    L51:
        return ERR_CODE_ForbiddenInterRegionOperate;
    L53:
        return ERR_CODE_SNameEmpty;
    L55:
        return ERR_CODE_SourceTokenInvalid;
    L57:
        return ERR_CODE_RoomIDInvalid;
    L59:
        return ERR_CODE_UidInvalid;
    L61:
        return ERR_CODE_UidNotExist;
    L63:
        return ERR_CODE_ParamError;
    L65:
        return ERR_CODE_UidInBlackList;
    L67:
        return ERR_CODE_BssError;
    L69:
        return ERR_CODE_RedisError;
    L71:
        return ERR_CODE_MySqlExecError;
    L73:
        return ERR_CODE_BCError;
    L75:
        return ERR_CODE_Ok;
    }

    public static AppRetCode valueOf(String r1) {
        return (AppRetCode) Enum.valueOf(AppRetCode.class, r1);
    }

    public static AppRetCode[] values() {
        return (AppRetCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
