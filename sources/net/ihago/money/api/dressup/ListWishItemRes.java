package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListWishItemRes extends AndroidMessage<ListWishItemRes, Builder> {
    public static final ProtoAdapter<ListWishItemRes> ADAPTER = null;
    public static final Parcelable.Creator<ListWishItemRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.WishItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<WishItem> latest_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.dressup.WishList#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<WishList> wish_list;

    public static final class Builder extends Message.Builder<ListWishItemRes, Builder> {
        public List<WishItem> latest_list;
        public Result result;
        public List<WishList> wish_list;

        public Builder() {
            this.wish_list = Internal.newMutableList();
            this.latest_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListWishItemRes build() {
            return new ListWishItemRes(this.result, this.wish_list, this.latest_list, super.buildUnknownFields());
        }

        public Builder latest_list(List<WishItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.latest_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder wish_list(List<WishList> r1) {
            Internal.checkElementsNotNull(r1);
            this.wish_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ListWishItemRes> r0 = ProtoAdapter.newMessageAdapter(ListWishItemRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ListWishItemRes(Result r2, List<WishList> r3, List<WishItem> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ListWishItemRes(Result r2, List<WishList> r3, List<WishItem> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.wish_list = Internal.immutableCopyOf("wish_list", r3);
        this.latest_list = Internal.immutableCopyOf("latest_list", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListWishItemRes) == true) goto L8;
        return false;
    L8:
        ListWishItemRes r6 = (ListWishItemRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.wish_list.equals(r6.wish_list) == false) goto L17;
        if (this.latest_list.equals(r6.latest_list) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.wish_list.hashCode()) * 37) + this.latest_list.hashCode();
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
        r0.result = this.result;
        r0.wish_list = Internal.copyOf(this.wish_list);
        r0.latest_list = Internal.copyOf(this.latest_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
