package net.ihago.room.api.relationchainrrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ItemType extends Enum<ItemType> implements WireEnum {
    private static final /* synthetic */ ItemType[] $VALUES = null;
    public static final ProtoAdapter<ItemType> ADAPTER = null;
    public static final ItemType EIT_LIVE = null;
    public static final ItemType EIT_NONE = null;
    public static final ItemType EIT_PARTY = null;
    public static final ItemType UNRECOGNIZED = null;
    private final int value;

    static {
        ItemType r0 = new ItemType("EIT_NONE", 0, 0);
        EIT_NONE = r0;
        ItemType r1 = new ItemType("EIT_PARTY", 1, 1);
        EIT_PARTY = r1;
        ItemType r3 = new ItemType("EIT_LIVE", 2, 2);
        EIT_LIVE = r3;
        ItemType r5 = new ItemType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ItemType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ItemType.class);
    }

    private ItemType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ItemType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EIT_LIVE;
    L12:
        return EIT_PARTY;
    L14:
        return EIT_NONE;
    }

    public static ItemType valueOf(String r1) {
        return (ItemType) Enum.valueOf(ItemType.class, r1);
    }

    public static ItemType[] values() {
        return (ItemType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
