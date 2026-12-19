package net.ihago.money.api.chatbubble;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChatbubbleUpdatedNotify extends AndroidMessage<ChatbubbleUpdatedNotify, Builder> {
    public static final ProtoAdapter<ChatbubbleUpdatedNotify> ADAPTER = null;
    public static final Parcelable.Creator<ChatbubbleUpdatedNotify> CREATOR = null;
    public static final Integer DEFAULT_CHATBUBBLE_ID = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer chatbubble_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<ChatbubbleUpdatedNotify, Builder> {
        public int chatbubble_id;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChatbubbleUpdatedNotify build() {
            return new ChatbubbleUpdatedNotify(Long.valueOf(this.uid), Integer.valueOf(this.chatbubble_id), super.buildUnknownFields());
        }

        public Builder chatbubble_id(Integer r1) {
            this.chatbubble_id = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChatbubbleUpdatedNotify> r0 = ProtoAdapter.newMessageAdapter(ChatbubbleUpdatedNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_CHATBUBBLE_ID = 0;
    }

    public ChatbubbleUpdatedNotify(Long r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ChatbubbleUpdatedNotify(Long r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = r2;
        this.chatbubble_id = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChatbubbleUpdatedNotify) == true) goto L8;
        return false;
    L8:
        ChatbubbleUpdatedNotify r6 = (ChatbubbleUpdatedNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L15;
        if (Internal.equals(this.chatbubble_id, r6.chatbubble_id) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.chatbubble_id;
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
        r0.uid = this.uid.longValue();
        r0.chatbubble_id = this.chatbubble_id.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
