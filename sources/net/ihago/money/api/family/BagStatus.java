package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BagStatus extends Enum<BagStatus> implements WireEnum {
    private static final /* synthetic */ BagStatus[] $VALUES = null;
    public static final ProtoAdapter<BagStatus> ADAPTER = null;
    public static final BagStatus BAG_STATUS_NONE = null;
    public static final BagStatus BAG_STATUS_OPEN = null;
    public static final BagStatus UNRECOGNIZED = null;
    private final int value;

    static {
        BagStatus r0 = new BagStatus("BAG_STATUS_NONE", 0, 0);
        BAG_STATUS_NONE = r0;
        BagStatus r1 = new BagStatus("BAG_STATUS_OPEN", 1, 1);
        BAG_STATUS_OPEN = r1;
        BagStatus r3 = new BagStatus("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new BagStatus[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(BagStatus.class);
    }

    private BagStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BagStatus fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return BAG_STATUS_OPEN;
    L10:
        return BAG_STATUS_NONE;
    }

    public static BagStatus valueOf(String r1) {
        return (BagStatus) Enum.valueOf(BagStatus.class, r1);
    }

    public static BagStatus[] values() {
        return (BagStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
