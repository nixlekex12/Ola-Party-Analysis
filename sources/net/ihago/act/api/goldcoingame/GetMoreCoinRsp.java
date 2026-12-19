package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetMoreCoinRsp extends AndroidMessage<GetMoreCoinRsp, Builder> {
    public static final ProtoAdapter<GetMoreCoinRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetMoreCoinRsp> CREATOR = null;
    public static final Boolean DEFAULT_LOGIN_GET = null;
    public static final Long DEFAULT_LOGIN_GET_COIN = null;
    public static final Boolean DEFAULT_PLAY_GAME = null;
    public static final Long DEFAULT_PLAY_GAME_COIN = null;
    public static final Long DEFAULT_PLAY_GAME_COINS_NEED_GET = null;
    public static final Long DEFAULT_PLAY_GAME_COUNT = null;
    public static final Long DEFAULT_PLAY_GAME_MAX_COUNT = null;
    public static final Boolean DEFAULT_PLAY_GOLDGAME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean login_get;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long login_get_coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean play_game;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long play_game_coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long play_game_coins_need_get;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long play_game_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long play_game_max_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean play_goldgame;

    public static final class Builder extends Message.Builder<GetMoreCoinRsp, Builder> {
        public BaseRsp base;
        public boolean login_get;
        public long login_get_coin;
        public boolean play_game;
        public long play_game_coin;
        public long play_game_coins_need_get;
        public long play_game_count;
        public long play_game_max_count;
        public boolean play_goldgame;

        public Builder() {
        }

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMoreCoinRsp build() {
            return new GetMoreCoinRsp(this.base, Boolean.valueOf(this.login_get), Long.valueOf(this.login_get_coin), Boolean.valueOf(this.play_game), Long.valueOf(this.play_game_coin), Boolean.valueOf(this.play_goldgame), Long.valueOf(this.play_game_count), Long.valueOf(this.play_game_max_count), Long.valueOf(this.play_game_coins_need_get), super.buildUnknownFields());
        }

        public Builder login_get(Boolean r1) {
            this.login_get = r1.booleanValue();
            return this;
        }

        public Builder login_get_coin(Long r3) {
            this.login_get_coin = r3.longValue();
            return this;
        }

        public Builder play_game(Boolean r1) {
            this.play_game = r1.booleanValue();
            return this;
        }

        public Builder play_game_coin(Long r3) {
            this.play_game_coin = r3.longValue();
            return this;
        }

        public Builder play_game_coins_need_get(Long r3) {
            this.play_game_coins_need_get = r3.longValue();
            return this;
        }

        public Builder play_game_count(Long r3) {
            this.play_game_count = r3.longValue();
            return this;
        }

        public Builder play_game_max_count(Long r3) {
            this.play_game_max_count = r3.longValue();
            return this;
        }

        public Builder play_goldgame(Boolean r1) {
            this.play_goldgame = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetMoreCoinRsp> r0 = ProtoAdapter.newMessageAdapter(GetMoreCoinRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_LOGIN_GET = r1;
        DEFAULT_LOGIN_GET_COIN = 0L;
        DEFAULT_PLAY_GAME = r1;
        DEFAULT_PLAY_GAME_COIN = 0L;
        DEFAULT_PLAY_GOLDGAME = r1;
        DEFAULT_PLAY_GAME_COUNT = 0L;
        DEFAULT_PLAY_GAME_MAX_COUNT = 0L;
        DEFAULT_PLAY_GAME_COINS_NEED_GET = 0L;
    }

    public GetMoreCoinRsp(BaseRsp r12, Boolean r13, Long r14, Boolean r15, Long r16, Boolean r17, Long r18, Long r19, Long r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GetMoreCoinRsp(BaseRsp r2, Boolean r3, Long r4, Boolean r5, Long r6, Boolean r7, Long r8, Long r9, Long r10, ByteString r11) {
        super(ADAPTER, r11);
        this.base = r2;
        this.login_get = r3;
        this.login_get_coin = r4;
        this.play_game = r5;
        this.play_game_coin = r6;
        this.play_goldgame = r7;
        this.play_game_count = r8;
        this.play_game_max_count = r9;
        this.play_game_coins_need_get = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMoreCoinRsp) == true) goto L8;
        return false;
    L8:
        GetMoreCoinRsp r6 = (GetMoreCoinRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L29;
        if (Internal.equals(this.login_get, r6.login_get) == false) goto L29;
        if (Internal.equals(this.login_get_coin, r6.login_get_coin) == false) goto L29;
        if (Internal.equals(this.play_game, r6.play_game) == false) goto L29;
        if (Internal.equals(this.play_game_coin, r6.play_game_coin) == false) goto L29;
        if (Internal.equals(this.play_goldgame, r6.play_goldgame) == false) goto L29;
        if (Internal.equals(this.play_game_count, r6.play_game_count) == false) goto L29;
        if (Internal.equals(this.play_game_max_count, r6.play_game_max_count) == false) goto L29;
        if (Internal.equals(this.play_game_coins_need_get, r6.play_game_coins_need_get) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.login_get;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.login_get_coin;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.play_game;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.play_game_coin;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.play_goldgame;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.play_game_count;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.play_game_max_count;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.play_game_coins_need_get;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.base = this.base;
        r0.login_get = this.login_get.booleanValue();
        r0.login_get_coin = this.login_get_coin.longValue();
        r0.play_game = this.play_game.booleanValue();
        r0.play_game_coin = this.play_game_coin.longValue();
        r0.play_goldgame = this.play_goldgame.booleanValue();
        r0.play_game_count = this.play_game_count.longValue();
        r0.play_game_max_count = this.play_game_max_count.longValue();
        r0.play_game_coins_need_get = this.play_game_coins_need_get.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
