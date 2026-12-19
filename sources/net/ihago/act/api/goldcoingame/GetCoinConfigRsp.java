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
public final class GetCoinConfigRsp extends AndroidMessage<GetCoinConfigRsp, Builder> {
    public static final ProtoAdapter<GetCoinConfigRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetCoinConfigRsp> CREATOR = null;
    public static final Integer DEFAULT_LOGIN_AWARD_COINS = null;
    public static final Integer DEFAULT_SYSTEM_AWARD_COINS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer login_award_coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer system_award_coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Map<Integer, Integer> ticket_coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Map<Integer, Integer> unit_coins;

    public static final class Builder extends Message.Builder<GetCoinConfigRsp, Builder> {
        public BaseRsp base;
        public int login_award_coins;
        public int system_award_coins;
        public Map<Integer, Integer> ticket_coins;
        public Map<Integer, Integer> unit_coins;

        public Builder() {
            this.unit_coins = Internal.newMutableMap();
            this.ticket_coins = Internal.newMutableMap();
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
        public GetCoinConfigRsp build() {
            return new GetCoinConfigRsp(this.base, Integer.valueOf(this.login_award_coins), Integer.valueOf(this.system_award_coins), this.unit_coins, this.ticket_coins, super.buildUnknownFields());
        }

        public Builder login_award_coins(Integer r1) {
            this.login_award_coins = r1.intValue();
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
        ProtoAdapter<GetCoinConfigRsp> r0 = ProtoAdapter.newMessageAdapter(GetCoinConfigRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LOGIN_AWARD_COINS = 0;
        DEFAULT_SYSTEM_AWARD_COINS = 0;
    }

    public GetCoinConfigRsp(BaseRsp r8, Integer r9, Integer r10, Map<Integer, Integer> r11, Map<Integer, Integer> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetCoinConfigRsp(BaseRsp r2, Integer r3, Integer r4, Map<Integer, Integer> r5, Map<Integer, Integer> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.base = r2;
        this.login_award_coins = r3;
        this.system_award_coins = r4;
        this.unit_coins = Internal.immutableCopyOf("unit_coins", r5);
        this.ticket_coins = Internal.immutableCopyOf("ticket_coins", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCoinConfigRsp) == true) goto L8;
        return false;
    L8:
        GetCoinConfigRsp r6 = (GetCoinConfigRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L21;
        if (Internal.equals(this.login_award_coins, r6.login_award_coins) == false) goto L21;
        if (Internal.equals(this.system_award_coins, r6.system_award_coins) == false) goto L21;
        if (this.unit_coins.equals(r6.unit_coins) == false) goto L21;
        if (this.ticket_coins.equals(r6.ticket_coins) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.login_award_coins;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.system_award_coins;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((((r8 + r3) * 37) + this.unit_coins.hashCode()) * 37) + this.ticket_coins.hashCode();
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
        r0.base = this.base;
        r0.login_award_coins = this.login_award_coins.intValue();
        r0.system_award_coins = this.system_award_coins.intValue();
        r0.unit_coins = Internal.copyOf(this.unit_coins);
        r0.ticket_coins = Internal.copyOf(this.ticket_coins);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
