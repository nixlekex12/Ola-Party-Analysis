package net.ihago.diamond.srv.share;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCurrencyRes extends AndroidMessage<GetCurrencyRes, Builder> {
    public static final ProtoAdapter<GetCurrencyRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCurrencyRes> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final Long DEFAULT_ENDTIME = null;
    public static final Long DEFAULT_HISTORYTOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long endTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long historyTotal;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetCurrencyRes, Builder> {
        public long amount;
        public long endTime;
        public long historyTotal;
        public Result result;

        public Builder() {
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
        public GetCurrencyRes build() {
            return new GetCurrencyRes(this.result, Long.valueOf(this.amount), Long.valueOf(this.endTime), Long.valueOf(this.historyTotal), super.buildUnknownFields());
        }

        public Builder endTime(Long r3) {
            this.endTime = r3.longValue();
            return this;
        }

        public Builder historyTotal(Long r3) {
            this.historyTotal = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCurrencyRes> r0 = ProtoAdapter.newMessageAdapter(GetCurrencyRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AMOUNT = 0L;
        DEFAULT_ENDTIME = 0L;
        DEFAULT_HISTORYTOTAL = 0L;
    }

    public GetCurrencyRes(Result r7, Long r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetCurrencyRes(Result r2, Long r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.amount = r3;
        this.endTime = r4;
        this.historyTotal = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCurrencyRes) == true) goto L8;
        return false;
    L8:
        GetCurrencyRes r6 = (GetCurrencyRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.amount, r6.amount) == false) goto L19;
        if (Internal.equals(this.endTime, r6.endTime) == false) goto L19;
        if (Internal.equals(this.historyTotal, r6.historyTotal) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.amount;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.endTime;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.historyTotal;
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
        r0.result = this.result;
        r0.amount = this.amount.longValue();
        r0.endTime = this.endTime.longValue();
        r0.historyTotal = this.historyTotal.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
