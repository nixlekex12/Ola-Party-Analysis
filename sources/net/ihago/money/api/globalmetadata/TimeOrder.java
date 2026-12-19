package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TimeOrder extends Enum<TimeOrder> implements WireEnum {
    private static final /* synthetic */ TimeOrder[] $VALUES = null;
    public static final ProtoAdapter<TimeOrder> ADAPTER = null;
    public static final TimeOrder TimeOrderAsc = null;
    public static final TimeOrder TimeOrderDesc = null;
    public static final TimeOrder TimeOrderNone = null;
    public static final TimeOrder UNRECOGNIZED = null;
    private final int value;

    static {
        TimeOrder r0 = new TimeOrder("TimeOrderNone", 0, 0);
        TimeOrderNone = r0;
        TimeOrder r1 = new TimeOrder("TimeOrderAsc", 1, 1);
        TimeOrderAsc = r1;
        TimeOrder r3 = new TimeOrder("TimeOrderDesc", 2, -1);
        TimeOrderDesc = r3;
        TimeOrder r5 = new TimeOrder("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new TimeOrder[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(TimeOrder.class);
    }

    private TimeOrder(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TimeOrder fromValue(int r1) {
        if (r1 == (-1)) goto L14;
        if (r1 == 0) goto L12;
        if (r1 == 1) goto L10;
        return UNRECOGNIZED;
    L10:
        return TimeOrderAsc;
    L12:
        return TimeOrderNone;
    L14:
        return TimeOrderDesc;
    }

    public static TimeOrder valueOf(String r1) {
        return (TimeOrder) Enum.valueOf(TimeOrder.class, r1);
    }

    public static TimeOrder[] values() {
        return (TimeOrder[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
