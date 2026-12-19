package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum TaskType extends Enum<TaskType> implements WireEnum {
    private static final /* synthetic */ TaskType[] $VALUES = null;
    public static final ProtoAdapter<TaskType> ADAPTER = null;
    public static final TaskType UNRECOGNIZED = null;
    public static final TaskType kExportExchange = null;
    public static final TaskType kExportLotto = null;
    public static final TaskType kExportTreasure = null;
    public static final TaskType kSetExchange = null;
    public static final TaskType kSetLotto = null;
    public static final TaskType kSetTreasure = null;
    private final int value;

    static {
        TaskType r0 = new TaskType("kExportLotto", 0, 0);
        kExportLotto = r0;
        TaskType r1 = new TaskType("kSetLotto", 1, 1);
        kSetLotto = r1;
        TaskType r3 = new TaskType("kExportTreasure", 2, 2);
        kExportTreasure = r3;
        TaskType r5 = new TaskType("kSetTreasure", 3, 3);
        kSetTreasure = r5;
        TaskType r7 = new TaskType("kExportExchange", 4, 4);
        kExportExchange = r7;
        TaskType r9 = new TaskType("kSetExchange", 5, 5);
        kSetExchange = r9;
        TaskType r11 = new TaskType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new TaskType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(TaskType.class);
    }

    private TaskType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TaskType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return kSetExchange;
    L18:
        return kExportExchange;
    L20:
        return kSetTreasure;
    L22:
        return kExportTreasure;
    L24:
        return kSetLotto;
    L26:
        return kExportLotto;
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
