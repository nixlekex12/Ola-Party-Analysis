package net.ihago.ymicro.api.pkgameactivity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TaskMode extends Enum<TaskMode> implements WireEnum {
    private static final /* synthetic */ TaskMode[] $VALUES = null;
    public static final ProtoAdapter<TaskMode> ADAPTER = null;
    public static final TaskMode ETM_ACCUMULATED_TASK = null;
    public static final TaskMode ETM_DAILY_TASK = null;
    public static final TaskMode ETM_NONE = null;
    public static final TaskMode UNRECOGNIZED = null;
    private final int value;

    static {
        TaskMode r0 = new TaskMode("ETM_NONE", 0, 0);
        ETM_NONE = r0;
        TaskMode r1 = new TaskMode("ETM_DAILY_TASK", 1, 1);
        ETM_DAILY_TASK = r1;
        TaskMode r3 = new TaskMode("ETM_ACCUMULATED_TASK", 2, 2);
        ETM_ACCUMULATED_TASK = r3;
        TaskMode r5 = new TaskMode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new TaskMode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(TaskMode.class);
    }

    private TaskMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TaskMode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ETM_ACCUMULATED_TASK;
    L12:
        return ETM_DAILY_TASK;
    L14:
        return ETM_NONE;
    }

    public static TaskMode valueOf(String r1) {
        return (TaskMode) Enum.valueOf(TaskMode.class, r1);
    }

    public static TaskMode[] values() {
        return (TaskMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
