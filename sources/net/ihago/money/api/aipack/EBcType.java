package net.ihago.money.api.aipack;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EBcType extends Enum<EBcType> implements WireEnum {
    private static final /* synthetic */ EBcType[] $VALUES = null;
    public static final ProtoAdapter<EBcType> ADAPTER = null;
    public static final EBcType AI_DATA_CHANGE = null;
    public static final EBcType BC_NONE = null;
    public static final EBcType UNRECOGNIZED = null;
    private final int value;

    static {
        EBcType r0 = new EBcType("BC_NONE", 0, 0);
        BC_NONE = r0;
        EBcType r1 = new EBcType("AI_DATA_CHANGE", 1, 1);
        AI_DATA_CHANGE = r1;
        EBcType r3 = new EBcType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EBcType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EBcType.class);
    }

    private EBcType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EBcType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return AI_DATA_CHANGE;
    L10:
        return BC_NONE;
    }

    public static EBcType valueOf(String r1) {
        return (EBcType) Enum.valueOf(EBcType.class, r1);
    }

    public static EBcType[] values() {
        return (EBcType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
