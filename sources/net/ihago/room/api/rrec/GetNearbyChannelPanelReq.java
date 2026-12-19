package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetNearbyChannelPanelReq extends AndroidMessage<GetNearbyChannelPanelReq, Builder> {
    public static final ProtoAdapter<GetNearbyChannelPanelReq> ADAPTER = null;
    public static final Parcelable.Creator<GetNearbyChannelPanelReq> CREATOR = null;
    public static final Double DEFAULT_LAT = null;
    public static final Double DEFAULT_LNG = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public final Double lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 1)
    public final Double lng;

    public static final class Builder extends Message.Builder<GetNearbyChannelPanelReq, Builder> {
        public double lat;
        public double lng;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetNearbyChannelPanelReq build() {
            return new GetNearbyChannelPanelReq(Double.valueOf(this.lng), Double.valueOf(this.lat), super.buildUnknownFields());
        }

        public Builder lat(Double r3) {
            this.lat = r3.doubleValue();
            return this;
        }

        public Builder lng(Double r3) {
            this.lng = r3.doubleValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetNearbyChannelPanelReq> r0 = ProtoAdapter.newMessageAdapter(GetNearbyChannelPanelReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Double r1 = Double.valueOf(0.0d);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
    }

    public GetNearbyChannelPanelReq(Double r2, Double r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetNearbyChannelPanelReq(Double r2, Double r3, ByteString r4) {
        super(ADAPTER, r4);
        this.lng = r2;
        this.lat = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetNearbyChannelPanelReq) == true) goto L8;
        return false;
    L8:
        GetNearbyChannelPanelReq r6 = (GetNearbyChannelPanelReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.lng, r6.lng) == false) goto L15;
        if (Internal.equals(this.lat, r6.lat) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Double r2 = this.lng;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Double r6 = this.lat;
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
        r0.lng = this.lng.doubleValue();
        r0.lat = this.lat.doubleValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
