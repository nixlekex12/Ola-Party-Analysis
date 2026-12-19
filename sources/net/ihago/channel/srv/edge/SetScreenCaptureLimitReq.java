package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetScreenCaptureLimitReq extends AndroidMessage<SetScreenCaptureLimitReq, Builder> {
    public static final ProtoAdapter<SetScreenCaptureLimitReq> ADAPTER = null;
    public static final Parcelable.Creator<SetScreenCaptureLimitReq> CREATOR = null;
    public static final Boolean DEFAULT_IS_FORBIDDEN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_forbidden;

    public static final class Builder extends Message.Builder<SetScreenCaptureLimitReq, Builder> {
        public boolean is_forbidden;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetScreenCaptureLimitReq build() {
            return new SetScreenCaptureLimitReq(Boolean.valueOf(this.is_forbidden), super.buildUnknownFields());
        }

        public Builder is_forbidden(Boolean r1) {
            this.is_forbidden = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetScreenCaptureLimitReq> r0 = ProtoAdapter.newMessageAdapter(SetScreenCaptureLimitReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_FORBIDDEN = Boolean.FALSE;
    }

    public SetScreenCaptureLimitReq(Boolean r2) {
        this(r2, ByteString.EMPTY);
    }

    public SetScreenCaptureLimitReq(Boolean r2, ByteString r3) {
        super(ADAPTER, r3);
        this.is_forbidden = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetScreenCaptureLimitReq) == true) goto L8;
        return false;
    L8:
        SetScreenCaptureLimitReq r6 = (SetScreenCaptureLimitReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.is_forbidden, r6.is_forbidden) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_forbidden;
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
        r0.is_forbidden = this.is_forbidden.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
