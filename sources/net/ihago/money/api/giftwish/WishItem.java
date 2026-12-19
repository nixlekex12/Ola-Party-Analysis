package net.ihago.money.api.giftwish;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WishItem extends AndroidMessage<WishItem, Builder> {
    public static final ProtoAdapter<WishItem> ADAPTER = null;
    public static final Parcelable.Creator<WishItem> CREATOR = null;
    public static final Long DEFAULT_NOW = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.giftwish.GiftWishItem#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<GiftWishItem> giftwish_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long now;

    @WireField(adapter = "net.ihago.money.api.giftwish.ThankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ThankItem> thank_list;

    public static final class Builder extends Message.Builder<WishItem, Builder> {
        public List<GiftWishItem> giftwish_list;
        public long now;
        public List<ThankItem> thank_list;

        public Builder() {
            this.giftwish_list = Internal.newMutableList();
            this.thank_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WishItem build() {
            return new WishItem(this.giftwish_list, this.thank_list, Long.valueOf(this.now), super.buildUnknownFields());
        }

        public Builder giftwish_list(List<GiftWishItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.giftwish_list = r1;
            return this;
        }

        public Builder now(Long r3) {
            this.now = r3.longValue();
            return this;
        }

        public Builder thank_list(List<ThankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.thank_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<WishItem> r0 = ProtoAdapter.newMessageAdapter(WishItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NOW = 0L;
    }

    public WishItem(List<GiftWishItem> r2, List<ThankItem> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public WishItem(List<GiftWishItem> r2, List<ThankItem> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.giftwish_list = Internal.immutableCopyOf("giftwish_list", r2);
        this.thank_list = Internal.immutableCopyOf("thank_list", r3);
        this.now = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WishItem) == true) goto L8;
        return false;
    L8:
        WishItem r6 = (WishItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.giftwish_list.equals(r6.giftwish_list) == false) goto L17;
        if (this.thank_list.equals(r6.thank_list) == false) goto L17;
        if (Internal.equals(this.now, r6.now) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((((unknownFields().hashCode() * 37) + this.giftwish_list.hashCode()) * 37) + this.thank_list.hashCode()) * 37;
        Long r2 = this.now;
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
        r0.giftwish_list = Internal.copyOf(this.giftwish_list);
        r0.thank_list = Internal.copyOf(this.thank_list);
        r0.now = this.now.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
