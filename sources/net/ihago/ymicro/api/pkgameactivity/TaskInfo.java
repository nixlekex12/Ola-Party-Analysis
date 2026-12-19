package net.ihago.ymicro.api.pkgameactivity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TaskInfo extends AndroidMessage<TaskInfo, Builder> {
    public static final ProtoAdapter<TaskInfo> ADAPTER = null;
    public static final Parcelable.Creator<TaskInfo> CREATOR = null;
    public static final String DEFAULT_CONTENT = "";
    public static final Long DEFAULT_CURRENT_TASK_DONE = null;
    public static final Long DEFAULT_CURRENT_TASK_TARGET = null;
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_STATUS = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long current_task_done;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long current_task_target;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 11)
    public final Reward reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    public static final class Builder extends Message.Builder<TaskInfo, Builder> {
        public String content;
        public long current_task_done;
        public long current_task_target;
        public String icon;
        public String name;
        public Reward reward;
        public int status;
        public int type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TaskInfo build() {
            return new TaskInfo(Integer.valueOf(this.type), this.name, Integer.valueOf(this.status), this.icon, this.content, Long.valueOf(this.current_task_target), Long.valueOf(this.current_task_done), this.reward, super.buildUnknownFields());
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder current_task_done(Long r3) {
            this.current_task_done = r3.longValue();
            return this;
        }

        public Builder current_task_target(Long r3) {
            this.current_task_target = r3.longValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TaskInfo> r0 = ProtoAdapter.newMessageAdapter(TaskInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_STATUS = 0;
        DEFAULT_CURRENT_TASK_TARGET = 0L;
        DEFAULT_CURRENT_TASK_DONE = 0L;
    }

    public TaskInfo(Integer r11, String r12, Integer r13, String r14, String r15, Long r16, Long r17, Reward r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public TaskInfo(Integer r2, String r3, Integer r4, String r5, String r6, Long r7, Long r8, Reward r9, ByteString r10) {
        super(ADAPTER, r10);
        this.type = r2;
        this.name = r3;
        this.status = r4;
        this.icon = r5;
        this.content = r6;
        this.current_task_target = r7;
        this.current_task_done = r8;
        this.reward = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TaskInfo) == true) goto L8;
        return false;
    L8:
        TaskInfo r6 = (TaskInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L27;
        if (Internal.equals(this.name, r6.name) == false) goto L27;
        if (Internal.equals(this.status, r6.status) == false) goto L27;
        if (Internal.equals(this.icon, r6.icon) == false) goto L27;
        if (Internal.equals(this.content, r6.content) == false) goto L27;
        if (Internal.equals(this.current_task_target, r6.current_task_target) == false) goto L27;
        if (Internal.equals(this.current_task_done, r6.current_task_done) == false) goto L27;
        if (Internal.equals(this.reward, r6.reward) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.content;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.current_task_target;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.current_task_done;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Reward r24 = this.reward;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type.intValue();
        r0.name = this.name;
        r0.status = this.status.intValue();
        r0.icon = this.icon;
        r0.content = this.content;
        r0.current_task_target = this.current_task_target.longValue();
        r0.current_task_done = this.current_task_done.longValue();
        r0.reward = this.reward;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
