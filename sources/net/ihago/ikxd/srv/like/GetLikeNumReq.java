package net.ihago.ikxd.srv.like;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetLikeNumReq extends AndroidMessage<GetLikeNumReq, Builder> {
    public static final ProtoAdapter<GetLikeNumReq> ADAPTER = null;
    public static final Parcelable.Creator<GetLikeNumReq> CREATOR = null;
    public static final Long DEFAULT_LIMIT = null;
    public static final Long DEFAULT_RANDOM = null;
    public static final Long DEFAULT_VAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long random;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long val;

    public static final class Builder extends Message.Builder<GetLikeNumReq, Builder> {
        public long limit;
        public long random;
        public long val;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLikeNumReq build() {
            return new GetLikeNumReq(Long.valueOf(this.val), Long.valueOf(this.limit), Long.valueOf(this.random), super.buildUnknownFields());
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        public Builder random(Long r3) {
            this.random = r3.longValue();
            return this;
        }

        public Builder val(Long r3) {
            this.val = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetLikeNumReq> r0 = ProtoAdapter.newMessageAdapter(GetLikeNumReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VAL = 0L;
        DEFAULT_LIMIT = 0L;
        DEFAULT_RANDOM = 0L;
    }

    public GetLikeNumReq(Long r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetLikeNumReq(Long r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.val = r2;
        this.limit = r3;
        this.random = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLikeNumReq) == true) goto L8;
        return false;
    L8:
        GetLikeNumReq r6 = (GetLikeNumReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.val, r6.val) == false) goto L17;
        if (Internal.equals(this.limit, r6.limit) == false) goto L17;
        if (Internal.equals(this.random, r6.random) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.val;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.limit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.random;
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
        r0.val = this.val.longValue();
        r0.limit = this.limit.longValue();
        r0.random = this.random.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
