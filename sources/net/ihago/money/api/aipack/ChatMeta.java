package net.ihago.money.api.aipack;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChatMeta extends AndroidMessage<ChatMeta, Builder> {
    public static final ProtoAdapter<ChatMeta> ADAPTER = null;
    public static final Parcelable.Creator<ChatMeta> CREATOR = null;
    public static final Long DEFAULT_FREE_TIMES_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long free_times_limit;

    public static final class Builder extends Message.Builder<ChatMeta, Builder> {
        public long free_times_limit;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChatMeta build() {
            return new ChatMeta(Long.valueOf(this.free_times_limit), super.buildUnknownFields());
        }

        public Builder free_times_limit(Long r3) {
            this.free_times_limit = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChatMeta> r0 = ProtoAdapter.newMessageAdapter(ChatMeta.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FREE_TIMES_LIMIT = 0L;
    }

    public ChatMeta(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public ChatMeta(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.free_times_limit = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChatMeta) == true) goto L8;
        return false;
    L8:
        ChatMeta r6 = (ChatMeta) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.free_times_limit, r6.free_times_limit) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.free_times_limit;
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
        r0.free_times_limit = this.free_times_limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
