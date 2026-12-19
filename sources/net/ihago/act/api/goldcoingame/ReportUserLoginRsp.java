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
public final class ReportUserLoginRsp extends AndroidMessage<ReportUserLoginRsp, Builder> {
    public static final ProtoAdapter<ReportUserLoginRsp> ADAPTER = null;
    public static final Parcelable.Creator<ReportUserLoginRsp> CREATOR = null;
    public static final Long DEFAULT_BALANCE = null;
    public static final Integer DEFAULT_COINS = null;
    public static final Integer DEFAULT_GUEST_REGISTER_COINS = null;
    public static final GuestStrategy DEFAULT_GUEST_STRATEGY = null;
    public static final Boolean DEFAULT_HAS_PLAYED_COINGAME = null;
    public static final Integer DEFAULT_LOGIN_AWARD_COINS = null;
    public static final ReportLoginCode DEFAULT_LOGIN_CODE = null;
    public static final Boolean DEFAULT_NEED_HAGO_SHOW_OFFLINE = null;
    public static final Integer DEFAULT_OFFLINE_COINS = null;
    public static final Integer DEFAULT_SYSTEM_AWARD_COINS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _guest_strategy_value;
    private int _login_code_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long balance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer guest_register_coins;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GuestStrategy#ADAPTER", tag = 11)
    public final GuestStrategy guest_strategy;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean has_played_coingame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer login_award_coins;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ReportLoginCode#ADAPTER", tag = 2)
    public final ReportLoginCode login_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean need_hago_show_offline;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer offline_coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer system_award_coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Map<Integer, Integer> ticket_coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Map<Integer, Integer> unit_coins;

    public static final class Builder extends Message.Builder<ReportUserLoginRsp, Builder> {
        private int _guest_strategy_value;
        private int _login_code_value;
        public long balance;
        public BaseRsp base;
        public int coins;
        public int guest_register_coins;
        public GuestStrategy guest_strategy;
        public boolean has_played_coingame;
        public int login_award_coins;
        public ReportLoginCode login_code;
        public boolean need_hago_show_offline;
        public int offline_coins;
        public int system_award_coins;
        public Map<Integer, Integer> ticket_coins;
        public Map<Integer, Integer> unit_coins;

