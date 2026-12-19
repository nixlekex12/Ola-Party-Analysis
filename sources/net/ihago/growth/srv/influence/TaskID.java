package net.ihago.growth.srv.influence;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TaskID extends Enum<TaskID> implements WireEnum {
    private static final /* synthetic */ TaskID[] $VALUES = null;
    public static final ProtoAdapter<TaskID> ADAPTER = null;
    public static final TaskID TaskID_3D_GiftCnt = null;
    public static final TaskID TaskID_3D_Month_Decr = null;
    public static final TaskID TaskID_Activity_Creat = null;
    public static final TaskID TaskID_Activity_Month_Decr = null;
    public static final TaskID TaskID_Activity_OnMic = null;
    public static final TaskID TaskID_Game_Month_Decr = null;
    public static final TaskID TaskID_Game_PlayTime = null;
    public static final TaskID TaskID_Game_Share = null;
    public static final TaskID TaskID_KTV_Month_Decr = null;
    public static final TaskID TaskID_KTV_SingTime = null;
    public static final TaskID TaskID_Manual_Add_Sub = null;
    public static final TaskID TaskID_None = null;
    public static final TaskID TaskID_Talk_MicTime = null;
    public static final TaskID TaskID_Talk_Month_Decr = null;
    public static final TaskID TaskID_Talk_PublicScreen = null;
    public static final TaskID UNRECOGNIZED = null;
    private final int value;

    static {
        TaskID r0 = new TaskID("TaskID_None", 0, 0);
        TaskID_None = r0;
        TaskID r1 = new TaskID("TaskID_Game_Share", 1, 2);
        TaskID_Game_Share = r1;
        TaskID r3 = new TaskID("TaskID_Game_PlayTime", 2, 3);
        TaskID_Game_PlayTime = r3;
        TaskID r6 = new TaskID("TaskID_Game_Month_Decr", 3, 49);
        TaskID_Game_Month_Decr = r6;
        TaskID r8 = new TaskID("TaskID_Talk_PublicScreen", 4, 51);
        TaskID_Talk_PublicScreen = r8;
        TaskID r9 = new TaskID("TaskID_Talk_MicTime", 5, 52);
        TaskID_Talk_MicTime = r9;
        TaskID r11 = new TaskID("TaskID_Talk_Month_Decr", 6, 99);
        TaskID_Talk_Month_Decr = r11;
        TaskID r13 = new TaskID("TaskID_KTV_SingTime", 7, 101);
        TaskID_KTV_SingTime = r13;
        TaskID r12 = new TaskID("TaskID_KTV_Month_Decr", 8, 149);
        TaskID_KTV_Month_Decr = r12;
        TaskID r10 = new TaskID("TaskID_3D_GiftCnt", 9, 151);
        TaskID_3D_GiftCnt = r10;
        TaskID r7 = new TaskID("TaskID_3D_Month_Decr", 10, 199);
        TaskID_3D_Month_Decr = r7;
        TaskID r5 = new TaskID("TaskID_Activity_Creat", 11, 201);
        TaskID_Activity_Creat = r5;
        TaskID r4 = new TaskID("TaskID_Activity_OnMic", 12, 202);
        TaskID_Activity_OnMic = r4;
        TaskID r2 = new TaskID("TaskID_Activity_Month_Decr", 13, 249);
        TaskID_Activity_Month_Decr = r2;
        TaskID r14 = new TaskID("TaskID_Manual_Add_Sub", 14, 20000);
        TaskID_Manual_Add_Sub = r14;
        TaskID r15 = new TaskID("UNRECOGNIZED", 15, -1);
        UNRECOGNIZED = r15;
        $VALUES = new TaskID[]{r0, r1, r3, r6, r8, r9, r11, r13, r12, r10, r7, r5, r4, r2, r14, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(TaskID.class);
    }

    private TaskID(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TaskID fromValue(int r1) {
        if (r1 == 0) goto L62;
        if (r1 == 49) goto L60;
        if (r1 == 99) goto L58;
        if (r1 == 101) goto L56;
        if (r1 == 149) goto L54;
        if (r1 == 151) goto L52;
        if (r1 == 199) goto L50;
        if (r1 == 249) goto L48;
        if (r1 == 20000) goto L46;
        if (r1 == 2) goto L44;
        if (r1 == 3) goto L42;
        if (r1 == 51) goto L40;
        if (r1 == 52) goto L38;
        if (r1 == 201) goto L36;
        if (r1 == 202) goto L34;
        return UNRECOGNIZED;
    L34:
        return TaskID_Activity_OnMic;
    L36:
        return TaskID_Activity_Creat;
    L38:
        return TaskID_Talk_MicTime;
    L40:
        return TaskID_Talk_PublicScreen;
    L42:
        return TaskID_Game_PlayTime;
    L44:
        return TaskID_Game_Share;
    L46:
        return TaskID_Manual_Add_Sub;
    L48:
        return TaskID_Activity_Month_Decr;
    L50:
        return TaskID_3D_Month_Decr;
    L52:
        return TaskID_3D_GiftCnt;
    L54:
        return TaskID_KTV_Month_Decr;
    L56:
        return TaskID_KTV_SingTime;
    L58:
        return TaskID_Talk_Month_Decr;
    L60:
        return TaskID_Game_Month_Decr;
    L62:
        return TaskID_None;
    }

    public static TaskID valueOf(String r1) {
        return (TaskID) Enum.valueOf(TaskID.class, r1);
    }

    public static TaskID[] values() {
        return (TaskID[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
