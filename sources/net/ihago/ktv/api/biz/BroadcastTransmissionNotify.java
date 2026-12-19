package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BroadcastTransmissionNotify extends AndroidMessage<BroadcastTransmissionNotify, Builder> {
    public static final ProtoAdapter<BroadcastTransmissionNotify> ADAPTER = null;
    public static final Parcelable.Creator<BroadcastTransmissionNotify> CREATOR = null;
    public static final ByteString DEFAULT_DATA = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 1)
    public final ByteString data;

    public static final class Builder extends Message.Builder<BroadcastTransmissionNotify, Builder> {
        public ByteString data;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BroadcastTransmissionNotify build() {
            return new BroadcastTransmissionNotify(this.data, super.buildUnknownFields());
        }

        public Builder data(ByteString r1) {
            this.data = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BroadcastTransmissionNotify> r0 = ProtoAdapter.newMessageAdapter(BroadcastTransmissionNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DATA = ByteString.EMPTY;
    }

    public BroadcastTransmissionNotify(ByteString r2) {
        this(r2, ByteString.EMPTY);
    }

    public BroadcastTransmissionNotify(ByteString r2, ByteString r3) {
        super(ADAPTER, r3);
        this.data = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BroadcastTransmissionNotify) == true) goto L8;
        return false;
    L8:
        BroadcastTransmissionNotify r6 = (BroadcastTransmissionNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.data, r6.data) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        ByteString r2 = this.data;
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
        r0.data = this.data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
