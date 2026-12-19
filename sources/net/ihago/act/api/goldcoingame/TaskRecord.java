package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TaskRecord extends AndroidMessage<TaskRecord, Builder> {
    public static final ProtoAdapter<TaskRecord> ADAPTER = null;
    public static final Parcelable.Creator<TaskRecord> CREATOR = null;
    public static final String DEFAULT_DATA_URL = "";
    public static final Long DEFAULT_END_TIME = null;
    public static final String DEFAULT_MESSAGE = "";
    public static final Long DEFAULT_OPERATE_UID = null;
    public static final String DEFAULT_OPERATE_USERNAME = "";
    public static final Long DEFAULT_START_TIME = null;
    public static final TaskStatus DEFAULT_STATUS = null;
    public static final Long DEFAULT_TASK_ID = null;
    public static final TaskType DEFAULT_TYPE = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _status_value;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String data_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long operate_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String operate_username;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long start_time;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.TaskStatus#ADAPTER", tag = 6)
    public final TaskStatus status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long task_id;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.TaskType#ADAPTER", tag = 2)
    public final TaskType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long update_time;

    public static final class Builder extends Message.Builder<TaskRecord, Builder> {
        private int _status_value;
        private int _type_value;
        public String data_url;
        public long end_time;
        public String message;
        public long operate_uid;
        public String operate_username;
        public long start_time;
        public TaskStatus status;
        public long task_id;
        public TaskType type;
        public long update_time;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TaskRecord build() {
            return new TaskRecord(Long.valueOf(this.task_id), this.type, this._type_value, Long.valueOf(this.start_time), Long.valueOf(this.end_time), this.data_url, this.status, this._status_value, this.message, this.operate_username, Long.valueOf(this.operate_uid), Long.valueOf(this.update_time), super.buildUnknownFields());
        }

        public Builder data_url(String r1) {
            this.data_url = r1;
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder message(String r1) {
            this.message = r1;
            return this;
        }

        public Builder operate_uid(Long r3) {
            this.operate_uid = r3.longValue();
            return this;
        }

        public Builder operate_username(String r1) {
            this.operate_username = r1;
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder status(TaskStatus r2) {
            this.status = r2;
            if (r2 == TaskStatus.UNRECOGNIZED) goto L5;
            this._status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder task_id(Long r3) {
            this.task_id = r3.longValue();
            return this;
        }

        public Builder type(TaskType r2) {
            this.type = r2;
            if (r2 == TaskType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TaskRecord> r0 = ProtoAdapter.newMessageAdapter(TaskRecord.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TASK_ID = 0L;
        DEFAULT_TYPE = TaskType.kExportLotto;
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_STATUS = TaskStatus.kStatusNotStart;
        DEFAULT_OPERATE_UID = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public TaskRecord(Long r15, TaskType r16, int r17, Long r18, Long r19, String r20, TaskStatus r21, int r22, String r23, String r24, Long r25, Long r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public TaskRecord(Long r2, TaskType r3, int r4, Long r5, Long r6, String r7, TaskStatus r8, int r9, String r10, String r11, Long r12, Long r13, ByteString r14) {
        super(ADAPTER, r14);
        this._type_value = DEFAULT_TYPE.getValue();
        DEFAULT_STATUS.getValue();
        this.task_id = r2;
        this.type = r3;
        this._type_value = r4;
        this.start_time = r5;
        this.end_time = r6;
        this.data_url = r7;
        this.status = r8;
        this._status_value = r9;
        this.message = r10;
        this.operate_username = r11;
        this.operate_uid = r12;
        this.update_time = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TaskRecord) == true) goto L8;
        return false;
    L8:
        TaskRecord r6 = (TaskRecord) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.task_id, r6.task_id) == false) goto L35;
        if (Internal.equals(this.type, r6.type) == false) goto L35;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L35;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L35;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L35;
        if (Internal.equals(this.data_url, r6.data_url) == false) goto L35;
        if (Internal.equals(this.status, r6.status) == false) goto L35;
        if (Internal.equals(Integer.valueOf(this._status_value), Integer.valueOf(r6._status_value)) == false) goto L35;
        if (Internal.equals(this.message, r6.message) == false) goto L35;
        if (Internal.equals(this.operate_username, r6.operate_username) == false) goto L35;
        if (Internal.equals(this.operate_uid, r6.operate_uid) == false) goto L35;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L35;
        return true;
    }

    public final int getStatusValue() {
        return this._status_value;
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
        Long r9 = this.start_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.end_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.data_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        TaskStatus r18 = this.status;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this._status_value) * 37;
        String r21 = this.message;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.operate_username;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.operate_uid;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.update_time;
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
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.data_url = this.data_url;
        r0.status = this.status;
        Builder.access$102(r0, this._status_value);
        r0.message = this.message;
        r0.operate_username = this.operate_username;
        r0.operate_uid = this.operate_uid.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
