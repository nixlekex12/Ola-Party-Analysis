package net.ihago.room.api.bigemoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GotEmojiPopNotify extends AndroidMessage<GotEmojiPopNotify, Builder> {
    public static final ProtoAdapter<GotEmojiPopNotify> ADAPTER = null;
    public static final Parcelable.Creator<GotEmojiPopNotify> CREATOR = null;
    public static final Long DEFAULT_EXPIRE_SEC = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.bigemoji.EmojiInfo#ADAPTER", tag = 1)
    public final EmojiInfo emoji;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long expire_sec;

    public static final class Builder extends Message.Builder<GotEmojiPopNotify, Builder> {
        public EmojiInfo emoji;
        public long expire_sec;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GotEmojiPopNotify build() {
            return new GotEmojiPopNotify(this.emoji, Long.valueOf(this.expire_sec), super.buildUnknownFields());
        }

        public Builder emoji(EmojiInfo r1) {
            this.emoji = r1;
            return this;
        }

        public Builder expire_sec(Long r3) {
            this.expire_sec = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GotEmojiPopNotify> r0 = ProtoAdapter.newMessageAdapter(GotEmojiPopNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EXPIRE_SEC = 0L;
    }

    public GotEmojiPopNotify(EmojiInfo r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GotEmojiPopNotify(EmojiInfo r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.emoji = r2;
        this.expire_sec = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GotEmojiPopNotify) == true) goto L8;
        return false;
    L8:
        GotEmojiPopNotify r6 = (GotEmojiPopNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.emoji, r6.emoji) == false) goto L15;
        if (Internal.equals(this.expire_sec, r6.expire_sec) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        EmojiInfo r2 = this.emoji;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.expire_sec;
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
        r0.emoji = this.emoji;
        r0.expire_sec = this.expire_sec.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
