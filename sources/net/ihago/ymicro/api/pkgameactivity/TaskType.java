package net.ihago.ymicro.api.pkgameactivity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TaskType extends Enum<TaskType> implements WireEnum {
    private static final /* synthetic */ TaskType[] $VALUES = null;
    public static final ProtoAdapter<TaskType> ADAPTER = null;
    public static final TaskType ETT_DAILY_ADVERTISING_FOR_COIN = null;
    public static final TaskType ETT_DAILY_ADVERTISING_FOR_PROP = null;
    public static final TaskType ETT_DAILY_ADVERTISING_FOR_PROP2 = null;
    public static final TaskType ETT_DAILY_SHARE = null;
    public static final TaskType ETT_DAILY_SIGN_IN = null;
    public static final TaskType ETT_DROP_FOR_GAME_RESULT = null;
    public static final TaskType ETT_GAME_COUNT = null;
    public static final TaskType ETT_GLOBAL_TASK = null;
    public static final TaskType ETT_INIT_REWARD = null;
    public static final TaskType ETT_INTEGRAL = null;
    public static final TaskType ETT_INVITE_NEW_USERS = null;
    public static final TaskType ETT_NEW_Dan = null;
    public static final TaskType ETT_NONE = null;
    public static final TaskType ETT_STAY_HOMEPAGE = null;
    public static final TaskType ETT_WIN_COUNT = null;
    public static final TaskType UNRECOGNIZED = null;
    private final int value;

    static {
        TaskType r0 = new TaskType("ETT_NONE", 0, 0);
        ETT_NONE = r0;
        TaskType r1 = new TaskType("ETT_DAILY_SIGN_IN", 1, 1);
        ETT_DAILY_SIGN_IN = r1;
        TaskType r3 = new TaskType("ETT_DAILY_ADVERTISING_FOR_COIN", 2, 2);
        ETT_DAILY_ADVERTISING_FOR_COIN = r3;
        TaskType r5 = new TaskType("ETT_DAILY_ADVERTISING_FOR_PROP", 3, 3);
        ETT_DAILY_ADVERTISING_FOR_PROP = r5;
        TaskType r7 = new TaskType("ETT_DAILY_ADVERTISING_FOR_PROP2", 4, 4);
        ETT_DAILY_ADVERTISING_FOR_PROP2 = r7;
        TaskType r9 = new TaskType("ETT_DAILY_SHARE", 5, 5);
        ETT_DAILY_SHARE = r9;
        TaskType r11 = new TaskType("ETT_GAME_COUNT", 6, 6);
        ETT_GAME_COUNT = r11;
        TaskType r13 = new TaskType("ETT_WIN_COUNT", 7, 7);
        ETT_WIN_COUNT = r13;
        TaskType r15 = new TaskType("ETT_INVITE_NEW_USERS", 8, 8);
        ETT_INVITE_NEW_USERS = r15;
        TaskType r14 = new TaskType("ETT_NEW_Dan", 9, 9);
        ETT_NEW_Dan = r14;
        TaskType r12 = new TaskType("ETT_STAY_HOMEPAGE", 10, 10);
        ETT_STAY_HOMEPAGE = r12;
        TaskType r10 = new TaskType("ETT_INTEGRAL", 11, 11);
        ETT_INTEGRAL = r10;
        TaskType r8 = new TaskType("ETT_INIT_REWARD", 12, 12);
        ETT_INIT_REWARD = r8;
        TaskType r6 = new TaskType("ETT_DROP_FOR_GAME_RESULT", 13, 99);
        ETT_DROP_FOR_GAME_RESULT = r6;
        TaskType r4 = new TaskType("ETT_GLOBAL_TASK", 14, 100);
        ETT_GLOBAL_TASK = r4;
        TaskType r16 = new TaskType("UNRECOGNIZED", 15, -1);
        UNRECOGNIZED = r16;
        $VALUES = new TaskType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r16};
        ADAPTER = ProtoAdapter.newEnumAdapter(TaskType.class);
    }

    private TaskType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TaskType fromValue(int r1) {
        if (r1 == 99) goto L38;
        if (r1 == 100) goto L36;
        switch(r1) {
            case 0: goto L34;
            case 1: goto L32;
            case 2: goto L30;
            case 3: goto L28;
            case 4: goto L26;
            case 5: goto L24;
            case 6: goto L22;
            case 7: goto L20;
            case 8: goto L18;
            case 9: goto L16;
            case 10: goto L14;
            case 11: goto L12;
            case 12: goto L10;
            default: goto L8;
        };
    L8:
        return UNRECOGNIZED;
    L10:
        return ETT_INIT_REWARD;
    L12:
        return ETT_INTEGRAL;
    L14:
        return ETT_STAY_HOMEPAGE;
    L16:
        return ETT_NEW_Dan;
    L18:
        return ETT_INVITE_NEW_USERS;
    L20:
        return ETT_WIN_COUNT;
    L22:
        return ETT_GAME_COUNT;
    L24:
        return ETT_DAILY_SHARE;
    L26:
        return ETT_DAILY_ADVERTISING_FOR_PROP2;
    L28:
        return ETT_DAILY_ADVERTISING_FOR_PROP;
    L30:
        return ETT_DAILY_ADVERTISING_FOR_COIN;
    L32:
        return ETT_DAILY_SIGN_IN;
    L34:
        return ETT_NONE;
    L36:
        return ETT_GLOBAL_TASK;
    L38:
        return ETT_DROP_FOR_GAME_RESULT;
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
