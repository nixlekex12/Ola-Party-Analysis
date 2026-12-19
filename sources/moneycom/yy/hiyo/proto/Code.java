package moneycom.yy.hiyo.proto;

import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum Code extends Enum<Code> implements WireEnum {
    private static final /* synthetic */ Code[] $VALUES = null;
    public static final ProtoAdapter<Code> ADAPTER = null;
    public static final Code ActivityIDAlreadyExist = null;
    public static final Code ActivityIDNotExist = null;
    public static final Code BasePrizeConfigAlreadyExist = null;
    public static final Code BasePrizeConfigNotExist = null;
    public static final Code BasePrizeTypeAlreadyExist = null;
    public static final Code BasePrizeTypeNotExist = null;
    public static final Code CopyActivityIDAlreadyExistInRegion = null;
    public static final Code CopyActivityIDNotExistInGlobal = null;
    public static final Code CopyActivityIDNotExistInRegion = null;
    public static final Code CopyPoolInfoAlreadyExistInRegion = null;
    public static final Code CopyPoolInfoNotExistInGlobal = null;
    public static final Code CopyPoolInfoNotExistInRegion = null;
    public static final Code CopyPrizeInPoolInfoAlreadyExistInRegion = null;
    public static final Code CopyPrizeInPoolInfoNotExistInGlobal = null;
    public static final Code CopyRegionNotSupport = null;
    public static final Code FrequenceError = null;
    public static final Code InvalidPrizeType = null;
    public static final Code MysqlOpError = null;
    public static final Code Ok = null;
    public static final Code ParamError = null;
    public static final Code PrizeConfigNotExist = null;
    public static final Code PrizeInRewardPoolNotExist = null;
    public static final Code PrizePackageConfigNotExist = null;
    public static final Code RecordNotExist = null;
    public static final Code RewardAlreadyExist = null;
    public static final Code RewardNotExist = null;
    public static final Code RewardPackageAlreadyExist = null;
    public static final Code RewardPackageNotExist = null;
    public static final Code RewardPoolAlreadyExist = null;
    public static final Code RewardPoolNotExist = null;
    public static final Code RewardPoolProbabilityErr = null;
    public static final Code S2sCallError = null;
    public static final Code ServerError = null;
    public static final Code UNRECOGNIZED = null;
    private final int value;

    static {
        Code r0 = new Code("Ok", 0, 0);
        Ok = r0;
        Code r1 = new Code("ServerError", 1, 100);
        ServerError = r1;
        Code r3 = new Code("FrequenceError", 2, 101);
        FrequenceError = r3;
        Code r5 = new Code("RecordNotExist", 3, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        RecordNotExist = r5;
        Code r7 = new Code("S2sCallError", 4, 103);
        S2sCallError = r7;
        Code r9 = new Code("ParamError", 5, LocationRequest.PRIORITY_LOW_POWER);
        ParamError = r9;
        Code r11 = new Code("MysqlOpError", 6, AdError.CACHE_ERROR_CODE);
        MysqlOpError = r11;
        Code r13 = new Code("RewardPoolProbabilityErr", 7, 2900);
        RewardPoolProbabilityErr = r13;
        Code r12 = new Code("BasePrizeTypeNotExist", 8, 2990);
        BasePrizeTypeNotExist = r12;
        Code r10 = new Code("BasePrizeTypeAlreadyExist", 9, 2991);
        BasePrizeTypeAlreadyExist = r10;
        Code r8 = new Code("BasePrizeConfigNotExist", 10, AdError.MEDIATION_ERROR_CODE);
        BasePrizeConfigNotExist = r8;
        Code r6 = new Code("PrizeConfigNotExist", 11, 3002);
        PrizeConfigNotExist = r6;
        Code r4 = new Code("BasePrizeConfigAlreadyExist", 12, 3003);
        BasePrizeConfigAlreadyExist = r4;
        Code r2 = new Code("InvalidPrizeType", 13, 3004);
        InvalidPrizeType = r2;
        Code r14 = new Code("RewardPoolNotExist", 14, 3005);
        RewardPoolNotExist = r14;
        Code r15 = new Code("RewardPoolAlreadyExist", 15, 3006);
        RewardPoolAlreadyExist = r15;
        Code r16 = new Code("ActivityIDNotExist", 16, 3007);
        ActivityIDNotExist = r16;
        Code r17 = new Code("ActivityIDAlreadyExist", 17, 3008);
        ActivityIDAlreadyExist = r17;
        Code r18 = new Code("PrizePackageConfigNotExist", 18, 3009);
        PrizePackageConfigNotExist = r18;
        Code r19 = new Code("PrizeInRewardPoolNotExist", 19, 3010);
        PrizeInRewardPoolNotExist = r19;
        Code r20 = new Code("RewardNotExist", 20, 3011);
        RewardNotExist = r20;
        Code r21 = new Code("RewardAlreadyExist", 21, 3012);
        RewardAlreadyExist = r21;
        Code r22 = new Code("RewardPackageNotExist", 22, 3013);
        RewardPackageNotExist = r22;
        Code r23 = new Code("RewardPackageAlreadyExist", 23, 3014);
        RewardPackageAlreadyExist = r23;
        Code r24 = new Code("CopyRegionNotSupport", 24, 3019);
        CopyRegionNotSupport = r24;
        Code r25 = new Code("CopyActivityIDNotExistInGlobal", 25, 3020);
        CopyActivityIDNotExistInGlobal = r25;
        Code r26 = new Code("CopyActivityIDAlreadyExistInRegion", 26, 3021);
        CopyActivityIDAlreadyExistInRegion = r26;
        Code r27 = new Code("CopyActivityIDNotExistInRegion", 27, 3022);
        CopyActivityIDNotExistInRegion = r27;
        Code r28 = new Code("CopyPoolInfoNotExistInGlobal", 28, 3032);
        CopyPoolInfoNotExistInGlobal = r28;
        Code r29 = new Code("CopyPoolInfoAlreadyExistInRegion", 29, 3033);
        CopyPoolInfoAlreadyExistInRegion = r29;
        Code r30 = new Code("CopyPoolInfoNotExistInRegion", 30, 3034);
        CopyPoolInfoNotExistInRegion = r30;
        Code r31 = new Code("CopyPrizeInPoolInfoNotExistInGlobal", 31, 3044);
        CopyPrizeInPoolInfoNotExistInGlobal = r31;
        Code r32 = new Code("CopyPrizeInPoolInfoAlreadyExistInRegion", 32, 3045);
        CopyPrizeInPoolInfoAlreadyExistInRegion = r32;
        Code r33 = new Code("UNRECOGNIZED", 33, -1);
        UNRECOGNIZED = r33;
        $VALUES = new Code[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33};
        ADAPTER = ProtoAdapter.newEnumAdapter(Code.class);
    }

    private Code(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Code fromValue(int r1) {
        if (r1 == 0) goto L86;
        if (r1 == 2002) goto L84;
        if (r1 == 2900) goto L82;
        if (r1 == 2990) goto L80;
        if (r1 == 2991) goto L78;
        if (r1 == 3044) goto L76;
        if (r1 == 3045) goto L74;
        switch(r1) {
            case 100: goto L72;
            case 101: goto L70;
            case 102: goto L68;
            case 103: goto L66;
            case 104: goto L64;
            default: goto L16;
        };
    L16:
        switch(r1) {
            case 3001: goto L62;
            case 3002: goto L60;
            case 3003: goto L58;
            case 3004: goto L56;
            case 3005: goto L54;
            case 3006: goto L52;
            case 3007: goto L50;
            case 3008: goto L48;
            case 3009: goto L46;
            case 3010: goto L44;
            case 3011: goto L42;
            case 3012: goto L40;
            case 3013: goto L38;
            case 3014: goto L36;
            default: goto L17;
        };
    L17:
        switch(r1) {
            case 3019: goto L34;
            case 3020: goto L32;
            case 3021: goto L30;
            case 3022: goto L28;
            default: goto L18;
        };
    L18:
        switch(r1) {
            case 3032: goto L26;
            case 3033: goto L24;
            case 3034: goto L22;
            default: goto L20;
        };
    L20:
        return UNRECOGNIZED;
    L22:
        return CopyPoolInfoNotExistInRegion;
    L24:
        return CopyPoolInfoAlreadyExistInRegion;
    L26:
        return CopyPoolInfoNotExistInGlobal;
    L28:
        return CopyActivityIDNotExistInRegion;
    L30:
        return CopyActivityIDAlreadyExistInRegion;
    L32:
        return CopyActivityIDNotExistInGlobal;
    L34:
        return CopyRegionNotSupport;
    L36:
        return RewardPackageAlreadyExist;
    L38:
        return RewardPackageNotExist;
    L40:
        return RewardAlreadyExist;
    L42:
        return RewardNotExist;
    L44:
        return PrizeInRewardPoolNotExist;
    L46:
        return PrizePackageConfigNotExist;
    L48:
        return ActivityIDAlreadyExist;
    L50:
        return ActivityIDNotExist;
    L52:
        return RewardPoolAlreadyExist;
    L54:
        return RewardPoolNotExist;
    L56:
        return InvalidPrizeType;
    L58:
        return BasePrizeConfigAlreadyExist;
    L60:
        return PrizeConfigNotExist;
    L62:
        return BasePrizeConfigNotExist;
    L64:
        return ParamError;
    L66:
        return S2sCallError;
    L68:
        return RecordNotExist;
    L70:
        return FrequenceError;
    L72:
        return ServerError;
    L74:
        return CopyPrizeInPoolInfoAlreadyExistInRegion;
    L76:
        return CopyPrizeInPoolInfoNotExistInGlobal;
    L78:
        return BasePrizeTypeAlreadyExist;
    L80:
        return BasePrizeTypeNotExist;
    L82:
        return RewardPoolProbabilityErr;
    L84:
        return MysqlOpError;
    L86:
        return Ok;
    }

    public static Code valueOf(String r1) {
        return (Code) Enum.valueOf(Code.class, r1);
    }

    public static Code[] values() {
        return (Code[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
