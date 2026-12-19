package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeOpenTask extends AndroidMessage<ThemeOpenTask, Builder> {
    public static final ProtoAdapter<ThemeOpenTask> ADAPTER = null;
    public static final Parcelable.Creator<ThemeOpenTask> CREATOR = null;
    public static final Long DEFAULT_CUR_VAL = null;
    public static final Long DEFAULT_PROMOTER = null;
    public static final Long DEFAULT_REMAIN_SECS = null;
    public static final Long DEFAULT_TARGET_VAL = null;
    public static final Integer DEFAULT_THEME_ID = null;
    public static final Integer DEFAULT_THEME_TASK_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long cur_val;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long promoter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long remain_secs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long target_val;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer theme_task_id;

    public static final class Builder extends Message.Builder<ThemeOpenTask, Builder> {
        public long cur_val;
        public long promoter;
        public long remain_secs;
        public long target_val;
        public int theme_id;
        public int theme_task_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeOpenTask build() {
            return new ThemeOpenTask(Integer.valueOf(this.theme_id), Integer.valueOf(this.theme_task_id), Long.valueOf(this.cur_val), Long.valueOf(this.target_val), Long.valueOf(this.promoter), Long.valueOf(this.remain_secs), super.buildUnknownFields());
        }

        public Builder cur_val(Long r3) {
            this.cur_val = r3.longValue();
            return this;
        }

        public Builder promoter(Long r3) {
            this.promoter = r3.longValue();
            return this;
        }

        public Builder remain_secs(Long r3) {
            this.remain_secs = r3.longValue();
            return this;
        }

        public Builder target_val(Long r3) {
            this.target_val = r3.longValue();
            return this;
        }

        public Builder theme_id(Integer r1) {
            this.theme_id = r1.intValue();
            return this;
        }

        public Builder theme_task_id(Integer r1) {
            this.theme_task_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeOpenTask> r0 = ProtoAdapter.newMessageAdapter(ThemeOpenTask.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME_ID = 0;
        DEFAULT_THEME_TASK_ID = 0;
        DEFAULT_CUR_VAL = 0L;
        DEFAULT_TARGET_VAL = 0L;
        DEFAULT_PROMOTER = 0L;
        DEFAULT_REMAIN_SECS = 0L;
    }

    public ThemeOpenTask(Integer r9, Integer r10, Long r11, Long r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ThemeOpenTask(Integer r2, Integer r3, Long r4, Long r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.theme_id = r2;
        this.theme_task_id = r3;
        this.cur_val = r4;
        this.target_val = r5;
        this.promoter = r6;
        this.remain_secs = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeOpenTask) == true) goto L8;
        return false;
    L8:
        ThemeOpenTask r6 = (ThemeOpenTask) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L23;
        if (Internal.equals(this.theme_task_id, r6.theme_task_id) == false) goto L23;
        if (Internal.equals(this.cur_val, r6.cur_val) == false) goto L23;
        if (Internal.equals(this.target_val, r6.target_val) == false) goto L23;
        if (Internal.equals(this.promoter, r6.promoter) == false) goto L23;
        if (Internal.equals(this.remain_secs, r6.remain_secs) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.theme_task_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.cur_val;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.target_val;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.promoter;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.remain_secs;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.theme_id = this.theme_id.intValue();
        r0.theme_task_id = this.theme_task_id.intValue();
        r0.cur_val = this.cur_val.longValue();
        r0.target_val = this.target_val.longValue();
        r0.promoter = this.promoter.longValue();
        r0.remain_secs = this.remain_secs.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
