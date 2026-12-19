package ikxd.nearby;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ULbsGetNearbyUsersReq extends AndroidMessage<ULbsGetNearbyUsersReq, Builder> {
    public static final ProtoAdapter<ULbsGetNearbyUsersReq> ADAPTER = null;
    public static final Parcelable.Creator<ULbsGetNearbyUsersReq> CREATOR = null;
    public static final Float DEFAULT_DIS_LIMIT = null;
    public static final Float DEFAULT_LATITUDE = null;
    public static final Float DEFAULT_LONGITUDE = null;
    public static final Long DEFAULT_NUM_LIMIT = null;
    public static final Long DEFAULT_SEX = null;
    public static final Long DEFAULT_TIME_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)
    public final Float dis_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float longitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long num_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long time_limit;

    public static final class Builder extends Message.Builder<ULbsGetNearbyUsersReq, Builder> {
        public float dis_limit;
        public float latitude;
        public float longitude;
        public long num_limit;
        public long sex;
        public long time_limit;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ULbsGetNearbyUsersReq build() {
            return new ULbsGetNearbyUsersReq(Float.valueOf(this.longitude), Float.valueOf(this.latitude), Long.valueOf(this.sex), Float.valueOf(this.dis_limit), Long.valueOf(this.num_limit), Long.valueOf(this.time_limit), super.buildUnknownFields());
        }

        public Builder dis_limit(Float r1) {
            this.dis_limit = r1.floatValue();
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

        public Builder num_limit(Long r3) {
            this.num_limit = r3.longValue();
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }

        public Builder time_limit(Long r3) {
            this.time_limit = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ULbsGetNearbyUsersReq> r0 = ProtoAdapter.newMessageAdapter(ULbsGetNearbyUsersReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LONGITUDE = r1;
        DEFAULT_LATITUDE = r1;
        DEFAULT_SEX = 0L;
        DEFAULT_DIS_LIMIT = r1;
        DEFAULT_NUM_LIMIT = 0L;
        DEFAULT_TIME_LIMIT = 0L;
    }

    public ULbsGetNearbyUsersReq(Float r9, Float r10, Long r11, Float r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ULbsGetNearbyUsersReq(Float r2, Float r3, Long r4, Float r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.longitude = r2;
        this.latitude = r3;
        this.sex = r4;
        this.dis_limit = r5;
        this.num_limit = r6;
        this.time_limit = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ULbsGetNearbyUsersReq) == true) goto L8;
        return false;
    L8:
        ULbsGetNearbyUsersReq r6 = (ULbsGetNearbyUsersReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L23;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L23;
        if (Internal.equals(this.sex, r6.sex) == false) goto L23;
        if (Internal.equals(this.dis_limit, r6.dis_limit) == false) goto L23;
        if (Internal.equals(this.num_limit, r6.num_limit) == false) goto L23;
        if (Internal.equals(this.time_limit, r6.time_limit) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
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
        Long r9 = this.sex;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Float r12 = this.dis_limit;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.num_limit;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.time_limit;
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
        r0.longitude = this.longitude.floatValue();
        r0.latitude = this.latitude.floatValue();
        r0.sex = this.sex.longValue();
        r0.dis_limit = this.dis_limit.floatValue();
        r0.num_limit = this.num_limit.longValue();
        r0.time_limit = this.time_limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
