package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetJoinMicConfigReq extends AndroidMessage<SetJoinMicConfigReq, Builder> {
    public static final ProtoAdapter<SetJoinMicConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<SetJoinMicConfigReq> CREATOR = null;
    public static final Boolean DEFAULT_OPEN = null;
    public static final Long DEFAULT_PRICE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long price;

    public static final class Builder extends Message.Builder<SetJoinMicConfigReq, Builder> {
        public boolean open;
        public long price;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetJoinMicConfigReq build() {
            return new SetJoinMicConfigReq(Boolean.valueOf(this.open), Long.valueOf(this.price), super.buildUnknownFields());
        }

        public Builder open(Boolean r1) {
            this.open = r1.booleanValue();
            return this;
        }

        public Builder price(Long r3) {
            this.price = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetJoinMicConfigReq> r0 = ProtoAdapter.newMessageAdapter(SetJoinMicConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN = Boolean.FALSE;
        DEFAULT_PRICE = 0L;
    }

    public SetJoinMicConfigReq(Boolean r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SetJoinMicConfigReq(Boolean r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.open = r2;
        this.price = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetJoinMicConfigReq) == true) goto L8;
        return false;
    L8:
        SetJoinMicConfigReq r6 = (SetJoinMicConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.open, r6.open) == false) goto L15;
        if (Internal.equals(this.price, r6.price) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.open;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.price;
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
        r0.open = this.open.booleanValue();
        r0.price = this.price.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
