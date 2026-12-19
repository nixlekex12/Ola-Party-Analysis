package net.ihago.channel.srv.secretcall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ReportEnum extends Enum<ReportEnum> implements WireEnum {
    private static final /* synthetic */ ReportEnum[] $VALUES = null;
    public static final ProtoAdapter<ReportEnum> ADAPTER = null;
    public static final ReportEnum REPORT_CHAT_VIOLATION = null;
    public static final ReportEnum REPORT_FAKE_SEX = null;
    public static final ReportEnum REPORT_NONE = null;
    public static final ReportEnum UNRECOGNIZED = null;
    private final int value;

    static {
        ReportEnum r0 = new ReportEnum("REPORT_NONE", 0, 0);
        REPORT_NONE = r0;
        ReportEnum r1 = new ReportEnum("REPORT_CHAT_VIOLATION", 1, 1);
        REPORT_CHAT_VIOLATION = r1;
        ReportEnum r3 = new ReportEnum("REPORT_FAKE_SEX", 2, 2);
        REPORT_FAKE_SEX = r3;
        ReportEnum r5 = new ReportEnum("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ReportEnum[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ReportEnum.class);
    }

    private ReportEnum(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ReportEnum fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return REPORT_FAKE_SEX;
    L12:
        return REPORT_CHAT_VIOLATION;
    L14:
        return REPORT_NONE;
    }

    public static ReportEnum valueOf(String r1) {
        return (ReportEnum) Enum.valueOf(ReportEnum.class, r1);
    }

    public static ReportEnum[] values() {
        return (ReportEnum[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
