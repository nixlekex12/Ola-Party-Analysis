package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCpListReq extends AndroidMessage<GetCpListReq, Builder> {
    public static final ProtoAdapter<GetCpListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetCpListReq> CREATOR = null;
    public static final Long DEFAULT_REQ_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long req_uid;

    public static final class Builder extends Message.Builder<GetCpListReq, Builder> {
        public Page page;
        public long req_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCpListReq build() {
            return new GetCpListReq(this.page, Long.valueOf(this.req_uid), super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder req_uid(Long r3) {
            this.req_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetCpListReq> r0 = ProtoAdapter.newMessageAdapter(GetCpListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REQ_UID = 0L;
    }

    public GetCpListReq(Page r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetCpListReq(Page r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.page = r2;
        this.req_uid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCpListReq) == true) goto L8;
        return false;
    L8:
        GetCpListReq r6 = (GetCpListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L15;
        if (Internal.equals(this.req_uid, r6.req_uid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.req_uid;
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
        r0.page = this.page;
        r0.req_uid = this.req_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
