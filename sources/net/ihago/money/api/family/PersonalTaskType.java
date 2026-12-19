package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PersonalTaskType extends Enum<PersonalTaskType> implements WireEnum {
    private static final /* synthetic */ PersonalTaskType[] $VALUES = null;
    public static final ProtoAdapter<PersonalTaskType> ADAPTER = null;
    public static final PersonalTaskType TASK_TYPE_CHANNEL_DURATION = null;
    public static final PersonalTaskType TASK_TYPE_GIFT = null;
    public static final PersonalTaskType TASK_TYPE_INVITE = null;
    public static final PersonalTaskType TASK_TYPE_JOIN_ACTIVITY = null;
    public static final PersonalTaskType TASK_TYPE_JOIN_CALL = null;
    public static final PersonalTaskType TASK_TYPE_MIC_DURATION = null;
    public static final PersonalTaskType TASK_TYPE_NONE = null;
    public static final PersonalTaskType TASK_TYPE_OPEN_ACTIVITY = null;
    public static final PersonalTaskType TASK_TYPE_SIGN_IN = null;
    public static final PersonalTaskType UNRECOGNIZED = null;
    private final int value;

    static {
        PersonalTaskType r0 = new PersonalTaskType("TASK_TYPE_NONE", 0, 0);
        TASK_TYPE_NONE = r0;
        PersonalTaskType r1 = new PersonalTaskType("TASK_TYPE_SIGN_IN", 1, 1);
        TASK_TYPE_SIGN_IN = r1;
        PersonalTaskType r3 = new PersonalTaskType("TASK_TYPE_CHANNEL_DURATION", 2, 2);
        TASK_TYPE_CHANNEL_DURATION = r3;
        PersonalTaskType r5 = new PersonalTaskType("TASK_TYPE_MIC_DURATION", 3, 3);
        TASK_TYPE_MIC_DURATION = r5;
        PersonalTaskType r7 = new PersonalTaskType("TASK_TYPE_OPEN_ACTIVITY", 4, 4);
        TASK_TYPE_OPEN_ACTIVITY = r7;
        PersonalTaskType r9 = new PersonalTaskType("TASK_TYPE_JOIN_ACTIVITY", 5, 5);
        TASK_TYPE_JOIN_ACTIVITY = r9;
        PersonalTaskType r11 = new PersonalTaskType("TASK_TYPE_INVITE", 6, 6);
        TASK_TYPE_INVITE = r11;
        PersonalTaskType r13 = new PersonalTaskType("TASK_TYPE_JOIN_CALL", 7, 7);
        TASK_TYPE_JOIN_CALL = r13;
        PersonalTaskType r15 = new PersonalTaskType("TASK_TYPE_GIFT", 8, 8);
        TASK_TYPE_GIFT = r15;
        PersonalTaskType r14 = new PersonalTaskType("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r14;
        $VALUES = new PersonalTaskType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(PersonalTaskType.class);
    }

    private PersonalTaskType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PersonalTaskType fromValue(int r0) {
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
        return TASK_TYPE_GIFT;
    L8:
        return TASK_TYPE_JOIN_CALL;
    L10:
        return TASK_TYPE_INVITE;
    L12:
        return TASK_TYPE_JOIN_ACTIVITY;
    L14:
        return TASK_TYPE_OPEN_ACTIVITY;
    L16:
        return TASK_TYPE_MIC_DURATION;
    L18:
        return TASK_TYPE_CHANNEL_DURATION;
    L20:
        return TASK_TYPE_SIGN_IN;
    L22:
        return TASK_TYPE_NONE;
    }

    public static PersonalTaskType valueOf(String r1) {
        return (PersonalTaskType) Enum.valueOf(PersonalTaskType.class, r1);
    }

    public static PersonalTaskType[] values() {
        return (PersonalTaskType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
