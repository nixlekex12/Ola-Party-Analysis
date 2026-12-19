package net.ihago.inform.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EInformReportType extends Enum<EInformReportType> implements WireEnum {
    private static final /* synthetic */ EInformReportType[] $VALUES = null;
    public static final ProtoAdapter<EInformReportType> ADAPTER = null;
    public static final EInformReportType E_INFORM_REPORT_TYPE_NONE = null;
    public static final EInformReportType UNRECOGNIZED = null;
    private final int value;

    static {
        EInformReportType r0 = new EInformReportType("E_INFORM_REPORT_TYPE_NONE", 0, 0);
        E_INFORM_REPORT_TYPE_NONE = r0;
        EInformReportType r1 = new EInformReportType("UNRECOGNIZED", 1, -1);
        UNRECOGNIZED = r1;
        $VALUES = new EInformReportType[]{r0, r1};
        ADAPTER = ProtoAdapter.newEnumAdapter(EInformReportType.class);
    }

    private EInformReportType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EInformReportType fromValue(int r0) {
        if (r0 == 0) goto L6;
        return UNRECOGNIZED;
    L6:
        return E_INFORM_REPORT_TYPE_NONE;
    }

    public static EInformReportType valueOf(String r1) {
        return (EInformReportType) Enum.valueOf(EInformReportType.class, r1);
    }

    public static EInformReportType[] values() {
        return (EInformReportType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
