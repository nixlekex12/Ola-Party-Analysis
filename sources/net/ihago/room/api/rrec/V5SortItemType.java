package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum V5SortItemType extends Enum<V5SortItemType> implements WireEnum {
    private static final /* synthetic */ V5SortItemType[] $VALUES = null;
    public static final ProtoAdapter<V5SortItemType> ADAPTER = null;
    public static final V5SortItemType UNRECOGNIZED = null;
    public static final V5SortItemType V5_SORT_ITEM_BANNER = null;
    public static final V5SortItemType V5_SORT_ITEM_CHANNEL = null;
    public static final V5SortItemType V5_SORT_ITEM_UNSPECIFIED = null;
    private final int value;

    static {
        V5SortItemType r0 = new V5SortItemType("V5_SORT_ITEM_UNSPECIFIED", 0, 0);
        V5_SORT_ITEM_UNSPECIFIED = r0;
        V5SortItemType r1 = new V5SortItemType("V5_SORT_ITEM_CHANNEL", 1, 1);
        V5_SORT_ITEM_CHANNEL = r1;
        V5SortItemType r3 = new V5SortItemType("V5_SORT_ITEM_BANNER", 2, 2);
        V5_SORT_ITEM_BANNER = r3;
        V5SortItemType r5 = new V5SortItemType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new V5SortItemType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(V5SortItemType.class);
    }

    private V5SortItemType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static V5SortItemType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return V5_SORT_ITEM_BANNER;
    L12:
        return V5_SORT_ITEM_CHANNEL;
    L14:
        return V5_SORT_ITEM_UNSPECIFIED;
    }

    public static V5SortItemType valueOf(String r1) {
        return (V5SortItemType) Enum.valueOf(V5SortItemType.class, r1);
    }

    public static V5SortItemType[] values() {
        return (V5SortItemType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
