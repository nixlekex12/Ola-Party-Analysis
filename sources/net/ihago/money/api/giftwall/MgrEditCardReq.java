package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MgrEditCardReq extends AndroidMessage<MgrEditCardReq, Builder> {
    public static final ProtoAdapter<MgrEditCardReq> ADAPTER = null;
    public static final Parcelable.Creator<MgrEditCardReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.giftwall.MgrCard#ADAPTER", tag = 1)
    public final MgrCard card;

    public static final class Builder extends Message.Builder<MgrEditCardReq, Builder> {
        public MgrCard card;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MgrEditCardReq build() {
            return new MgrEditCardReq(this.card, super.buildUnknownFields());
        }

        public Builder card(MgrCard r1) {
            this.card = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MgrEditCardReq> r0 = ProtoAdapter.newMessageAdapter(MgrEditCardReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public MgrEditCardReq(MgrCard r2) {
        this(r2, ByteString.EMPTY);
    }

    public MgrEditCardReq(MgrCard r2, ByteString r3) {
        super(ADAPTER, r3);
        this.card = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MgrEditCardReq) == true) goto L8;
        return false;
    L8:
        MgrEditCardReq r6 = (MgrEditCardReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.card, r6.card) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        MgrCard r2 = this.card;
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
        r0.card = this.card;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
