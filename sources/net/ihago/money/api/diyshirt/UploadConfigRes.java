package net.ihago.money.api.diyshirt;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.CommodityReward;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UploadConfigRes extends AndroidMessage<UploadConfigRes, Builder> {
    public static final ProtoAdapter<UploadConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<UploadConfigRes> CREATOR = null;
    public static final Long DEFAULT_CRYSTAL = null;
    public static final Integer DEFAULT_STICKER_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "commodity.CommodityReward#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<CommodityReward> base_commodity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> colors;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long crystal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 14)
    public final List<String> public_rules;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 13)
    public final List<String> recommend_color;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer sticker_limit;

    public static final class Builder extends Message.Builder<UploadConfigRes, Builder> {
        public List<CommodityReward> base_commodity;
        public List<String> colors;
        public long crystal;
        public List<String> public_rules;
        public List<String> recommend_color;
        public Result result;
        public int sticker_limit;

        public Builder() {
            this.base_commodity = Internal.newMutableList();
            this.colors = Internal.newMutableList();
            this.recommend_color = Internal.newMutableList();
            this.public_rules = Internal.newMutableList();
        }

        public Builder base_commodity(List<CommodityReward> r1) {
            Internal.checkElementsNotNull(r1);
            this.base_commodity = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UploadConfigRes build() {
            return new UploadConfigRes(this.result, Long.valueOf(this.crystal), this.base_commodity, this.colors, this.recommend_color, this.public_rules, Integer.valueOf(this.sticker_limit), super.buildUnknownFields());
        }

        public Builder colors(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.colors = r1;
            return this;
        }

        public Builder crystal(Long r3) {
            this.crystal = r3.longValue();
            return this;
        }

        public Builder public_rules(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.public_rules = r1;
            return this;
        }

        public Builder recommend_color(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.recommend_color = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder sticker_limit(Integer r1) {
            this.sticker_limit = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UploadConfigRes> r0 = ProtoAdapter.newMessageAdapter(UploadConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CRYSTAL = 0L;
        DEFAULT_STICKER_LIMIT = 0;
    }

    public UploadConfigRes(Result r10, Long r11, List<CommodityReward> r12, List<String> r13, List<String> r14, List<String> r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public UploadConfigRes(Result r2, Long r3, List<CommodityReward> r4, List<String> r5, List<String> r6, List<String> r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.crystal = r3;
        this.base_commodity = Internal.immutableCopyOf("base_commodity", r4);
        this.colors = Internal.immutableCopyOf("colors", r5);
        this.recommend_color = Internal.immutableCopyOf("recommend_color", r6);
        this.public_rules = Internal.immutableCopyOf("public_rules", r7);
        this.sticker_limit = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UploadConfigRes) == true) goto L8;
        return false;
    L8:
        UploadConfigRes r6 = (UploadConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.crystal, r6.crystal) == false) goto L25;
        if (this.base_commodity.equals(r6.base_commodity) == false) goto L25;
        if (this.colors.equals(r6.colors) == false) goto L25;
        if (this.recommend_color.equals(r6.recommend_color) == false) goto L25;
        if (this.public_rules.equals(r6.public_rules) == false) goto L25;
        if (Internal.equals(this.sticker_limit, r6.sticker_limit) == false) goto L25;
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
        Long r6 = this.crystal;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((((((r5 + r7) * 37) + this.base_commodity.hashCode()) * 37) + this.colors.hashCode()) * 37) + this.recommend_color.hashCode()) * 37) + this.public_rules.hashCode()) * 37;
        Integer r9 = this.sticker_limit;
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
        r0.crystal = this.crystal.longValue();
        r0.base_commodity = Internal.copyOf(this.base_commodity);
        r0.colors = Internal.copyOf(this.colors);
        r0.recommend_color = Internal.copyOf(this.recommend_color);
        r0.public_rules = Internal.copyOf(this.public_rules);
        r0.sticker_limit = this.sticker_limit.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
