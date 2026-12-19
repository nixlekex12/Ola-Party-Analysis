package net.ihago.ymicro.api.pkgameactivity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TaskStatus extends Enum<TaskStatus> implements WireEnum {
    private static final /* synthetic */ TaskStatus[] $VALUES = null;
    public static final ProtoAdapter<TaskStatus> ADAPTER = null;
    public static final TaskStatus ETS_CLAIMABLE = null;
    public static final TaskStatus ETS_FINISHED = null;
    public static final TaskStatus ETS_NONE = null;
    public static final TaskStatus ETS_UNFINISHED = null;
    public static final TaskStatus UNRECOGNIZED = null;
    private final int value;

    static {
        TaskStatus r0 = new TaskStatus("ETS_NONE", 0, 0);
        ETS_NONE = r0;
        TaskStatus r1 = new TaskStatus("ETS_UNFINISHED", 1, 1);
        ETS_UNFINISHED = r1;
        TaskStatus r3 = new TaskStatus("ETS_CLAIMABLE", 2, 2);
        ETS_CLAIMABLE = r3;
        TaskStatus r5 = new TaskStatus("ETS_FINISHED", 3, 3);
        ETS_FINISHED = r5;
        TaskStatus r7 = new TaskStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new TaskStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(TaskStatus.class);
    }

    private TaskStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TaskStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ETS_FINISHED;
    L14:
        return ETS_CLAIMABLE;
    L16:
        return ETS_UNFINISHED;
    L18:
        return ETS_NONE;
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
