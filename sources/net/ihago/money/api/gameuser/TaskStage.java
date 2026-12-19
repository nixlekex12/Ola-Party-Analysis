package net.ihago.money.api.gameuser;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TaskStage extends Enum<TaskStage> implements WireEnum {
    private static final /* synthetic */ TaskStage[] $VALUES = null;
    public static final ProtoAdapter<TaskStage> ADAPTER = null;
    public static final TaskStage UNRECOGNIZED = null;
    public static final TaskStage kStageMonthTask = null;
    public static final TaskStage kStageNone = null;
    public static final TaskStage kStagePlayEnd = null;
    public static final TaskStage kStageTryPlay = null;
    private final int value;

    static {
        TaskStage r0 = new TaskStage("kStageNone", 0, 0);
        kStageNone = r0;
        TaskStage r1 = new TaskStage("kStageTryPlay", 1, 1);
        kStageTryPlay = r1;
        TaskStage r3 = new TaskStage("kStageMonthTask", 2, 2);
        kStageMonthTask = r3;
        TaskStage r5 = new TaskStage("kStagePlayEnd", 3, 3);
        kStagePlayEnd = r5;
        TaskStage r7 = new TaskStage("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new TaskStage[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(TaskStage.class);
    }

    private TaskStage(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TaskStage fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kStagePlayEnd;
    L14:
        return kStageMonthTask;
    L16:
        return kStageTryPlay;
    L18:
        return kStageNone;
    }

    public static TaskStage valueOf(String r1) {
        return (TaskStage) Enum.valueOf(TaskStage.class, r1);
    }

    public static TaskStage[] values() {
        return (TaskStage[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
