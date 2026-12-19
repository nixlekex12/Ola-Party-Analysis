package net.ihago.ymicro.api.hmmatch;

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
public final class GetMatchPriceRes extends AndroidMessage<GetMatchPriceRes, Builder> {
    public static final ProtoAdapter<GetMatchPriceRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMatchPriceRes> CREATOR = null;
    public static final String DEFAULT_BUY_ICON = "";
    public static final String DEFAULT_BUY_TIPS = "";
    public static final Long DEFAULT_DAY_FREE_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String buy_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String buy_tips;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long day_free_count;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.GiftPackage#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<GiftPackage> gift_package;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.RewardItem#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<RewardItem> nearby_price;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.RewardItem#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<RewardItem> recommend_price;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.RewardItem#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<RewardItem> soul_price;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.RewardItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RewardItem> voice_price;

    public static final class Builder extends Message.Builder<GetMatchPriceRes, Builder> {
        public String buy_icon;
        public String buy_tips;
        public long day_free_count;
        public List<GiftPackage> gift_package;
        public List<RewardItem> nearby_price;
        public List<RewardItem> recommend_price;
        public Result result;
        public List<RewardItem> soul_price;
        public List<RewardItem> voice_price;

        public Builder() {
            this.voice_price = Internal.newMutableList();
            this.recommend_price = Internal.newMutableList();
            this.nearby_price = Internal.newMutableList();
            this.soul_price = Internal.newMutableList();
            this.gift_package = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMatchPriceRes build() {
            return new GetMatchPriceRes(this.result, this.voice_price, this.recommend_price, this.nearby_price, this.soul_price, this.gift_package, this.buy_tips, this.buy_icon, Long.valueOf(this.day_free_count), super.buildUnknownFields());
        }

        public Builder buy_icon(String r1) {
            this.buy_icon = r1;
            return this;
        }

        public Builder buy_tips(String r1) {
            this.buy_tips = r1;
            return this;
        }

        public Builder day_free_count(Long r3) {
            this.day_free_count = r3.longValue();
            return this;
        }

        public Builder gift_package(List<GiftPackage> r1) {
            Internal.checkElementsNotNull(r1);
            this.gift_package = r1;
            return this;
        }

        public Builder nearby_price(List<RewardItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.nearby_price = r1;
            return this;
        }

        public Builder recommend_price(List<RewardItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.recommend_price = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder soul_price(List<RewardItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.soul_price = r1;
            return this;
        }

        public Builder voice_price(List<RewardItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.voice_price = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMatchPriceRes> r0 = ProtoAdapter.newMessageAdapter(GetMatchPriceRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DAY_FREE_COUNT = 0L;
    }

    public GetMatchPriceRes(Result r12, List<RewardItem> r13, List<RewardItem> r14, List<RewardItem> r15, List<RewardItem> r16, List<GiftPackage> r17, String r18, String r19, Long r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GetMatchPriceRes(Result r2, List<RewardItem> r3, List<RewardItem> r4, List<RewardItem> r5, List<RewardItem> r6, List<GiftPackage> r7, String r8, String r9, Long r10, ByteString r11) {
        super(ADAPTER, r11);
        this.result = r2;
        this.voice_price = Internal.immutableCopyOf("voice_price", r3);
        this.recommend_price = Internal.immutableCopyOf("recommend_price", r4);
        this.nearby_price = Internal.immutableCopyOf("nearby_price", r5);
        this.soul_price = Internal.immutableCopyOf("soul_price", r6);
        this.gift_package = Internal.immutableCopyOf("gift_package", r7);
        this.buy_tips = r8;
        this.buy_icon = r9;
        this.day_free_count = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMatchPriceRes) == true) goto L8;
        return false;
    L8:
        GetMatchPriceRes r6 = (GetMatchPriceRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L29;
        if (this.voice_price.equals(r6.voice_price) == false) goto L29;
        if (this.recommend_price.equals(r6.recommend_price) == false) goto L29;
        if (this.nearby_price.equals(r6.nearby_price) == false) goto L29;
        if (this.soul_price.equals(r6.soul_price) == false) goto L29;
        if (this.gift_package.equals(r6.gift_package) == false) goto L29;
        if (Internal.equals(this.buy_tips, r6.buy_tips) == false) goto L29;
        if (Internal.equals(this.buy_icon, r6.buy_icon) == false) goto L29;
        if (Internal.equals(this.day_free_count, r6.day_free_count) == false) goto L29;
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
        int r5 = (((((((((((r1 + r4) * 37) + this.voice_price.hashCode()) * 37) + this.recommend_price.hashCode()) * 37) + this.nearby_price.hashCode()) * 37) + this.soul_price.hashCode()) * 37) + this.gift_package.hashCode()) * 37;
        String r6 = this.buy_tips;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.buy_icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.day_free_count;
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
        r0.voice_price = Internal.copyOf(this.voice_price);
        r0.recommend_price = Internal.copyOf(this.recommend_price);
        r0.nearby_price = Internal.copyOf(this.nearby_price);
        r0.soul_price = Internal.copyOf(this.soul_price);
        r0.gift_package = Internal.copyOf(this.gift_package);
        r0.buy_tips = this.buy_tips;
        r0.buy_icon = this.buy_icon;
        r0.day_free_count = this.day_free_count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
