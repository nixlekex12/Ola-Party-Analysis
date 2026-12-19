package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetModuleChannelsReq extends AndroidMessage<GetModuleChannelsReq, Builder> {
    public static final ProtoAdapter<GetModuleChannelsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetModuleChannelsReq> CREATOR = null;
    public static final Boolean DEFAULT_AB_FRAME36 = null;
    public static final String DEFAULT_CHANNEL = "";
    public static final String DEFAULT_CITY = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final Long DEFAULT_FIRST_CITY_TIME = null;
    public static final Integer DEFAULT_FROM = null;
    public static final Double DEFAULT_LATITUDE = null;
    public static final Double DEFAULT_LONGITUDE = null;
    public static final Long DEFAULT_MODULE_ID = null;
    public static final Long DEFAULT_OFFSET = null;
    public static final Long DEFAULT_PAGE_NUM = null;
    public static final String DEFAULT_ROOM_COUNTRY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 50)
    public final Boolean ab_frame36;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long first_city_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer from;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 11)
    public final Double latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 10)
    public final Double longitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long module_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long page_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String room_country;

    public static final class Builder extends Message.Builder<GetModuleChannelsReq, Builder> {
        public boolean ab_frame36;
        public String channel;
        public String city;
        public String country;
        public long first_city_time;
        public int from;
        public double latitude;
        public double longitude;
        public long module_id;
        public long offset;
        public long page_num;
        public String room_country;

        public Builder() {
        }

        public Builder ab_frame36(Boolean r1) {
            this.ab_frame36 = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetModuleChannelsReq build() {
            return new GetModuleChannelsReq(Long.valueOf(this.module_id), Long.valueOf(this.offset), Long.valueOf(this.page_num), Double.valueOf(this.longitude), Double.valueOf(this.latitude), this.country, this.city, Integer.valueOf(this.from), Long.valueOf(this.first_city_time), this.channel, this.room_country, Boolean.valueOf(this.ab_frame36), super.buildUnknownFields());
        }

        public Builder channel(String r1) {
            this.channel = r1;
            return this;
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder first_city_time(Long r3) {
            this.first_city_time = r3.longValue();
            return this;
        }

        public Builder from(Integer r1) {
            this.from = r1.intValue();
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

        public Builder module_id(Long r3) {
            this.module_id = r3.longValue();
            return this;
        }

        public Builder offset(Long r3) {
            this.offset = r3.longValue();
            return this;
        }

        public Builder page_num(Long r3) {
            this.page_num = r3.longValue();
            return this;
        }

        public Builder room_country(String r1) {
            this.room_country = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetModuleChannelsReq> r0 = ProtoAdapter.newMessageAdapter(GetModuleChannelsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MODULE_ID = 0L;
        DEFAULT_OFFSET = 0L;
        DEFAULT_PAGE_NUM = 0L;
        Double r1 = Double.valueOf(0.0d);
        DEFAULT_LONGITUDE = r1;
        DEFAULT_LATITUDE = r1;
        DEFAULT_FROM = 0;
        DEFAULT_FIRST_CITY_TIME = 0L;
        DEFAULT_AB_FRAME36 = Boolean.FALSE;
    }

    public GetModuleChannelsReq(Long r15, Long r16, Long r17, Double r18, Double r19, String r20, String r21, Integer r22, Long r23, String r24, String r25, Boolean r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public GetModuleChannelsReq(Long r2, Long r3, Long r4, Double r5, Double r6, String r7, String r8, Integer r9, Long r10, String r11, String r12, Boolean r13, ByteString r14) {
        super(ADAPTER, r14);
        this.module_id = r2;
        this.offset = r3;
        this.page_num = r4;
        this.longitude = r5;
        this.latitude = r6;
        this.country = r7;
        this.city = r8;
        this.from = r9;
        this.first_city_time = r10;
        this.channel = r11;
        this.room_country = r12;
        this.ab_frame36 = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetModuleChannelsReq) == true) goto L8;
        return false;
    L8:
        GetModuleChannelsReq r6 = (GetModuleChannelsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.module_id, r6.module_id) == false) goto L35;
        if (Internal.equals(this.offset, r6.offset) == false) goto L35;
        if (Internal.equals(this.page_num, r6.page_num) == false) goto L35;
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L35;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L35;
        if (Internal.equals(this.country, r6.country) == false) goto L35;
        if (Internal.equals(this.city, r6.city) == false) goto L35;
        if (Internal.equals(this.from, r6.from) == false) goto L35;
        if (Internal.equals(this.first_city_time, r6.first_city_time) == false) goto L35;
        if (Internal.equals(this.channel, r6.channel) == false) goto L35;
        if (Internal.equals(this.room_country, r6.room_country) == false) goto L35;
        if (Internal.equals(this.ab_frame36, r6.ab_frame36) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.module_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.offset;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.page_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Double r12 = this.longitude;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Double r15 = this.latitude;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.country;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.city;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.from;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.first_city_time;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.channel;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.room_country;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Boolean r36 = this.ab_frame36;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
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
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.module_id = this.module_id.longValue();
        r0.offset = this.offset.longValue();
        r0.page_num = this.page_num.longValue();
        r0.longitude = this.longitude.doubleValue();
        r0.latitude = this.latitude.doubleValue();
        r0.country = this.country;
        r0.city = this.city;
        r0.from = this.from.intValue();
        r0.first_city_time = this.first_city_time.longValue();
        r0.channel = this.channel;
        r0.room_country = this.room_country;
        r0.ab_frame36 = this.ab_frame36.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
