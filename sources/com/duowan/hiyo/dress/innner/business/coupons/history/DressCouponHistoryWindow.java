package com.duowan.hiyo.dress.innner.business.coupons.history;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.duowan.hiyo.dress.databinding.m0;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponState;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.weight.extensions.k;
import com.yy.weight.viewpager.YYViewPager;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponHistoryWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.coupons.history.a a;

    @NotNull
    private final m0 b;

    @NotNull
    private final List<f> c;

    @SourceDebugExtension
    public static final class a extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ DressCouponHistoryWindow a;

        a(DressCouponHistoryWindow r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r7) {
            Iterator r0 = DressCouponHistoryWindow.Ac(this.a).iterator();
            int r2 = 0;
        L4:
            if (r0.hasNext() == false) goto L22;
            Object r3 = r0.next();
            int r4 = r2 + 1;
            if (r2 >= 0) goto L8;
            r.v();
        L8:
            f r5 = (f) r3;
            if (r2 != r7) goto L11;
        L16:
            if (r2 != r7) goto L21;
            DressCouponHistoryPage r6 = r5.a();
            if (r6 == null) goto L20;
            r6.onPageShow();
        L20:
            r5.f(true);
        L21:
            r2 = r4;
            goto L4
        L11:
            if (r5.d() == false) goto L16;
            DressCouponHistoryPage r8 = r5.a();
            if (r8 == null) goto L15;
            r8.onPageHide();
        L15:
            r5.f(false);
            goto L21
        }
    }

    public DressCouponHistoryWindow(@Nullable Context r8, @NotNull com.duowan.hiyo.dress.innner.business.coupons.history.a r9) {
        Intrinsics.checkNotNullParameter(r9, "callBacks");
        super(r8, r9, "DressCouponWindow");
        this.a = r9;
        ViewGroup r10 = getBaseLayer();
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r3 = LayoutInflater.from(r11);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r10 == null) goto L6;
        boolean r4 = true;
    L7:
        m0 r12 = m0.c(r3, r10, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(baseLayer…ryWindowBinding::inflate)");
        this.b = r12;
        String r5 = x0.k(R.string.title_dress_coupon_usage);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.title_dress_coupon_usage)");
        String r2 = x0.k(R.string.title_dress_coupon_expire);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.title_dress_coupon_expire)");
        List<f> r13 = r.p(new f[]{new f(r5, DressCouponState.USED), new f(r2, DressCouponState.EXPIRED)});
        this.c = r13;
        YYViewPager r0 = r12.g;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "getContext()");
        r0.setAdapter(new e(r13, r6));
        r12.c.setViewPager(r12.g);
        k.k(r12.b, 0, new AnonymousClass1(this), 1, null);
        r12.g.addOnPageChangeListener(new a(this));
        r12.g.post(new c(this));
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r14 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        if (r10 == null) goto L13;
        boolean r1 = true;
    L14:
        r12 = m0.c(r14, r10, r1);
        goto L15
    L13:
        r1 = false;
        goto L14
    }

    public static final /* synthetic */ List Ac(DressCouponHistoryWindow r0) {
        return r0.c;
    }

    public static /* synthetic */ void uc(DressCouponHistoryWindow r0) {
        wc(r0);
    }

    private static final void wc(DressCouponHistoryWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        f r2 = (f) r.h0(r1.c);
        r2.f(true);
        DressCouponHistoryPage r3 = r2.a();
        if (r3 == null) goto L6;
        r3.onPageShow();
        return;
    }

    public static final /* synthetic */ com.duowan.hiyo.dress.innner.business.coupons.history.a xc(DressCouponHistoryWindow r0) {
        return r0.a;
    }

    @NotNull
    public final m0 getVb() {
        return this.b;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
