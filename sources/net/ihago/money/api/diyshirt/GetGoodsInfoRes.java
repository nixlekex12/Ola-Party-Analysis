package net.ihago.money.api.diyshirt;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGoodsInfoRes extends AndroidMessage<GetGoodsInfoRes, Builder> {
    public static final ProtoAdapter<GetGoodsInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGoodsInfoRes> CREATOR = null;
    public static final String DEFAULT_NO = "";
    public static final Long DEFAULT_SALES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 5)
    public final UserInfo creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String no;

    @WireField(adapter = "net.ihago.money.api.diyshirt.Price#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<Price> prices;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 3)
    public final Reward reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long sales;

    public static final class Builder extends Message.Builder<GetGoodsInfoRes, Builder> {
        public UserInfo creator;
        public String no;
        public List<Price> prices;
        public Result result;
        public Reward reward;
        public long sales;

        public Builder() {
            this.prices = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGoodsInfoRes build() {
            return new GetGoodsInfoRes(this.result, this.no, this.reward, this.prices, this.creator, Long.valueOf(this.sales), super.buildUnknownFields());
        }

        public Builder creator(UserInfo r1) {
            this.creator = r1;
            return this;
        }

        public Builder no(String r1) {
            this.no = r1;
            return this;
        }

        public Builder prices(List<Price> r1) {
            Internal.checkElementsNotNull(r1);
            this.prices = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }

        public Builder sales(Long r3) {
            this.sales = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGoodsInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetGoodsInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SALES = 0L;
    }

    public GetGoodsInfoRes(Result r9, String r10, Reward r11, List<Price> r12, UserInfo r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetGoodsInfoRes(Result r2, String r3, Reward r4, List<Price> r5, UserInfo r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.no = r3;
        this.reward = r4;
        this.prices = Internal.immutableCopyOf("prices", r5);
        this.creator = r6;
        this.sales = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGoodsInfoRes) == true) goto L8;
        return false;
    L8:
        GetGoodsInfoRes r6 = (GetGoodsInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.no, r6.no) == false) goto L23;
        if (Internal.equals(this.reward, r6.reward) == false) goto L23;
        if (this.prices.equals(r6.prices) == false) goto L23;
        if (Internal.equals(this.creator, r6.creator) == false) goto L23;
        if (Internal.equals(this.sales, r6.sales) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.no;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Reward r9 = this.reward;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.prices.hashCode()) * 37;
        UserInfo r12 = this.creator;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.sales;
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
        r0.result = this.result;
        r0.no = this.no;
        r0.reward = this.reward;
        r0.prices = Internal.copyOf(this.prices);
        r0.creator = this.creator;
        r0.sales = this.sales.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
