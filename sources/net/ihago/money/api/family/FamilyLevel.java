package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FamilyLevel extends Enum<FamilyLevel> implements WireEnum {
    private static final /* synthetic */ FamilyLevel[] $VALUES = null;
    public static final ProtoAdapter<FamilyLevel> ADAPTER = null;
    public static final FamilyLevel FAMILY_LEVEL_BRONZE = null;
    public static final FamilyLevel FAMILY_LEVEL_GOLD = null;
    public static final FamilyLevel FAMILY_LEVEL_NONE = null;
    public static final FamilyLevel FAMILY_LEVEL_PLATINUM = null;
    public static final FamilyLevel FAMILY_LEVEL_SILVER = null;
    public static final FamilyLevel UNRECOGNIZED = null;
    private final int value;

    static {
        FamilyLevel r0 = new FamilyLevel("FAMILY_LEVEL_NONE", 0, 0);
        FAMILY_LEVEL_NONE = r0;
        FamilyLevel r1 = new FamilyLevel("FAMILY_LEVEL_BRONZE", 1, 1);
        FAMILY_LEVEL_BRONZE = r1;
        FamilyLevel r3 = new FamilyLevel("FAMILY_LEVEL_SILVER", 2, 2);
        FAMILY_LEVEL_SILVER = r3;
        FamilyLevel r5 = new FamilyLevel("FAMILY_LEVEL_GOLD", 3, 3);
        FAMILY_LEVEL_GOLD = r5;
        FamilyLevel r7 = new FamilyLevel("FAMILY_LEVEL_PLATINUM", 4, 4);
        FAMILY_LEVEL_PLATINUM = r7;
        FamilyLevel r9 = new FamilyLevel("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new FamilyLevel[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(FamilyLevel.class);
    }

    private FamilyLevel(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FamilyLevel fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return FAMILY_LEVEL_PLATINUM;
    L16:
        return FAMILY_LEVEL_GOLD;
    L18:
        return FAMILY_LEVEL_SILVER;
    L20:
        return FAMILY_LEVEL_BRONZE;
    L22:
        return FAMILY_LEVEL_NONE;
    }

    public static FamilyLevel valueOf(String r1) {
        return (FamilyLevel) Enum.valueOf(FamilyLevel.class, r1);
    }

    public static FamilyLevel[] values() {
        return (FamilyLevel[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
