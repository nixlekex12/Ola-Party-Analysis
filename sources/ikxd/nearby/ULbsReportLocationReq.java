package ikxd.nearby;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ULbsReportLocationReq extends AndroidMessage<ULbsReportLocationReq, Builder> {
    public static final ProtoAdapter<ULbsReportLocationReq> ADAPTER = null;
    public static final Parcelable.Creator<ULbsReportLocationReq> CREATOR = null;
    public static final String DEFAULT_CITY = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final Float DEFAULT_LATITUDE = null;
    public static final Float DEFAULT_LONGITUDE = null;
    public static final String DEFAULT_PROVINCE = "";
    public static final Long DEFAULT_SEX = null;
    public static final Integer DEFAULT_SOURCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float longitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String province;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer source;

    public static final class Builder extends Message.Builder<ULbsReportLocationReq, Builder> {
        public String city;
        public String country;
        public float latitude;
        public float longitude;
        public String province;
        public long sex;
        public int source;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ULbsReportLocationReq build() {
            return new ULbsReportLocationReq(Float.valueOf(this.longitude), Float.valueOf(this.latitude), this.country, this.province, this.city, Long.valueOf(this.sex), Integer.valueOf(this.source), super.buildUnknownFields());
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder latitude(Float r1) {
            this.latitude = r1.floatValue();
            return this;
        }

        public Builder longitude(Float r1) {
            this.longitude = r1.floatValue();
            return this;
        }

        public Builder province(String r1) {
            this.province = r1;
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }

        public Builder source(Integer r1) {
            this.source = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ULbsReportLocationReq> r0 = ProtoAdapter.newMessageAdapter(ULbsReportLocationReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LONGITUDE = r1;
        DEFAULT_LATITUDE = r1;
        DEFAULT_SEX = 0L;
        DEFAULT_SOURCE = 0;
    }

    public ULbsReportLocationReq(Float r10, Float r11, String r12, String r13, String r14, Long r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ULbsReportLocationReq(Float r2, Float r3, String r4, String r5, String r6, Long r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.longitude = r2;
        this.latitude = r3;
        this.country = r4;
        this.province = r5;
        this.city = r6;
        this.sex = r7;
        this.source = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ULbsReportLocationReq) == true) goto L8;
        return false;
    L8:
        ULbsReportLocationReq r6 = (ULbsReportLocationReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L25;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L25;
        if (Internal.equals(this.country, r6.country) == false) goto L25;
        if (Internal.equals(this.province, r6.province) == false) goto L25;
        if (Internal.equals(this.city, r6.city) == false) goto L25;
        if (Internal.equals(this.sex, r6.sex) == false) goto L25;
        if (Internal.equals(this.source, r6.source) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Float r2 = this.longitude;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Float r6 = this.latitude;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.country;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.province;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.city;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.sex;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.source;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.longitude = this.longitude.floatValue();
        r0.latitude = this.latitude.floatValue();
        r0.country = this.country;
        r0.province = this.province;
        r0.city = this.city;
        r0.sex = this.sex.longValue();
        r0.source = this.source.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
