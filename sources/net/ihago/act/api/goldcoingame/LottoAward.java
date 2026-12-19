package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class LottoAward extends AndroidMessage<LottoAward, Builder> {
    public static final ProtoAdapter<LottoAward> ADAPTER = null;
    public static final Parcelable.Creator<LottoAward> CREATOR = null;
    public static final Integer DEFAULT_COINS = null;
    public static final Integer DEFAULT_CURRENCY = null;
    public static final String DEFAULT_CURRENCY_CODE = "";
    public static final String DEFAULT_OBJECT_NAME = "";
    public static final LottoAwardType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer currency;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String currency_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String object_name;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.LottoAwardType#ADAPTER", tag = 5)
    public final LottoAwardType type;

    public static final class Builder extends Message.Builder<LottoAward, Builder> {
        private int _type_value;
        public int coins;
        public int currency;
        public String currency_code;
        public String object_name;
        public LottoAwardType type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LottoAward build() {
            return new LottoAward(Integer.valueOf(this.coins), Integer.valueOf(this.currency), this.currency_code, this.object_name, this.type, this._type_value, super.buildUnknownFields());
        }

        public Builder coins(Integer r1) {
            this.coins = r1.intValue();
            return this;
        }

        public Builder currency(Integer r1) {
            this.currency = r1.intValue();
            return this;
        }

        public Builder currency_code(String r1) {
            this.currency_code = r1;
            return this;
        }

        public Builder object_name(String r1) {
            this.object_name = r1;
            return this;
        }

        public Builder type(LottoAwardType r2) {
            this.type = r2;
            if (r2 == LottoAwardType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<LottoAward> r0 = ProtoAdapter.newMessageAdapter(LottoAward.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COINS = 0;
        DEFAULT_CURRENCY = 0;
        DEFAULT_TYPE = LottoAwardType.kLottoTypeCoin;
    }

    public LottoAward(Integer r9, Integer r10, String r11, String r12, LottoAwardType r13, int r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public LottoAward(Integer r2, Integer r3, String r4, String r5, LottoAwardType r6, int r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_TYPE.getValue();
        this.coins = r2;
        this.currency = r3;
        this.currency_code = r4;
        this.object_name = r5;
        this.type = r6;
        this._type_value = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LottoAward) == true) goto L8;
        return false;
    L8:
        LottoAward r6 = (LottoAward) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.coins, r6.coins) == false) goto L23;
        if (Internal.equals(this.currency, r6.currency) == false) goto L23;
        if (Internal.equals(this.currency_code, r6.currency_code) == false) goto L23;
        if (Internal.equals(this.object_name, r6.object_name) == false) goto L23;
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L23;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.coins;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.currency;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.currency_code;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.object_name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        LottoAwardType r15 = this.type;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this._type_value;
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
        r0.coins = this.coins.intValue();
        r0.currency = this.currency.intValue();
        r0.currency_code = this.currency_code;
        r0.object_name = this.object_name;
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
