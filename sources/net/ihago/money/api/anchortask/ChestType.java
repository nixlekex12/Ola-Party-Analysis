package net.ihago.money.api.anchortask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ChestType extends Enum<ChestType> implements WireEnum {
    private static final /* synthetic */ ChestType[] $VALUES = null;
    public static final ProtoAdapter<ChestType> ADAPTER = null;
    public static final ChestType UNRECOGNIZED = null;
    public static final ChestType kTypeChestBronze = null;
    public static final ChestType kTypeChestGolden = null;
    public static final ChestType kTypeChestPrize = null;
    public static final ChestType kTypeChestSilver = null;
    private final int value;

    static {
        ChestType r0 = new ChestType("kTypeChestBronze", 0, 0);
        kTypeChestBronze = r0;
        ChestType r1 = new ChestType("kTypeChestSilver", 1, 1);
        kTypeChestSilver = r1;
        ChestType r3 = new ChestType("kTypeChestGolden", 2, 2);
        kTypeChestGolden = r3;
        ChestType r5 = new ChestType("kTypeChestPrize", 3, 3);
        kTypeChestPrize = r5;
        ChestType r7 = new ChestType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ChestType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChestType.class);
    }

    private ChestType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChestType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kTypeChestPrize;
    L14:
        return kTypeChestGolden;
    L16:
        return kTypeChestSilver;
    L18:
        return kTypeChestBronze;
    }

    public static ChestType valueOf(String r1) {
        return (ChestType) Enum.valueOf(ChestType.class, r1);
    }

    public static ChestType[] values() {
        return (ChestType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
