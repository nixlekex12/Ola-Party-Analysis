package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ConditionType extends Enum<ConditionType> implements WireEnum {
    private static final /* synthetic */ ConditionType[] $VALUES = null;
    public static final ProtoAdapter<ConditionType> ADAPTER = null;
    public static final ConditionType CT_AND = null;
    public static final ConditionType CT_NONE = null;
    public static final ConditionType CT_OR = null;
    public static final ConditionType UNRECOGNIZED = null;
    private final int value;

    static {
        ConditionType r0 = new ConditionType("CT_NONE", 0, 0);
        CT_NONE = r0;
        ConditionType r1 = new ConditionType("CT_OR", 1, 1);
        CT_OR = r1;
        ConditionType r3 = new ConditionType("CT_AND", 2, 2);
        CT_AND = r3;
        ConditionType r5 = new ConditionType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ConditionType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ConditionType.class);
    }

    private ConditionType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ConditionType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CT_AND;
    L12:
        return CT_OR;
    L14:
        return CT_NONE;
    }

    public static ConditionType valueOf(String r1) {
        return (ConditionType) Enum.valueOf(ConditionType.class, r1);
    }

    public static ConditionType[] values() {
        return (ConditionType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
