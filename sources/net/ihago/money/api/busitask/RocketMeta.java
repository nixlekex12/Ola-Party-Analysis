package net.ihago.money.api.busitask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RocketMeta extends AndroidMessage<RocketMeta, Builder> {
    public static final ProtoAdapter<RocketMeta> ADAPTER = null;
    public static final Parcelable.Creator<RocketMeta> CREATOR = null;
    public static final Integer DEFAULT_DOUBLE_RATIO = null;
    public static final Integer DEFAULT_SHINE_RATIO = null;
    public static final Long DEFAULT_TTL_SECONDS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer double_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer shine_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long ttl_seconds;

    public static final class Builder extends Message.Builder<RocketMeta, Builder> {
        public int double_ratio;
        public int shine_ratio;
        public long ttl_seconds;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RocketMeta build() {
            return new RocketMeta(Integer.valueOf(this.shine_ratio), Integer.valueOf(this.double_ratio), Long.valueOf(this.ttl_seconds), super.buildUnknownFields());
        }

        public Builder double_ratio(Integer r1) {
            this.double_ratio = r1.intValue();
            return this;
        }

        public Builder shine_ratio(Integer r1) {
            this.shine_ratio = r1.intValue();
            return this;
        }

        public Builder ttl_seconds(Long r3) {
            this.ttl_seconds = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RocketMeta> r0 = ProtoAdapter.newMessageAdapter(RocketMeta.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHINE_RATIO = 0;
        DEFAULT_DOUBLE_RATIO = 0;
        DEFAULT_TTL_SECONDS = 0L;
    }

    public RocketMeta(Integer r2, Integer r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RocketMeta(Integer r2, Integer r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.shine_ratio = r2;
        this.double_ratio = r3;
        this.ttl_seconds = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RocketMeta) == true) goto L8;
        return false;
    L8:
        RocketMeta r6 = (RocketMeta) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.shine_ratio, r6.shine_ratio) == false) goto L17;
        if (Internal.equals(this.double_ratio, r6.double_ratio) == false) goto L17;
        if (Internal.equals(this.ttl_seconds, r6.ttl_seconds) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.shine_ratio;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.double_ratio;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.ttl_seconds;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
        r0.shine_ratio = this.shine_ratio.intValue();
        r0.double_ratio = this.double_ratio.intValue();
        r0.ttl_seconds = this.ttl_seconds.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
