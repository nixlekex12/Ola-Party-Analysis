package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class LudoBarrage extends AndroidMessage<LudoBarrage, Builder> {
    public static final ProtoAdapter<LudoBarrage> ADAPTER = null;
    public static final Parcelable.Creator<LudoBarrage> CREATOR = null;
    public static final Integer DEFAULT_COIN_AMOUNT = null;
    public static final Integer DEFAULT_CONTINUE_WIN = null;
    public static final Integer DEFAULT_DIAMOND_AMOUNT = null;
    public static final MallType DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer coin_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer continue_win;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer diamond_amount;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.MallType#ADAPTER", tag = 2)
    public final MallType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<LudoBarrage, Builder> {
        private int _type_value;
        public int coin_amount;
        public int continue_win;
        public int diamond_amount;
        public MallType type;
        public long uid;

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
        public LudoBarrage build() {
            return new LudoBarrage(Long.valueOf(this.uid), this.type, this._type_value, Integer.valueOf(this.continue_win), Integer.valueOf(this.coin_amount), Integer.valueOf(this.diamond_amount), super.buildUnknownFields());
        }

        public Builder coin_amount(Integer r1) {
            this.coin_amount = r1.intValue();
            return this;
        }

        public Builder continue_win(Integer r1) {
            this.continue_win = r1.intValue();
            return this;
        }

        public Builder diamond_amount(Integer r1) {
            this.diamond_amount = r1.intValue();
            return this;
        }

        public Builder type(MallType r2) {
            this.type = r2;
            if (r2 == MallType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<LudoBarrage> r0 = ProtoAdapter.newMessageAdapter(LudoBarrage.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TYPE = MallType.kMallExchange;
        DEFAULT_CONTINUE_WIN = 0;
        DEFAULT_COIN_AMOUNT = 0;
        DEFAULT_DIAMOND_AMOUNT = 0;
    }

    public LudoBarrage(Long r9, MallType r10, int r11, Integer r12, Integer r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public LudoBarrage(Long r2, MallType r3, int r4, Integer r5, Integer r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_TYPE.getValue();
        this.uid = r2;
        this.type = r3;
        this._type_value = r4;
        this.continue_win = r5;
        this.coin_amount = r6;
        this.diamond_amount = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LudoBarrage) == true) goto L8;
        return false;
    L8:
        LudoBarrage r6 = (LudoBarrage) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L23;
        if (Internal.equals(this.continue_win, r6.continue_win) == false) goto L23;
        if (Internal.equals(this.coin_amount, r6.coin_amount) == false) goto L23;
        if (Internal.equals(this.diamond_amount, r6.diamond_amount) == false) goto L23;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        MallType r6 = this.type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._type_value) * 37;
        Integer r9 = this.continue_win;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.coin_amount;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.diamond_amount;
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
        r0.uid = this.uid.longValue();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.continue_win = this.continue_win.intValue();
        r0.coin_amount = this.coin_amount.intValue();
        r0.diamond_amount = this.diamond_amount.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
