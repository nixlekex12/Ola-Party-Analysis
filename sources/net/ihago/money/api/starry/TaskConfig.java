package net.ihago.money.api.starry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TaskConfig extends AndroidMessage<TaskConfig, Builder> {
    public static final ProtoAdapter<TaskConfig> ADAPTER = null;
    public static final Parcelable.Creator<TaskConfig> CREATOR = null;
    public static final Long DEFAULT_ADD_STARRY = null;
    public static final Long DEFAULT_COND_VALUE = null;
    public static final Integer DEFAULT_LIMIT_TYPE = null;
    public static final Long DEFAULT_LIMIT_VALUE = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long add_starry;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cond_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer limit_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long limit_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    public static final class Builder extends Message.Builder<TaskConfig, Builder> {
        public long add_starry;
        public long cond_value;
        public int limit_type;
        public long limit_value;
        public int type;

        public Builder() {
        }

        public Builder add_starry(Long r3) {
            this.add_starry = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TaskConfig build() {
            return new TaskConfig(Integer.valueOf(this.type), Long.valueOf(this.cond_value), Long.valueOf(this.add_starry), Integer.valueOf(this.limit_type), Long.valueOf(this.limit_value), super.buildUnknownFields());
        }

        public Builder cond_value(Long r3) {
            this.cond_value = r3.longValue();
            return this;
        }

        public Builder limit_type(Integer r1) {
            this.limit_type = r1.intValue();
            return this;
        }

        public Builder limit_value(Long r3) {
            this.limit_value = r3.longValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TaskConfig> r0 = ProtoAdapter.newMessageAdapter(TaskConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_COND_VALUE = 0L;
        DEFAULT_ADD_STARRY = 0L;
        DEFAULT_LIMIT_TYPE = 0;
        DEFAULT_LIMIT_VALUE = 0L;
    }

    public TaskConfig(Integer r8, Long r9, Long r10, Integer r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public TaskConfig(Integer r2, Long r3, Long r4, Integer r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.type = r2;
        this.cond_value = r3;
        this.add_starry = r4;
        this.limit_type = r5;
        this.limit_value = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TaskConfig) == true) goto L8;
        return false;
    L8:
        TaskConfig r6 = (TaskConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L21;
        if (Internal.equals(this.cond_value, r6.cond_value) == false) goto L21;
        if (Internal.equals(this.add_starry, r6.add_starry) == false) goto L21;
        if (Internal.equals(this.limit_type, r6.limit_type) == false) goto L21;
        if (Internal.equals(this.limit_value, r6.limit_value) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.cond_value;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.add_starry;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.limit_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.limit_value;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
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
        r0.type = this.type.intValue();
        r0.cond_value = this.cond_value.longValue();
        r0.add_starry = this.add_starry.longValue();
        r0.limit_type = this.limit_type.intValue();
        r0.limit_value = this.limit_value.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
