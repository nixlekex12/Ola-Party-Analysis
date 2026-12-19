package net.ihago.game.api.activity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TaskType extends Enum<TaskType> implements WireEnum {
    private static final /* synthetic */ TaskType[] $VALUES = null;
    public static final ProtoAdapter<TaskType> ADAPTER = null;
    public static final TaskType TASK_TYPE_GAME = null;
    public static final TaskType TASK_TYPE_MEDAL = null;
    public static final TaskType TASK_TYPE_UNKNOWN = null;
    public static final TaskType UNRECOGNIZED = null;
    private final int value;

    static {
        TaskType r0 = new TaskType("TASK_TYPE_UNKNOWN", 0, 0);
        TASK_TYPE_UNKNOWN = r0;
        TaskType r1 = new TaskType("TASK_TYPE_MEDAL", 1, 1);
        TASK_TYPE_MEDAL = r1;
        TaskType r3 = new TaskType("TASK_TYPE_GAME", 2, 2);
        TASK_TYPE_GAME = r3;
        TaskType r5 = new TaskType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new TaskType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(TaskType.class);
    }

    private TaskType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TaskType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return TASK_TYPE_GAME;
    L12:
        return TASK_TYPE_MEDAL;
    L14:
        return TASK_TYPE_UNKNOWN;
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
