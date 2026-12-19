package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RenewReq extends AndroidMessage<RenewReq, Builder> {
    public static final ProtoAdapter<RenewReq> ADAPTER = null;
    public static final Parcelable.Creator<RenewReq> CREATOR = null;
    public static final Long DEFAULT_DISCOUNT = null;
    public static final Boolean DEFAULT_RENEW = null;
    public static final Long DEFAULT_RENEW_ID = null;
    public static final Boolean DEFAULT_VALID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean renew;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long renew_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean valid;

    public static final class Builder extends Message.Builder<RenewReq, Builder> {
        public long discount;
        public boolean renew;
        public long renew_id;
        public boolean valid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RenewReq build() {
            return new RenewReq(Long.valueOf(this.renew_id), Boolean.valueOf(this.renew), Boolean.valueOf(this.valid), Long.valueOf(this.discount), super.buildUnknownFields());
        }

        public Builder discount(Long r3) {
            this.discount = r3.longValue();
            return this;
        }

        public Builder renew(Boolean r1) {
            this.renew = r1.booleanValue();
            return this;
        }

        public Builder renew_id(Long r3) {
            this.renew_id = r3.longValue();
            return this;
        }

        public Builder valid(Boolean r1) {
            this.valid = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RenewReq> r0 = ProtoAdapter.newMessageAdapter(RenewReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RENEW_ID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_RENEW = r1;
        DEFAULT_VALID = r1;
        DEFAULT_DISCOUNT = 0L;
    }

    public RenewReq(Long r7, Boolean r8, Boolean r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public RenewReq(Long r2, Boolean r3, Boolean r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.renew_id = r2;
        this.renew = r3;
        this.valid = r4;
        this.discount = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RenewReq) == true) goto L8;
        return false;
    L8:
        RenewReq r6 = (RenewReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.renew_id, r6.renew_id) == false) goto L19;
        if (Internal.equals(this.renew, r6.renew) == false) goto L19;
        if (Internal.equals(this.valid, r6.valid) == false) goto L19;
        if (Internal.equals(this.discount, r6.discount) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.renew_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.renew;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.valid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.discount;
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
        r0.renew_id = this.renew_id.longValue();
        r0.renew = this.renew.booleanValue();
        r0.valid = this.valid.booleanValue();
        r0.discount = this.discount.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
