package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetUserReq extends AndroidMessage<SetUserReq, Builder> {
    public static final ProtoAdapter<SetUserReq> ADAPTER = null;
    public static final Parcelable.Creator<SetUserReq> CREATOR = null;
    public static final Boolean DEFAULT_WISH_GUIDED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean wish_guided;

    public static final class Builder extends Message.Builder<SetUserReq, Builder> {
        public boolean wish_guided;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetUserReq build() {
            return new SetUserReq(Boolean.valueOf(this.wish_guided), super.buildUnknownFields());
        }

        public Builder wish_guided(Boolean r1) {
            this.wish_guided = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetUserReq> r0 = ProtoAdapter.newMessageAdapter(SetUserReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WISH_GUIDED = Boolean.FALSE;
    }

    public SetUserReq(Boolean r2) {
        this(r2, ByteString.EMPTY);
    }

    public SetUserReq(Boolean r2, ByteString r3) {
        super(ADAPTER, r3);
        this.wish_guided = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetUserReq) == true) goto L8;
        return false;
    L8:
        SetUserReq r6 = (SetUserReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.wish_guided, r6.wish_guided) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.wish_guided;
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
        r0.wish_guided = this.wish_guided.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
