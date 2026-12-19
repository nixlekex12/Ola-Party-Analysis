package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TasksChangeStatus extends Enum<TasksChangeStatus> implements WireEnum {
    private static final /* synthetic */ TasksChangeStatus[] $VALUES = null;
    public static final ProtoAdapter<TasksChangeStatus> ADAPTER = null;
    public static final TasksChangeStatus TCS_New = null;
    public static final TasksChangeStatus TCS_None = null;
    public static final TasksChangeStatus TCS_Updated = null;
    public static final TasksChangeStatus UNRECOGNIZED = null;
    private final int value;

    static {
        TasksChangeStatus r0 = new TasksChangeStatus("TCS_None", 0, 0);
        TCS_None = r0;
        TasksChangeStatus r1 = new TasksChangeStatus("TCS_New", 1, 1);
        TCS_New = r1;
        TasksChangeStatus r3 = new TasksChangeStatus("TCS_Updated", 2, 2);
        TCS_Updated = r3;
        TasksChangeStatus r5 = new TasksChangeStatus("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new TasksChangeStatus[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(TasksChangeStatus.class);
    }

    private TasksChangeStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TasksChangeStatus fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return TCS_Updated;
    L12:
        return TCS_New;
    L14:
        return TCS_None;
    }

    public static TasksChangeStatus valueOf(String r1) {
        return (TasksChangeStatus) Enum.valueOf(TasksChangeStatus.class, r1);
    }

    public static TasksChangeStatus[] values() {
        return (TasksChangeStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
