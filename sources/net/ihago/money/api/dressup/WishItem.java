package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WishItem extends AndroidMessage<WishItem, Builder> {
    public static final ProtoAdapter<WishItem> ADAPTER = null;
    public static final Parcelable.Creator<WishItem> CREATOR = null;
    public static final Long DEFAULT_WISH_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", tag = 1)
    public final DressItem item;

    @WireField(adapter = "net.ihago.money.api.dressup.MallItem#ADAPTER", tag = 2)
    public final MallItem mall;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long wish_ts;

    public static final class Builder extends Message.Builder<WishItem, Builder> {
        public DressItem item;
        public MallItem mall;
        public long wish_ts;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WishItem build() {
            return new WishItem(this.item, this.mall, Long.valueOf(this.wish_ts), super.buildUnknownFields());
        }

        public Builder item(DressItem r1) {
            this.item = r1;
            return this;
        }

        public Builder mall(MallItem r1) {
            this.mall = r1;
            return this;
        }

        public Builder wish_ts(Long r3) {
            this.wish_ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<WishItem> r0 = ProtoAdapter.newMessageAdapter(WishItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WISH_TS = 0L;
    }

    public WishItem(DressItem r2, MallItem r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public WishItem(DressItem r2, MallItem r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.item = r2;
        this.mall = r3;
        this.wish_ts = r4;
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
        if (Internal.equals(this.item, r6.item) == false) goto L17;
        if (Internal.equals(this.mall, r6.mall) == false) goto L17;
        if (Internal.equals(this.wish_ts, r6.wish_ts) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        DressItem r2 = this.item;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        MallItem r6 = this.mall;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.wish_ts;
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
        r0.item = this.item;
        r0.mall = this.mall;
        r0.wish_ts = this.wish_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
