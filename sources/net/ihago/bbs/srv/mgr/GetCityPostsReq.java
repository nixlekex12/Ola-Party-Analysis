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
public final class GetCityPostsReq extends AndroidMessage<GetCityPostsReq, Builder> {
    public static final ProtoAdapter<GetCityPostsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetCityPostsReq> CREATOR = null;
    public static final String DEFAULT_CITY = "";
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float lng;

    @WireField(adapter = "common.Page#ADAPTER", tag = 4)
    public final Page page;

    public static final class Builder extends Message.Builder<GetCityPostsReq, Builder> {
        public String city;
        public float lat;
        public float lng;
        public Page page;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCityPostsReq build() {
            return new GetCityPostsReq(this.city, Float.valueOf(this.lng), Float.valueOf(this.lat), this.page, super.buildUnknownFields());
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder lat(Float r1) {
            this.lat = r1.floatValue();
            return this;
        }

        public Builder lng(Float r1) {
            this.lng = r1.floatValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCityPostsReq> r0 = ProtoAdapter.newMessageAdapter(GetCityPostsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
    }

    public GetCityPostsReq(String r7, Float r8, Float r9, Page r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetCityPostsReq(String r2, Float r3, Float r4, Page r5, ByteString r6) {
        super(ADAPTER, r6);
        this.city = r2;
        this.lng = r3;
        this.lat = r4;
        this.page = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCityPostsReq) == true) goto L8;
        return false;
    L8:
        GetCityPostsReq r6 = (GetCityPostsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.city, r6.city) == false) goto L19;
        if (Internal.equals(this.lng, r6.lng) == false) goto L19;
        if (Internal.equals(this.lat, r6.lat) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.city;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Float r6 = this.lng;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Float r9 = this.lat;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Page r12 = this.page;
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
        r0.city = this.city;
        r0.lng = this.lng.floatValue();
        r0.lat = this.lat.floatValue();
        r0.page = this.page;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
