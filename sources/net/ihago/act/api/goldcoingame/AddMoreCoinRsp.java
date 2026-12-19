package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AddMoreCoinRsp extends AndroidMessage<AddMoreCoinRsp, Builder> {
    public static final ProtoAdapter<AddMoreCoinRsp> ADAPTER = null;
    public static final Parcelable.Creator<AddMoreCoinRsp> CREATOR = null;
    public static final Integer DEFAULT_BALANCE = null;
    public static final Integer DEFAULT_COINS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer balance;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer coins;

    public static final class Builder extends Message.Builder<AddMoreCoinRsp, Builder> {
        public int balance;
        public BaseRsp base;
        public int coins;

        public Builder() {
        }

        public Builder balance(Integer r1) {
            this.balance = r1.intValue();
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
        public AddMoreCoinRsp build() {
            return new AddMoreCoinRsp(this.base, Integer.valueOf(this.coins), Integer.valueOf(this.balance), super.buildUnknownFields());
        }

        public Builder coins(Integer r1) {
            this.coins = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AddMoreCoinRsp> r0 = ProtoAdapter.newMessageAdapter(AddMoreCoinRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COINS = 0;
        DEFAULT_BALANCE = 0;
    }

    public AddMoreCoinRsp(BaseRsp r2, Integer r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AddMoreCoinRsp(BaseRsp r2, Integer r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.base = r2;
        this.coins = r3;
        this.balance = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddMoreCoinRsp) == true) goto L8;
        return false;
    L8:
        AddMoreCoinRsp r6 = (AddMoreCoinRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L17;
        if (Internal.equals(this.coins, r6.coins) == false) goto L17;
        if (Internal.equals(this.balance, r6.balance) == false) goto L17;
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
        Integer r6 = this.coins;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.balance;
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
        r0.base = this.base;
        r0.coins = this.coins.intValue();
        r0.balance = this.balance.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
