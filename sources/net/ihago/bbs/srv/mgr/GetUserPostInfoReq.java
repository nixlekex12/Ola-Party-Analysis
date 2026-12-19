package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetUserPostInfoReq extends AndroidMessage<GetUserPostInfoReq, Builder> {
    public static final ProtoAdapter<GetUserPostInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserPostInfoReq> CREATOR = null;
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    public static final String DEFAULT_NAMESPACE = "";
    public static final Long DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 6)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float lng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String namespace;

    @WireField(adapter = "common.Page#ADAPTER", tag = 3)
    public final Page page;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.PostInfo#ADAPTER", tag = 2)
    public final PostInfo selector;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetUserPostInfoReq, Builder> {
        public float lat;
        public float lng;
        public String namespace;
        public Page page;
        public PostInfo selector;
        public long type;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserPostInfoReq build() {
            return new GetUserPostInfoReq(Long.valueOf(this.uid), this.selector, this.page, this.namespace, Float.valueOf(this.lng), Float.valueOf(this.lat), Long.valueOf(this.type), super.buildUnknownFields());
        }

        public Builder lat(Float r1) {
            this.lat = r1.floatValue();
            return this;
        }

        public Builder lng(Float r1) {
            this.lng = r1.floatValue();
            return this;
        }

        public Builder namespace(String r1) {
            this.namespace = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder selector(PostInfo r1) {
            this.selector = r1;
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserPostInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetUserPostInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
        DEFAULT_TYPE = 0L;
    }

    public GetUserPostInfoReq(Long r10, PostInfo r11, Page r12, String r13, Float r14, Float r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetUserPostInfoReq(Long r2, PostInfo r3, Page r4, String r5, Float r6, Float r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.uid = r2;
        this.selector = r3;
        this.page = r4;
        this.namespace = r5;
        this.lng = r6;
        this.lat = r7;
        this.type = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserPostInfoReq) == true) goto L8;
        return false;
    L8:
        GetUserPostInfoReq r6 = (GetUserPostInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.selector, r6.selector) == false) goto L25;
        if (Internal.equals(this.page, r6.page) == false) goto L25;
        if (Internal.equals(this.namespace, r6.namespace) == false) goto L25;
        if (Internal.equals(this.lng, r6.lng) == false) goto L25;
        if (Internal.equals(this.lat, r6.lat) == false) goto L25;
        if (Internal.equals(this.type, r6.type) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PostInfo r6 = this.selector;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Page r9 = this.page;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.namespace;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Float r15 = this.lng;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Float r18 = this.lat;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.type;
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
        r0.uid = this.uid.longValue();
        r0.selector = this.selector;
        r0.page = this.page;
        r0.namespace = this.namespace;
        r0.lng = this.lng.floatValue();
        r0.lat = this.lat.floatValue();
        r0.type = this.type.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
