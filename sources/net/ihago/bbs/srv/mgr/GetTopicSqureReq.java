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
public final class GetTopicSqureReq extends AndroidMessage<GetTopicSqureReq, Builder> {
    public static final ProtoAdapter<GetTopicSqureReq> ADAPTER = null;
    public static final Parcelable.Creator<GetTopicSqureReq> CREATOR = null;
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    public static final String DEFAULT_NAMESPACE = "";
    public static final String DEFAULT_TOPIC_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 13)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 12)
    public final Float lng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String namespace;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String topic_id;

    public static final class Builder extends Message.Builder<GetTopicSqureReq, Builder> {
        public float lat;
        public float lng;
        public String namespace;
        public Page page;
        public String topic_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTopicSqureReq build() {
            return new GetTopicSqureReq(this.topic_id, this.page, this.namespace, Float.valueOf(this.lng), Float.valueOf(this.lat), super.buildUnknownFields());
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

        public Builder topic_id(String r1) {
            this.topic_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTopicSqureReq> r0 = ProtoAdapter.newMessageAdapter(GetTopicSqureReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
    }

    public GetTopicSqureReq(String r8, Page r9, String r10, Float r11, Float r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetTopicSqureReq(String r2, Page r3, String r4, Float r5, Float r6, ByteString r7) {
        super(ADAPTER, r7);
        this.topic_id = r2;
        this.page = r3;
        this.namespace = r4;
        this.lng = r5;
        this.lat = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTopicSqureReq) == true) goto L8;
        return false;
    L8:
        GetTopicSqureReq r6 = (GetTopicSqureReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.topic_id, r6.topic_id) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (Internal.equals(this.namespace, r6.namespace) == false) goto L21;
        if (Internal.equals(this.lng, r6.lng) == false) goto L21;
        if (Internal.equals(this.lat, r6.lat) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.topic_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.namespace;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Float r12 = this.lng;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Float r15 = this.lat;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.topic_id = this.topic_id;
        r0.page = this.page;
        r0.namespace = this.namespace;
        r0.lng = this.lng.floatValue();
        r0.lat = this.lat.floatValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
