package com.duowan.hiyo.dress.innner.business.coupons.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.databinding.g0;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponState;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponCardView extends YYConstraintLayout {

    @NotNull
    private final g0 d;

    @Nullable
    private DressCouponItem f;
    private boolean g;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DressCouponState.values().length];
            r0[DressCouponState.USED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[DressCouponState.EXPIRED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    @JvmOverloads
    public DressCouponCardView(@NotNull final Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, r9);
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r1 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        g0 r11 = g0.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Lay…uponCardBinding::inflate)");
        this.d = r11;
        k.k(r11.d, 0, new AnonymousClass1(this, r8), 1, null);
        return;
    L5:
        e = move-exception;
        c.b.a(r10, e);
        LayoutInflater r12 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = g0.b(r12, this);
        goto L7
    }

    public static final /* synthetic */ DressCouponItem r3(DressCouponCardView r0) {
        return r0.f;
    }

    public static final /* synthetic */ g0 s3(DressCouponCardView r0) {
        return r0.d;
    }

    private final void u3(DressCouponItem r7) {
        if (r7.getState() == DressCouponState.VALID) goto L5;
    L9:
        YYTextView r8 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.expireSoon");
        k.E(r8);
        return;
    L5:
        if (r7.getExpireTs() <= 0) goto L9;
        if (r7.expireDays() > 1.0f) goto L9;
        YYTextView r9 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r9, "vb.expireSoon");
        k.Y(r9);
    }

    private final void v3() {
        if (this.g == false) goto L5;
        return;
    L5:
        YYImageView r0 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.moreDetail");
        k.Y(r0);
    }

    private final void w3(DressCouponItem r5) {
        DressCouponState r6 = r5.getState();
        int r7 = a.a[r6.ordinal()];
        if (r7 != 1) goto L5;
        setValid(false);
        YYImageView r8 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.stateIcon");
        k.Y(r8);
        YYImageView r9 = this.d.h;
        int r0 = R.drawable.dress_coupon_used_icon;
    L9:
        r9.setSrcAsync(r0);
        return;
    L5:
        if (r7 == 2) goto L7;
        setValid(true);
        YYImageView r10 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r10, "vb.stateIcon");
        k.E(r10);
        return;
    L7:
        setValid(false);
        YYImageView r11 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r11, "vb.stateIcon");
        k.Y(r11);
        r9 = this.d.h;
        r0 = R.drawable.dress_coupon_expire_icon;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull DressCouponItem r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.f = r2;
        this.d.c.setData(r2);
        this.d.g.setData(r2);
        w3(r2);
        v3();
        u3(r2);
    }

    public final void setValid(boolean r2) {
        if (r2 == false) goto L4;
        View r3 = this.d.getRoot();
        float r0 = 1.0f;
    L5:
        r3.setAlpha(r0);
        return;
    L4:
        r3 = this.d.getRoot();
        r0 = 0.4f;
        goto L5
    }

    public final void t3() {
        this.g = true;
        YYImageView r0 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.moreDetail");
        k.E(r0);
    }
}
