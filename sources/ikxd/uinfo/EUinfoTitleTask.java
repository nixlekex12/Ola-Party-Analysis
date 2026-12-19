package ikxd.uinfo;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EUinfoTitleTask extends Enum<EUinfoTitleTask> implements WireEnum {
    private static final /* synthetic */ EUinfoTitleTask[] $VALUES = null;
    public static final ProtoAdapter<EUinfoTitleTask> ADAPTER = null;
    public static final EUinfoTitleTask ETitleTaskAddFriend = null;
    public static final EUinfoTitleTask ETitleTaskGameOver = null;
    public static final EUinfoTitleTask ETitleTaskNightCat = null;
    public static final EUinfoTitleTask ETitleTaskRecvLike = null;
    public static final EUinfoTitleTask ETitleTaskSendLike = null;
    public static final EUinfoTitleTask ETitleTaskSendMsg = null;
    public static final EUinfoTitleTask ETitleTaskSounded = null;
    public static final EUinfoTitleTask ETitleTaskUnknown = null;
    public static final EUinfoTitleTask ETitleTaskUseEmoji = null;
    public static final EUinfoTitleTask UNRECOGNIZED = null;
    private final int value;

    static {
        EUinfoTitleTask r0 = new EUinfoTitleTask("ETitleTaskUnknown", 0, 0);
        ETitleTaskUnknown = r0;
        EUinfoTitleTask r1 = new EUinfoTitleTask("ETitleTaskGameOver", 1, 1);
        ETitleTaskGameOver = r1;
        EUinfoTitleTask r3 = new EUinfoTitleTask("ETitleTaskSendLike", 2, 2);
        ETitleTaskSendLike = r3;
        EUinfoTitleTask r5 = new EUinfoTitleTask("ETitleTaskRecvLike", 3, 3);
        ETitleTaskRecvLike = r5;
        EUinfoTitleTask r7 = new EUinfoTitleTask("ETitleTaskAddFriend", 4, 4);
        ETitleTaskAddFriend = r7;
        EUinfoTitleTask r9 = new EUinfoTitleTask("ETitleTaskSendMsg", 5, 5);
        ETitleTaskSendMsg = r9;
        EUinfoTitleTask r11 = new EUinfoTitleTask("ETitleTaskUseEmoji", 6, 6);
        ETitleTaskUseEmoji = r11;
        EUinfoTitleTask r13 = new EUinfoTitleTask("ETitleTaskSounded", 7, 7);
        ETitleTaskSounded = r13;
        EUinfoTitleTask r15 = new EUinfoTitleTask("ETitleTaskNightCat", 8, 8);
        ETitleTaskNightCat = r15;
        EUinfoTitleTask r14 = new EUinfoTitleTask("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r14;
        $VALUES = new EUinfoTitleTask[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(EUinfoTitleTask.class);
    }

    private EUinfoTitleTask(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EUinfoTitleTask fromValue(int r0) {
        switch(r0) {
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return ETitleTaskNightCat;
    L8:
        return ETitleTaskSounded;
    L10:
        return ETitleTaskUseEmoji;
    L12:
        return ETitleTaskSendMsg;
    L14:
        return ETitleTaskAddFriend;
    L16:
        return ETitleTaskRecvLike;
    L18:
        return ETitleTaskSendLike;
    L20:
        return ETitleTaskGameOver;
    L22:
        return ETitleTaskUnknown;
    }

    public static EUinfoTitleTask valueOf(String r1) {
        return (EUinfoTitleTask) Enum.valueOf(EUinfoTitleTask.class, r1);
    }

    public static EUinfoTitleTask[] values() {
        return (EUinfoTitleTask[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
