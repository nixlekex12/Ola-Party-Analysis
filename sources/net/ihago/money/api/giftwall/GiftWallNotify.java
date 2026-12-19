package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftWallNotify extends AndroidMessage<GiftWallNotify, Builder> {
    public static final ProtoAdapter<GiftWallNotify> ADAPTER = null;
    public static final Parcelable.Creator<GiftWallNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.giftwall.CardSvgaNotify#ADAPTER", tag = 11)
    public final CardSvgaNotify card_svga;

    @WireField(adapter = "net.ihago.money.api.giftwall.SvgaNotify#ADAPTER", tag = 10)
    public final SvgaNotify gw_svga;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 3)
    public final List<Integer> uris;

    public static final class Builder extends Message.Builder<GiftWallNotify, Builder> {
        public CardSvgaNotify card_svga;
        public SvgaNotify gw_svga;
        public Header header;
        public List<Integer> uris;

        public Builder() {
            this.uris = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftWallNotify build() {
            return new GiftWallNotify(this.header, this.uris, this.gw_svga, this.card_svga, super.buildUnknownFields());
        }

        public Builder card_svga(CardSvgaNotify r1) {
            this.card_svga = r1;
            return this;
        }

        public Builder gw_svga(SvgaNotify r1) {
            this.gw_svga = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder uris(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uris = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GiftWallNotify> r0 = ProtoAdapter.newMessageAdapter(GiftWallNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GiftWallNotify(Header r7, List<Integer> r8, SvgaNotify r9, CardSvgaNotify r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GiftWallNotify(Header r2, List<Integer> r3, SvgaNotify r4, CardSvgaNotify r5, ByteString r6) {
        super(ADAPTER, r6);
        this.header = r2;
        this.uris = Internal.immutableCopyOf("uris", r3);
        this.gw_svga = r4;
        this.card_svga = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftWallNotify) == true) goto L8;
        return false;
    L8:
        GiftWallNotify r6 = (GiftWallNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L19;
        if (this.uris.equals(r6.uris) == false) goto L19;
        if (Internal.equals(this.gw_svga, r6.gw_svga) == false) goto L19;
        if (Internal.equals(this.card_svga, r6.card_svga) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.uris.hashCode()) * 37;
        SvgaNotify r6 = this.gw_svga;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CardSvgaNotify r9 = this.card_svga;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uris = Internal.copyOf(this.uris);
        r0.gw_svga = this.gw_svga;
        r0.card_svga = this.card_svga;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
