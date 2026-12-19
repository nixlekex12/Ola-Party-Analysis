package net.ihago.money.api.starry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TaskGuideInfo extends AndroidMessage<TaskGuideInfo, Builder> {
    public static final ProtoAdapter<TaskGuideInfo> ADAPTER = null;
    public static final Parcelable.Creator<TaskGuideInfo> CREATOR = null;
    public static final Long DEFAULT_ADD_STARRY = null;
    public static final Long DEFAULT_COND_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long add_starry;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cond_value;

    public static final class Builder extends Message.Builder<TaskGuideInfo, Builder> {
        public long add_starry;
        public long cond_value;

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
        public TaskGuideInfo build() {
            return new TaskGuideInfo(Long.valueOf(this.cond_value), Long.valueOf(this.add_starry), super.buildUnknownFields());
        }

        public Builder cond_value(Long r3) {
            this.cond_value = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TaskGuideInfo> r0 = ProtoAdapter.newMessageAdapter(TaskGuideInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COND_VALUE = 0L;
        DEFAULT_ADD_STARRY = 0L;
    }

    public TaskGuideInfo(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public TaskGuideInfo(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cond_value = r2;
        this.add_starry = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TaskGuideInfo) == true) goto L8;
        return false;
    L8:
        TaskGuideInfo r6 = (TaskGuideInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cond_value, r6.cond_value) == false) goto L15;
        if (Internal.equals(this.add_starry, r6.add_starry) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.cond_value;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.add_starry;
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
        r0.cond_value = this.cond_value.longValue();
        r0.add_starry = this.add_starry.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
