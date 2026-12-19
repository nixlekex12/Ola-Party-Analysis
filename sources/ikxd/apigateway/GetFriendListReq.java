package ikxd.apigateway;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetFriendListReq extends AndroidMessage<GetFriendListReq, Builder> {
    public static final ProtoAdapter<GetFriendListReq> ADAPTER = null;
    public static final Parcelable.Creator<GetFriendListReq> CREATOR = null;
    public static final Float DEFAULT_LATITUDE = null;
    public static final Long DEFAULT_LIMIT = null;
    public static final Float DEFAULT_LONGITUDE = null;
    public static final Long DEFAULT_ONLINE_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float longitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long online_status;

    public static final class Builder extends Message.Builder<GetFriendListReq, Builder> {
        public float latitude;
        public long limit;
        public float longitude;
        public long online_status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFriendListReq build() {
            return new GetFriendListReq(Float.valueOf(this.longitude), Float.valueOf(this.latitude), Long.valueOf(this.online_status), Long.valueOf(this.limit), super.buildUnknownFields());
        }

        public Builder latitude(Float r1) {
            this.latitude = r1.floatValue();
            return this;
        }

        public Builder limit(Long r3) {
            this.limit = r3.longValue();
            return this;
        }

        public Builder longitude(Float r1) {
            this.longitude = r1.floatValue();
            return this;
        }

        public Builder online_status(Long r3) {
            this.online_status = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetFriendListReq> r0 = ProtoAdapter.newMessageAdapter(GetFriendListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LONGITUDE = r1;
        DEFAULT_LATITUDE = r1;
        DEFAULT_ONLINE_STATUS = 0L;
        DEFAULT_LIMIT = 0L;
    }

    public GetFriendListReq(Float r7, Float r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetFriendListReq(Float r2, Float r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.longitude = r2;
        this.latitude = r3;
        this.online_status = r4;
        this.limit = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFriendListReq) == true) goto L8;
        return false;
    L8:
        GetFriendListReq r6 = (GetFriendListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L19;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L19;
        if (Internal.equals(this.online_status, r6.online_status) == false) goto L19;
        if (Internal.equals(this.limit, r6.limit) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        Long r9 = this.online_status;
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
        r0.longitude = this.longitude.floatValue();
        r0.latitude = this.latitude.floatValue();
        r0.online_status = this.online_status.longValue();
        r0.limit = this.limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
