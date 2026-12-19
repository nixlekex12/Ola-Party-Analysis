package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetNearbyChannelListReq extends AndroidMessage<GetNearbyChannelListReq, Builder> {
    public static final ProtoAdapter<GetNearbyChannelListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetNearbyChannelListReq> CREATOR = null;
    public static final Double DEFAULT_LAT = null;
    public static final Long DEFAULT_LIMIT = null;
    public static final Double DEFAULT_LNG = null;
    public static final Long DEFAULT_OFFSET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public final Double lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 1)
    public final Double lng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long offset;

    public static final class Builder extends Message.Builder<GetNearbyChannelListReq, Builder> {
        public double lat;
        public long limit;
        public double lng;
        public long offset;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetNearbyChannelListReq build() {
            return new GetNearbyChannelListReq(Double.valueOf(this.lng), Double.valueOf(this.lat), Long.valueOf(this.offset), Long.valueOf(this.limit), super.buildUnknownFields());
        }

        public Builder lat(Double r3) {
            this.lat = r3.doubleValue();
            return this;
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        public Builder lng(Double r3) {
            this.lng = r3.doubleValue();
            return this;
        }

        public Builder offset(Long r3) {
            this.offset = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetNearbyChannelListReq> r0 = ProtoAdapter.newMessageAdapter(GetNearbyChannelListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Double r1 = Double.valueOf(0.0d);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
        DEFAULT_OFFSET = 0L;
        DEFAULT_LIMIT = 0L;
    }

    public GetNearbyChannelListReq(Double r7, Double r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetNearbyChannelListReq(Double r2, Double r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.lng = r2;
        this.lat = r3;
        this.offset = r4;
        this.limit = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetNearbyChannelListReq) == true) goto L8;
        return false;
    L8:
        GetNearbyChannelListReq r6 = (GetNearbyChannelListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.lng, r6.lng) == false) goto L19;
        if (Internal.equals(this.lat, r6.lat) == false) goto L19;
        if (Internal.equals(this.offset, r6.offset) == false) goto L19;
        if (Internal.equals(this.limit, r6.limit) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Double r2 = this.lng;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Double r6 = this.lat;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.offset;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.limit;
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
        r0.lng = this.lng.doubleValue();
        r0.lat = this.lat.doubleValue();
        r0.offset = this.offset.longValue();
        r0.limit = this.limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
