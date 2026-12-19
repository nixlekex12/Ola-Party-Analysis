package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTasksRsp extends AndroidMessage<GetTasksRsp, Builder> {
    public static final ProtoAdapter<GetTasksRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetTasksRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.family.GetTasksRsp$Task#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Task> tasks;

    public static final class Builder extends Message.Builder<GetTasksRsp, Builder> {
        public Result result;
        public List<Task> tasks;

        public Builder() {
            this.tasks = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTasksRsp build() {
            return new GetTasksRsp(this.result, this.tasks, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tasks(List<Task> r1) {
            Internal.checkElementsNotNull(r1);
            this.tasks = r1;
            return this;
        }
    }

    public static final class Task extends AndroidMessage<Task, Builder> {
        public static final ProtoAdapter<Task> ADAPTER = null;
        public static final Parcelable.Creator<Task> CREATOR = null;
        public static final TasksChangeStatus DEFAULT_CHANGE_STATUS = null;
        public static final String DEFAULT_DESC = "";
        public static final Long DEFAULT_GOAL = null;
        public static final Integer DEFAULT_MEMBER_LV_REQUIRED = null;
        public static final Long DEFAULT_PROCESS = null;
        public static final Long DEFAULT_REWARD = null;
        public static final SubTaskType DEFAULT_SUB_TYPE = null;
        public static final Long DEFAULT_TASK_ID = null;
        public static final String DEFAULT_TITLE = "";
        public static final TaskType DEFAULT_TYPE = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;
        private int _change_status_value;
        private int _sub_type_value;
        private int _type_value;

        @WireField(adapter = "net.ihago.money.api.family.TasksChangeStatus#ADAPTER", tag = 7)
        public final TasksChangeStatus change_status;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
        public final String desc;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
        public final Long goal;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
        public final Integer member_lv_required;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
        public final Long process;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
        public final Long reward;

        @WireField(adapter = "net.ihago.money.api.family.SubTaskType#ADAPTER", tag = 9)
        public final SubTaskType sub_type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
        public final Long task_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
        public final String title;

        @WireField(adapter = "net.ihago.money.api.family.TaskType#ADAPTER", tag = 2)
        public final TaskType type;

        public static final class Builder extends Message.Builder<Task, Builder> {
            private int _change_status_value;
            private int _sub_type_value;
            private int _type_value;
            public TasksChangeStatus change_status;
            public String desc;
            public long goal;
            public int member_lv_required;
            public long process;
            public long reward;
            public SubTaskType sub_type;
            public long task_id;
            public String title;
            public TaskType type;

            public Builder() {
            }

            static /* synthetic */ int access$002(Builder r0, int r1) {
                r0._type_value = r1;
                return r1;
            }

            static /* synthetic */ int access$102(Builder r0, int r1) {
                r0._change_status_value = r1;
                return r1;
            }

            static /* synthetic */ int access$202(Builder r0, int r1) {
                r0._sub_type_value = r1;
                return r1;
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public Task build() {
                return new Task(Long.valueOf(this.task_id), this.type, this._type_value, this.desc, Long.valueOf(this.reward), Long.valueOf(this.goal), Long.valueOf(this.process), this.change_status, this._change_status_value, Integer.valueOf(this.member_lv_required), this.sub_type, this._sub_type_value, this.title, super.buildUnknownFields());
            }

            public Builder change_status(TasksChangeStatus r2) {
                this.change_status = r2;
                if (r2 == TasksChangeStatus.UNRECOGNIZED) goto L5;
                this._change_status_value = r2.getValue();
            L5:
                return this;
            }

            public Builder desc(String r1) {
                this.desc = r1;
                return this;
            }

            public Builder goal(Long r3) {
                this.goal = r3.longValue();
                return this;
            }

            public Builder member_lv_required(Integer r1) {
                this.member_lv_required = r1.intValue();
                return this;
            }

            public Builder process(Long r3) {
                this.process = r3.longValue();
                return this;
            }

            public Builder reward(Long r3) {
                this.reward = r3.longValue();
                return this;
            }

            public Builder sub_type(SubTaskType r2) {
                this.sub_type = r2;
                if (r2 == SubTaskType.UNRECOGNIZED) goto L5;
                this._sub_type_value = r2.getValue();
            L5:
                return this;
            }

            public Builder task_id(Long r3) {
                this.task_id = r3.longValue();
                return this;
            }

            public Builder title(String r1) {
                this.title = r1;
                return this;
            }

            public Builder type(TaskType r2) {
                this.type = r2;
                if (r2 == TaskType.UNRECOGNIZED) goto L5;
                this._type_value = r2.getValue();
            L5:
                return this;
            }
        }

        static {
            ProtoAdapter<Task> r0 = ProtoAdapter.newMessageAdapter(Task.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_TASK_ID = 0L;
            DEFAULT_TYPE = TaskType.DIAMOND_BUFF;
            DEFAULT_REWARD = 0L;
            DEFAULT_GOAL = 0L;
            DEFAULT_PROCESS = 0L;
            DEFAULT_CHANGE_STATUS = TasksChangeStatus.TCS_None;
            DEFAULT_MEMBER_LV_REQUIRED = 0;
            DEFAULT_SUB_TYPE = SubTaskType.Sycophant;
        }

        public Task(Long r16, TaskType r17, int r18, String r19, Long r20, Long r21, Long r22, TasksChangeStatus r23, int r24, Integer r25, SubTaskType r26, int r27, String r28) {
            this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
        }

        public Task(Long r2, TaskType r3, int r4, String r5, Long r6, Long r7, Long r8, TasksChangeStatus r9, int r10, Integer r11, SubTaskType r12, int r13, String r14, ByteString r15) {
            super(ADAPTER, r15);
            this._type_value = DEFAULT_TYPE.getValue();
            this._change_status_value = DEFAULT_CHANGE_STATUS.getValue();
            DEFAULT_SUB_TYPE.getValue();
            this.task_id = r2;
            this.type = r3;
            this._type_value = r4;
            this.desc = r5;
            this.reward = r6;
            this.goal = r7;
            this.process = r8;
            this.change_status = r9;
            this._change_status_value = r10;
            this.member_lv_required = r11;
            this.sub_type = r12;
            this._sub_type_value = r13;
            this.title = r14;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof Task) == true) goto L8;
            return false;
        L8:
            Task r6 = (Task) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L37:
            return false;
        L11:
            if (Internal.equals(this.task_id, r6.task_id) == false) goto L37;
            if (Internal.equals(this.type, r6.type) == false) goto L37;
            if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L37;
            if (Internal.equals(this.desc, r6.desc) == false) goto L37;
            if (Internal.equals(this.reward, r6.reward) == false) goto L37;
            if (Internal.equals(this.goal, r6.goal) == false) goto L37;
            if (Internal.equals(this.process, r6.process) == false) goto L37;
            if (Internal.equals(this.change_status, r6.change_status) == false) goto L37;
            if (Internal.equals(Integer.valueOf(this._change_status_value), Integer.valueOf(r6._change_status_value)) == false) goto L37;
            if (Internal.equals(this.member_lv_required, r6.member_lv_required) == false) goto L37;
            if (Internal.equals(this.sub_type, r6.sub_type) == false) goto L37;
            if (Internal.equals(Integer.valueOf(this._sub_type_value), Integer.valueOf(r6._sub_type_value)) == false) goto L37;
            if (Internal.equals(this.title, r6.title) == false) goto L37;
            return true;
        }

        public final int getChange_statusValue() {
            return this._change_status_value;
        }

        public final int getSub_typeValue() {
            return this._sub_type_value;
        }

        public final int getTypeValue() {
            return this._type_value;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L45;
            int r1 = unknownFields().hashCode() * 37;
            Long r2 = this.task_id;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            TaskType r6 = this.type;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (((r5 + r7) * 37) + this._type_value) * 37;
            String r9 = this.desc;
            if (r9 == null) goto L15;
            int r10 = r9.hashCode();
        L16:
            int r11 = (r8 + r10) * 37;
            Long r12 = this.reward;
            if (r12 == null) goto L19;
            int r13 = r12.hashCode();
        L20:
            int r14 = (r11 + r13) * 37;
            Long r15 = this.goal;
            if (r15 == null) goto L23;
            int r16 = r15.hashCode();
        L24:
            int r17 = (r14 + r16) * 37;
            Long r18 = this.process;
            if (r18 == null) goto L27;
            int r19 = r18.hashCode();
        L28:
            int r20 = (r17 + r19) * 37;
            TasksChangeStatus r21 = this.change_status;
            if (r21 == null) goto L31;
            int r22 = r21.hashCode();
        L32:
            int r23 = (((r20 + r22) * 37) + this._change_status_value) * 37;
            Integer r24 = this.member_lv_required;
            if (r24 == null) goto L35;
            int r25 = r24.hashCode();
        L36:
            int r26 = (r23 + r25) * 37;
            SubTaskType r27 = this.sub_type;
            if (r27 == null) goto L39;
            int r28 = r27.hashCode();
        L40:
            int r29 = (((r26 + r28) * 37) + this._sub_type_value) * 37;
            String r30 = this.title;
            if (r30 == null) goto L43;
            r3 = r30.hashCode();
        L43:
            int r31 = r29 + r3;
            this.hashCode = r31;
            return r31;
        L39:
            r28 = 0;
            goto L40
        L35:
            r25 = 0;
            goto L36
        L31:
            r22 = 0;
            goto L32
        L27:
            r19 = 0;
            goto L28
        L23:
            r16 = 0;
            goto L24
        L19:
            r13 = 0;
            goto L20
        L15:
            r10 = 0;
            goto L16
        L11:
            r7 = 0;
            goto L12
        L7:
            r4 = 0;
            goto L8
        L45:
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.task_id = this.task_id.longValue();
            r0.type = this.type;
            Builder.access$002(r0, this._type_value);
            r0.desc = this.desc;
            r0.reward = this.reward.longValue();
            r0.goal = this.goal.longValue();
            r0.process = this.process.longValue();
            r0.change_status = this.change_status;
            Builder.access$102(r0, this._change_status_value);
            r0.member_lv_required = this.member_lv_required.intValue();
            r0.sub_type = this.sub_type;
            Builder.access$202(r0, this._sub_type_value);
            r0.title = this.title;
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GetTasksRsp> r0 = ProtoAdapter.newMessageAdapter(GetTasksRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetTasksRsp(Result r2, List<Task> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetTasksRsp(Result r2, List<Task> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.tasks = Internal.immutableCopyOf("tasks", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTasksRsp) == true) goto L8;
        return false;
    L8:
        GetTasksRsp r6 = (GetTasksRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.tasks.equals(r6.tasks) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.tasks.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.tasks = Internal.copyOf(this.tasks);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
