package net.ihago.money.api.charm;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DateRankType extends Enum<DateRankType> implements WireEnum {
    private static final /* synthetic */ DateRankType[] $VALUES = null;
    public static final ProtoAdapter<DateRankType> ADAPTER = null;
    public static final DateRankType UNRECOGNIZED = null;
    public static final DateRankType kDateRankTypeDay = null;
    public static final DateRankType kDateRankTypeMonth = null;
    public static final DateRankType kDateRankTypeNone = null;
    public static final DateRankType kDateRankTypeWeek = null;
    private final int value;

    static {
        DateRankType r0 = new DateRankType("kDateRankTypeNone", 0, 0);
        kDateRankTypeNone = r0;
        DateRankType r1 = new DateRankType("kDateRankTypeDay", 1, 1);
        kDateRankTypeDay = r1;
        DateRankType r3 = new DateRankType("kDateRankTypeWeek", 2, 2);
        kDateRankTypeWeek = r3;
        DateRankType r5 = new DateRankType("kDateRankTypeMonth", 3, 3);
        kDateRankTypeMonth = r5;
        DateRankType r7 = new DateRankType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new DateRankType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(DateRankType.class);
    }

    private DateRankType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DateRankType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kDateRankTypeMonth;
    L14:
        return kDateRankTypeWeek;
    L16:
        return kDateRankTypeDay;
    L18:
        return kDateRankTypeNone;
    }

    public static DateRankType valueOf(String r1) {
        return (DateRankType) Enum.valueOf(DateRankType.class, r1);
    }

    public static DateRankType[] values() {
        return (DateRankType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
