package net.ihago.ymicro.api.pkgameactivity;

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
public final class GetUserTasksRes extends AndroidMessage<GetUserTasksRes, Builder> {
    public static final ProtoAdapter<GetUserTasksRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserTasksRes> CREATOR = null;
    public static final Integer DEFAULT_GLOBAL_TASK_ALL_COUNT = null;
    public static final Integer DEFAULT_GOLBAL_TASK_FINISHED_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer global_task_all_count;

    @WireField(adapter = "net.ihago.ymicro.api.pkgameactivity.GlobalTaskReward#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<GlobalTaskReward> global_task_rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer golbal_task_finished_count;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.ymicro.api.pkgameactivity.TaskInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<TaskInfo> tasks;

    public static final class Builder extends Message.Builder<GetUserTasksRes, Builder> {
        public int global_task_all_count;
        public List<GlobalTaskReward> global_task_rewards;
        public int golbal_task_finished_count;
        public Result result;
        public List<TaskInfo> tasks;

        public Builder() {
            this.tasks = Internal.newMutableList();
            this.global_task_rewards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserTasksRes build() {
            return new GetUserTasksRes(this.result, this.tasks, Integer.valueOf(this.global_task_all_count), Integer.valueOf(this.golbal_task_finished_count), this.global_task_rewards, super.buildUnknownFields());
        }

        public Builder global_task_all_count(Integer r1) {
            this.global_task_all_count = r1.intValue();
            return this;
        }

        public Builder global_task_rewards(List<GlobalTaskReward> r1) {
            Internal.checkElementsNotNull(r1);
            this.global_task_rewards = r1;
            return this;
        }

        public Builder golbal_task_finished_count(Integer r1) {
            this.golbal_task_finished_count = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tasks(List<TaskInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.tasks = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserTasksRes> r0 = ProtoAdapter.newMessageAdapter(GetUserTasksRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GLOBAL_TASK_ALL_COUNT = 0;
        DEFAULT_GOLBAL_TASK_FINISHED_COUNT = 0;
    }

    public GetUserTasksRes(Result r8, List<TaskInfo> r9, Integer r10, Integer r11, List<GlobalTaskReward> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetUserTasksRes(Result r2, List<TaskInfo> r3, Integer r4, Integer r5, List<GlobalTaskReward> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.tasks = Internal.immutableCopyOf("tasks", r3);
        this.global_task_all_count = r4;
        this.golbal_task_finished_count = r5;
        this.global_task_rewards = Internal.immutableCopyOf("global_task_rewards", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserTasksRes) == true) goto L8;
        return false;
    L8:
        GetUserTasksRes r6 = (GetUserTasksRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (this.tasks.equals(r6.tasks) == false) goto L21;
        if (Internal.equals(this.global_task_all_count, r6.global_task_all_count) == false) goto L21;
        if (Internal.equals(this.golbal_task_finished_count, r6.golbal_task_finished_count) == false) goto L21;
        if (this.global_task_rewards.equals(r6.global_task_rewards) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.tasks.hashCode()) * 37;
        Integer r6 = this.global_task_all_count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.golbal_task_finished_count;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.global_task_rewards.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.global_task_all_count = this.global_task_all_count.intValue();
        r0.golbal_task_finished_count = this.golbal_task_finished_count.intValue();
        r0.global_task_rewards = Internal.copyOf(this.global_task_rewards);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
