package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UserResultInfo extends AndroidMessage<UserResultInfo, Builder> {
    public static final ProtoAdapter<UserResultInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserResultInfo> CREATOR = null;
    public static final Long DEFAULT_BALANCE = null;
    public static final Long DEFAULT_INC_COINS = null;
    public static final GameResult DEFAULT_RET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _ret_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long balance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long inc_coins;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GameResult#ADAPTER", tag = 1)
    public final GameResult ret;

    public static final class Builder extends Message.Builder<UserResultInfo, Builder> {
        private int _ret_value;
        public long balance;
        public long inc_coins;
        public GameResult ret;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._ret_value = r1;
            return r1;
        }

        public Builder balance(Long r3) {
            this.balance = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserResultInfo build() {
            return new UserResultInfo(this.ret, this._ret_value, Long.valueOf(this.inc_coins), Long.valueOf(this.balance), super.buildUnknownFields());
        }

        public Builder inc_coins(Long r3) {
            this.inc_coins = r3.longValue();
            return this;
        }

        public Builder ret(GameResult r2) {
            this.ret = r2;
            if (r2 == GameResult.UNRECOGNIZED) goto L5;
            this._ret_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<UserResultInfo> r0 = ProtoAdapter.newMessageAdapter(UserResultInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RET = GameResult.kNone;
        DEFAULT_INC_COINS = 0L;
        DEFAULT_BALANCE = 0L;
    }

    public UserResultInfo(GameResult r7, int r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UserResultInfo(GameResult r2, int r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_RET.getValue();
        this.ret = r2;
        this._ret_value = r3;
        this.inc_coins = r4;
        this.balance = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserResultInfo) == true) goto L8;
        return false;
    L8:
        UserResultInfo r6 = (UserResultInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.ret, r6.ret) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._ret_value), Integer.valueOf(r6._ret_value)) == false) goto L19;
        if (Internal.equals(this.inc_coins, r6.inc_coins) == false) goto L19;
        if (Internal.equals(this.balance, r6.balance) == false) goto L19;
        return true;
    }

    public final int getRetValue() {
        return this._ret_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        GameResult r2 = this.ret;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._ret_value) * 37;
        Long r6 = this.inc_coins;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.balance;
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
        r0.ret = this.ret;
        Builder.access$002(r0, this._ret_value);
        r0.inc_coins = this.inc_coins.longValue();
        r0.balance = this.balance.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
