package net.ihago.active.api.activity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum GiftType extends Enum<GiftType> implements WireEnum {
    private static final /* synthetic */ GiftType[] $VALUES = null;
    public static final ProtoAdapter<GiftType> ADAPTER = null;
    public static final GiftType Free = null;
    public static final GiftType UNRECOGNIZED = null;
    public static final GiftType UnFree = null;
    private final int value;

    static {
        GiftType r0 = new GiftType("Free", 0, 0);
        Free = r0;
        GiftType r1 = new GiftType("UnFree", 1, 1);
        UnFree = r1;
        GiftType r3 = new GiftType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new GiftType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(GiftType.class);
    }

    private GiftType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GiftType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return UnFree;
    L10:
        return Free;
    }

    public static GiftType valueOf(String r1) {
        return (GiftType) Enum.valueOf(GiftType.class, r1);
    }

    public static GiftType[] values() {
        return (GiftType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
