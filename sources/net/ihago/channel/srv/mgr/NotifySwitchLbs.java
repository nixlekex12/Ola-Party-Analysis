package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifySwitchLbs extends AndroidMessage<NotifySwitchLbs, Builder> {
    public static final ProtoAdapter<NotifySwitchLbs> ADAPTER = null;
    public static final Parcelable.Creator<NotifySwitchLbs> CREATOR = null;
    public static final Double DEFAULT_LATITUDE = null;
    public static final Double DEFAULT_LONGITUDE = null;
    public static final Long DEFAULT_OPER = null;
    public static final Boolean DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 4)
    public final Double latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 3)
    public final Double longitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long oper;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean status;

    public static final class Builder extends Message.Builder<NotifySwitchLbs, Builder> {
        public double latitude;
        public double longitude;
        public long oper;
        public boolean status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifySwitchLbs build() {
            return new NotifySwitchLbs(Long.valueOf(this.oper), Boolean.valueOf(this.status), Double.valueOf(this.longitude), Double.valueOf(this.latitude), super.buildUnknownFields());
        }

        public Builder latitude(Double r3) {
            this.latitude = r3.doubleValue();
            return this;
        }

        public Builder longitude(Double r3) {
            this.longitude = r3.doubleValue();
            return this;
        }

        public Builder oper(Long r3) {
            this.oper = r3.longValue();
            return this;
        }

        public Builder status(Boolean r1) {
            this.status = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifySwitchLbs> r0 = ProtoAdapter.newMessageAdapter(NotifySwitchLbs.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPER = 0L;
        DEFAULT_STATUS = Boolean.FALSE;
        Double r1 = Double.valueOf(0.0d);
        DEFAULT_LONGITUDE = r1;
        DEFAULT_LATITUDE = r1;
    }

    public NotifySwitchLbs(Long r7, Boolean r8, Double r9, Double r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public NotifySwitchLbs(Long r2, Boolean r3, Double r4, Double r5, ByteString r6) {
        super(ADAPTER, r6);
        this.oper = r2;
        this.status = r3;
        this.longitude = r4;
        this.latitude = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifySwitchLbs) == true) goto L8;
        return false;
    L8:
        NotifySwitchLbs r6 = (NotifySwitchLbs) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.oper, r6.oper) == false) goto L19;
        if (Internal.equals(this.status, r6.status) == false) goto L19;
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L19;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.oper;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.status;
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
        r0.oper = this.oper.longValue();
        r0.status = this.status.booleanValue();
        r0.longitude = this.longitude.doubleValue();
        r0.latitude = this.latitude.doubleValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
