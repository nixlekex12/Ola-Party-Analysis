package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LvConfigRsp extends AndroidMessage<LvConfigRsp, Builder> {
    public static final ProtoAdapter<LvConfigRsp> ADAPTER = null;
    public static final Parcelable.Creator<LvConfigRsp> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.fans_club.LvConfigRsp$JoinCondition#ADAPTER", tag = 3)
    public final JoinCondition condition;

    @WireField(adapter = "net.ihago.money.api.fans_club.LvConf#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<LvConf> lv_conf;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.fans_club.LvConf#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<LvConf> star_lv_conf;

    public static final class Builder extends Message.Builder<LvConfigRsp, Builder> {
        public JoinCondition condition;
        public List<LvConf> lv_conf;
        public Result result;
        public List<LvConf> star_lv_conf;

        public Builder() {
            this.lv_conf = Internal.newMutableList();
            this.star_lv_conf = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LvConfigRsp build() {
            return new LvConfigRsp(this.result, this.lv_conf, this.condition, this.star_lv_conf, super.buildUnknownFields());
        }

        public Builder condition(JoinCondition r1) {
            this.condition = r1;
            return this;
        }

        public Builder lv_conf(List<LvConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.lv_conf = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder star_lv_conf(List<LvConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.star_lv_conf = r1;
            return this;
        }
    }

    public static final class JoinCondition extends AndroidMessage<JoinCondition, Builder> {
        public static final ProtoAdapter<JoinCondition> ADAPTER = null;
        public static final Parcelable.Creator<JoinCondition> CREATOR = null;
        public static final Integer DEFAULT_GIFT_ID = null;
        public static final Long DEFAULT_NUM = null;
        public static final Float DEFAULT_PRICE = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 1)
        public final Integer gift_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 2)
        public final Long num;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
        public final Float price;

        public static final class Builder extends Message.Builder<JoinCondition, Builder> {
            public int gift_id;
            public long num;
            public float price;

            public Builder() {
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public JoinCondition build() {
                return new JoinCondition(Integer.valueOf(this.gift_id), Long.valueOf(this.num), Float.valueOf(this.price), super.buildUnknownFields());
            }

            public Builder gift_id(Integer r1) {
                this.gift_id = r1.intValue();
                return this;
            }

            public Builder num(Long r3) {
                this.num = r3.longValue();
                return this;
            }

            public Builder price(Float r1) {
                this.price = r1.floatValue();
                return this;
            }
        }

        static {
            ProtoAdapter<JoinCondition> r0 = ProtoAdapter.newMessageAdapter(JoinCondition.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_GIFT_ID = 0;
            DEFAULT_NUM = 0L;
            DEFAULT_PRICE = Float.valueOf(0.0f);
        }

        public JoinCondition(Integer r2, Long r3, Float r4) {
            this(r2, r3, r4, ByteString.EMPTY);
        }

        public JoinCondition(Integer r2, Long r3, Float r4, ByteString r5) {
            super(ADAPTER, r5);
            this.gift_id = r2;
            this.num = r3;
            this.price = r4;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof JoinCondition) == true) goto L8;
            return false;
        L8:
            JoinCondition r6 = (JoinCondition) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L17:
            return false;
        L11:
            if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L17;
            if (Internal.equals(this.num, r6.num) == false) goto L17;
            if (Internal.equals(this.price, r6.price) == false) goto L17;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L17;
            int r1 = unknownFields().hashCode() * 37;
            Integer r2 = this.gift_id;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Long r6 = this.num;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Float r9 = this.price;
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
            r0.gift_id = this.gift_id.intValue();
            r0.num = this.num.longValue();
            r0.price = this.price.floatValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<LvConfigRsp> r0 = ProtoAdapter.newMessageAdapter(LvConfigRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public LvConfigRsp(Result r7, List<LvConf> r8, JoinCondition r9, List<LvConf> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public LvConfigRsp(Result r2, List<LvConf> r3, JoinCondition r4, List<LvConf> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.lv_conf = Internal.immutableCopyOf("lv_conf", r3);
        this.condition = r4;
        this.star_lv_conf = Internal.immutableCopyOf("star_lv_conf", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LvConfigRsp) == true) goto L8;
        return false;
    L8:
        LvConfigRsp r6 = (LvConfigRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.lv_conf.equals(r6.lv_conf) == false) goto L19;
        if (Internal.equals(this.condition, r6.condition) == false) goto L19;
        if (this.star_lv_conf.equals(r6.star_lv_conf) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.lv_conf.hashCode()) * 37;
        JoinCondition r6 = this.condition;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.star_lv_conf.hashCode();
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
        r0.result = this.result;
        r0.lv_conf = Internal.copyOf(this.lv_conf);
        r0.condition = this.condition;
        r0.star_lv_conf = Internal.copyOf(this.star_lv_conf);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
