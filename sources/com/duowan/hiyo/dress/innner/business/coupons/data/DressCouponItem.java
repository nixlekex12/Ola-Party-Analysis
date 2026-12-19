package com.duowan.hiyo.dress.innner.business.coupons.data;

import com.duowan.hiyo.dress.innner.service.g;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.s1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.CommodityExtend;
import net.ihago.money.api.globalmetadata.MallCategory;
import net.ihago.money.api.globalmetadata.MallCouponCommentType;
import net.ihago.money.api.globalmetadata.MallCouponExtend;
import net.ihago.money.api.globalmetadata.MallCouponType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public class DressCouponItem extends e {

    @NotNull
    public static final a Companion = null;
    private long amount;

    @NotNull
    private MallCouponCommentType commentStyle;

    @NotNull
    private String comments;

    /* JADX INFO: renamed from: commodity, reason: collision with root package name */
    @KvoFieldAnnotation(name = "kvo_commodity")
    @Nullable
    private Commodity f839commodity;
    private long count;

    @NotNull
    private MallCouponType couponType;

    @NotNull
    private final String detailId;
    private long discount;

    @Nullable
    private Float expireDays;
    private long expireTs;
    private boolean hasLimitCategory;
    private boolean hasLimitCommodity;
    private boolean hasUsageLimit;

    @NotNull
    private final com.duowan.hiyo.virtualmall.resource.a key;

    @KvoFieldAnnotation(name = "kvo_categories")
    @Nullable
    private List<? extends g> limitCategories;

    @NotNull
    private List<com.duowan.hiyo.dress.innner.service.c> limitCategoryIds;

    @NotNull
    private List<com.duowan.hiyo.dress.innner.service.c> limitCommodityIds;

    @KvoFieldAnnotation(name = "kvo_goods")
    @Nullable
    private List<CommodityItem> limitGoods;

    @NotNull
    private String name;

    @NotNull
    private DressCouponState state;
    private long usageLimitAmount;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public DressCouponItem(@NotNull com.duowan.hiyo.virtualmall.resource.a r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "detailId");
        this.key = r2;
        this.detailId = r3;
        this.state = DressCouponState.NONE;
        this.name = "";
        this.couponType = MallCouponType.MallCouponTypeNone;
        this.limitCategoryIds = r.m();
        this.limitCommodityIds = r.m();
        this.commentStyle = MallCouponCommentType.MallCouponCommentTypeNone;
        this.comments = "";
    }

    private final void parseCommodity(Commodity r10) {
        String r0 = "";
        if (r10 == null) goto L8;
        Map<String, String> r3 = r10.languages;
        if (r3 == null) goto L8;
        String r4 = com.duowan.hiyo.virtualmall.resource.e.b(r3, null, 1, null);
        if (r4 == null) goto L8;
    L13:
        this.name = r4;
        if (h.C(r4) == false) goto L22;
        if (r10 == null) goto L17;
        String r5 = r10.name;
    L18:
        if (r5 == null) goto L21;
        r0 = r5;
    L21:
        this.name = r0;
        goto L22
    L17:
        r5 = null;
    L22:
        if (r10 == null) goto L39;
        CommodityExtend r11 = r10.commodity_extend;
        if (r11 == null) goto L40;
        MallCouponExtend r12 = r11.mall_coupon_extend;
        if (r12 == null) goto L41;
        MallCouponType r1 = r12.type;
        Intrinsics.checkNotNullExpressionValue(r1, "it.type");
        this.couponType = r1;
        Long r2 = r12.amount;
        Intrinsics.checkNotNullExpressionValue(r2, "it.amount");
        this.amount = r2.longValue();
        Long r6 = r12.discount;
        Intrinsics.checkNotNullExpressionValue(r6, "it.discount");
        this.discount = r6.longValue();
        Boolean r7 = r12.has_usage_limit;
        Intrinsics.checkNotNullExpressionValue(r7, "it.has_usage_limit");
        this.hasUsageLimit = r7.booleanValue();
        Long r8 = r12.usage_limit_amount;
        Intrinsics.checkNotNullExpressionValue(r8, "it.usage_limit_amount");
        this.usageLimitAmount = r8.longValue();
        Boolean r9 = r12.has_limit_category;
        Intrinsics.checkNotNullExpressionValue(r9, "it.has_limit_category");
        this.hasLimitCategory = r9.booleanValue();
        List<MallCategory> r13 = r12.limit_categories;
        Intrinsics.checkNotNullExpressionValue(r13, "it.limit_categories");
        ArrayList r14 = new ArrayList(r.w(r13, 10));
        Iterator<T> r15 = r13.iterator();
    L29:
        if (r15.hasNext() == false) goto L31;
        MallCategory r16 = (MallCategory) r15.next();
        Long r17 = r16.tab_id;
        Intrinsics.checkNotNullExpressionValue(r17, "it.tab_id");
        r14.add(new com.duowan.hiyo.dress.innner.service.c(r17.longValue(), r16.type.getValue()));
        goto L29
    L31:
        this.limitCategoryIds = r14;
        Boolean r18 = r12.has_limit_commodity;
        Intrinsics.checkNotNullExpressionValue(r18, "it.has_limit_commodity");
        this.hasLimitCommodity = r18.booleanValue();
        List<net.ihago.money.api.globalmetadata.CommodityItem> r19 = r12.limit_commodities;
        Intrinsics.checkNotNullExpressionValue(r19, "it.limit_commodities");
        ArrayList r20 = new ArrayList(r.w(r19, 10));
        Iterator<T> r21 = r19.iterator();
    L33:
        if (r21.hasNext() == false) goto L35;
        net.ihago.money.api.globalmetadata.CommodityItem r22 = (net.ihago.money.api.globalmetadata.CommodityItem) r21.next();
        Long r23 = r22.id;
        Intrinsics.checkNotNullExpressionValue(r23, "it.id");
        r20.add(new com.duowan.hiyo.dress.innner.service.c(r23.longValue(), r22.type.getValue()));
        goto L33
    L35:
        this.limitCommodityIds = r20;
        MallCouponCommentType r24 = r12.comment_type;
        Intrinsics.checkNotNullExpressionValue(r24, "it.comment_type");
        this.commentStyle = r24;
        Map<String, String> r110 = r12.comments;
        Intrinsics.checkNotNullExpressionValue(r110, "it.comments");
        this.comments = com.duowan.hiyo.virtualmall.resource.e.b(r110, null, 1, null);
        return;
    L41:
        return;
    L40:
        return;
    L39:
        return;
    L8:
        if (r10 == null) goto L10;
        r4 = r10.name;
    L11:
        if (r4 != null) goto L13;
        r4 = "";
        goto L13
    L10:
        r4 = null;
        goto L11
    }

    public final float expireDays() {
        if (this.expireDays != null) goto L5;
        this.expireDays = Float.valueOf((this.expireTs - (s1.k() / 1000.0f)) / 86400);
    L5:
        Float r0 = this.expireDays;
        Intrinsics.e(r0);
        return r0.floatValue();
    }

    public final long getAmount() {
        return this.amount;
    }

    @NotNull
    public final MallCouponCommentType getCommentStyle() {
        return this.commentStyle;
    }

    @NotNull
    public final String getComments() {
        return this.comments;
    }

    @Nullable
    public final Commodity getCommodity() {
        return this.f839commodity;
    }

    public final long getCount() {
        return this.count;
    }

    @NotNull
    public final MallCouponType getCouponType() {
        return this.couponType;
    }

    @NotNull
    public final String getDetailId() {
        return this.detailId;
    }

    public final long getDiscount() {
        return this.discount;
    }

    public final long getExpireTs() {
        return this.expireTs;
    }

    public final boolean getHasLimitCategory() {
        return this.hasLimitCategory;
    }

    public final boolean getHasLimitCommodity() {
        return this.hasLimitCommodity;
    }

    public final boolean getHasUsageLimit() {
        return this.hasUsageLimit;
    }

    @NotNull
    public final com.duowan.hiyo.virtualmall.resource.a getKey() {
        return this.key;
    }

    @Nullable
    public final List<g> getLimitCategories() {
        return this.limitCategories;
    }

    @NotNull
    public final List<com.duowan.hiyo.dress.innner.service.c> getLimitCategoryIds() {
        return this.limitCategoryIds;
    }

    @NotNull
    public final List<com.duowan.hiyo.dress.innner.service.c> getLimitCommodityIds() {
        return this.limitCommodityIds;
    }

    @Nullable
    public final List<CommodityItem> getLimitGoods() {
        return this.limitGoods;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final DressCouponState getState() {
        return this.state;
    }

    public final long getUsageLimitAmount() {
        return this.usageLimitAmount;
    }

    public final boolean isExpire() {
        long r0 = this.expireTs;
        if (r0 > 0) goto L5;
    L7:
        return false;
    L5:
        if (r0 >= (s1.k() / ((long) 1000))) goto L7;
        return true;
    }

    public final void setAmount(long r1) {
        this.amount = r1;
    }

    public final void setCommentStyle(@NotNull MallCouponCommentType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.commentStyle = r2;
    }

    public final void setComments(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.comments = r2;
    }

    public final void setCommodity(@Nullable Commodity r2) {
        parseCommodity(r2);
        setValue("kvo_commodity", r2);
    }

    public final void setCount(long r1) {
        this.count = r1;
    }

    public final void setCouponType(@NotNull MallCouponType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.couponType = r2;
    }

    public final void setDiscount(long r1) {
        this.discount = r1;
    }

    public final void setExpireTs(long r1) {
        this.expireTs = r1;
    }

    public final void setHasLimitCategory(boolean r1) {
        this.hasLimitCategory = r1;
    }

    public final void setHasLimitCommodity(boolean r1) {
        this.hasLimitCommodity = r1;
    }

    public final void setHasUsageLimit(boolean r1) {
        this.hasUsageLimit = r1;
    }

    public final void setLimitCategories(@Nullable List<? extends g> r2) {
        setValue("kvo_categories", r2);
    }

    public final void setLimitCategoryIds(@NotNull List<com.duowan.hiyo.dress.innner.service.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.limitCategoryIds = r2;
    }

    public final void setLimitCommodityIds(@NotNull List<com.duowan.hiyo.dress.innner.service.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.limitCommodityIds = r2;
    }

    public final void setLimitGoods(@Nullable List<CommodityItem> r2) {
        setValue("kvo_goods", r2);
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.name = r2;
    }

    public final void setState(@NotNull DressCouponState r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.state = r2;
    }

    public final void setUsageLimitAmount(long r1) {
        this.usageLimitAmount = r1;
    }

    @NotNull
    public String toString() {
        if (com.yy.base.utils.g.e() == false) goto L6;
        Objects.toString(this.key);
        Objects.toString(this.couponType);
        Objects.toString(this.commentStyle);
        Objects.toString(this.limitCategoryIds);
        Objects.toString(this.limitCommodityIds);
    L6:
        return "(id: " + this.key + ", detailId: " + this.detailId + ')';
    }
}
