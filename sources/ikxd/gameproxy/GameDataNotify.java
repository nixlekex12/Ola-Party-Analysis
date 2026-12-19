package ikxd.gameproxy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GameDataNotify extends AndroidMessage<GameDataNotify, Builder> {
    public static final ProtoAdapter<GameDataNotify> ADAPTER = null;
    public static final Parcelable.Creator<GameDataNotify> CREATOR = null;
    public static final ByteString DEFAULT_BODY = null;
    public static final ByteString DEFAULT_HEADER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 2)
    public final ByteString body;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 1)
    public final ByteString header;

    public static final class Builder extends Message.Builder<GameDataNotify, Builder> {
        public ByteString body;
        public ByteString header;

        public Builder() {
        }

        public Builder body(ByteString r1) {
            this.body = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameDataNotify build() {
            return new GameDataNotify(this.header, this.body, super.buildUnknownFields());
        }

        public Builder header(ByteString r1) {
            this.header = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameDataNotify> r0 = ProtoAdapter.newMessageAdapter(GameDataNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        ByteString r1 = ByteString.EMPTY;
        DEFAULT_HEADER = r1;
        DEFAULT_BODY = r1;
    }

    public GameDataNotify(ByteString r2, ByteString r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GameDataNotify(ByteString r2, ByteString r3, ByteString r4) {
        super(ADAPTER, r4);
        this.header = r2;
        this.body = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameDataNotify) == true) goto L8;
        return false;
    L8:
        GameDataNotify r6 = (GameDataNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L15;
        if (Internal.equals(this.body, r6.body) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        ByteString r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ByteString r6 = this.body;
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
        r0.header = this.header;
        r0.body = this.body;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
