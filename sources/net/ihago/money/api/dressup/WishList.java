package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WishList extends AndroidMessage<WishList, Builder> {
    public static final ProtoAdapter<WishList> ADAPTER = null;
    public static final Parcelable.Creator<WishList> CREATOR = null;
    public static final Integer DEFAULT_CATEGORY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer category;

    @WireField(adapter = "net.ihago.money.api.dressup.WishItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<WishItem> list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Map<Long, Long> stocks;

    public static final class Builder extends Message.Builder<WishList, Builder> {
        public int category;
        public List<WishItem> list;
        public Map<Long, Long> stocks;

        public Builder() {
            this.list = Internal.newMutableList();
            this.stocks = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WishList build() {
            return new WishList(Integer.valueOf(this.category), this.list, this.stocks, super.buildUnknownFields());
        }

        public Builder category(Integer r1) {
            this.category = r1.intValue();
            return this;
        }

        public Builder list(List<WishItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder stocks(Map<Long, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.stocks = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<WishList> r0 = ProtoAdapter.newMessageAdapter(WishList.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CATEGORY = 0;
    }

    public WishList(Integer r2, List<WishItem> r3, Map<Long, Long> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public WishList(Integer r2, List<WishItem> r3, Map<Long, Long> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.category = r2;
        this.list = Internal.immutableCopyOf("list", r3);
        this.stocks = Internal.immutableCopyOf("stocks", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WishList) == true) goto L8;
        return false;
    L8:
        WishList r6 = (WishList) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.category, r6.category) == false) goto L17;
        if (this.list.equals(r6.list) == false) goto L17;
        if (this.stocks.equals(r6.stocks) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.category;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.list.hashCode()) * 37) + this.stocks.hashCode();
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
        r0.category = this.category.intValue();
        r0.list = Internal.copyOf(this.list);
        r0.stocks = Internal.copyOf(this.stocks);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
