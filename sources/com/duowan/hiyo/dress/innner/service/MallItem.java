package com.duowan.hiyo.dress.innner.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.s1;
import commodity.CommodityType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.BannerItem;
import net.ihago.money.api.dressup.PriceItem;
import net.ihago.money.api.dressup.RenewInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class MallItem extends MallBaseItem {

    @NotNull
    public static final a Companion = null;
    private final long allStock;

    @Nullable
    private final List<BannerItem> banners;
    private long collectTs;
    private boolean collected;
    private final int discount;
    private final long downTimestamp;

    @NotNull
    private final c key;
    private final long originalPrice;

    @Nullable
    private SubMallTab parentTab;
    private final long price;

    @NotNull
    private final List<PriceItem> priceList;

    @NotNull
    private final RenewInfo renewalInfo;
    private long stock;
    private final long upTimestamp;
    private long validSeconds;
    private final long version;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ MallItem c(a r0, net.ihago.money.api.dressup.MallItem r1, SubMallTab r2, int r3, int r4, Object r5) {
            if ((r4 & 4) == 0) goto L6;
            r3 = -1;
        L6:
            return r0.b(r1, r2, r3);
        }

        private final RenewInfo d(RenewInfo r1) {
            return r1;
        }

        @NotNull
        public final MallItem a(@NotNull MallItem r26, @Nullable SubMallTab r27) {
            Intrinsics.checkNotNullParameter(r26, RemoteMessageConst.FROM);
            MallItem r15 = new MallItem(r26.getKey(), r26.getVersion(), r26.getPrice(), r26.getOriginalPrice(), r26.getDiscount(), r26.getUpTimestamp(), r26.getDownTimestamp(), r27, r26.getValidSeconds(), r26.getStock(), r26.getBanners(), r26.getPriceList(), r26.getCollected(), r26.getCollectTs(), r26.getRenewalInfo());
            r15.setLabels(r26.getLabels());
            r15.setIcon(r26.getIcon());
            r15.setIconType(r26.getIconType());
            r15.setParentTab(r26.getParentTab());
            r15.setBuyed(r26.isBuyed());
            r15.setName(r26.getName());
            r15.setColor(r26.getColor());
            r15.setCommodityItem(r26.getCommodityItem());
            return r15;
        }

        @NotNull
        public final MallItem b(@NotNull net.ihago.money.api.dressup.MallItem r27, @Nullable SubMallTab r28, int r29) {
            Intrinsics.checkNotNullParameter(r27, RemoteMessageConst.FROM);
            Long r2 = r27.id;
            Intrinsics.checkNotNullExpressionValue(r2, "from.id");
            long r4 = r2.longValue();
            if (r28 == null) goto L7;
            c r3 = r28.getKey();
            if (r3 == null) goto L7;
            int r5 = r3.a();
        L8:
            c r6 = new c(r4, r5);
            Long r7 = r27.ver;
            Intrinsics.checkNotNullExpressionValue(r7, "from.ver");
            long r8 = r7.longValue();
            Long r9 = r27.price;
            Intrinsics.checkNotNullExpressionValue(r9, "from.price");
            long r10 = r9.longValue();
            Long r11 = r27.original_price;
            Intrinsics.checkNotNullExpressionValue(r11, "from.original_price");
            long r12 = r11.longValue();
            Long r13 = r27.discount;
            Intrinsics.checkNotNullExpressionValue(r13, "from.discount");
            long r14 = r13.longValue();
            if (1 <= r14) goto L11;
        L13:
            boolean r15 = false;
        L14:
            if (r15 == false) goto L16;
            int r16 = (int) r27.discount.longValue();
        L17:
            Long r17 = r27.up_timestamp;
            Intrinsics.checkNotNullExpressionValue(r17, "from.up_timestamp");
            long r18 = r17.longValue();
            Long r19 = r27.down_timestamp;
            Intrinsics.checkNotNullExpressionValue(r19, "from.down_timestamp");
            long r110 = r19.longValue();
            Long r20 = r27.valid_seconds;
            Intrinsics.checkNotNullExpressionValue(r20, "from.valid_seconds");
            long r111 = r20.longValue();
            Long r21 = r27.stock;
            Intrinsics.checkNotNullExpressionValue(r21, "from.stock");
            long r112 = r21.longValue();
            List<BannerItem> r22 = r27.banners;
            List<PriceItem> r23 = r27.price_items;
            Intrinsics.checkNotNullExpressionValue(r23, "from.price_items");
            Boolean r24 = r27.wishing;
            Intrinsics.checkNotNullExpressionValue(r24, "from.wishing");
            boolean r25 = r24.booleanValue();
            Long r26 = r27.wish_ts;
            Intrinsics.checkNotNullExpressionValue(r26, "from.wish_ts");
            long r210 = r26.longValue();
            RenewInfo r30 = r27.renew;
            Intrinsics.checkNotNullExpressionValue(r30, "from.renew");
            MallItem r1 = new MallItem(r6, r8, r10, r12, r16, r18, r110, r28, r111, r112, r22, r23, r25, r210, d(r30));
            List<Integer> r0 = r27.labels;
            Intrinsics.checkNotNullExpressionValue(r0, "from.labels");
            ArrayList r31 = new ArrayList(r.w(r0, 10));
            Iterator<T> r32 = r0.iterator();
        L19:
            if (r32.hasNext() == false) goto L21;
            r31.add(Long.valueOf(((Integer) r32.next()).intValue()));
            goto L19
        L21:
            r1.setLabels(r31);
            return r1;
        L16:
            r16 = 0;
            goto L17
        L11:
            if (r14 >= 100) goto L13;
            r15 = true;
        L7:
            r5 = r29;
            goto L8
        }
    }

    static {
        Companion = new a(null);
    }

    public MallItem(@NotNull c r7, long r8, long r10, long r12, int r14, long r15, long r17, @Nullable SubMallTab r19, long r20, long r22, @Nullable List<BannerItem> r24, @NotNull List<PriceItem> r25, boolean r26, long r27, @NotNull RenewInfo r29) {
        Intrinsics.checkNotNullParameter(r7, "key");
        Intrinsics.checkNotNullParameter(r25, "priceList");
        Intrinsics.checkNotNullParameter(r29, "renewalInfo");
        super(r7);
        this.key = r7;
        this.version = r8;
        this.price = r10;
        this.originalPrice = r12;
        this.discount = r14;
        this.upTimestamp = r15;
        this.downTimestamp = r17;
        this.parentTab = r19;
        this.validSeconds = r20;
        this.allStock = r22;
        this.banners = r24;
        this.priceList = r25;
        this.collected = r26;
        this.collectTs = r27;
        this.renewalInfo = r29;
    }

    public /* synthetic */ MallItem(c r26, long r27, long r29, long r31, int r33, long r34, long r36, SubMallTab r38, long r39, long r41, List r43, List r44, boolean r45, long r46, RenewInfo r48, int r49, DefaultConstructorMarker r50) {
        if ((r49 & 16) == 0) goto L5;
        int r9 = 0;
    L6:
        this(r26, r27, r29, r31, r9, r34, r36, r38, r39, r41, r43, r44, r45, r46, r48);
        return;
    L5:
        r9 = r33;
        goto L6
    }

    public final long getAllStock() {
        return this.allStock;
    }

    @Nullable
    public final List<BannerItem> getBanners() {
        return this.banners;
    }

    public final long getCollectTs() {
        return this.collectTs;
    }

    public final boolean getCollected() {
        return this.collected;
    }

    public final int getDiscount() {
        return this.discount;
    }

    public final long getDownTimestamp() {
        return this.downTimestamp;
    }

    @Override // com.duowan.hiyo.dress.innner.service.MallBaseItem
    @NotNull
    public c getKey() {
        return this.key;
    }

    public final long getOriginalPrice() {
        return this.originalPrice;
    }

    @Override // com.duowan.hiyo.dress.innner.service.MallBaseItem
    @Nullable
    public SubMallTab getParentTab() {
        return this.parentTab;
    }

    public final long getPrice() {
        return this.price;
    }

    @NotNull
    public final List<PriceItem> getPriceList() {
        return this.priceList;
    }

    @NotNull
    public final RenewInfo getRenewalInfo() {
        return this.renewalInfo;
    }

    public final long getStock() {
        return this.stock;
    }

    @NotNull
    public final String getTopAndSubTabTitle() {
        if (getKey().a() == CommodityType.CommodityTypeMount.getValue()) goto L5;
        SubMallTab r0 = getParentTab();
        String r1 = null;
        if (r0 == null) goto L9;
        String r2 = r0.getName();
    L10:
        String r3 = "";
        if (r2 != null) goto L13;
        r2 = "";
    L13:
        SubMallTab r4 = getParentTab();
        if (r4 == null) goto L18;
        TopMallTab r5 = r4.getTopTab();
        if (r5 == null) goto L18;
        r1 = r5.getName();
    L18:
        if (r1 == null) goto L22;
        r3 = r1;
    L22:
        return kotlin.text.h.A0(kotlin.text.h.y0(r3 + '/' + r2, "/"), "/");
    L9:
        r2 = null;
        goto L10
    L5:
        return getName();
    }

    public final long getUpTimestamp() {
        return this.upTimestamp;
    }

    public final long getValidSeconds() {
        return this.validSeconds;
    }

    public final long getVersion() {
        return this.version;
    }

    public final boolean needRemove(long r9) {
        boolean r2 = true;
        if (this.allStock > 0) goto L5;
    L7:
        boolean r10 = false;
    L8:
        long r0 = this.downTimestamp;
        if (r0 > 0) goto L11;
    L13:
        boolean r11 = false;
    L14:
        if (r10 == true) goto L18;
        if (r11 == true) goto L18;
        r2 = false;
    L18:
        if (r2 == false) goto L20;
        com.yy.base.logger.m.l("FTDressMallItem", "needRemove id:" + getKey() + " stockDisable: " + r10 + ", timeDisable: " + r11, new Object[0]);
    L20:
        return r2;
    L11:
        if (r0 >= (s1.l() / ((long) 1000))) goto L13;
        r11 = true;
        goto L14
    L5:
        if (r9 > 0) goto L7;
        r10 = true;
        goto L8
    }

    public final void setCollectTs(long r1) {
        this.collectTs = r1;
    }

    public final void setCollected(boolean r1) {
        this.collected = r1;
    }

    @Override // com.duowan.hiyo.dress.innner.service.MallBaseItem
    public void setParentTab(@Nullable SubMallTab r1) {
        this.parentTab = r1;
    }

    public final void setStock(long r1) {
        this.stock = r1;
    }

    public final void setValidSeconds(long r1) {
        this.validSeconds = r1;
    }
}
