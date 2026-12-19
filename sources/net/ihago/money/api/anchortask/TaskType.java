package net.ihago.money.api.anchortask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TaskType extends Enum<TaskType> implements WireEnum {
    private static final /* synthetic */ TaskType[] $VALUES = null;
    public static final ProtoAdapter<TaskType> ADAPTER = null;
    public static final TaskType UNRECOGNIZED = null;
    public static final TaskType kTypeChestTask = null;
    public static final TaskType kTypeHeartTask = null;
    private final int value;

    static {
        TaskType r0 = new TaskType("kTypeHeartTask", 0, 0);
        kTypeHeartTask = r0;
        TaskType r1 = new TaskType("kTypeChestTask", 1, 1);
        kTypeChestTask = r1;
        TaskType r3 = new TaskType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new TaskType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(TaskType.class);
    }

    private TaskType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TaskType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kTypeChestTask;
    L10:
        return kTypeHeartTask;
    }

    public static TaskType valueOf(String r1) {
        return (TaskType) Enum.valueOf(TaskType.class, r1);
    }

    public static TaskType[] values() {
        return (TaskType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
