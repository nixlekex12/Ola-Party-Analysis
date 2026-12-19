package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTabsRes extends AndroidMessage<GetTabsRes, Builder> {
    public static final ProtoAdapter<GetTabsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTabsRes> CREATOR = null;
    public static final Long DEFAULT_NOW = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = BuildConfig.VERSION_CODE)
    public final Map<Long, DressItem> makeup_colors;

    @WireField(adapter = "net.ihago.money.api.dressup.MallTab#ADAPTER", tag = 10)
    public final MallTab mall_tab;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long now;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Map<Long, Long> stocks;

    @WireField(adapter = "net.ihago.money.api.dressup.WardrobeTab#ADAPTER", tag = 11)
    public final WardrobeTab wardrobe_tab;

    public static final class Builder extends Message.Builder<GetTabsRes, Builder> {
        public Map<Long, DressItem> makeup_colors;
        public MallTab mall_tab;
        public long now;
        public Result result;
        public Map<Long, Long> stocks;
        public WardrobeTab wardrobe_tab;

        public Builder() {
            this.stocks = Internal.newMutableMap();
            this.makeup_colors = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabsRes build() {
            return new GetTabsRes(this.result, this.mall_tab, this.wardrobe_tab, this.stocks, Long.valueOf(this.now), this.makeup_colors, super.buildUnknownFields());
        }

        public Builder makeup_colors(Map<Long, DressItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.makeup_colors = r1;
            return this;
        }

        public Builder mall_tab(MallTab r1) {
            this.mall_tab = r1;
            return this;
        }

        public Builder now(Long r3) {
            this.now = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder stocks(Map<Long, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.stocks = r1;
            return this;
        }

        public Builder wardrobe_tab(WardrobeTab r1) {
            this.wardrobe_tab = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTabsRes> r0 = ProtoAdapter.newMessageAdapter(GetTabsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NOW = 0L;
    }

    public GetTabsRes(Result r9, MallTab r10, WardrobeTab r11, Map<Long, Long> r12, Long r13, Map<Long, DressItem> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetTabsRes(Result r2, MallTab r3, WardrobeTab r4, Map<Long, Long> r5, Long r6, Map<Long, DressItem> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.mall_tab = r3;
        this.wardrobe_tab = r4;
        this.stocks = Internal.immutableCopyOf("stocks", r5);
        this.now = r6;
        this.makeup_colors = Internal.immutableCopyOf("makeup_colors", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabsRes) == true) goto L8;
        return false;
    L8:
        GetTabsRes r6 = (GetTabsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.mall_tab, r6.mall_tab) == false) goto L23;
        if (Internal.equals(this.wardrobe_tab, r6.wardrobe_tab) == false) goto L23;
        if (this.stocks.equals(r6.stocks) == false) goto L23;
        if (Internal.equals(this.now, r6.now) == false) goto L23;
        if (this.makeup_colors.equals(r6.makeup_colors) == false) goto L23;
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
        MallTab r6 = this.mall_tab;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        WardrobeTab r9 = this.wardrobe_tab;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.stocks.hashCode()) * 37;
        Long r12 = this.now;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.makeup_colors.hashCode();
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
        r0.mall_tab = this.mall_tab;
        r0.wardrobe_tab = this.wardrobe_tab;
        r0.stocks = Internal.copyOf(this.stocks);
        r0.now = this.now.longValue();
        r0.makeup_colors = Internal.copyOf(this.makeup_colors);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
