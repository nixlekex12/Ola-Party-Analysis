package net.ihago.money.api.gamecoin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameCoinNotify extends AndroidMessage<GameCoinNotify, Builder> {
    public static final ProtoAdapter<GameCoinNotify> ADAPTER = null;
    public static final Parcelable.Creator<GameCoinNotify> CREATOR = null;
    public static final GameCoinNotifyUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.gamecoin.ChangeCoinNotify#ADAPTER", tag = 13)
    public final ChangeCoinNotify change_coin;

    @WireField(adapter = "net.ihago.money.api.gamecoin.GiveCoinNotify#ADAPTER", tag = 12)
    public final GiveCoinNotify give_coin;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.gamecoin.JoinCoinNotify#ADAPTER", tag = 11)
    public final JoinCoinNotify join_coin;

    @WireField(adapter = "net.ihago.money.api.gamecoin.GameCoinNotifyUri#ADAPTER", tag = 2)
    public final GameCoinNotifyUri uri;

    public static final class Builder extends Message.Builder<GameCoinNotify, Builder> {
        private int _uri_value;
        public ChangeCoinNotify change_coin;
        public GiveCoinNotify give_coin;
        public Header header;
        public JoinCoinNotify join_coin;
        public GameCoinNotifyUri uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameCoinNotify build() {
            return new GameCoinNotify(this.header, this.uri, this._uri_value, this.join_coin, this.give_coin, this.change_coin, super.buildUnknownFields());
        }

        public Builder change_coin(ChangeCoinNotify r1) {
            this.change_coin = r1;
            return this;
        }

        public Builder give_coin(GiveCoinNotify r1) {
            this.give_coin = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder join_coin(JoinCoinNotify r1) {
            this.join_coin = r1;
            return this;
        }

        public Builder uri(GameCoinNotifyUri r2) {
            this.uri = r2;
            if (r2 == GameCoinNotifyUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GameCoinNotify> r0 = ProtoAdapter.newMessageAdapter(GameCoinNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = GameCoinNotifyUri.kUriNone;
    }

    public GameCoinNotify(Header r9, GameCoinNotifyUri r10, int r11, JoinCoinNotify r12, GiveCoinNotify r13, ChangeCoinNotify r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GameCoinNotify(Header r2, GameCoinNotifyUri r3, int r4, JoinCoinNotify r5, GiveCoinNotify r6, ChangeCoinNotify r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.join_coin = r5;
        this.give_coin = r6;
        this.change_coin = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameCoinNotify) == true) goto L8;
        return false;
    L8:
        GameCoinNotify r6 = (GameCoinNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L23;
        if (Internal.equals(this.join_coin, r6.join_coin) == false) goto L23;
        if (Internal.equals(this.give_coin, r6.give_coin) == false) goto L23;
        if (Internal.equals(this.change_coin, r6.change_coin) == false) goto L23;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        GameCoinNotifyUri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        JoinCoinNotify r9 = this.join_coin;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GiveCoinNotify r12 = this.give_coin;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ChangeCoinNotify r15 = this.change_coin;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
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
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.join_coin = this.join_coin;
        r0.give_coin = this.give_coin;
        r0.change_coin = this.change_coin;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
