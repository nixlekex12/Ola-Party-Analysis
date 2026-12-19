package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetTopTagsReq extends AndroidMessage<GetTopTagsReq, Builder> {
    public static final ProtoAdapter<GetTopTagsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTopTagsReq> CREATOR = null;
    public static final Integer DEFAULT_N = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer n;

    public static final class Builder extends Message.Builder<GetTopTagsReq, Builder> {
        public int n;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTopTagsReq build() {
            return new GetTopTagsReq(Integer.valueOf(this.n), super.buildUnknownFields());
        }

        public Builder n(Integer r1) {
            this.n = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetTopTagsReq> r0 = ProtoAdapter.newMessageAdapter(GetTopTagsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_N = 0;
    }

    public GetTopTagsReq(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetTopTagsReq(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.n = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTopTagsReq) == true) goto L8;
        return false;
    L8:
        GetTopTagsReq r6 = (GetTopTagsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.n, r6.n) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.n;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.n = this.n.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
