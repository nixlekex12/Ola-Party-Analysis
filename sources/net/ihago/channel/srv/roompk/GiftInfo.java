package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftInfo extends AndroidMessage<GiftInfo, Builder> {
    public static final ProtoAdapter<GiftInfo> ADAPTER = null;
    public static final Parcelable.Creator<GiftInfo> CREATOR = null;
    public static final Long DEFAULT_GIFT_PK_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long gift_pk_value;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final biz.UserInfo gift_user;

    public static final class Builder extends Message.Builder<GiftInfo, Builder> {
        public long gift_pk_value;
        public biz.UserInfo gift_user;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftInfo build() {
            return new GiftInfo(this.gift_user, Long.valueOf(this.gift_pk_value), super.buildUnknownFields());
        }

        public Builder gift_pk_value(Long r3) {
            this.gift_pk_value = r3.longValue();
            return this;
        }

        public Builder gift_user(biz.UserInfo r1) {
            this.gift_user = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GiftInfo> r0 = ProtoAdapter.newMessageAdapter(GiftInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_PK_VALUE = 0L;
    }

    public GiftInfo(biz.UserInfo r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GiftInfo(biz.UserInfo r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.gift_user = r2;
        this.gift_pk_value = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftInfo) == true) goto L8;
        return false;
    L8:
        GiftInfo r6 = (GiftInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.gift_user, r6.gift_user) == false) goto L15;
        if (Internal.equals(this.gift_pk_value, r6.gift_pk_value) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        biz.UserInfo r2 = this.gift_user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.gift_pk_value;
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
        r0.gift_user = this.gift_user;
        r0.gift_pk_value = this.gift_pk_value.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
