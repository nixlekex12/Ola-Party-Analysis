package net.ihago.money.api.starry;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TaskType extends Enum<TaskType> implements WireEnum {
    private static final /* synthetic */ TaskType[] $VALUES = null;
    public static final ProtoAdapter<TaskType> ADAPTER = null;
    public static final TaskType TASK_FANS = null;
    public static final TaskType TASK_FANS_CLUB = null;
    public static final TaskType TASK_FANS_CLUB_OPEN_NOBLE = null;
    public static final TaskType TASK_LIVE_TIME = null;
    public static final TaskType TASK_NONE = null;
    public static final TaskType TASK_RECEIVE_GIFT = null;
    public static final TaskType TASK_SHARE = null;
    public static final TaskType UNRECOGNIZED = null;
    private final int value;

    static {
        TaskType r0 = new TaskType("TASK_NONE", 0, 0);
        TASK_NONE = r0;
        TaskType r1 = new TaskType("TASK_RECEIVE_GIFT", 1, 1);
        TASK_RECEIVE_GIFT = r1;
        TaskType r3 = new TaskType("TASK_FANS_CLUB", 2, 2);
        TASK_FANS_CLUB = r3;
        TaskType r5 = new TaskType("TASK_LIVE_TIME", 3, 3);
        TASK_LIVE_TIME = r5;
        TaskType r7 = new TaskType("TASK_FANS", 4, 4);
        TASK_FANS = r7;
        TaskType r9 = new TaskType("TASK_SHARE", 5, 5);
        TASK_SHARE = r9;
        TaskType r11 = new TaskType("TASK_FANS_CLUB_OPEN_NOBLE", 6, 6);
        TASK_FANS_CLUB_OPEN_NOBLE = r11;
        TaskType r13 = new TaskType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new TaskType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(TaskType.class);
    }

    private TaskType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TaskType fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return TASK_FANS_CLUB_OPEN_NOBLE;
    L8:
        return TASK_SHARE;
    L10:
        return TASK_FANS;
    L12:
        return TASK_LIVE_TIME;
    L14:
        return TASK_FANS_CLUB;
    L16:
        return TASK_RECEIVE_GIFT;
    L18:
        return TASK_NONE;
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
