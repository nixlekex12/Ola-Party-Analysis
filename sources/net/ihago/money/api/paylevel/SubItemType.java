package net.ihago.money.api.paylevel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SubItemType extends Enum<SubItemType> implements WireEnum {
    private static final /* synthetic */ SubItemType[] $VALUES = null;
    public static final ProtoAdapter<SubItemType> ADAPTER = null;
    public static final SubItemType SubItemType_Default = null;
    public static final SubItemType SubItemType_PackFirst = null;
    public static final SubItemType SubItemType_PackMonth = null;
    public static final SubItemType UNRECOGNIZED = null;
    private final int value;

    static {
        SubItemType r0 = new SubItemType("SubItemType_Default", 0, 0);
        SubItemType_Default = r0;
        SubItemType r1 = new SubItemType("SubItemType_PackFirst", 1, 21);
        SubItemType_PackFirst = r1;
        SubItemType r3 = new SubItemType("SubItemType_PackMonth", 2, 22);
        SubItemType_PackMonth = r3;
        SubItemType r5 = new SubItemType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new SubItemType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(SubItemType.class);
    }

    private SubItemType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SubItemType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 21) goto L12;
        if (r1 == 22) goto L10;
        return UNRECOGNIZED;
    L10:
        return SubItemType_PackMonth;
    L12:
        return SubItemType_PackFirst;
    L14:
        return SubItemType_Default;
    }

    public static SubItemType valueOf(String r1) {
        return (SubItemType) Enum.valueOf(SubItemType.class, r1);
    }

    public static SubItemType[] values() {
        return (SubItemType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
