package net.ihago.money.api.starry;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DateType extends Enum<DateType> implements WireEnum {
    private static final /* synthetic */ DateType[] $VALUES = null;
    public static final ProtoAdapter<DateType> ADAPTER = null;
    public static final DateType DATE_DAILY = null;
    public static final DateType DATE_MONTHLY = null;
    public static final DateType DATE_NONE = null;
    public static final DateType DATE_WEEKLY = null;
    public static final DateType UNRECOGNIZED = null;
    private final int value;

    static {
        DateType r0 = new DateType("DATE_NONE", 0, 0);
        DATE_NONE = r0;
        DateType r1 = new DateType("DATE_DAILY", 1, 1);
        DATE_DAILY = r1;
        DateType r3 = new DateType("DATE_WEEKLY", 2, 2);
        DATE_WEEKLY = r3;
        DateType r5 = new DateType("DATE_MONTHLY", 3, 3);
        DATE_MONTHLY = r5;
        DateType r7 = new DateType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new DateType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(DateType.class);
    }

    private DateType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DateType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return DATE_MONTHLY;
    L14:
        return DATE_WEEKLY;
    L16:
        return DATE_DAILY;
    L18:
        return DATE_NONE;
    }

    public static DateType valueOf(String r1) {
        return (DateType) Enum.valueOf(DateType.class, r1);
    }

    public static DateType[] values() {
        return (DateType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
