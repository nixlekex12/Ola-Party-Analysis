package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetWeMeetCityReq extends AndroidMessage<GetWeMeetCityReq, Builder> {
    public static final ProtoAdapter<GetWeMeetCityReq> ADAPTER = null;
    public static final Parcelable.Creator<GetWeMeetCityReq> CREATOR = null;
    public static final String DEFAULT_CITY = "";
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 6)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float lng;

    public static final class Builder extends Message.Builder<GetWeMeetCityReq, Builder> {
        public String city;
        public float lat;
        public float lng;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetWeMeetCityReq build() {
            return new GetWeMeetCityReq(this.city, Float.valueOf(this.lng), Float.valueOf(this.lat), super.buildUnknownFields());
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
    }

    static {
        ProtoAdapter<GetWeMeetCityReq> r0 = ProtoAdapter.newMessageAdapter(GetWeMeetCityReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
    }

    public GetWeMeetCityReq(String r2, Float r3, Float r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetWeMeetCityReq(String r2, Float r3, Float r4, ByteString r5) {
        super(ADAPTER, r5);
        this.city = r2;
        this.lng = r3;
        this.lat = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetWeMeetCityReq) == true) goto L8;
        return false;
    L8:
        GetWeMeetCityReq r6 = (GetWeMeetCityReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.city, r6.city) == false) goto L17;
        if (Internal.equals(this.lng, r6.lng) == false) goto L17;
        if (Internal.equals(this.lat, r6.lat) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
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
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
