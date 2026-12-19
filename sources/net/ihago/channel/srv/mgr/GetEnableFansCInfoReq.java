package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEnableFansCInfoReq extends AndroidMessage<GetEnableFansCInfoReq, Builder> {
    public static final ProtoAdapter<GetEnableFansCInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetEnableFansCInfoReq> CREATOR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 2)
    public final CInfo selector;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetEnableFansCInfoReq, Builder> {
        public CInfo selector;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEnableFansCInfoReq build() {
            return new GetEnableFansCInfoReq(Long.valueOf(this.uid), this.selector, super.buildUnknownFields());
        }

        public Builder selector(CInfo r1) {
            this.selector = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetEnableFansCInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetEnableFansCInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public GetEnableFansCInfoReq(Long r2, CInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetEnableFansCInfoReq(Long r2, CInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = r2;
        this.selector = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEnableFansCInfoReq) == true) goto L8;
        return false;
    L8:
        GetEnableFansCInfoReq r6 = (GetEnableFansCInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L15;
        if (Internal.equals(this.selector, r6.selector) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CInfo r6 = this.selector;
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
        r0.uid = this.uid.longValue();
        r0.selector = this.selector;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
