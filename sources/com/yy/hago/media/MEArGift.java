package com.yy.hago.media;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class MEArGift extends AndroidMessage<MEArGift, Builder> {
    public static final ProtoAdapter<MEArGift> ADAPTER = null;
    public static final Parcelable.Creator<MEArGift> CREATOR = null;
    public static final Integer DEFAULT_ARQUEUESIZE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer arQueueSize;

    public static final class Builder extends Message.Builder<MEArGift, Builder> {
        public int arQueueSize;

        public Builder() {
        }

        public Builder arQueueSize(Integer r1) {
            this.arQueueSize = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MEArGift build() {
            return new MEArGift(Integer.valueOf(this.arQueueSize), super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<MEArGift> r0 = ProtoAdapter.newMessageAdapter(MEArGift.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ARQUEUESIZE = 0;
    }

    public MEArGift(Integer r2) {
        this(r2, ByteString.EMPTY);
    }

    public MEArGift(Integer r2, ByteString r3) {
        super(ADAPTER, r3);
        this.arQueueSize = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MEArGift) == true) goto L8;
        return false;
    L8:
        MEArGift r6 = (MEArGift) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.arQueueSize, r6.arQueueSize) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.arQueueSize;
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
        r0.arQueueSize = this.arQueueSize.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
