package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FamilyFunctionType extends Enum<FamilyFunctionType> implements WireEnum {
    private static final /* synthetic */ FamilyFunctionType[] $VALUES = null;
    public static final ProtoAdapter<FamilyFunctionType> ADAPTER = null;
    public static final FamilyFunctionType FUNCTION_TYPE_CALL = null;
    public static final FamilyFunctionType FUNCTION_TYPE_COFFER = null;
    public static final FamilyFunctionType FUNCTION_TYPE_NONE = null;
    public static final FamilyFunctionType FUNCTION_TYPE_SCORE = null;
    public static final FamilyFunctionType UNRECOGNIZED = null;
    private final int value;

    static {
        FamilyFunctionType r0 = new FamilyFunctionType("FUNCTION_TYPE_NONE", 0, 0);
        FUNCTION_TYPE_NONE = r0;
        FamilyFunctionType r1 = new FamilyFunctionType("FUNCTION_TYPE_SCORE", 1, 1);
        FUNCTION_TYPE_SCORE = r1;
        FamilyFunctionType r3 = new FamilyFunctionType("FUNCTION_TYPE_COFFER", 2, 2);
        FUNCTION_TYPE_COFFER = r3;
        FamilyFunctionType r5 = new FamilyFunctionType("FUNCTION_TYPE_CALL", 3, 3);
        FUNCTION_TYPE_CALL = r5;
        FamilyFunctionType r7 = new FamilyFunctionType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new FamilyFunctionType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(FamilyFunctionType.class);
    }

    private FamilyFunctionType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FamilyFunctionType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return FUNCTION_TYPE_CALL;
    L14:
        return FUNCTION_TYPE_COFFER;
    L16:
        return FUNCTION_TYPE_SCORE;
    L18:
        return FUNCTION_TYPE_NONE;
    }

    public static FamilyFunctionType valueOf(String r1) {
        return (FamilyFunctionType) Enum.valueOf(FamilyFunctionType.class, r1);
    }

    public static FamilyFunctionType[] values() {
        return (FamilyFunctionType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
