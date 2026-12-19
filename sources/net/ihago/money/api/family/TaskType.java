package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TaskType extends Enum<TaskType> implements WireEnum {
    private static final /* synthetic */ TaskType[] $VALUES = null;
    public static final ProtoAdapter<TaskType> ADAPTER = null;
    public static final TaskType DIAMOND_BUFF = null;
    public static final TaskType DIAMOND_TIP = null;
    public static final TaskType ONLY_DISPLAY = null;
    public static final TaskType UNRECOGNIZED = null;
    private final int value;

    static {
        TaskType r0 = new TaskType("DIAMOND_BUFF", 0, 0);
        DIAMOND_BUFF = r0;
        TaskType r1 = new TaskType("DIAMOND_TIP", 1, 1);
        DIAMOND_TIP = r1;
        TaskType r3 = new TaskType("ONLY_DISPLAY", 2, 2);
        ONLY_DISPLAY = r3;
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
        return ONLY_DISPLAY;
    L12:
        return DIAMOND_TIP;
    L14:
        return DIAMOND_BUFF;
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
