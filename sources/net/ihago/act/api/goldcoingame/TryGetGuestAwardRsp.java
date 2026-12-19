package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TryGetGuestAwardRsp extends AndroidMessage<TryGetGuestAwardRsp, Builder> {
    public static final ProtoAdapter<TryGetGuestAwardRsp> ADAPTER = null;
    public static final Parcelable.Creator<TryGetGuestAwardRsp> CREATOR = null;
    public static final Long DEFAULT_BALANCE = null;
    public static final Integer DEFAULT_GUEST_REGISTER_COINS = null;
    public static final GuestStrategy DEFAULT_GUEST_STRATEGY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _guest_strategy_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long balance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer guest_register_coins;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GuestStrategy#ADAPTER", tag = 3)
    public final GuestStrategy guest_strategy;

    public static final class Builder extends Message.Builder<TryGetGuestAwardRsp, Builder> {
        private int _guest_strategy_value;
        public long balance;
        public BaseRsp base;
        public int guest_register_coins;
        public GuestStrategy guest_strategy;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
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
        public TryGetGuestAwardRsp build() {
            return new TryGetGuestAwardRsp(this.base, Integer.valueOf(this.guest_register_coins), this.guest_strategy, this._guest_strategy_value, Long.valueOf(this.balance), super.buildUnknownFields());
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
    }

    static {
        ProtoAdapter<TryGetGuestAwardRsp> r0 = ProtoAdapter.newMessageAdapter(TryGetGuestAwardRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GUEST_REGISTER_COINS = 0;
        DEFAULT_GUEST_STRATEGY = GuestStrategy.StrategyNone;
        DEFAULT_BALANCE = 0L;
    }

    public TryGetGuestAwardRsp(BaseRsp r8, Integer r9, GuestStrategy r10, int r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public TryGetGuestAwardRsp(BaseRsp r2, Integer r3, GuestStrategy r4, int r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_GUEST_STRATEGY.getValue();
        this.base = r2;
        this.guest_register_coins = r3;
        this.guest_strategy = r4;
        this._guest_strategy_value = r5;
        this.balance = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TryGetGuestAwardRsp) == true) goto L8;
        return false;
    L8:
        TryGetGuestAwardRsp r6 = (TryGetGuestAwardRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L21;
        if (Internal.equals(this.guest_register_coins, r6.guest_register_coins) == false) goto L21;
        if (Internal.equals(this.guest_strategy, r6.guest_strategy) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._guest_strategy_value), Integer.valueOf(r6._guest_strategy_value)) == false) goto L21;
        if (Internal.equals(this.balance, r6.balance) == false) goto L21;
        return true;
    }

    public final int getGuest_strategyValue() {
        return this._guest_strategy_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.guest_register_coins;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GuestStrategy r9 = this.guest_strategy;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._guest_strategy_value) * 37;
        Long r12 = this.balance;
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
        r0.base = this.base;
        r0.guest_register_coins = this.guest_register_coins.intValue();
        r0.guest_strategy = this.guest_strategy;
        Builder.access$002(r0, this._guest_strategy_value);
        r0.balance = this.balance.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
