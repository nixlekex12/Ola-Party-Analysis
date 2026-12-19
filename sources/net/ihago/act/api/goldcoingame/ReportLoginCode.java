package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ReportLoginCode extends Enum<ReportLoginCode> implements WireEnum {
    private static final /* synthetic */ ReportLoginCode[] $VALUES = null;
    public static final ProtoAdapter<ReportLoginCode> ADAPTER = null;
    public static final ReportLoginCode UNRECOGNIZED = null;
    public static final ReportLoginCode kLoginAcquire = null;
    public static final ReportLoginCode kLoginInit = null;
    public static final ReportLoginCode kLoginNothing = null;
    private final int value;

    static {
        ReportLoginCode r0 = new ReportLoginCode("kLoginNothing", 0, 0);
        kLoginNothing = r0;
        ReportLoginCode r1 = new ReportLoginCode("kLoginInit", 1, 1);
        kLoginInit = r1;
        ReportLoginCode r3 = new ReportLoginCode("kLoginAcquire", 2, 2);
        kLoginAcquire = r3;
        ReportLoginCode r5 = new ReportLoginCode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ReportLoginCode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ReportLoginCode.class);
    }

    private ReportLoginCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ReportLoginCode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kLoginAcquire;
    L12:
        return kLoginInit;
    L14:
        return kLoginNothing;
    }

    public static ReportLoginCode valueOf(String r1) {
        return (ReportLoginCode) Enum.valueOf(ReportLoginCode.class, r1);
    }

    public static ReportLoginCode[] values() {
        return (ReportLoginCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
