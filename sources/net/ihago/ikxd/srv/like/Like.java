package net.ihago.ikxd.srv.like;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Like extends AndroidMessage<Like, Builder> {
    public static final ProtoAdapter<Like> ADAPTER = null;
    public static final Parcelable.Creator<Like> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.ikxd.srv.like.GetLikeNumReq#ADAPTER", tag = 1001)
    public final GetLikeNumReq get_like_num_req;

    @WireField(adapter = "net.ihago.ikxd.srv.like.GetLikeNumRes#ADAPTER", tag = 1002)
    public final GetLikeNumRes get_like_num_res;

    @WireField(adapter = "net.ihago.ikxd.srv.like.IncrLikeNumReq#ADAPTER", tag = 1005)
    public final IncrLikeNumReq incr_like_num_req;

    @WireField(adapter = "net.ihago.ikxd.srv.like.IncrLikeNumRes#ADAPTER", tag = 1006)
    public final IncrLikeNumRes incr_like_num_res;

    @WireField(adapter = "net.ihago.ikxd.srv.like.LikeOneReq#ADAPTER", tag = 1003)
    public final LikeOneReq like_one_req;

    @WireField(adapter = "net.ihago.ikxd.srv.like.LikeOneRes#ADAPTER", tag = 1004)
    public final LikeOneRes like_one_res;

    @WireField(adapter = "net.ihago.ikxd.srv.like.Uri#ADAPTER", tag = 1)
    public final Uri uri;

    public static final class Builder extends Message.Builder<Like, Builder> {
        private int _uri_value;
        public GetLikeNumReq get_like_num_req;
        public GetLikeNumRes get_like_num_res;
        public IncrLikeNumReq incr_like_num_req;
        public IncrLikeNumRes incr_like_num_res;
        public LikeOneReq like_one_req;
        public LikeOneRes like_one_res;
        public Uri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Like build() {
            return new Like(this.uri, this._uri_value, this.get_like_num_req, this.get_like_num_res, this.like_one_req, this.like_one_res, this.incr_like_num_req, this.incr_like_num_res, super.buildUnknownFields());
        }

        public Builder get_like_num_req(GetLikeNumReq r1) {
            this.get_like_num_req = r1;
            return this;
        }

        public Builder get_like_num_res(GetLikeNumRes r1) {
            this.get_like_num_res = r1;
            return this;
        }

        public Builder incr_like_num_req(IncrLikeNumReq r1) {
            this.incr_like_num_req = r1;
            return this;
        }

        public Builder incr_like_num_res(IncrLikeNumRes r1) {
            this.incr_like_num_res = r1;
            return this;
        }

        public Builder like_one_req(LikeOneReq r1) {
            this.like_one_req = r1;
            return this;
        }

        public Builder like_one_res(LikeOneRes r1) {
            this.like_one_res = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<Like> r0 = ProtoAdapter.newMessageAdapter(Like.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriInvalidProtocol;
    }

    public Like(Uri r11, int r12, GetLikeNumReq r13, GetLikeNumRes r14, LikeOneReq r15, LikeOneRes r16, IncrLikeNumReq r17, IncrLikeNumRes r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public Like(Uri r2, int r3, GetLikeNumReq r4, GetLikeNumRes r5, LikeOneReq r6, LikeOneRes r7, IncrLikeNumReq r8, IncrLikeNumRes r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_URI.getValue();
        this.uri = r2;
        this._uri_value = r3;
        this.get_like_num_req = r4;
        this.get_like_num_res = r5;
        this.like_one_req = r6;
        this.like_one_res = r7;
        this.incr_like_num_req = r8;
        this.incr_like_num_res = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Like) == true) goto L8;
        return false;
    L8:
        Like r6 = (Like) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.uri, r6.uri) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L27;
        if (Internal.equals(this.get_like_num_req, r6.get_like_num_req) == false) goto L27;
        if (Internal.equals(this.get_like_num_res, r6.get_like_num_res) == false) goto L27;
        if (Internal.equals(this.like_one_req, r6.like_one_req) == false) goto L27;
        if (Internal.equals(this.like_one_res, r6.like_one_res) == false) goto L27;
        if (Internal.equals(this.incr_like_num_req, r6.incr_like_num_req) == false) goto L27;
        if (Internal.equals(this.incr_like_num_res, r6.incr_like_num_res) == false) goto L27;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Uri r2 = this.uri;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._uri_value) * 37;
        GetLikeNumReq r6 = this.get_like_num_req;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GetLikeNumRes r9 = this.get_like_num_res;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        LikeOneReq r12 = this.like_one_req;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        LikeOneRes r15 = this.like_one_res;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        IncrLikeNumReq r18 = this.incr_like_num_req;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        IncrLikeNumRes r21 = this.incr_like_num_res;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.get_like_num_req = this.get_like_num_req;
        r0.get_like_num_res = this.get_like_num_res;
        r0.like_one_req = this.like_one_req;
        r0.like_one_res = this.like_one_res;
        r0.incr_like_num_req = this.incr_like_num_req;
        r0.incr_like_num_res = this.incr_like_num_res;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
