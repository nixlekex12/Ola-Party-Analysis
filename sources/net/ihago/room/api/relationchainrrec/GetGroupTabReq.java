package net.ihago.room.api.relationchainrrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGroupTabReq extends AndroidMessage<GetGroupTabReq, Builder> {
    public static final ProtoAdapter<GetGroupTabReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGroupTabReq> CREATOR = null;
    public static final String DEFAULT_CITY = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final Long DEFAULT_FIRST_CITY_TIME = null;
    public static final Double DEFAULT_LATITUDE = null;
    public static final Double DEFAULT_LONGITUDE = null;
    public static final Integer DEFAULT_SOURCE_TYPE = null;
    public static final Long DEFAULT_TAB_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String country;

    @WireField(adapter = "net.ihago.room.api.relationchainrrec.DeeplinkInfo#ADAPTER", tag = 16)
    public final DeeplinkInfo deeplink;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long first_city_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 11)
    public final Double latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 10)
    public final Double longitude;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer source_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long tab_id;

    public static final class Builder extends Message.Builder<GetGroupTabReq, Builder> {
        public String city;
        public String country;
        public DeeplinkInfo deeplink;
        public long first_city_time;
        public double latitude;
        public double longitude;
        public Page page;
        public int source_type;
        public long tab_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGroupTabReq build() {
            return new GetGroupTabReq(Long.valueOf(this.tab_id), this.page, Double.valueOf(this.longitude), Double.valueOf(this.latitude), this.country, this.city, Long.valueOf(this.first_city_time), Integer.valueOf(this.source_type), this.deeplink, super.buildUnknownFields());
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

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder source_type(Integer r1) {
            this.source_type = r1.intValue();
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGroupTabReq> r0 = ProtoAdapter.newMessageAdapter(GetGroupTabReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB_ID = 0L;
        Double r1 = Double.valueOf(0.0d);
        DEFAULT_LONGITUDE = r1;
        DEFAULT_LATITUDE = r1;
        DEFAULT_FIRST_CITY_TIME = 0L;
        DEFAULT_SOURCE_TYPE = 0;
    }

    public GetGroupTabReq(Long r12, Page r13, Double r14, Double r15, String r16, String r17, Long r18, Integer r19, DeeplinkInfo r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GetGroupTabReq(Long r2, Page r3, Double r4, Double r5, String r6, String r7, Long r8, Integer r9, DeeplinkInfo r10, ByteString r11) {
        super(ADAPTER, r11);
        this.tab_id = r2;
        this.page = r3;
        this.longitude = r4;
        this.latitude = r5;
        this.country = r6;
        this.city = r7;
        this.first_city_time = r8;
        this.source_type = r9;
        this.deeplink = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGroupTabReq) == true) goto L8;
        return false;
    L8:
        GetGroupTabReq r6 = (GetGroupTabReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L29;
        if (Internal.equals(this.page, r6.page) == false) goto L29;
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L29;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L29;
        if (Internal.equals(this.country, r6.country) == false) goto L29;
        if (Internal.equals(this.city, r6.city) == false) goto L29;
        if (Internal.equals(this.first_city_time, r6.first_city_time) == false) goto L29;
        if (Internal.equals(this.source_type, r6.source_type) == false) goto L29;
        if (Internal.equals(this.deeplink, r6.deeplink) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.tab_id;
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
        Double r9 = this.longitude;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Double r12 = this.latitude;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.country;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.city;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.first_city_time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.source_type;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        DeeplinkInfo r27 = this.deeplink;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tab_id = this.tab_id.longValue();
        r0.page = this.page;
        r0.longitude = this.longitude.doubleValue();
        r0.latitude = this.latitude.doubleValue();
        r0.country = this.country;
        r0.city = this.city;
        r0.first_city_time = this.first_city_time.longValue();
        r0.source_type = this.source_type.intValue();
        r0.deeplink = this.deeplink;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
