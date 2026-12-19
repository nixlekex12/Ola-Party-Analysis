package net.ihago.money.api.diyshirt;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum WorksStatus extends Enum<WorksStatus> implements WireEnum {
    private static final /* synthetic */ WorksStatus[] $VALUES = null;
    public static final ProtoAdapter<WorksStatus> ADAPTER = null;
    public static final WorksStatus Examining = null;
    public static final WorksStatus NotPass = null;
    public static final WorksStatus Passed = null;
    public static final WorksStatus UNRECOGNIZED = null;
    public static final WorksStatus WorksStatusNone = null;
    private final int value;

    static {
        WorksStatus r0 = new WorksStatus("WorksStatusNone", 0, 0);
        WorksStatusNone = r0;
        WorksStatus r1 = new WorksStatus("Examining", 1, 1);
        Examining = r1;
        WorksStatus r3 = new WorksStatus("Passed", 2, 2);
        Passed = r3;
        WorksStatus r5 = new WorksStatus("NotPass", 3, 3);
        NotPass = r5;
        WorksStatus r7 = new WorksStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new WorksStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(WorksStatus.class);
    }

    private WorksStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static WorksStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return NotPass;
    L14:
        return Passed;
    L16:
        return Examining;
    L18:
        return WorksStatusNone;
    }

    public static WorksStatus valueOf(String r1) {
        return (WorksStatus) Enum.valueOf(WorksStatus.class, r1);
    }

    public static WorksStatus[] values() {
        return (WorksStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
