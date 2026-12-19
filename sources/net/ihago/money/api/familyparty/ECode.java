package net.ihago.money.api.familyparty;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ExceededMonthlyTimes = null;
    public static final ECode FORBIDDEN = null;
    public static final ECode FREQUENTLY = null;
    public static final ECode FamilyNotFound = null;
    public static final ECode IllegalPartyDesc = null;
    public static final ECode IllegalPartyDuration = null;
    public static final ECode IllegalPartyName = null;
    public static final ECode IllegalPartyTime = null;
    public static final ECode IllegalRoomOwner = null;
    public static final ECode NotFamilyMember = null;
    public static final ECode OK = null;
    public static final ECode PARAM_ERR = null;
    public static final ECode PartyBookingRepeated = null;
    public static final ECode PartyConflict = null;
    public static final ECode PartyCreateFrozen = null;
    public static final ECode RoomIsBooked = null;
    public static final ECode SRV_ERR = null;
    public static final ECode UNAUTHORIZED = null;
    public static final ECode UNRECOGNIZED = null;
    public static final ECode UnableBookingParty = null;
    public static final ECode UnableCancelBeginningAct = null;
    public static final ECode UnableCancelPrepareAct = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("SRV_ERR", 1, 1000);
        SRV_ERR = r1;
        ECode r3 = new ECode("PARAM_ERR", 2, 1001);
        PARAM_ERR = r3;
        ECode r5 = new ECode("UNAUTHORIZED", 3, 1002);
        UNAUTHORIZED = r5;
        ECode r7 = new ECode("FORBIDDEN", 4, 1003);
        FORBIDDEN = r7;
        ECode r9 = new ECode("FREQUENTLY", 5, 1004);
        FREQUENTLY = r9;
        ECode r11 = new ECode("IllegalPartyName", 6, AdError.SERVER_ERROR_CODE);
        IllegalPartyName = r11;
        ECode r13 = new ECode("RoomIsBooked", 7, AdError.INTERNAL_ERROR_CODE);
        RoomIsBooked = r13;
        ECode r12 = new ECode("IllegalPartyDuration", 8, AdError.CACHE_ERROR_CODE);
        IllegalPartyDuration = r12;
        ECode r10 = new ECode("IllegalPartyDesc", 9, AdError.INTERNAL_ERROR_2003);
        IllegalPartyDesc = r10;
        ECode r8 = new ECode("IllegalRoomOwner", 10, AdError.INTERNAL_ERROR_2004);
        IllegalRoomOwner = r8;
        ECode r6 = new ECode("PartyConflict", 11, 2005);
        PartyConflict = r6;
        ECode r4 = new ECode("ExceededMonthlyTimes", 12, AdError.INTERNAL_ERROR_2006);
        ExceededMonthlyTimes = r4;
        ECode r2 = new ECode("NotFamilyMember", 13, 2007);
        NotFamilyMember = r2;
        ECode r14 = new ECode("UnableCancelPrepareAct", 14, AdError.REMOTE_ADS_SERVICE_ERROR);
        UnableCancelPrepareAct = r14;
        ECode r15 = new ECode("UnableCancelBeginningAct", 15, AdError.INTERSTITIAL_AD_TIMEOUT);
        UnableCancelBeginningAct = r15;
        ECode r16 = new ECode("PartyCreateFrozen", 16, 2010);
        PartyCreateFrozen = r16;
        ECode r17 = new ECode("UnableBookingParty", 17, 2011);
        UnableBookingParty = r17;
        ECode r18 = new ECode("PartyBookingRepeated", 18, 2012);
        PartyBookingRepeated = r18;
        ECode r19 = new ECode("IllegalPartyTime", 19, 2013);
        IllegalPartyTime = r19;
        ECode r20 = new ECode("FamilyNotFound", 20, 2014);
        FamilyNotFound = r20;
        ECode r21 = new ECode("UNRECOGNIZED", 21, -1);
        UNRECOGNIZED = r21;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L48;
        switch(r0) {
            case 1000: goto L46;
            case 1001: goto L44;
            case 1002: goto L42;
            case 1003: goto L40;
            case 1004: goto L38;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 2000: goto L36;
            case 2001: goto L34;
            case 2002: goto L32;
            case 2003: goto L30;
            case 2004: goto L28;
            case 2005: goto L26;
            case 2006: goto L24;
            case 2007: goto L22;
            case 2008: goto L20;
            case 2009: goto L18;
            case 2010: goto L16;
            case 2011: goto L14;
            case 2012: goto L12;
            case 2013: goto L10;
            case 2014: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return FamilyNotFound;
    L10:
        return IllegalPartyTime;
    L12:
        return PartyBookingRepeated;
    L14:
        return UnableBookingParty;
    L16:
        return PartyCreateFrozen;
    L18:
        return UnableCancelBeginningAct;
    L20:
        return UnableCancelPrepareAct;
    L22:
        return NotFamilyMember;
    L24:
        return ExceededMonthlyTimes;
    L26:
        return PartyConflict;
    L28:
        return IllegalRoomOwner;
    L30:
        return IllegalPartyDesc;
    L32:
        return IllegalPartyDuration;
    L34:
        return RoomIsBooked;
    L36:
        return IllegalPartyName;
    L38:
        return FREQUENTLY;
    L40:
        return FORBIDDEN;
    L42:
        return UNAUTHORIZED;
    L44:
        return PARAM_ERR;
    L46:
        return SRV_ERR;
    L48:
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
