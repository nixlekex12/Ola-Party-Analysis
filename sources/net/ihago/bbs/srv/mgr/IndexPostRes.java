package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class IndexPostRes extends AndroidMessage<IndexPostRes, Builder> {
    public static final ProtoAdapter<IndexPostRes> ADAPTER = null;
    public static final Parcelable.Creator<IndexPostRes> CREATOR = null;
    public static final Integer DEFAULT_DEL_TYPE = null;
    public static final Integer DEFAULT_REQ_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer del_type;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", tag = 10)
    public final PostInfo post;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer req_type;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<IndexPostRes, Builder> {
        public int del_type;
        public PostInfo post;
        public int req_type;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IndexPostRes build() {
            return new IndexPostRes(this.result, this.post, Integer.valueOf(this.req_type), Integer.valueOf(this.del_type), super.buildUnknownFields());
        }

        public Builder del_type(Integer r1) {
            this.del_type = r1.intValue();
            return this;
        }

        public Builder post(PostInfo r1) {
            this.post = r1;
            return this;
        }

        public Builder req_type(Integer r1) {
            this.req_type = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<IndexPostRes> r0 = ProtoAdapter.newMessageAdapter(IndexPostRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REQ_TYPE = 0;
        DEFAULT_DEL_TYPE = 0;
    }

    public IndexPostRes(Result r7, PostInfo r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public IndexPostRes(Result r2, PostInfo r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.post = r3;
        this.req_type = r4;
        this.del_type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IndexPostRes) == true) goto L8;
        return false;
    L8:
        IndexPostRes r6 = (IndexPostRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.post, r6.post) == false) goto L19;
        if (Internal.equals(this.req_type, r6.req_type) == false) goto L19;
        if (Internal.equals(this.del_type, r6.del_type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PostInfo r6 = this.post;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.req_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.del_type;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.post = this.post;
        r0.req_type = this.req_type.intValue();
        r0.del_type = this.del_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
