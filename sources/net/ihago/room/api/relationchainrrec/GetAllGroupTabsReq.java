package net.ihago.room.api.relationchainrrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAllGroupTabsReq extends AndroidMessage<GetAllGroupTabsReq, Builder> {
    public static final ProtoAdapter<GetAllGroupTabsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetAllGroupTabsReq> CREATOR = null;
    public static final String DEFAULT_CITY = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final Long DEFAULT_FIRST_CITY_TIME = null;
    public static final Double DEFAULT_LATITUDE = null;
    public static final Double DEFAULT_LONGITUDE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String country;

    @WireField(adapter = "net.ihago.room.api.relationchainrrec.DeeplinkInfo#ADAPTER", tag = 15)
    public final DeeplinkInfo deeplink;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long first_city_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 11)
    public final Double latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 10)
    public final Double longitude;

    public static final class Builder extends Message.Builder<GetAllGroupTabsReq, Builder> {
        public String city;
        public String country;
        public DeeplinkInfo deeplink;
        public long first_city_time;
        public double latitude;
        public double longitude;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAllGroupTabsReq build() {
            return new GetAllGroupTabsReq(Double.valueOf(this.longitude), Double.valueOf(this.latitude), this.country, this.city, Long.valueOf(this.first_city_time), this.deeplink, super.buildUnknownFields());
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder deeplink(DeeplinkInfo r1) {
            this.deeplink = r1;
            return this;
        }

        public Builder first_city_time(Long r3) {
            this.first_city_time = r3.longValue();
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
        ProtoAdapter<GetAllGroupTabsReq> r0 = ProtoAdapter.newMessageAdapter(GetAllGroupTabsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Double r1 = Double.valueOf(0.0d);
        DEFAULT_LONGITUDE = r1;
        DEFAULT_LATITUDE = r1;
        DEFAULT_FIRST_CITY_TIME = 0L;
    }

    public GetAllGroupTabsReq(Double r9, Double r10, String r11, String r12, Long r13, DeeplinkInfo r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetAllGroupTabsReq(Double r2, Double r3, String r4, String r5, Long r6, DeeplinkInfo r7, ByteString r8) {
        super(ADAPTER, r8);
        this.longitude = r2;
        this.latitude = r3;
        this.country = r4;
        this.city = r5;
        this.first_city_time = r6;
        this.deeplink = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAllGroupTabsReq) == true) goto L8;
        return false;
    L8:
        GetAllGroupTabsReq r6 = (GetAllGroupTabsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L23;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L23;
        if (Internal.equals(this.country, r6.country) == false) goto L23;
        if (Internal.equals(this.city, r6.city) == false) goto L23;
        if (Internal.equals(this.first_city_time, r6.first_city_time) == false) goto L23;
        if (Internal.equals(this.deeplink, r6.deeplink) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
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
        String r9 = this.country;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.city;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.first_city_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        DeeplinkInfo r18 = this.deeplink;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.country = this.country;
        r0.city = this.city;
        r0.first_city_time = this.first_city_time.longValue();
        r0.deeplink = this.deeplink;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
