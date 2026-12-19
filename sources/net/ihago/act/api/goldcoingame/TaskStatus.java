package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum TaskStatus extends Enum<TaskStatus> implements WireEnum {
    private static final /* synthetic */ TaskStatus[] $VALUES = null;
    public static final ProtoAdapter<TaskStatus> ADAPTER = null;
    public static final TaskStatus UNRECOGNIZED = null;
    public static final TaskStatus kStatusFail = null;
    public static final TaskStatus kStatusNotStart = null;
    public static final TaskStatus kStatusOK = null;
    public static final TaskStatus kStatusStart = null;
    private final int value;

    static {
        TaskStatus r0 = new TaskStatus("kStatusNotStart", 0, 0);
        kStatusNotStart = r0;
        TaskStatus r1 = new TaskStatus("kStatusStart", 1, 1);
        kStatusStart = r1;
        TaskStatus r3 = new TaskStatus("kStatusOK", 2, 2);
        kStatusOK = r3;
        TaskStatus r5 = new TaskStatus("kStatusFail", 3, 3);
        kStatusFail = r5;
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
        return kStatusFail;
    L14:
        return kStatusOK;
    L16:
        return kStatusStart;
    L18:
        return kStatusNotStart;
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
