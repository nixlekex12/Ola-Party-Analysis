package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameContext extends AndroidMessage<GameContext, Builder> {
    public static final ProtoAdapter<GameContext> ADAPTER = null;
    public static final Parcelable.Creator<GameContext> CREATOR = null;
    public static final String DEFAULT_CTX = "";
    public static final Boolean DEFAULT_START = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url;

    public static final class Builder extends Message.Builder<GameContext, Builder> {
        public String ctx;
        public boolean start;
        public String url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameContext build() {
            return new GameContext(Boolean.valueOf(this.start), this.url, this.ctx, super.buildUnknownFields());
        }

        public Builder ctx(String r1) {
            this.ctx = r1;
            return this;
        }

        public Builder start(Boolean r1) {
            this.start = r1.booleanValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameContext> r0 = ProtoAdapter.newMessageAdapter(GameContext.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START = Boolean.FALSE;
    }

    public GameContext(Boolean r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GameContext(Boolean r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.start = r2;
        this.url = r3;
        this.ctx = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameContext) == true) goto L8;
        return false;
    L8:
        GameContext r6 = (GameContext) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.start, r6.start) == false) goto L17;
        if (Internal.equals(this.url, r6.url) == false) goto L17;
        if (Internal.equals(this.ctx, r6.ctx) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.start;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.ctx;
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
        r0.start = this.start.booleanValue();
        r0.url = this.url;
        r0.ctx = this.ctx;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
