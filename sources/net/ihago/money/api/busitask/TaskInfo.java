package net.ihago.money.api.busitask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TaskInfo extends AndroidMessage<TaskInfo, Builder> {
    public static final ProtoAdapter<TaskInfo> ADAPTER = null;
    public static final Parcelable.Creator<TaskInfo> CREATOR = null;
    public static final Integer DEFAULT_CUR_LV = null;
    public static final Long DEFAULT_CUR_PROGRESS = null;
    public static final Boolean DEFAULT_DOUBLE_FLAG = null;
    public static final Boolean DEFAULT_ENDLESS = null;
    public static final Integer DEFAULT_ENDLESS_CNT = null;
    public static final String DEFAULT_ENTER_ICON = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final Long DEFAULT_LV_MAX = null;
    public static final Integer DEFAULT_TASK_STATUS = null;
    public static final String DEFAULT_TIPS = "";
    public static final Long DEFAULT_TOTAL_VAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer cur_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cur_progress;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean double_flag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean endless;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer endless_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String enter_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long lv_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer task_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String tips;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long total_val;

    public static final class Builder extends Message.Builder<TaskInfo, Builder> {
        public int cur_lv;
        public long cur_progress;
        public boolean double_flag;
        public boolean endless;
        public int endless_cnt;
        public String enter_icon;
        public String jump_url;
        public long lv_max;
        public int task_status;
        public String tips;
        public long total_val;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TaskInfo build() {
            return new TaskInfo(Long.valueOf(this.total_val), Long.valueOf(this.cur_progress), Integer.valueOf(this.cur_lv), Integer.valueOf(this.task_status), Boolean.valueOf(this.endless), Integer.valueOf(this.endless_cnt), this.enter_icon, Boolean.valueOf(this.double_flag), Long.valueOf(this.lv_max), this.tips, this.jump_url, super.buildUnknownFields());
        }

        public Builder cur_lv(Integer r1) {
            this.cur_lv = r1.intValue();
            return this;
        }

        public Builder cur_progress(Long r3) {
            this.cur_progress = r3.longValue();
            return this;
        }

        public Builder double_flag(Boolean r1) {
            this.double_flag = r1.booleanValue();
            return this;
        }

        public Builder endless(Boolean r1) {
            this.endless = r1.booleanValue();
            return this;
        }

        public Builder endless_cnt(Integer r1) {
            this.endless_cnt = r1.intValue();
            return this;
        }

        public Builder enter_icon(String r1) {
            this.enter_icon = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder lv_max(Long r3) {
            this.lv_max = r3.longValue();
            return this;
        }

        public Builder task_status(Integer r1) {
            this.task_status = r1.intValue();
            return this;
        }

        public Builder tips(String r1) {
            this.tips = r1;
            return this;
        }

        public Builder total_val(Long r3) {
            this.total_val = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TaskInfo> r0 = ProtoAdapter.newMessageAdapter(TaskInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL_VAL = 0L;
        DEFAULT_CUR_PROGRESS = 0L;
        DEFAULT_CUR_LV = 0;
        DEFAULT_TASK_STATUS = 0;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_ENDLESS = r2;
        DEFAULT_ENDLESS_CNT = 0;
        DEFAULT_DOUBLE_FLAG = r2;
        DEFAULT_LV_MAX = 0L;
    }

    public TaskInfo(Long r14, Long r15, Integer r16, Integer r17, Boolean r18, Integer r19, String r20, Boolean r21, Long r22, String r23, String r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public TaskInfo(Long r2, Long r3, Integer r4, Integer r5, Boolean r6, Integer r7, String r8, Boolean r9, Long r10, String r11, String r12, ByteString r13) {
        super(ADAPTER, r13);
        this.total_val = r2;
        this.cur_progress = r3;
        this.cur_lv = r4;
        this.task_status = r5;
        this.endless = r6;
        this.endless_cnt = r7;
        this.enter_icon = r8;
        this.double_flag = r9;
        this.lv_max = r10;
        this.tips = r11;
        this.jump_url = r12;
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
    L33:
        return false;
    L11:
        if (Internal.equals(this.total_val, r6.total_val) == false) goto L33;
        if (Internal.equals(this.cur_progress, r6.cur_progress) == false) goto L33;
        if (Internal.equals(this.cur_lv, r6.cur_lv) == false) goto L33;
        if (Internal.equals(this.task_status, r6.task_status) == false) goto L33;
        if (Internal.equals(this.endless, r6.endless) == false) goto L33;
        if (Internal.equals(this.endless_cnt, r6.endless_cnt) == false) goto L33;
        if (Internal.equals(this.enter_icon, r6.enter_icon) == false) goto L33;
        if (Internal.equals(this.double_flag, r6.double_flag) == false) goto L33;
        if (Internal.equals(this.lv_max, r6.lv_max) == false) goto L33;
        if (Internal.equals(this.tips, r6.tips) == false) goto L33;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.total_val;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.cur_progress;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.cur_lv;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.task_status;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.endless;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.endless_cnt;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.enter_icon;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.double_flag;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.lv_max;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.tips;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.jump_url;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
    L43:
        r31 = 0;
        goto L44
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.total_val = this.total_val.longValue();
        r0.cur_progress = this.cur_progress.longValue();
        r0.cur_lv = this.cur_lv.intValue();
        r0.task_status = this.task_status.intValue();
        r0.endless = this.endless.booleanValue();
        r0.endless_cnt = this.endless_cnt.intValue();
        r0.enter_icon = this.enter_icon;
        r0.double_flag = this.double_flag.booleanValue();
        r0.lv_max = this.lv_max.longValue();
        r0.tips = this.tips;
        r0.jump_url = this.jump_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
