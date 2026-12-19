package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.PluginInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyStartGame extends AndroidMessage<NotifyStartGame, Builder> {
    public static final ProtoAdapter<NotifyStartGame> ADAPTER = null;
    public static final Parcelable.Creator<NotifyStartGame> CREATOR = null;
    public static final String DEFAULT_JOIN_GAME_CTX = "";
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String join_game_ctx;

    @WireField(adapter = "biz.PluginInfo#ADAPTER", tag = 1)
    public final PluginInfo plugin_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url;

    public static final class Builder extends Message.Builder<NotifyStartGame, Builder> {
        public String join_game_ctx;
        public PluginInfo plugin_info;
        public long uid;
        public String url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyStartGame build() {
            return new NotifyStartGame(this.plugin_info, this.url, this.join_game_ctx, Long.valueOf(this.uid), super.buildUnknownFields());
        }

        public Builder join_game_ctx(String r1) {
            this.join_game_ctx = r1;
            return this;
        }

        public Builder plugin_info(PluginInfo r1) {
            this.plugin_info = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyStartGame> r0 = ProtoAdapter.newMessageAdapter(NotifyStartGame.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public NotifyStartGame(PluginInfo r7, String r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public NotifyStartGame(PluginInfo r2, String r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.plugin_info = r2;
        this.url = r3;
        this.join_game_ctx = r4;
        this.uid = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyStartGame) == true) goto L8;
        return false;
    L8:
        NotifyStartGame r6 = (NotifyStartGame) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.plugin_info, r6.plugin_info) == false) goto L19;
        if (Internal.equals(this.url, r6.url) == false) goto L19;
        if (Internal.equals(this.join_game_ctx, r6.join_game_ctx) == false) goto L19;
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        PluginInfo r2 = this.plugin_info;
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
        String r9 = this.join_game_ctx;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.uid;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.plugin_info = this.plugin_info;
        r0.url = this.url;
        r0.join_game_ctx = this.join_game_ctx;
        r0.uid = this.uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
