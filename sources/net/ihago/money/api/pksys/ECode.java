package net.ihago.money.api.pksys;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ECodeOk = null;
    public static final ECode ECode_Invalid_User = null;
    public static final ECode ECode_Param_Invalid = null;
    public static final ECode ECode_Server_Err = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("ECodeOk", 0, 0);
        ECodeOk = r0;
        ECode r1 = new ECode("ECode_Server_Err", 1, 3000);
        ECode_Server_Err = r1;
        ECode r3 = new ECode("ECode_Invalid_User", 2, AdError.MEDIATION_ERROR_CODE);
        ECode_Invalid_User = r3;
        ECode r5 = new ECode("ECode_Param_Invalid", 3, 3006);
        ECode_Param_Invalid = r5;
        ECode r7 = new ECode("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 3006) goto L16;
        if (r1 == 3000) goto L14;
        if (r1 == 3001) goto L12;
        return UNRECOGNIZED;
    L12:
        return ECode_Invalid_User;
    L14:
        return ECode_Server_Err;
    L16:
        return ECode_Param_Invalid;
    L18:
        return ECodeOk;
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
