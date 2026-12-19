package com.yy.hago.media;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaEntity extends AndroidMessage<MediaEntity, Builder> {
    public static final ProtoAdapter<MediaEntity> ADAPTER = null;
    public static final Parcelable.Creator<MediaEntity> CREATOR = null;
    public static final Integer DEFAULT_BIZCODE = null;
    public static final ByteString DEFAULT_INFO = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer bizCode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 2)
    public final ByteString info;

    public static final class Builder extends Message.Builder<MediaEntity, Builder> {
        public int bizCode;
        public ByteString info;

        public Builder() {
        }

        public Builder bizCode(Integer r1) {
            this.bizCode = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MediaEntity build() {
            return new MediaEntity(Integer.valueOf(this.bizCode), this.info, super.buildUnknownFields());
        }

        public Builder info(ByteString r1) {
            this.info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MediaEntity> r0 = ProtoAdapter.newMessageAdapter(MediaEntity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BIZCODE = 0;
        DEFAULT_INFO = ByteString.EMPTY;
    }

    public MediaEntity(Integer r2, ByteString r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MediaEntity(Integer r2, ByteString r3, ByteString r4) {
        super(ADAPTER, r4);
        this.bizCode = r2;
        this.info = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MediaEntity) == true) goto L8;
        return false;
    L8:
        MediaEntity r6 = (MediaEntity) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.bizCode, r6.bizCode) == false) goto L15;
        if (Internal.equals(this.info, r6.info) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.bizCode;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ByteString r6 = this.info;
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
        r0.bizCode = this.bizCode.intValue();
        r0.info = this.info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
