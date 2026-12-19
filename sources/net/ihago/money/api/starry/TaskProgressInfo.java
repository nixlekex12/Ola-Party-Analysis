package net.ihago.money.api.starry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TaskProgressInfo extends AndroidMessage<TaskProgressInfo, Builder> {
    public static final ProtoAdapter<TaskProgressInfo> ADAPTER = null;
    public static final Parcelable.Creator<TaskProgressInfo> CREATOR = null;
    public static final Long DEFAULT_MAX_VALUE = null;
    public static final Long DEFAULT_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long max_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long value;

    public static final class Builder extends Message.Builder<TaskProgressInfo, Builder> {
        public long max_value;
        public long value;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TaskProgressInfo build() {
            return new TaskProgressInfo(Long.valueOf(this.value), Long.valueOf(this.max_value), super.buildUnknownFields());
        }

        public Builder max_value(Long r3) {
            this.max_value = r3.longValue();
            return this;
        }

        public Builder value(Long r3) {
            this.value = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TaskProgressInfo> r0 = ProtoAdapter.newMessageAdapter(TaskProgressInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VALUE = 0L;
        DEFAULT_MAX_VALUE = 0L;
    }

    public TaskProgressInfo(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public TaskProgressInfo(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.value = r2;
        this.max_value = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TaskProgressInfo) == true) goto L8;
        return false;
    L8:
        TaskProgressInfo r6 = (TaskProgressInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.value, r6.value) == false) goto L15;
        if (Internal.equals(this.max_value, r6.max_value) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.value;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.max_value;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.value = this.value.longValue();
        r0.max_value = this.max_value.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
