package net.ihago.money.api.giftwish;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Notify extends AndroidMessage<Notify, Builder> {
    public static final ProtoAdapter<Notify> ADAPTER = null;
    public static final Parcelable.Creator<Notify> CREATOR = null;
    public static final EUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.giftwish.EUri#ADAPTER", tag = 2)
    public final EUri uri;

    @WireField(adapter = "net.ihago.money.api.giftwish.WishNotify#ADAPTER", tag = 10)
    public final WishNotify wish_achieve;

    @WireField(adapter = "net.ihago.money.api.giftwish.WishNotify#ADAPTER", tag = 11)
    public final WishNotify wish_open;

    @WireField(adapter = "net.ihago.money.api.giftwish.GiftWishItem#ADAPTER", tag = 12)
    public final GiftWishItem wish_update;

    public static final class Builder extends Message.Builder<Notify, Builder> {
        private int _uri_value;
        public Header header;
        public EUri uri;
        public WishNotify wish_achieve;
        public WishNotify wish_open;
        public GiftWishItem wish_update;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Notify build() {
            return new Notify(this.header, this.uri, this._uri_value, this.wish_achieve, this.wish_open, this.wish_update, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder uri(EUri r2) {
            this.uri = r2;
            if (r2 == EUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder wish_achieve(WishNotify r1) {
            this.wish_achieve = r1;
            return this;
        }

        public Builder wish_open(WishNotify r1) {
            this.wish_open = r1;
            return this;
        }

        public Builder wish_update(GiftWishItem r1) {
            this.wish_update = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Notify> r0 = ProtoAdapter.newMessageAdapter(Notify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = EUri.URI_NONE;
    }

    public Notify(Header r9, EUri r10, int r11, WishNotify r12, WishNotify r13, GiftWishItem r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Notify(Header r2, EUri r3, int r4, WishNotify r5, WishNotify r6, GiftWishItem r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.wish_achieve = r5;
        this.wish_open = r6;
        this.wish_update = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Notify) == true) goto L8;
        return false;
    L8:
        Notify r6 = (Notify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L23;
        if (Internal.equals(this.wish_achieve, r6.wish_achieve) == false) goto L23;
        if (Internal.equals(this.wish_open, r6.wish_open) == false) goto L23;
        if (Internal.equals(this.wish_update, r6.wish_update) == false) goto L23;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        EUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        WishNotify r9 = this.wish_achieve;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        WishNotify r12 = this.wish_open;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GiftWishItem r15 = this.wish_update;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.wish_achieve = this.wish_achieve;
        r0.wish_open = this.wish_open;
        r0.wish_update = this.wish_update;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
