package net.ihago.money.api.paylevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserProtectInfo extends AndroidMessage<UserProtectInfo, Builder> {
    public static final ProtoAdapter<UserProtectInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserProtectInfo> CREATOR = null;
    public static final Long DEFAULT_BEGIN_TIME = null;
    public static final Long DEFAULT_END_TIME = null;
    public static final TaskStatus DEFAULT_TASK_STATUS = null;
    public static final Long DEFAULT_USER_PROTECT_EXP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _task_status_value;

    @WireField(adapter = "net.ihago.money.api.paylevel.ProtectBaseInfo#ADAPTER", tag = 1)
    public final ProtectBaseInfo base_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long begin_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long end_time;

    @WireField(adapter = "net.ihago.money.api.paylevel.TaskStatus#ADAPTER", tag = 5)
    public final TaskStatus task_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long user_protect_exp;

    public static final class Builder extends Message.Builder<UserProtectInfo, Builder> {
        private int _task_status_value;
        public ProtectBaseInfo base_info;
        public long begin_time;
        public long end_time;
        public TaskStatus task_status;
        public long user_protect_exp;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._task_status_value = r1;
            return r1;
        }

        public Builder base_info(ProtectBaseInfo r1) {
            this.base_info = r1;
            return this;
        }

        public Builder begin_time(Long r3) {
            this.begin_time = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserProtectInfo build() {
            return new UserProtectInfo(this.base_info, Long.valueOf(this.user_protect_exp), Long.valueOf(this.begin_time), Long.valueOf(this.end_time), this.task_status, this._task_status_value, super.buildUnknownFields());
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder task_status(TaskStatus r2) {
            this.task_status = r2;
            if (r2 == TaskStatus.UNRECOGNIZED) goto L5;
            this._task_status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder user_protect_exp(Long r3) {
            this.user_protect_exp = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserProtectInfo> r0 = ProtoAdapter.newMessageAdapter(UserProtectInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_USER_PROTECT_EXP = 0L;
        DEFAULT_BEGIN_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_TASK_STATUS = TaskStatus.TaskStatusNode;
    }

    public UserProtectInfo(ProtectBaseInfo r9, Long r10, Long r11, Long r12, TaskStatus r13, int r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public UserProtectInfo(ProtectBaseInfo r2, Long r3, Long r4, Long r5, TaskStatus r6, int r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_TASK_STATUS.getValue();
        this.base_info = r2;
        this.user_protect_exp = r3;
        this.begin_time = r4;
        this.end_time = r5;
        this.task_status = r6;
        this._task_status_value = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserProtectInfo) == true) goto L8;
        return false;
    L8:
        UserProtectInfo r6 = (UserProtectInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.base_info, r6.base_info) == false) goto L23;
        if (Internal.equals(this.user_protect_exp, r6.user_protect_exp) == false) goto L23;
        if (Internal.equals(this.begin_time, r6.begin_time) == false) goto L23;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L23;
        if (Internal.equals(this.task_status, r6.task_status) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._task_status_value), Integer.valueOf(r6._task_status_value)) == false) goto L23;
        return true;
    }

    public final int getTask_statusValue() {
        return this._task_status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        ProtectBaseInfo r2 = this.base_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.user_protect_exp;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.begin_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.end_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        TaskStatus r15 = this.task_status;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this._task_status_value;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.base_info = this.base_info;
        r0.user_protect_exp = this.user_protect_exp.longValue();
        r0.begin_time = this.begin_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.task_status = this.task_status;
        Builder.access$002(r0, this._task_status_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
