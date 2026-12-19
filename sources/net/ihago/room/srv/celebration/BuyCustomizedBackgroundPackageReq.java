package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BuyCustomizedBackgroundPackageReq extends AndroidMessage<BuyCustomizedBackgroundPackageReq, Builder> {
    public static final ProtoAdapter<BuyCustomizedBackgroundPackageReq> ADAPTER = null;
    public static final Parcelable.Creator<BuyCustomizedBackgroundPackageReq> CREATOR = null;
    public static final Boolean DEFAULT_IS_RENEW = null;
    public static final Integer DEFAULT_PACK_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_renew;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer pack_type;

    public static final class Builder extends Message.Builder<BuyCustomizedBackgroundPackageReq, Builder> {
        public boolean is_renew;
        public int pack_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BuyCustomizedBackgroundPackageReq build() {
            return new BuyCustomizedBackgroundPackageReq(Integer.valueOf(this.pack_type), Boolean.valueOf(this.is_renew), super.buildUnknownFields());
        }

        public Builder is_renew(Boolean r1) {
            this.is_renew = r1.booleanValue();
            return this;
        }

        public Builder pack_type(Integer r1) {
            this.pack_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BuyCustomizedBackgroundPackageReq> r0 = ProtoAdapter.newMessageAdapter(BuyCustomizedBackgroundPackageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PACK_TYPE = 0;
        DEFAULT_IS_RENEW = Boolean.FALSE;
    }

    public BuyCustomizedBackgroundPackageReq(Integer r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BuyCustomizedBackgroundPackageReq(Integer r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.pack_type = r2;
        this.is_renew = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BuyCustomizedBackgroundPackageReq) == true) goto L8;
        return false;
    L8:
        BuyCustomizedBackgroundPackageReq r6 = (BuyCustomizedBackgroundPackageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.pack_type, r6.pack_type) == false) goto L15;
        if (Internal.equals(this.is_renew, r6.is_renew) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.pack_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_renew;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.pack_type = this.pack_type.intValue();
        r0.is_renew = this.is_renew.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
