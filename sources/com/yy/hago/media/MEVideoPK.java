package com.yy.hago.media;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class MEVideoPK extends AndroidMessage<MEVideoPK, Builder> {
    public static final ProtoAdapter<MEVideoPK> ADAPTER = null;
    public static final Parcelable.Creator<MEVideoPK> CREATOR = null;
    public static final Boolean DEFAULT_ISLINKMIC = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean isLinkMic;

    public static final class Builder extends Message.Builder<MEVideoPK, Builder> {
        public boolean isLinkMic;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MEVideoPK build() {
            return new MEVideoPK(Boolean.valueOf(this.isLinkMic), super.buildUnknownFields());
        }

        public Builder isLinkMic(Boolean r1) {
            this.isLinkMic = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MEVideoPK> r0 = ProtoAdapter.newMessageAdapter(MEVideoPK.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ISLINKMIC = Boolean.FALSE;
    }

    public MEVideoPK(Boolean r2) {
        this(r2, ByteString.EMPTY);
    }

    public MEVideoPK(Boolean r2, ByteString r3) {
        super(ADAPTER, r3);
        this.isLinkMic = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MEVideoPK) == true) goto L8;
        return false;
    L8:
        MEVideoPK r6 = (MEVideoPK) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.isLinkMic, r6.isLinkMic) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.isLinkMic;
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
        r0.isLinkMic = this.isLinkMic.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
