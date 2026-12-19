package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CardSvgaNotify extends AndroidMessage<CardSvgaNotify, Builder> {
    public static final ProtoAdapter<CardSvgaNotify> ADAPTER = null;
    public static final Parcelable.Creator<CardSvgaNotify> CREATOR = null;
    public static final String DEFAULT_CARD_SVGA = "";
    public static final String DEFAULT_GIFT_SVGA = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.giftwall.CardInfo#ADAPTER", tag = 4)
    public final CardInfo card_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String card_svga;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gift_svga;

    @WireField(adapter = "net.ihago.money.api.giftwall.Gift#ADAPTER", tag = 3)
    public final Gift litup_gift;

    public static final class Builder extends Message.Builder<CardSvgaNotify, Builder> {
        public CardInfo card_info;
        public String card_svga;
        public String gift_svga;
        public Gift litup_gift;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CardSvgaNotify build() {
            return new CardSvgaNotify(this.gift_svga, this.card_svga, this.litup_gift, this.card_info, super.buildUnknownFields());
        }

        public Builder card_info(CardInfo r1) {
            this.card_info = r1;
            return this;
        }

        public Builder card_svga(String r1) {
            this.card_svga = r1;
            return this;
        }

        public Builder gift_svga(String r1) {
            this.gift_svga = r1;
            return this;
        }

        public Builder litup_gift(Gift r1) {
            this.litup_gift = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CardSvgaNotify> r0 = ProtoAdapter.newMessageAdapter(CardSvgaNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CardSvgaNotify(String r7, String r8, Gift r9, CardInfo r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public CardSvgaNotify(String r2, String r3, Gift r4, CardInfo r5, ByteString r6) {
        super(ADAPTER, r6);
        this.gift_svga = r2;
        this.card_svga = r3;
        this.litup_gift = r4;
        this.card_info = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CardSvgaNotify) == true) goto L8;
        return false;
    L8:
        CardSvgaNotify r6 = (CardSvgaNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.gift_svga, r6.gift_svga) == false) goto L19;
        if (Internal.equals(this.card_svga, r6.card_svga) == false) goto L19;
        if (Internal.equals(this.litup_gift, r6.litup_gift) == false) goto L19;
        if (Internal.equals(this.card_info, r6.card_info) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gift_svga;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.card_svga;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Gift r9 = this.litup_gift;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        CardInfo r12 = this.card_info;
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
        r0.gift_svga = this.gift_svga;
        r0.card_svga = this.card_svga;
        r0.litup_gift = this.litup_gift;
        r0.card_info = this.card_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
