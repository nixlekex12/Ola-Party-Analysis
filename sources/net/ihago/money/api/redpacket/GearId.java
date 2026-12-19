package net.ihago.money.api.redpacket;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GearId extends Enum<GearId> implements WireEnum {
    private static final /* synthetic */ GearId[] $VALUES = null;
    public static final ProtoAdapter<GearId> ADAPTER = null;
    public static final GearId High = null;
    public static final GearId Low = null;
    public static final GearId Middle = null;
    public static final GearId UNRECOGNIZED = null;
    private final int value;

    static {
        GearId r0 = new GearId("Low", 0, 0);
        Low = r0;
        GearId r1 = new GearId("Middle", 1, 1);
        Middle = r1;
        GearId r3 = new GearId("High", 2, 2);
        High = r3;
        GearId r5 = new GearId("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GearId[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GearId.class);
    }

    private GearId(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GearId fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return High;
    L12:
        return Middle;
    L14:
        return Low;
    }

    public static GearId valueOf(String r1) {
        return (GearId) Enum.valueOf(GearId.class, r1);
    }

    public static GearId[] values() {
        return (GearId[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
