package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemCommon extends AndroidMessage<ItemCommon, Builder> {
    public static final ProtoAdapter<ItemCommon> ADAPTER = null;
    public static final Parcelable.Creator<ItemCommon> CREATOR = null;
    public static final ByteString DEFAULT_DESC = null;
    public static final Long DEFAULT_PROTO = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 2)
    public final ByteString Desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long Proto;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<ItemCommon, Builder> {
        public ByteString Desc;
        public long Proto;

        public Builder() {
        }

        public Builder Desc(ByteString r1) {
            this.Desc = r1;
            return this;
        }

        public Builder Proto(Long r3) {
            this.Proto = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemCommon build() {
            return new ItemCommon(Long.valueOf(this.Proto), this.Desc, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ItemCommon> r0 = ProtoAdapter.newMessageAdapter(ItemCommon.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROTO = 0L;
        DEFAULT_DESC = ByteString.EMPTY;
    }

    public ItemCommon(Long r2, ByteString r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ItemCommon(Long r2, ByteString r3, ByteString r4) {
        super(ADAPTER, r4);
        this.Proto = r2;
        this.Desc = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemCommon) == true) goto L8;
        return false;
    L8:
        ItemCommon r6 = (ItemCommon) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.Proto, r6.Proto) == false) goto L15;
        if (Internal.equals(this.Desc, r6.Desc) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.Proto;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ByteString r6 = this.Desc;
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
        r0.Proto = this.Proto.longValue();
        r0.Desc = this.Desc;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
