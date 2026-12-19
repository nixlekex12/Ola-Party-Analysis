package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MgrAddGiftCardReq extends AndroidMessage<MgrAddGiftCardReq, Builder> {
    public static final ProtoAdapter<MgrAddGiftCardReq> ADAPTER = null;
    public static final Parcelable.Creator<MgrAddGiftCardReq> CREATOR = null;
    public static final Boolean DEFAULT_ADD_CARD = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean add_card;

    @WireField(adapter = "net.ihago.money.api.giftwall.MgrCard#ADAPTER", tag = 10)
    public final MgrCard card;

    @WireField(adapter = "net.ihago.money.api.giftwall.MgrGift#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MgrGift> gift;

    public static final class Builder extends Message.Builder<MgrAddGiftCardReq, Builder> {
        public boolean add_card;
        public MgrCard card;
        public List<MgrGift> gift;

        public Builder() {
            this.gift = Internal.newMutableList();
        }

        public Builder add_card(Boolean r1) {
            this.add_card = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MgrAddGiftCardReq build() {
            return new MgrAddGiftCardReq(this.gift, Boolean.valueOf(this.add_card), this.card, super.buildUnknownFields());
        }

        public Builder card(MgrCard r1) {
            this.card = r1;
            return this;
        }

        public Builder gift(List<MgrGift> r1) {
            Internal.checkElementsNotNull(r1);
            this.gift = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MgrAddGiftCardReq> r0 = ProtoAdapter.newMessageAdapter(MgrAddGiftCardReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ADD_CARD = Boolean.FALSE;
    }

    public MgrAddGiftCardReq(List<MgrGift> r2, Boolean r3, MgrCard r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public MgrAddGiftCardReq(List<MgrGift> r2, Boolean r3, MgrCard r4, ByteString r5) {
        super(ADAPTER, r5);
        this.gift = Internal.immutableCopyOf("gift", r2);
        this.add_card = r3;
        this.card = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MgrAddGiftCardReq) == true) goto L8;
        return false;
    L8:
        MgrAddGiftCardReq r6 = (MgrAddGiftCardReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.gift.equals(r6.gift) == false) goto L17;
        if (Internal.equals(this.add_card, r6.add_card) == false) goto L17;
        if (Internal.equals(this.card, r6.card) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = ((unknownFields().hashCode() * 37) + this.gift.hashCode()) * 37;
        Boolean r2 = this.add_card;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        MgrCard r6 = this.card;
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
        r0.gift = Internal.copyOf(this.gift);
        r0.add_card = this.add_card.booleanValue();
        r0.card = this.card;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
