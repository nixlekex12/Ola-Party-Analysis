package net.ihago.active.api.activity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SendGiftNotifyGetRes extends AndroidMessage<SendGiftNotifyGetRes, Builder> {
    public static final ProtoAdapter<SendGiftNotifyGetRes> ADAPTER = null;
    public static final Parcelable.Creator<SendGiftNotifyGetRes> CREATOR = null;
    public static final String DEFAULT_TOKEN = "";
    public static final GiftType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "net.ihago.active.api.activity.Error#ADAPTER", tag = 1)
    public final Error err;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String token;

    @WireField(adapter = "net.ihago.active.api.activity.GiftType#ADAPTER", tag = 2)
    public final GiftType type;

    public static final class Builder extends Message.Builder<SendGiftNotifyGetRes, Builder> {
        private int _type_value;
        public Error err;
        public String token;
        public GiftType type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendGiftNotifyGetRes build() {
            return new SendGiftNotifyGetRes(this.err, this.type, this._type_value, this.token, super.buildUnknownFields());
        }

        public Builder err(Error r1) {
            this.err = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder type(GiftType r2) {
            this.type = r2;
            if (r2 == GiftType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<SendGiftNotifyGetRes> r0 = ProtoAdapter.newMessageAdapter(SendGiftNotifyGetRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = GiftType.Free;
    }

    public SendGiftNotifyGetRes(Error r7, GiftType r8, int r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SendGiftNotifyGetRes(Error r2, GiftType r3, int r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_TYPE.getValue();
        this.err = r2;
        this.type = r3;
        this._type_value = r4;
        this.token = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendGiftNotifyGetRes) == true) goto L8;
        return false;
    L8:
        SendGiftNotifyGetRes r6 = (SendGiftNotifyGetRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.err, r6.err) == false) goto L19;
        if (Internal.equals(this.type, r6.type) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L19;
        if (Internal.equals(this.token, r6.token) == false) goto L19;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Error r2 = this.err;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        GiftType r6 = this.type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._type_value) * 37;
        String r9 = this.token;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.err = this.err;
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.token = this.token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
