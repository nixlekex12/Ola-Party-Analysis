package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetLiveRecTabChannelsReq extends AndroidMessage<GetLiveRecTabChannelsReq, Builder> {
    public static final ProtoAdapter<GetLiveRecTabChannelsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetLiveRecTabChannelsReq> CREATOR = null;
    public static final String DEFAULT_CHANNEL = "";
    public static final Long DEFAULT_FIRST_USE_TIME = null;
    public static final Double DEFAULT_LATITUDE = null;
    public static final Double DEFAULT_LONGITUDE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long first_use_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 11)
    public final Double latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 10)
    public final Double longitude;

    public static final class Builder extends Message.Builder<GetLiveRecTabChannelsReq, Builder> {
        public String channel;
        public long first_use_time;
        public double latitude;
        public double longitude;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetLiveRecTabChannelsReq build() {
            return new GetLiveRecTabChannelsReq(Double.valueOf(this.longitude), Double.valueOf(this.latitude), this.channel, Long.valueOf(this.first_use_time), super.buildUnknownFields());
        }

        public Builder channel(String r1) {
            this.channel = r1;
            return this;
        }

        public Builder first_use_time(Long r3) {
            this.first_use_time = r3.longValue();
            return this;
        }

        public Builder latitude(Double r3) {
            this.latitude = r3.doubleValue();
            return this;
        }

        public Builder longitude(Double r3) {
            this.longitude = r3.doubleValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetLiveRecTabChannelsReq> r0 = ProtoAdapter.newMessageAdapter(GetLiveRecTabChannelsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Double r1 = Double.valueOf(0.0d);
        DEFAULT_LONGITUDE = r1;
        DEFAULT_LATITUDE = r1;
        DEFAULT_FIRST_USE_TIME = 0L;
    }

    public GetLiveRecTabChannelsReq(Double r7, Double r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetLiveRecTabChannelsReq(Double r2, Double r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.longitude = r2;
        this.latitude = r3;
        this.channel = r4;
        this.first_use_time = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetLiveRecTabChannelsReq) == true) goto L8;
        return false;
    L8:
        GetLiveRecTabChannelsReq r6 = (GetLiveRecTabChannelsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L19;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L19;
        if (Internal.equals(this.channel, r6.channel) == false) goto L19;
        if (Internal.equals(this.first_use_time, r6.first_use_time) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Double r2 = this.longitude;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Double r6 = this.latitude;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.channel;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.first_use_time;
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
        r0.longitude = this.longitude.doubleValue();
        r0.latitude = this.latitude.doubleValue();
        r0.channel = this.channel;
        r0.first_use_time = this.first_use_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
