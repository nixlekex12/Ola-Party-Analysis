package net.ihago.game.srv.gameinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameExtraInfo extends AndroidMessage<GameExtraInfo, Builder> {
    public static final ProtoAdapter<GameExtraInfo> ADAPTER = null;
    public static final Parcelable.Creator<GameExtraInfo> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_GOLD_COIN = null;
    public static final String DEFAULT_MODE = "";
    public static final String DEFAULT_SUBMODE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long gold_coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String submode;

    public static final class Builder extends Message.Builder<GameExtraInfo, Builder> {
        public String gid;
        public long gold_coin;
        public String mode;
        public String submode;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameExtraInfo build() {
            return new GameExtraInfo(this.gid, Long.valueOf(this.gold_coin), this.mode, this.submode, super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder gold_coin(Long r3) {
            this.gold_coin = r3.longValue();
            return this;
        }

        public Builder mode(String r1) {
            this.mode = r1;
            return this;
        }

        public Builder submode(String r1) {
            this.submode = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameExtraInfo> r0 = ProtoAdapter.newMessageAdapter(GameExtraInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GOLD_COIN = 0L;
    }

    public GameExtraInfo(String r7, Long r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GameExtraInfo(String r2, Long r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.gid = r2;
        this.gold_coin = r3;
        this.mode = r4;
        this.submode = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameExtraInfo) == true) goto L8;
        return false;
    L8:
        GameExtraInfo r6 = (GameExtraInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L19;
        if (Internal.equals(this.gold_coin, r6.gold_coin) == false) goto L19;
        if (Internal.equals(this.mode, r6.mode) == false) goto L19;
        if (Internal.equals(this.submode, r6.submode) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.gold_coin;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.mode;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.submode;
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
        r0.gid = this.gid;
        r0.gold_coin = this.gold_coin.longValue();
        r0.mode = this.mode;
        r0.submode = this.submode;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
