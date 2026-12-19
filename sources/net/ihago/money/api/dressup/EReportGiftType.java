package net.ihago.money.api.dressup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EReportGiftType extends Enum<EReportGiftType> implements WireEnum {
    private static final /* synthetic */ EReportGiftType[] $VALUES = null;
    public static final ProtoAdapter<EReportGiftType> ADAPTER = null;
    public static final EReportGiftType REPORT_CHOSE_DRESSUP = null;
    public static final EReportGiftType REPORT_CHOSE_PEOPLE = null;
    public static final EReportGiftType REPORT_NONE = null;
    public static final EReportGiftType UNRECOGNIZED = null;
    private final int value;

    static {
        EReportGiftType r0 = new EReportGiftType("REPORT_NONE", 0, 0);
        REPORT_NONE = r0;
        EReportGiftType r1 = new EReportGiftType("REPORT_CHOSE_PEOPLE", 1, 1);
        REPORT_CHOSE_PEOPLE = r1;
        EReportGiftType r3 = new EReportGiftType("REPORT_CHOSE_DRESSUP", 2, 2);
        REPORT_CHOSE_DRESSUP = r3;
        EReportGiftType r5 = new EReportGiftType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EReportGiftType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EReportGiftType.class);
    }

    private EReportGiftType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EReportGiftType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return REPORT_CHOSE_DRESSUP;
    L12:
        return REPORT_CHOSE_PEOPLE;
    L14:
        return REPORT_NONE;
    }

    public static EReportGiftType valueOf(String r1) {
        return (EReportGiftType) Enum.valueOf(EReportGiftType.class, r1);
    }

    public static EReportGiftType[] values() {
        return (EReportGiftType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
