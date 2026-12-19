package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetUserResultCoinInfoRsp extends AndroidMessage<GetUserResultCoinInfoRsp, Builder> {
    public static final ProtoAdapter<GetUserResultCoinInfoRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetUserResultCoinInfoRsp> CREATOR = null;
    public static final Long DEFAULT_BALANCE = null;
    public static final Long DEFAULT_INC_COINS = null;
    public static final Boolean DEFAULT_IS_FIRST_COINGAME = null;
    public static final Long DEFAULT_LOGIN_AWARD = null;
    public static final GameResult DEFAULT_RET = null;
    public static final GameResultState DEFAULT_STATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _ret_value;
    private int _state_value;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.SystemAwardInfo#ADAPTER", tag = 6)
    public final SystemAwardInfo award;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long balance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long inc_coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_first_coingame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long login_award;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.UserResultInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Map<Long, UserResultInfo> others;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GameResult#ADAPTER", tag = 2)
    public final GameResult ret;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GameResultState#ADAPTER", tag = 5)
    public final GameResultState state;

    public static final class Builder extends Message.Builder<GetUserResultCoinInfoRsp, Builder> {
        private int _ret_value;
        private int _state_value;
        public SystemAwardInfo award;
        public long balance;
        public BaseRsp base;
        public long inc_coins;
        public boolean is_first_coingame;
        public long login_award;
        public Map<Long, UserResultInfo> others;
        public GameResult ret;
        public GameResultState state;

        public Builder() {
            this.others = Internal.newMutableMap();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._ret_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._state_value = r1;
            return r1;
        }

        public Builder award(SystemAwardInfo r1) {
            this.award = r1;
            return this;
        }

        public Builder balance(Long r3) {
            this.balance = r3.longValue();
            return this;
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
        public GetUserResultCoinInfoRsp build() {
            return new GetUserResultCoinInfoRsp(this.base, this.ret, this._ret_value, Long.valueOf(this.inc_coins), Long.valueOf(this.balance), this.state, this._state_value, this.award, Long.valueOf(this.login_award), Boolean.valueOf(this.is_first_coingame), this.others, super.buildUnknownFields());
        }

        public Builder inc_coins(Long r3) {
            this.inc_coins = r3.longValue();
            return this;
        }

        public Builder is_first_coingame(Boolean r1) {
            this.is_first_coingame = r1.booleanValue();
            return this;
        }

        public Builder login_award(Long r3) {
            this.login_award = r3.longValue();
            return this;
        }

        public Builder others(Map<Long, UserResultInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.others = r1;
            return this;
        }

        public Builder ret(GameResult r2) {
            this.ret = r2;
            if (r2 == GameResult.UNRECOGNIZED) goto L5;
            this._ret_value = r2.getValue();
        L5:
            return this;
        }

        public Builder state(GameResultState r2) {
            this.state = r2;
            if (r2 == GameResultState.UNRECOGNIZED) goto L5;
            this._state_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserResultCoinInfoRsp> r0 = ProtoAdapter.newMessageAdapter(GetUserResultCoinInfoRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RET = GameResult.kNone;
        DEFAULT_INC_COINS = 0L;
        DEFAULT_BALANCE = 0L;
        DEFAULT_STATE = GameResultState.kStateOk;
        DEFAULT_LOGIN_AWARD = 0L;
        DEFAULT_IS_FIRST_COINGAME = Boolean.FALSE;
    }

    public GetUserResultCoinInfoRsp(BaseRsp r14, GameResult r15, int r16, Long r17, Long r18, GameResultState r19, int r20, SystemAwardInfo r21, Long r22, Boolean r23, Map<Long, UserResultInfo> r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public GetUserResultCoinInfoRsp(BaseRsp r2, GameResult r3, int r4, Long r5, Long r6, GameResultState r7, int r8, SystemAwardInfo r9, Long r10, Boolean r11, Map<Long, UserResultInfo> r12, ByteString r13) {
        super(ADAPTER, r13);
        this._ret_value = DEFAULT_RET.getValue();
        DEFAULT_STATE.getValue();
        this.base = r2;
        this.ret = r3;
        this._ret_value = r4;
        this.inc_coins = r5;
        this.balance = r6;
        this.state = r7;
        this._state_value = r8;
        this.award = r9;
        this.login_award = r10;
        this.is_first_coingame = r11;
        this.others = Internal.immutableCopyOf("others", r12);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserResultCoinInfoRsp) == true) goto L8;
        return false;
    L8:
        GetUserResultCoinInfoRsp r6 = (GetUserResultCoinInfoRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L33;
        if (Internal.equals(this.ret, r6.ret) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._ret_value), Integer.valueOf(r6._ret_value)) == false) goto L33;
        if (Internal.equals(this.inc_coins, r6.inc_coins) == false) goto L33;
        if (Internal.equals(this.balance, r6.balance) == false) goto L33;
        if (Internal.equals(this.state, r6.state) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._state_value), Integer.valueOf(r6._state_value)) == false) goto L33;
        if (Internal.equals(this.award, r6.award) == false) goto L33;
        if (Internal.equals(this.login_award, r6.login_award) == false) goto L33;
        if (Internal.equals(this.is_first_coingame, r6.is_first_coingame) == false) goto L33;
        if (this.others.equals(r6.others) == false) goto L33;
        return true;
    }

    public final int getRetValue() {
        return this._ret_value;
    }

    public final int getStateValue() {
        return this._state_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        GameResult r6 = this.ret;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._ret_value) * 37;
        Long r9 = this.inc_coins;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.balance;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GameResultState r15 = this.state;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this._state_value) * 37;
        SystemAwardInfo r18 = this.award;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.login_award;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.is_first_coingame;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = ((r23 + r3) * 37) + this.others.hashCode();
        this.hashCode = r25;
        return r25;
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
    L37:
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
        r0.ret = this.ret;
        Builder.access$002(r0, this._ret_value);
        r0.inc_coins = this.inc_coins.longValue();
        r0.balance = this.balance.longValue();
        r0.state = this.state;
        Builder.access$102(r0, this._state_value);
        r0.award = this.award;
        r0.login_award = this.login_award.longValue();
        r0.is_first_coingame = this.is_first_coingame.booleanValue();
        r0.others = Internal.copyOf(this.others);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
