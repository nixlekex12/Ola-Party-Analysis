package net.ihago.money.api.reward;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import moneycom.yy.hiyo.proto.EPrizeType;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Reward extends AndroidMessage<Reward, Builder> {
    public static final ProtoAdapter<Reward> ADAPTER = null;
    public static final Parcelable.Creator<Reward> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final Long DEFAULT_EXPIRE_SECONDS = null;
    public static final RewardClassify DEFAULT_REWARD_CLASSIFY = null;
    public static final Integer DEFAULT_REWARD_ID = null;
    public static final Float DEFAULT_REWARD_PRICE = null;
    public static final EPrizeType DEFAULT_REWARD_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _reward_classify_value;
    private int _reward_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long expire_seconds;

    @WireField(adapter = "net.ihago.money.api.reward.RewardClassify#ADAPTER", tag = 6)
    public final RewardClassify reward_classify;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer reward_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)
    public final Float reward_price;

    @WireField(adapter = "moneycom.yy.hiyo.proto.EPrizeType#ADAPTER", tag = 1)
    public final EPrizeType reward_type;

    public static final class Builder extends Message.Builder<Reward, Builder> {
        private int _reward_classify_value;
        private int _reward_type_value;
        public long amount;
        public long expire_seconds;
        public RewardClassify reward_classify;
        public int reward_id;
        public float reward_price;
        public EPrizeType reward_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._reward_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._reward_classify_value = r1;
            return r1;
        }

        public Builder amount(Long r3) {
            this.amount = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Reward build() {
            return new Reward(this.reward_type, this._reward_type_value, Integer.valueOf(this.reward_id), Long.valueOf(this.amount), Float.valueOf(this.reward_price), Long.valueOf(this.expire_seconds), this.reward_classify, this._reward_classify_value, super.buildUnknownFields());
        }

        public Builder expire_seconds(Long r3) {
            this.expire_seconds = r3.longValue();
            return this;
        }

        public Builder reward_classify(RewardClassify r2) {
            this.reward_classify = r2;
            if (r2 == RewardClassify.UNRECOGNIZED) goto L5;
            this._reward_classify_value = r2.getValue();
        L5:
            return this;
        }

        public Builder reward_id(Integer r1) {
            this.reward_id = r1.intValue();
            return this;
        }

        public Builder reward_price(Float r1) {
            this.reward_price = r1.floatValue();
            return this;
        }

        public Builder reward_type(EPrizeType r2) {
            this.reward_type = r2;
            if (r2 == EPrizeType.UNRECOGNIZED) goto L5;
            this._reward_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<Reward> r0 = ProtoAdapter.newMessageAdapter(Reward.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REWARD_TYPE = EPrizeType.EPrizeNone;
        DEFAULT_REWARD_ID = 0;
        DEFAULT_AMOUNT = 0L;
        DEFAULT_REWARD_PRICE = Float.valueOf(0.0f);
        DEFAULT_EXPIRE_SECONDS = 0L;
        DEFAULT_REWARD_CLASSIFY = RewardClassify.RewardClassifyNone;
    }

    public Reward(EPrizeType r11, int r12, Integer r13, Long r14, Float r15, Long r16, RewardClassify r17, int r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public Reward(EPrizeType r2, int r3, Integer r4, Long r5, Float r6, Long r7, RewardClassify r8, int r9, ByteString r10) {
        super(ADAPTER, r10);
        this._reward_type_value = DEFAULT_REWARD_TYPE.getValue();
        DEFAULT_REWARD_CLASSIFY.getValue();
        this.reward_type = r2;
        this._reward_type_value = r3;
        this.reward_id = r4;
        this.amount = r5;
        this.reward_price = r6;
        this.expire_seconds = r7;
        this.reward_classify = r8;
        this._reward_classify_value = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Reward) == true) goto L8;
        return false;
    L8:
        Reward r6 = (Reward) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.reward_type, r6.reward_type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._reward_type_value), Integer.valueOf(r6._reward_type_value)) == false) goto L27;
        if (Internal.equals(this.reward_id, r6.reward_id) == false) goto L27;
        if (Internal.equals(this.amount, r6.amount) == false) goto L27;
        if (Internal.equals(this.reward_price, r6.reward_price) == false) goto L27;
        if (Internal.equals(this.expire_seconds, r6.expire_seconds) == false) goto L27;
        if (Internal.equals(this.reward_classify, r6.reward_classify) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._reward_classify_value), Integer.valueOf(r6._reward_classify_value)) == false) goto L27;
        return true;
    }

    public final int getReward_classifyValue() {
        return this._reward_classify_value;
    }

    public final int getReward_typeValue() {
        return this._reward_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        EPrizeType r2 = this.reward_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._reward_type_value) * 37;
        Integer r6 = this.reward_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.amount;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Float r12 = this.reward_price;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.expire_seconds;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        RewardClassify r18 = this.reward_classify;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = ((r17 + r3) * 37) + this._reward_classify_value;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.reward_type = this.reward_type;
        Builder.access$002(r0, this._reward_type_value);
        r0.reward_id = this.reward_id.intValue();
        r0.amount = this.amount.longValue();
        r0.reward_price = this.reward_price.floatValue();
        r0.expire_seconds = this.expire_seconds.longValue();
        r0.reward_classify = this.reward_classify;
        Builder.access$102(r0, this._reward_classify_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
