package net.ihago.game.srv.result;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameUserInfo extends AndroidMessage<GameUserInfo, Builder> {
    public static final ProtoAdapter<GameUserInfo> ADAPTER = null;
    public static final Parcelable.Creator<GameUserInfo> CREATOR = null;
    public static final Long DEFAULT_TOTAL_GAMES = null;
    public static final Long DEFAULT_WIN_RATIO = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long total_games;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 1)
    public final UserInfo user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long win_ratio;

    public static final class Builder extends Message.Builder<GameUserInfo, Builder> {
        public long total_games;
        public UserInfo user;
        public long win_ratio;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameUserInfo build() {
            return new GameUserInfo(this.user, Long.valueOf(this.total_games), Long.valueOf(this.win_ratio), super.buildUnknownFields());
        }

        public Builder total_games(Long r3) {
            this.total_games = r3.longValue();
            return this;
        }

        public Builder user(UserInfo r1) {
            this.user = r1;
            return this;
        }

        public Builder win_ratio(Long r3) {
            this.win_ratio = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GameUserInfo> r0 = ProtoAdapter.newMessageAdapter(GameUserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL_GAMES = 0L;
        DEFAULT_WIN_RATIO = 0L;
    }

    public GameUserInfo(UserInfo r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GameUserInfo(UserInfo r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.user = r2;
        this.total_games = r3;
        this.win_ratio = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameUserInfo) == true) goto L8;
        return false;
    L8:
        GameUserInfo r6 = (GameUserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.user, r6.user) == false) goto L17;
        if (Internal.equals(this.total_games, r6.total_games) == false) goto L17;
        if (Internal.equals(this.win_ratio, r6.win_ratio) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        UserInfo r2 = this.user;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.total_games;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.win_ratio;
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
        r0.user = this.user;
        r0.total_games = this.total_games.longValue();
        r0.win_ratio = this.win_ratio.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
