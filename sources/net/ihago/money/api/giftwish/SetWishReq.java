package net.ihago.money.api.giftwish;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetWishReq extends AndroidMessage<SetWishReq, Builder> {
    public static final ProtoAdapter<SetWishReq> ADAPTER = null;
    public static final Parcelable.Creator<SetWishReq> CREATOR = null;
    public static final Long DEFAULT_MODE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long mode;

    @WireField(adapter = "net.ihago.money.api.giftwish.WishItem#ADAPTER", tag = 1)
    public final WishItem wish;

    public static final class Builder extends Message.Builder<SetWishReq, Builder> {
        public long mode;
        public WishItem wish;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetWishReq build() {
            return new SetWishReq(this.wish, Long.valueOf(this.mode), super.buildUnknownFields());
        }

        public Builder mode(Long r3) {
            this.mode = r3.longValue();
            return this;
        }

        public Builder wish(WishItem r1) {
            this.wish = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetWishReq> r0 = ProtoAdapter.newMessageAdapter(SetWishReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MODE = 0L;
    }

    public SetWishReq(WishItem r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SetWishReq(WishItem r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.wish = r2;
        this.mode = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetWishReq) == true) goto L8;
        return false;
    L8:
        SetWishReq r6 = (SetWishReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.wish, r6.wish) == false) goto L15;
        if (Internal.equals(this.mode, r6.mode) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        WishItem r2 = this.wish;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.mode;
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
        r0.wish = this.wish;
        r0.mode = this.mode.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
