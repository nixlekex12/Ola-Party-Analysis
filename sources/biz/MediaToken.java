package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class MediaToken extends AndroidMessage<MediaToken, Builder> {
    public static final ProtoAdapter<MediaToken> ADAPTER = null;
    public static final Parcelable.Creator<MediaToken> CREATOR = null;
    public static final Long DEFAULT_EXPIRE = null;
    public static final ByteString DEFAULT_TOKEN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long expire;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 1)
    public final ByteString token;

    public static final class Builder extends Message.Builder<MediaToken, Builder> {
        public long expire;
        public ByteString token;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public MediaToken build() {
            return new MediaToken(this.token, Long.valueOf(this.expire), super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder expire(Long r3) {
            this.expire = r3.longValue();
            return this;
        }

        public Builder token(ByteString r1) {
            this.token = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MediaToken> r0 = ProtoAdapter.newMessageAdapter(MediaToken.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOKEN = ByteString.EMPTY;
        DEFAULT_EXPIRE = 0L;
    }

    public MediaToken(ByteString r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public MediaToken(ByteString r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.token = r2;
        this.expire = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MediaToken) == true) goto L8;
        return false;
    L8:
        MediaToken r6 = (MediaToken) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.token, r6.token) == false) goto L15;
        if (Internal.equals(this.expire, r6.expire) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        ByteString r2 = this.token;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.expire;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.token = this.token;
        r0.expire = this.expire.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
