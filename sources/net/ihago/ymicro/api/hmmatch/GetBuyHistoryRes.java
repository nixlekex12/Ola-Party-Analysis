package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBuyHistoryRes extends AndroidMessage<GetBuyHistoryRes, Builder> {
    public static final ProtoAdapter<GetBuyHistoryRes> ADAPTER = null;
    public static final Parcelable.Creator<GetBuyHistoryRes> CREATOR = null;
    public static final Long DEFAULT_EXPIRE_COUNT = null;
    public static final Long DEFAULT_LEFT_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long expire_count;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.BuyHistory#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<BuyHistory> history;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long left_count;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetBuyHistoryRes, Builder> {
        public long expire_count;
        public List<BuyHistory> history;
        public long left_count;
        public Page page;
        public Result result;

        public Builder() {
            this.history = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBuyHistoryRes build() {
            return new GetBuyHistoryRes(this.result, this.page, Long.valueOf(this.left_count), Long.valueOf(this.expire_count), this.history, super.buildUnknownFields());
        }

        public Builder expire_count(Long r3) {
            this.expire_count = r3.longValue();
            return this;
        }

        public Builder history(List<BuyHistory> r1) {
            Internal.checkElementsNotNull(r1);
            this.history = r1;
            return this;
        }

        public Builder left_count(Long r3) {
            this.left_count = r3.longValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBuyHistoryRes> r0 = ProtoAdapter.newMessageAdapter(GetBuyHistoryRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEFT_COUNT = 0L;
        DEFAULT_EXPIRE_COUNT = 0L;
    }

    public GetBuyHistoryRes(Result r8, Page r9, Long r10, Long r11, List<BuyHistory> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetBuyHistoryRes(Result r2, Page r3, Long r4, Long r5, List<BuyHistory> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.page = r3;
        this.left_count = r4;
        this.expire_count = r5;
        this.history = Internal.immutableCopyOf("history", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBuyHistoryRes) == true) goto L8;
        return false;
    L8:
        GetBuyHistoryRes r6 = (GetBuyHistoryRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (Internal.equals(this.left_count, r6.left_count) == false) goto L21;
        if (Internal.equals(this.expire_count, r6.expire_count) == false) goto L21;
        if (this.history.equals(r6.history) == false) goto L21;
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
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.left_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.expire_count;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.history.hashCode();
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
        r0.page = this.page;
        r0.left_count = this.left_count.longValue();
        r0.expire_count = this.expire_count.longValue();
        r0.history = Internal.copyOf(this.history);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
