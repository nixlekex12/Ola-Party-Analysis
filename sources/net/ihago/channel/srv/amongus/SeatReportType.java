package net.ihago.channel.srv.amongus;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SeatReportType extends Enum<SeatReportType> implements WireEnum {
    private static final /* synthetic */ SeatReportType[] $VALUES = null;
    public static final ProtoAdapter<SeatReportType> ADAPTER = null;
    public static final SeatReportType REPORT_TYPE_BACKEND = null;
    public static final SeatReportType REPORT_TYPE_FRONT = null;
    public static final SeatReportType REPORT_TYPE_LEAVE = null;
    public static final SeatReportType REPORT_TYPE_NONE = null;
    public static final SeatReportType UNRECOGNIZED = null;
    private final int value;

    static {
        SeatReportType r0 = new SeatReportType("REPORT_TYPE_NONE", 0, 0);
        REPORT_TYPE_NONE = r0;
        SeatReportType r1 = new SeatReportType("REPORT_TYPE_FRONT", 1, 1);
        REPORT_TYPE_FRONT = r1;
        SeatReportType r3 = new SeatReportType("REPORT_TYPE_BACKEND", 2, 2);
        REPORT_TYPE_BACKEND = r3;
        SeatReportType r5 = new SeatReportType("REPORT_TYPE_LEAVE", 3, 3);
        REPORT_TYPE_LEAVE = r5;
        SeatReportType r7 = new SeatReportType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new SeatReportType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(SeatReportType.class);
    }

    private SeatReportType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SeatReportType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return REPORT_TYPE_LEAVE;
    L14:
        return REPORT_TYPE_BACKEND;
    L16:
        return REPORT_TYPE_FRONT;
    L18:
        return REPORT_TYPE_NONE;
    }

    public static SeatReportType valueOf(String r1) {
        return (SeatReportType) Enum.valueOf(SeatReportType.class, r1);
    }

    public static SeatReportType[] values() {
        return (SeatReportType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
