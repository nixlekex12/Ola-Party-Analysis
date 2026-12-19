package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ExtraType extends Enum<ExtraType> implements WireEnum {
    private static final /* synthetic */ ExtraType[] $VALUES = null;
    public static final ProtoAdapter<ExtraType> ADAPTER = null;
    public static final ExtraType Extra_ExpressionId = null;
    public static final ExtraType Extra_None = null;
    public static final ExtraType Extra_SName = null;
    public static final ExtraType UNRECOGNIZED = null;
    private final int value;

    static {
        ExtraType r0 = new ExtraType("Extra_None", 0, 0);
        Extra_None = r0;
        ExtraType r1 = new ExtraType("Extra_SName", 1, 1);
        Extra_SName = r1;
        ExtraType r3 = new ExtraType("Extra_ExpressionId", 2, 2);
        Extra_ExpressionId = r3;
        ExtraType r5 = new ExtraType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ExtraType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ExtraType.class);
    }

    private ExtraType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ExtraType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return Extra_ExpressionId;
    L12:
        return Extra_SName;
    L14:
        return Extra_None;
    }

    public static ExtraType valueOf(String r1) {
        return (ExtraType) Enum.valueOf(ExtraType.class, r1);
    }

    public static ExtraType[] values() {
        return (ExtraType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
