package com.duowan.hiyo.dress.innner.business.coupons.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.i0;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponState;
import com.duowan.hiyo.dress.innner.service.g;
import com.duowan.hiyo.dress.utils.CountDownTextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.globalmetadata.MallCouponCommentType;
import net.ihago.money.api.globalmetadata.MallCouponType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponCardRightView extends YYConstraintLayout implements com.duowan.hiyo.dress.innner.business.coupons.data.b {

    @NotNull
    public static final a h = null;

    @NotNull
    private final i0 d;

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.coupons.data.a f;
    private boolean g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[MallCouponCommentType.values().length];
            r0[MallCouponCommentType.MallCouponCommentTypeAmountUnlimited.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[MallCouponCommentType.MallCouponCommentTypeAmountLimited.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[MallCouponCommentType.MallCouponCommentTypeCategoryLimited.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[MallCouponCommentType.MallCouponCommentTypeCommodityLimited.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[MallCouponCommentType.MallCouponCommentTypeCustom.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final class c implements com.duowan.hiyo.dress.utils.b {
        final /* synthetic */ DressCouponCardRightView a;

        c(DressCouponCardRightView r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.utils.b
        public void a(long r3) {
            String r4 = s1.e(r3, false);
            DressCouponCardRightView.r3(this.a).d.setText(x0.l(R.string.dress_coupon_count_down, new Object[]{r4}));
        }
    }

    static {
        h = new a(null);
    }

    @JvmOverloads
    public DressCouponCardRightView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        i0 r7 = i0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ardRightBinding::inflate)");
        this.d = r7;
        this.f = new com.duowan.hiyo.dress.innner.business.coupons.data.a(this);
        this.g = true;
        r7.d.setAutoVisibility(false);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = i0.b(r8, this);
        goto L7
    }

    public static final /* synthetic */ i0 r3(DressCouponCardRightView r0) {
        return r0.d;
    }

    private final String s3(DressCouponItem r5) {
        List<g> r0 = r5.getLimitCategories();
        int r1 = 0;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        return " ";
    L12:
        StringBuilder r3 = new StringBuilder();
        List<g> r6 = r5.getLimitCategories();
        if (r6 == null) goto L24;
        Iterator<T> r7 = r6.iterator();
    L16:
        if (r7.hasNext() == false) goto L24;
        Object r4 = r7.next();
        int r8 = r1 + 1;
        if (r1 >= 0) goto L20;
        r.v();
    L20:
        g r9 = (g) r4;
        if (r1 == 0) goto L23;
        r3.append("/");
    L23:
        r3.append(r9.getName());
        r1 = r8;
    L24:
        String r10 = r3.toString();
        Intrinsics.checkNotNullExpressionValue(r10, "str.toString()");
        return r10;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    private final String t3(DressCouponItem r7) {
        if (r7.getCouponType() != MallCouponType.MallCouponTypeDiscount) goto L8;
        String r8 = x0.l(R.string.dress_coupon_limit_discount, new Object[]{Long.valueOf(r7.getUsageLimitAmount())});
        String r0 = "getString(R.string.dress…t, item.usageLimitAmount)";
    L5:
        Intrinsics.checkNotNullExpressionValue(r8, r0);
        return r8;
    L8:
        if (r7.getCouponType() != MallCouponType.MallCouponTypeDeduct) goto L10;
        r8 = x0.l(R.string.dress_coupon_limit_amount, new Object[]{Long.valueOf(r7.getUsageLimitAmount()), Long.valueOf(r7.getAmount())});
        r0 = "getString(R.string.dress…LimitAmount, item.amount)";
        goto L5
    L10:
        return "";
    }

    private final String u3(DressCouponItem r8) {
        if (r8.getCouponType() != MallCouponType.MallCouponTypeDiscount) goto L8;
        String r9 = x0.l(R.string.dress_coupon_unlimit_discount, new Object[]{Long.valueOf(((long) 100) - r8.getDiscount())});
        String r0 = "getString(R.string.dress…unt, 100 - item.discount)";
    L5:
        Intrinsics.checkNotNullExpressionValue(r9, r0);
        return r9;
    L8:
        if (r8.getCouponType() != MallCouponType.MallCouponTypeDeduct) goto L10;
        r9 = x0.l(R.string.dress_coupon_unlimit_amount, new Object[]{Long.valueOf(r8.getAmount())});
        r0 = "getString(R.string.dress…imit_amount, item.amount)";
        goto L5
    L10:
        return "";
    }

    private final void v3(DressCouponItem r4) {
        if (this.g == true) goto L5;
        return;
    L5:
        int r0 = b.a[r4.getCommentStyle().ordinal()];
        if (r0 != 1) goto L8;
        String r5 = u3(r4);
    L21:
        this.d.b.setText(r5);
        return;
    L8:
        if (r0 != 2) goto L10;
        r5 = t3(r4);
        goto L21
    L10:
        if (r0 != 3) goto L12;
        r5 = x0.l(R.string.dress_coupon_limit_category, new Object[]{s3(r4)});
        goto L21
    L12:
        if (r0 != 4) goto L14;
        r5 = x0.k(R.string.dress_coupon_limit_goods);
        goto L21
    L14:
        if (r0 == 5) goto L16;
        r5 = "";
        goto L21
    L16:
        r5 = r4.getComments();
        goto L21
    }

    private final void w3(DressCouponItem r11) {
        long r0 = r11.getExpireTs();
        if (r0 > 0) goto L6;
        this.d.d.setExpireTime(0);
        CountDownTextView r12 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r12, "vb.validTime");
        k.Y(r12);
        this.d.d.setText(x0.k(R.string.dress_product_downtime_forever));
        return;
    L6:
        float r5 = r11.expireDays();
        if (r5 > 0.0f) goto L9;
    L15:
        String r13 = com.yy.base.utils.xml.a.a("yyyy.MM.dd").format(Long.valueOf(r0 * ((long) 1000)));
        this.d.d.setExpireTime(0);
        CountDownTextView r1 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.validTime");
        k.Y(r1);
        this.d.d.setText(x0.l(R.string.dress_my_coupon_valid_time, new Object[]{r13}));
        return;
    L9:
        if (r5 > 1.01d) goto L15;
        if (r11.getState() == DressCouponState.EXPIRED) goto L15;
        if (r11.getState() == DressCouponState.USED) goto L15;
        this.d.d.setCountdownListener(new c(this));
        this.d.d.setExpireTime(r0);
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.data.b
    public void D(@NotNull DressCouponItem r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        this.d.c.setText(r3.getName());
        w3(r3);
        v3(r3);
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.data.b
    public void S2(@NotNull DressCouponItem r1) {
        com.duowan.hiyo.dress.innner.business.coupons.data.b.a.a(this, r1);
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.data.b
    public void Z1(@NotNull DressCouponItem r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        v3(r2);
    }

    @NotNull
    public final CharSequence getDesc() {
        CharSequence r0 = this.d.b.getText();
        Intrinsics.checkNotNullExpressionValue(r0, "vb.desc.text");
        return r0;
    }

    public final boolean getShowDesc() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull DressCouponItem r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.f.b(r2);
    }

    public final void setShowDesc(boolean r3) {
        YYTextView r0 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.desc");
        if (r3 == false) goto L8;
        if (r0.getVisibility() == 0) goto L11;
        r0.setVisibility(0);
        return;
    L11:
        return;
    L8:
        if (r0.getVisibility() == 8) goto L13;
        r0.setVisibility(8);
        return;
    }
}
