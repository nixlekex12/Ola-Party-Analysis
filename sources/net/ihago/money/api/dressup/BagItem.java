package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BagItem extends AndroidMessage<BagItem, Builder> {
    public static final ProtoAdapter<BagItem> ADAPTER = null;
    public static final Parcelable.Creator<BagItem> CREATOR = null;
    public static final Long DEFAULT_EXPIRE_AT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long expire_at;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", tag = 1)
    public final DressItem item;

    public static final class Builder extends Message.Builder<BagItem, Builder> {
        public long expire_at;
        public DressItem item;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BagItem build() {
            return new BagItem(this.item, Long.valueOf(this.expire_at), super.buildUnknownFields());
        }

        public Builder expire_at(Long r3) {
            this.expire_at = r3.longValue();
            return this;
        }

        public Builder item(DressItem r1) {
            this.item = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BagItem> r0 = ProtoAdapter.newMessageAdapter(BagItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPIRE_AT = 0L;
    }

    public BagItem(DressItem r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BagItem(DressItem r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.item = r2;
        this.expire_at = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BagItem) == true) goto L8;
        return false;
    L8:
        BagItem r6 = (BagItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.item, r6.item) == false) goto L15;
        if (Internal.equals(this.expire_at, r6.expire_at) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        DressItem r2 = this.item;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.expire_at;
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
        r0.item = this.item;
        r0.expire_at = this.expire_at.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