        public Builder() {
            this.unit_coins = Internal.newMutableMap();
            this.ticket_coins = Internal.newMutableMap();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._login_code_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._guest_strategy_value = r1;
            return r1;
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
        public ReportUserLoginRsp build() {
            return new ReportUserLoginRsp(this.base, this.login_code, this._login_code_value, Integer.valueOf(this.coins), Long.valueOf(this.balance), Boolean.valueOf(this.has_played_coingame), this.unit_coins, this.ticket_coins, Integer.valueOf(this.login_award_coins), Integer.valueOf(this.system_award_coins), Integer.valueOf(this.guest_register_coins), this.guest_strategy, this._guest_strategy_value, Boolean.valueOf(this.need_hago_show_offline), Integer.valueOf(this.offline_coins), super.buildUnknownFields());
        }

        public Builder coins(Integer r1) {
            this.coins = r1.intValue();
            return this;
        }

        public Builder guest_register_coins(Integer r1) {
            this.guest_register_coins = r1.intValue();
            return this;
        }

        public Builder guest_strategy(GuestStrategy r2) {
            this.guest_strategy = r2;
            if (r2 == GuestStrategy.UNRECOGNIZED) goto L5;
            this._guest_strategy_value = r2.getValue();
        L5:
            return this;
        }

        public Builder has_played_coingame(Boolean r1) {
            this.has_played_coingame = r1.booleanValue();
            return this;
        }

        public Builder login_award_coins(Integer r1) {
            this.login_award_coins = r1.intValue();
            return this;
        }

        public Builder login_code(ReportLoginCode r2) {
            this.login_code = r2;
            if (r2 == ReportLoginCode.UNRECOGNIZED) goto L5;
            this._login_code_value = r2.getValue();
        L5:
            return this;
        }

        public Builder need_hago_show_offline(Boolean r1) {
            this.need_hago_show_offline = r1.booleanValue();
            return this;
        }

        public Builder offline_coins(Integer r1) {
            this.offline_coins = r1.intValue();
            return this;
        }

        public Builder system_award_coins(Integer r1) {
            this.system_award_coins = r1.intValue();
            return this;
        }

        public Builder ticket_coins(Map<Integer, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.ticket_coins = r1;
            return this;
        }

        public Builder unit_coins(Map<Integer, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.unit_coins = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReportUserLoginRsp> r0 = ProtoAdapter.newMessageAdapter(ReportUserLoginRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOGIN_CODE = ReportLoginCode.kLoginNothing;
        DEFAULT_COINS = 0;
        DEFAULT_BALANCE = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_HAS_PLAYED_COINGAME = r1;
        DEFAULT_LOGIN_AWARD_COINS = 0;
        DEFAULT_SYSTEM_AWARD_COINS = 0;
        DEFAULT_GUEST_REGISTER_COINS = 0;
        DEFAULT_GUEST_STRATEGY = GuestStrategy.StrategyNone;
        DEFAULT_NEED_HAGO_SHOW_OFFLINE = r1;
        DEFAULT_OFFLINE_COINS = 0;
    }

    public ReportUserLoginRsp(BaseRsp r18, ReportLoginCode r19, int r20, Integer r21, Long r22, Boolean r23, Map<Integer, Integer> r24, Map<Integer, Integer> r25, Integer r26, Integer r27, Integer r28, GuestStrategy r29, int r30, Boolean r31, Integer r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public ReportUserLoginRsp(BaseRsp r4, ReportLoginCode r5, int r6, Integer r7, Long r8, Boolean r9, Map<Integer, Integer> r10, Map<Integer, Integer> r11, Integer r12, Integer r13, Integer r14, GuestStrategy r15, int r16, Boolean r17, Integer r18, ByteString r19) {
        super(ADAPTER, r19);
        this._login_code_value = DEFAULT_LOGIN_CODE.getValue();
        this._guest_strategy_value = DEFAULT_GUEST_STRATEGY.getValue();
        this.base = r4;
        this.login_code = r5;
        this._login_code_value = r6;
        this.coins = r7;
        this.balance = r8;
        this.has_played_coingame = r9;
        this.unit_coins = Internal.immutableCopyOf("unit_coins", r10);
        this.ticket_coins = Internal.immutableCopyOf("ticket_coins", r11);
        this.login_award_coins = r12;
        this.system_award_coins = r13;
        this.guest_register_coins = r14;
        this.guest_strategy = r15;
        this._guest_strategy_value = r16;
        this.need_hago_show_offline = r17;
        this.offline_coins = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportUserLoginRsp) == true) goto L8;
        return false;
    L8:
        ReportUserLoginRsp r6 = (ReportUserLoginRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L41;
        if (Internal.equals(this.login_code, r6.login_code) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._login_code_value), Integer.valueOf(r6._login_code_value)) == false) goto L41;
        if (Internal.equals(this.coins, r6.coins) == false) goto L41;
        if (Internal.equals(this.balance, r6.balance) == false) goto L41;
        if (Internal.equals(this.has_played_coingame, r6.has_played_coingame) == false) goto L41;
        if (this.unit_coins.equals(r6.unit_coins) == false) goto L41;
        if (this.ticket_coins.equals(r6.ticket_coins) == false) goto L41;
        if (Internal.equals(this.login_award_coins, r6.login_award_coins) == false) goto L41;
        if (Internal.equals(this.system_award_coins, r6.system_award_coins) == false) goto L41;
        if (Internal.equals(this.guest_register_coins, r6.guest_register_coins) == false) goto L41;
        if (Internal.equals(this.guest_strategy, r6.guest_strategy) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._guest_strategy_value), Integer.valueOf(r6._guest_strategy_value)) == false) goto L41;
        if (Internal.equals(this.need_hago_show_offline, r6.need_hago_show_offline) == false) goto L41;
        if (Internal.equals(this.offline_coins, r6.offline_coins) == false) goto L41;
        return true;
    }

    public final int getGuest_strategyValue() {
        return this._guest_strategy_value;
    }

    public final int getLogin_codeValue() {
        return this._login_code_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ReportLoginCode r6 = this.login_code;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._login_code_value) * 37;
        Integer r9 = this.coins;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.balance;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.has_played_coingame;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((((r14 + r16) * 37) + this.unit_coins.hashCode()) * 37) + this.ticket_coins.hashCode()) * 37;
        Integer r18 = this.login_award_coins;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.system_award_coins;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.guest_register_coins;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        GuestStrategy r27 = this.guest_strategy;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this._guest_strategy_value) * 37;
        Boolean r30 = this.need_hago_show_offline;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.offline_coins;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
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
    L49:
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
        r0.login_code = this.login_code;
        Builder.access$002(r0, this._login_code_value);
        r0.coins = this.coins.intValue();
        r0.balance = this.balance.longValue();
        r0.has_played_coingame = this.has_played_coingame.booleanValue();
        r0.unit_coins = Internal.copyOf(this.unit_coins);
        r0.ticket_coins = Internal.copyOf(this.ticket_coins);
        r0.login_award_coins = this.login_award_coins.intValue();
        r0.system_award_coins = this.system_award_coins.intValue();
        r0.guest_register_coins = this.guest_register_coins.intValue();
        r0.guest_strategy = this.guest_strategy;
        Builder.access$102(r0, this._guest_strategy_value);
        r0.need_hago_show_offline = this.need_hago_show_offline.booleanValue();
        r0.offline_coins = this.offline_coins.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
