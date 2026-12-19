package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetNewPostsNoticeReq extends AndroidMessage<GetNewPostsNoticeReq, Builder> {
    public static final ProtoAdapter<GetNewPostsNoticeReq> ADAPTER = null;
    public static final Parcelable.Creator<GetNewPostsNoticeReq> CREATOR = null;
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float lng;

    public static final class Builder extends Message.Builder<GetNewPostsNoticeReq, Builder> {
        public float lat;
        public float lng;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetNewPostsNoticeReq build() {
            return new GetNewPostsNoticeReq(Float.valueOf(this.lat), Float.valueOf(this.lng), super.buildUnknownFields());
        }

        public Builder lat(Float r1) {
            this.lat = r1.floatValue();
            return this;
        }

        public Builder lng(Float r1) {
            this.lng = r1.floatValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetNewPostsNoticeReq> r0 = ProtoAdapter.newMessageAdapter(GetNewPostsNoticeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LAT = r1;
        DEFAULT_LNG = r1;
    }

    public GetNewPostsNoticeReq(Float r2, Float r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetNewPostsNoticeReq(Float r2, Float r3, ByteString r4) {
        super(ADAPTER, r4);
        this.lat = r2;
        this.lng = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetNewPostsNoticeReq) == true) goto L8;
        return false;
    L8:
        GetNewPostsNoticeReq r6 = (GetNewPostsNoticeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.lat, r6.lat) == false) goto L15;
        if (Internal.equals(this.lng, r6.lng) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Float r2 = this.lat;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Float r6 = this.lng;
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
        r0.lat = this.lat.floatValue();
        r0.lng = this.lng.floatValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
