package net.ihago.inform.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EIllegalType extends Enum<EIllegalType> implements WireEnum {
    private static final /* synthetic */ EIllegalType[] $VALUES = null;
    public static final ProtoAdapter<EIllegalType> ADAPTER = null;
    public static final EIllegalType E_ILL_TYPE_MALICIOUS_REFUND = null;
    public static final EIllegalType E_ILL_TYPE_NONE = null;
    public static final EIllegalType UNRECOGNIZED = null;
    private final int value;

    static {
        EIllegalType r0 = new EIllegalType("E_ILL_TYPE_NONE", 0, 0);
        E_ILL_TYPE_NONE = r0;
        EIllegalType r1 = new EIllegalType("E_ILL_TYPE_MALICIOUS_REFUND", 1, 1000);
        E_ILL_TYPE_MALICIOUS_REFUND = r1;
        EIllegalType r3 = new EIllegalType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EIllegalType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EIllegalType.class);
    }

    private EIllegalType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EIllegalType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1000) goto L8;
        return UNRECOGNIZED;
    L8:
        return E_ILL_TYPE_MALICIOUS_REFUND;
    L10:
        return E_ILL_TYPE_NONE;
    }

    public static EIllegalType valueOf(String r1) {
        return (EIllegalType) Enum.valueOf(EIllegalType.class, r1);
    }

    public static EIllegalType[] values() {
        return (EIllegalType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
