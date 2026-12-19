package net.ihago.money.api.giftwish;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UpdateWishReq extends AndroidMessage<UpdateWishReq, Builder> {
    public static final ProtoAdapter<UpdateWishReq> ADAPTER = null;
    public static final Parcelable.Creator<UpdateWishReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.giftwish.WishItem#ADAPTER", tag = 1)
    public final WishItem wish;

    public static final class Builder extends Message.Builder<UpdateWishReq, Builder> {
        public WishItem wish;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateWishReq build() {
            return new UpdateWishReq(this.wish, super.buildUnknownFields());
        }

        public Builder wish(WishItem r1) {
            this.wish = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateWishReq> r0 = ProtoAdapter.newMessageAdapter(UpdateWishReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public UpdateWishReq(WishItem r2) {
        this(r2, ByteString.EMPTY);
    }

    public UpdateWishReq(WishItem r2, ByteString r3) {
        super(ADAPTER, r3);
        this.wish = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateWishReq) == true) goto L8;
        return false;
    L8:
        UpdateWishReq r6 = (UpdateWishReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.wish, r6.wish) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        WishItem r2 = this.wish;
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
        r0.wish = this.wish;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
