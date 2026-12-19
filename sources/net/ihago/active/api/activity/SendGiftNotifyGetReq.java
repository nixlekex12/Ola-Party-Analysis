package net.ihago.active.api.activity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SendGiftNotifyGetReq extends AndroidMessage<SendGiftNotifyGetReq, Builder> {
    public static final ProtoAdapter<SendGiftNotifyGetReq> ADAPTER = null;
    public static final Parcelable.Creator<SendGiftNotifyGetReq> CREATOR = null;
    public static final String DEFAULT_TOKEN = "";
    public static final GiftType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String token;

    @WireField(adapter = "net.ihago.active.api.activity.GiftType#ADAPTER", tag = 1)
    public final GiftType type;

    public static final class Builder extends Message.Builder<SendGiftNotifyGetReq, Builder> {
        private int _type_value;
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
        public SendGiftNotifyGetReq build() {
            return new SendGiftNotifyGetReq(this.type, this._type_value, this.token, super.buildUnknownFields());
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
        ProtoAdapter<SendGiftNotifyGetReq> r0 = ProtoAdapter.newMessageAdapter(SendGiftNotifyGetReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = GiftType.Free;
    }

    public SendGiftNotifyGetReq(GiftType r2, int r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SendGiftNotifyGetReq(GiftType r2, int r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
        this.token = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendGiftNotifyGetReq) == true) goto L8;
        return false;
    L8:
        SendGiftNotifyGetReq r6 = (SendGiftNotifyGetReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L17;
        if (Internal.equals(this.token, r6.token) == false) goto L17;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        GiftType r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._type_value) * 37;
        String r6 = this.token;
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
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.token = this.token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
