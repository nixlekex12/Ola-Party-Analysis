package net.ihago.money.api.partylive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigReq extends AndroidMessage<GetConfigReq, Builder> {
    public static final ProtoAdapter<GetConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigReq> CREATOR = null;
    public static final Long DEFAULT_OFFSET = null;
    public static final Integer DEFAULT_RANK_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer rank_type;

    public static final class Builder extends Message.Builder<GetConfigReq, Builder> {
        public long offset;
        public int rank_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigReq build() {
            return new GetConfigReq(Integer.valueOf(this.rank_type), Long.valueOf(this.offset), super.buildUnknownFields());
        }

        public Builder offset(Long r3) {
            this.offset = r3.longValue();
            return this;
        }

        public Builder rank_type(Integer r1) {
            this.rank_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK_TYPE = 0;
        DEFAULT_OFFSET = 0L;
    }

    public GetConfigReq(Integer r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetConfigReq(Integer r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.rank_type = r2;
        this.offset = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigReq) == true) goto L8;
        return false;
    L8:
        GetConfigReq r6 = (GetConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.rank_type, r6.rank_type) == false) goto L15;
        if (Internal.equals(this.offset, r6.offset) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.rank_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.offset;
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
        r0.rank_type = this.rank_type.intValue();
        r0.offset = this.offset.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
