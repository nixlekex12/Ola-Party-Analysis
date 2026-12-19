package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AddMoreCoinReq extends AndroidMessage<AddMoreCoinReq, Builder> {
    public static final ProtoAdapter<AddMoreCoinReq> ADAPTER = null;
    public static final Parcelable.Creator<AddMoreCoinReq> CREATOR = null;
    public static final MoreCoinType DEFAULT_COIN_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _coin_type_value;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.MoreCoinType#ADAPTER", tag = 2)
    public final MoreCoinType coin_type;

    public static final class Builder extends Message.Builder<AddMoreCoinReq, Builder> {
        private int _coin_type_value;
        public BaseReq base;
        public MoreCoinType coin_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._coin_type_value = r1;
            return r1;
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddMoreCoinReq build() {
            return new AddMoreCoinReq(this.base, this.coin_type, this._coin_type_value, super.buildUnknownFields());
        }

        public Builder coin_type(MoreCoinType r2) {
            this.coin_type = r2;
            if (r2 == MoreCoinType.UNRECOGNIZED) goto L5;
            this._coin_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<AddMoreCoinReq> r0 = ProtoAdapter.newMessageAdapter(AddMoreCoinReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COIN_TYPE = MoreCoinType.kUnKnown;
    }

    public AddMoreCoinReq(BaseReq r2, MoreCoinType r3, int r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AddMoreCoinReq(BaseReq r2, MoreCoinType r3, int r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_COIN_TYPE.getValue();
        this.base = r2;
        this.coin_type = r3;
        this._coin_type_value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddMoreCoinReq) == true) goto L8;
        return false;
    L8:
        AddMoreCoinReq r6 = (AddMoreCoinReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L17;
        if (Internal.equals(this.coin_type, r6.coin_type) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._coin_type_value), Integer.valueOf(r6._coin_type_value)) == false) goto L17;
        return true;
    }

    public final int getCoin_typeValue() {
        return this._coin_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        MoreCoinType r6 = this.coin_type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this._coin_type_value;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.coin_type = this.coin_type;
        Builder.access$002(r0, this._coin_type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
