package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetInfoByFidRsp extends AndroidMessage<GetInfoByFidRsp, Builder> {
    public static final ProtoAdapter<GetInfoByFidRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetInfoByFidRsp> CREATOR = null;
    public static final Long DEFAULT_BALANCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long balance;

    @WireField(adapter = "net.ihago.money.api.family.GetInfoByFidRsp$CoffersDailyInfo#ADAPTER", tag = 16)
    public final CoffersDailyInfo daily;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetInfoByFidRsp, Builder> {
        public long balance;
        public CoffersDailyInfo daily;
        public Result result;

        public Builder() {
        }

        public Builder balance(Long r3) {
            this.balance = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetInfoByFidRsp build() {
            return new GetInfoByFidRsp(this.result, Long.valueOf(this.balance), this.daily, super.buildUnknownFields());
        }

        public Builder daily(CoffersDailyInfo r1) {
            this.daily = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    public static final class CoffersDailyInfo extends AndroidMessage<CoffersDailyInfo, Builder> {
        public static final ProtoAdapter<CoffersDailyInfo> ADAPTER = null;
        public static final Parcelable.Creator<CoffersDailyInfo> CREATOR = null;
        public static final Long DEFAULT_BUFF = null;
        public static final Long DEFAULT_INTEGRAL = null;
        public static final Long DEFAULT_REWARD = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 3)
        public final Long buff;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 2)
        public final Long integral;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 1)
        public final Long reward;

        public static final class Builder extends Message.Builder<CoffersDailyInfo, Builder> {
            public long buff;
            public long integral;
            public long reward;

            public Builder() {
            }

            public Builder buff(Long r3) {
                this.buff = r3.longValue();
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public CoffersDailyInfo build() {
                return new CoffersDailyInfo(Long.valueOf(this.reward), Long.valueOf(this.integral), Long.valueOf(this.buff), super.buildUnknownFields());
            }

            public Builder integral(Long r3) {
                this.integral = r3.longValue();
                return this;
            }

            public Builder reward(Long r3) {
                this.reward = r3.longValue();
                return this;
            }
        }

        static {
            ProtoAdapter<CoffersDailyInfo> r0 = ProtoAdapter.newMessageAdapter(CoffersDailyInfo.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_REWARD = 0L;
            DEFAULT_INTEGRAL = 0L;
            DEFAULT_BUFF = 0L;
        }

        public CoffersDailyInfo(Long r2, Long r3, Long r4) {
            this(r2, r3, r4, ByteString.EMPTY);
        }

        public CoffersDailyInfo(Long r2, Long r3, Long r4, ByteString r5) {
            super(ADAPTER, r5);
            this.reward = r2;
            this.integral = r3;
            this.buff = r4;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof CoffersDailyInfo) == true) goto L8;
            return false;
        L8:
            CoffersDailyInfo r6 = (CoffersDailyInfo) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L17:
            return false;
        L11:
            if (Internal.equals(this.reward, r6.reward) == false) goto L17;
            if (Internal.equals(this.integral, r6.integral) == false) goto L17;
            if (Internal.equals(this.buff, r6.buff) == false) goto L17;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L17;
            int r1 = unknownFields().hashCode() * 37;
            Long r2 = this.reward;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Long r6 = this.integral;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Long r9 = this.buff;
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
            r0.reward = this.reward.longValue();
            r0.integral = this.integral.longValue();
            r0.buff = this.buff.longValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    static {
        ProtoAdapter<GetInfoByFidRsp> r0 = ProtoAdapter.newMessageAdapter(GetInfoByFidRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BALANCE = 0L;
    }

    public GetInfoByFidRsp(Result r2, Long r3, CoffersDailyInfo r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetInfoByFidRsp(Result r2, Long r3, CoffersDailyInfo r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.balance = r3;
        this.daily = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetInfoByFidRsp) == true) goto L8;
        return false;
    L8:
        GetInfoByFidRsp r6 = (GetInfoByFidRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.balance, r6.balance) == false) goto L17;
        if (Internal.equals(this.daily, r6.daily) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.balance;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CoffersDailyInfo r9 = this.daily;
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
        r0.result = this.result;
        r0.balance = this.balance.longValue();
        r0.daily = this.daily;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
