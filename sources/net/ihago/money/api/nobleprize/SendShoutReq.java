package net.ihago.money.api.nobleprize;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendShoutReq extends AndroidMessage<SendShoutReq, Builder> {
    public static final ProtoAdapter<SendShoutReq> ADAPTER = null;
    public static final Parcelable.Creator<SendShoutReq> CREATOR = null;
    public static final String DEFAULT_MSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String msg;

    public static final class Builder extends Message.Builder<SendShoutReq, Builder> {
        public String msg;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendShoutReq build() {
            return new SendShoutReq(this.msg, super.buildUnknownFields());
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendShoutReq> r0 = ProtoAdapter.newMessageAdapter(SendShoutReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SendShoutReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public SendShoutReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.msg = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendShoutReq) == true) goto L8;
        return false;
    L8:
        SendShoutReq r6 = (SendShoutReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.msg, r6.msg) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.msg;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.msg = this.msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
