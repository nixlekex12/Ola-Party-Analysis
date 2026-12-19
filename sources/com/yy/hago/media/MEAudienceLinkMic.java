package com.yy.hago.media;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class MEAudienceLinkMic extends AndroidMessage<MEAudienceLinkMic, Builder> {
    public static final ProtoAdapter<MEAudienceLinkMic> ADAPTER = null;
    public static final Parcelable.Creator<MEAudienceLinkMic> CREATOR = null;
    public static final Integer DEFAULT_JOINMICTYPE = null;
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer joinMicType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer status;

    public static final class Builder extends Message.Builder<MEAudienceLinkMic, Builder> {
        public int joinMicType;
        public int status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MEAudienceLinkMic build() {
            return new MEAudienceLinkMic(Integer.valueOf(this.status), Integer.valueOf(this.joinMicType), super.buildUnknownFields());
        }

        public Builder joinMicType(Integer r1) {
            this.joinMicType = r1.intValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MEAudienceLinkMic> r0 = ProtoAdapter.newMessageAdapter(MEAudienceLinkMic.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0;
        DEFAULT_JOINMICTYPE = 0;
    }

    public MEAudienceLinkMic(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MEAudienceLinkMic(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.status = r2;
        this.joinMicType = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MEAudienceLinkMic) == true) goto L8;
        return false;
    L8:
        MEAudienceLinkMic r6 = (MEAudienceLinkMic) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.status, r6.status) == false) goto L15;
        if (Internal.equals(this.joinMicType, r6.joinMicType) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.status;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.joinMicType;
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
        r0.status = this.status.intValue();
        r0.joinMicType = this.joinMicType.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
