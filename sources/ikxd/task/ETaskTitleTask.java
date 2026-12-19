package ikxd.task;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ETaskTitleTask extends Enum<ETaskTitleTask> implements WireEnum {
    private static final /* synthetic */ ETaskTitleTask[] $VALUES = null;
    public static final ProtoAdapter<ETaskTitleTask> ADAPTER = null;
    public static final ETaskTitleTask ETitleTaskAddFriend = null;
    public static final ETaskTitleTask ETitleTaskGameOver = null;
    public static final ETaskTitleTask ETitleTaskMedal = null;
    public static final ETaskTitleTask ETitleTaskNightCat = null;
    public static final ETaskTitleTask ETitleTaskRecvLike = null;
    public static final ETaskTitleTask ETitleTaskSendLike = null;
    public static final ETaskTitleTask ETitleTaskSendMsg = null;
    public static final ETaskTitleTask ETitleTaskSounded = null;
    public static final ETaskTitleTask ETitleTaskUnknown = null;
    public static final ETaskTitleTask ETitleTaskUseEmoji = null;
    public static final ETaskTitleTask UNRECOGNIZED = null;
    private final int value;

    static {
        ETaskTitleTask r0 = new ETaskTitleTask("ETitleTaskUnknown", 0, 0);
        ETitleTaskUnknown = r0;
        ETaskTitleTask r1 = new ETaskTitleTask("ETitleTaskGameOver", 1, 1);
        ETitleTaskGameOver = r1;
        ETaskTitleTask r3 = new ETaskTitleTask("ETitleTaskSendLike", 2, 2);
        ETitleTaskSendLike = r3;
        ETaskTitleTask r5 = new ETaskTitleTask("ETitleTaskRecvLike", 3, 3);
        ETitleTaskRecvLike = r5;
        ETaskTitleTask r7 = new ETaskTitleTask("ETitleTaskAddFriend", 4, 4);
        ETitleTaskAddFriend = r7;
        ETaskTitleTask r9 = new ETaskTitleTask("ETitleTaskSendMsg", 5, 5);
        ETitleTaskSendMsg = r9;
        ETaskTitleTask r11 = new ETaskTitleTask("ETitleTaskUseEmoji", 6, 6);
        ETitleTaskUseEmoji = r11;
        ETaskTitleTask r13 = new ETaskTitleTask("ETitleTaskSounded", 7, 7);
        ETitleTaskSounded = r13;
        ETaskTitleTask r15 = new ETaskTitleTask("ETitleTaskNightCat", 8, 8);
        ETitleTaskNightCat = r15;
        ETaskTitleTask r14 = new ETaskTitleTask("ETitleTaskMedal", 9, 9);
        ETitleTaskMedal = r14;
        ETaskTitleTask r12 = new ETaskTitleTask("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r12;
        $VALUES = new ETaskTitleTask[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(ETaskTitleTask.class);
    }

    private ETaskTitleTask(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ETaskTitleTask fromValue(int r0) {
        switch(r0) {
            case 0: goto L24;
            case 1: goto L22;
            case 2: goto L20;
            case 3: goto L18;
            case 4: goto L16;
            case 5: goto L14;
            case 6: goto L12;
            case 7: goto L10;
            case 8: goto L8;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return ETitleTaskMedal;
    L8:
        return ETitleTaskNightCat;
    L10:
        return ETitleTaskSounded;
    L12:
        return ETitleTaskUseEmoji;
    L14:
        return ETitleTaskSendMsg;
    L16:
        return ETitleTaskAddFriend;
    L18:
        return ETitleTaskRecvLike;
    L20:
        return ETitleTaskSendLike;
    L22:
        return ETitleTaskGameOver;
    L24:
        return ETitleTaskUnknown;
    }

    public static ETaskTitleTask valueOf(String r1) {
        return (ETaskTitleTask) Enum.valueOf(ETaskTitleTask.class, r1);
    }

    public static ETaskTitleTask[] values() {
        return (ETaskTitleTask[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
