package net.ihago.money.api.busitask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TaskStatus extends Enum<TaskStatus> implements WireEnum {
    private static final /* synthetic */ TaskStatus[] $VALUES = null;
    public static final ProtoAdapter<TaskStatus> ADAPTER = null;
    public static final TaskStatus TASK_STATUS_DASHING = null;
    public static final TaskStatus TASK_STATUS_DOING = null;
    public static final TaskStatus TASK_STATUS_FINISHED = null;
    public static final TaskStatus TASK_STATUS_NONE = null;
    public static final TaskStatus TASK_STATUS_NOT = null;
    public static final TaskStatus UNRECOGNIZED = null;
    private final int value;

    static {
        TaskStatus r0 = new TaskStatus("TASK_STATUS_NONE", 0, 0);
        TASK_STATUS_NONE = r0;
        TaskStatus r1 = new TaskStatus("TASK_STATUS_NOT", 1, 1);
        TASK_STATUS_NOT = r1;
        TaskStatus r3 = new TaskStatus("TASK_STATUS_DOING", 2, 2);
        TASK_STATUS_DOING = r3;
        TaskStatus r5 = new TaskStatus("TASK_STATUS_DASHING", 3, 3);
        TASK_STATUS_DASHING = r5;
        TaskStatus r7 = new TaskStatus("TASK_STATUS_FINISHED", 4, 4);
        TASK_STATUS_FINISHED = r7;
        TaskStatus r9 = new TaskStatus("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new TaskStatus[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(TaskStatus.class);
    }

    private TaskStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TaskStatus fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return TASK_STATUS_FINISHED;
    L16:
        return TASK_STATUS_DASHING;
    L18:
        return TASK_STATUS_DOING;
    L20:
        return TASK_STATUS_NOT;
    L22:
        return TASK_STATUS_NONE;
    }

    public static TaskStatus valueOf(String r1) {
        return (TaskStatus) Enum.valueOf(TaskStatus.class, r1);
    }

    public static TaskStatus[] values() {
        return (TaskStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
