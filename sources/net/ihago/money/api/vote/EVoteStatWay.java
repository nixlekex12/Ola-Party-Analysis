package net.ihago.money.api.vote;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EVoteStatWay extends Enum<EVoteStatWay> implements WireEnum {
    private static final /* synthetic */ EVoteStatWay[] $VALUES = null;
    public static final ProtoAdapter<EVoteStatWay> ADAPTER = null;
    public static final EVoteStatWay STAT_FREE = null;
    public static final EVoteStatWay STAT_GIFT = null;
    public static final EVoteStatWay STAT_NONE = null;
    public static final EVoteStatWay STAT_PAID = null;
    public static final EVoteStatWay UNRECOGNIZED = null;
    private final int value;

    static {
        EVoteStatWay r0 = new EVoteStatWay("STAT_NONE", 0, 0);
        STAT_NONE = r0;
        EVoteStatWay r1 = new EVoteStatWay("STAT_FREE", 1, 1);
        STAT_FREE = r1;
        EVoteStatWay r3 = new EVoteStatWay("STAT_PAID", 2, 2);
        STAT_PAID = r3;
        EVoteStatWay r5 = new EVoteStatWay("STAT_GIFT", 3, 3);
        STAT_GIFT = r5;
        EVoteStatWay r7 = new EVoteStatWay("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EVoteStatWay[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EVoteStatWay.class);
    }

    private EVoteStatWay(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EVoteStatWay fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return STAT_GIFT;
    L14:
        return STAT_PAID;
    L16:
        return STAT_FREE;
    L18:
        return STAT_NONE;
    }

    public static EVoteStatWay valueOf(String r1) {
        return (EVoteStatWay) Enum.valueOf(EVoteStatWay.class, r1);
    }

    public static EVoteStatWay[] values() {
        return (EVoteStatWay[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
