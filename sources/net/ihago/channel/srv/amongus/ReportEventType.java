package net.ihago.channel.srv.amongus;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ReportEventType extends Enum<ReportEventType> implements WireEnum {
    private static final /* synthetic */ ReportEventType[] $VALUES = null;
    public static final ProtoAdapter<ReportEventType> ADAPTER = null;
    public static final ReportEventType REPORT_EVENT_TYPE_NONE = null;
    public static final ReportEventType REPORT_EVENT_TYPE_START_GAME = null;
    public static final ReportEventType UNRECOGNIZED = null;
    private final int value;

    static {
        ReportEventType r0 = new ReportEventType("REPORT_EVENT_TYPE_NONE", 0, 0);
        REPORT_EVENT_TYPE_NONE = r0;
        ReportEventType r1 = new ReportEventType("REPORT_EVENT_TYPE_START_GAME", 1, 1);
        REPORT_EVENT_TYPE_START_GAME = r1;
        ReportEventType r3 = new ReportEventType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ReportEventType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ReportEventType.class);
    }

    private ReportEventType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ReportEventType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return REPORT_EVENT_TYPE_START_GAME;
    L10:
        return REPORT_EVENT_TYPE_NONE;
    }

    public static ReportEventType valueOf(String r1) {
        return (ReportEventType) Enum.valueOf(ReportEventType.class, r1);
    }

    public static ReportEventType[] values() {
        return (ReportEventType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
