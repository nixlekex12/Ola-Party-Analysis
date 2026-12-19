package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAnchorShowDataRes extends AndroidMessage<GetAnchorShowDataRes, Builder> {
    public static final ProtoAdapter<GetAnchorShowDataRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAnchorShowDataRes> CREATOR = null;
    public static final Long DEFAULT_GOLD_BEAN = null;
    public static final Double DEFAULT_GOLD_INCR_RATIO = null;
    public static final Long DEFAULT_SENDER_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long gold_bean;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 4)
    public final Double gold_incr_ratio;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sender_count;

    public static final class Builder extends Message.Builder<GetAnchorShowDataRes, Builder> {
        public long gold_bean;
        public double gold_incr_ratio;
        public Result result;
        public long sender_count;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAnchorShowDataRes build() {
            return new GetAnchorShowDataRes(this.result, Long.valueOf(this.sender_count), Long.valueOf(this.gold_bean), Double.valueOf(this.gold_incr_ratio), super.buildUnknownFields());
        }

        public Builder gold_bean(Long r3) {
            this.gold_bean = r3.longValue();
            return this;
        }

        public Builder gold_incr_ratio(Double r3) {
            this.gold_incr_ratio = r3.doubleValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sender_count(Long r3) {
            this.sender_count = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetAnchorShowDataRes> r0 = ProtoAdapter.newMessageAdapter(GetAnchorShowDataRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SENDER_COUNT = 0L;
        DEFAULT_GOLD_BEAN = 0L;
        DEFAULT_GOLD_INCR_RATIO = Double.valueOf(0.0d);
    }

    public GetAnchorShowDataRes(Result r7, Long r8, Long r9, Double r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetAnchorShowDataRes(Result r2, Long r3, Long r4, Double r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.sender_count = r3;
        this.gold_bean = r4;
        this.gold_incr_ratio = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAnchorShowDataRes) == true) goto L8;
        return false;
    L8:
        GetAnchorShowDataRes r6 = (GetAnchorShowDataRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.sender_count, r6.sender_count) == false) goto L19;
        if (Internal.equals(this.gold_bean, r6.gold_bean) == false) goto L19;
        if (Internal.equals(this.gold_incr_ratio, r6.gold_incr_ratio) == false) goto L19;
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
        Long r6 = this.sender_count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.gold_bean;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Double r12 = this.gold_incr_ratio;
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
        r0.sender_count = this.sender_count.longValue();
        r0.gold_bean = this.gold_bean.longValue();
        r0.gold_incr_ratio = this.gold_incr_ratio.doubleValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
