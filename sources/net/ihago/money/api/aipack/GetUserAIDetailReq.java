package net.ihago.money.api.aipack;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserAIDetailReq extends AndroidMessage<GetUserAIDetailReq, Builder> {
    public static final ProtoAdapter<GetUserAIDetailReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUserAIDetailReq> CREATOR = null;
    public static final Boolean DEFAULT_WITH_CHAT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean with_chat;

    public static final class Builder extends Message.Builder<GetUserAIDetailReq, Builder> {
        public boolean with_chat;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserAIDetailReq build() {
            return new GetUserAIDetailReq(Boolean.valueOf(this.with_chat), super.buildUnknownFields());
        }

        public Builder with_chat(Boolean r1) {
            this.with_chat = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserAIDetailReq> r0 = ProtoAdapter.newMessageAdapter(GetUserAIDetailReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WITH_CHAT = Boolean.FALSE;
    }

    public GetUserAIDetailReq(Boolean r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetUserAIDetailReq(Boolean r2, ByteString r3) {
        super(ADAPTER, r3);
        this.with_chat = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserAIDetailReq) == true) goto L8;
        return false;
    L8:
        GetUserAIDetailReq r6 = (GetUserAIDetailReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.with_chat, r6.with_chat) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.with_chat;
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
        r0.with_chat = this.with_chat.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
