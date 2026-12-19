package com.duowan.hiyo.dress.innner.business.mall.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.s0;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.utils.CountDownTimerSet;
import com.duowan.hiyo.dress.utils.b;
import com.duowan.hiyo.dress.utils.c;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressItemBottomLabel extends YYLinearLayout {

    @NotNull
    private final s0 a;

    @Nullable
    private MallBaseItem b;

    @Nullable
    private c c;

    public static final class a implements b {
        final /* synthetic */ DressItemBottomLabel a;

        a(DressItemBottomLabel r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.utils.b
        public void a(long r3) {
            DressItemBottomLabel.r(this.a).c.setText(CountDownTimerSet.a.e(r3));
        }
    }

    @JvmOverloads
    public DressItemBottomLabel(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        s0 r7 = s0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…tomLabelBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = s0.b(r8, this);
        goto L7
    }

    private final long getCount() {
        MallBaseItem r0 = this.b;
        Long r2 = null;
        if ((r0 instanceof MallItem) == false) goto L5;
        MallItem r1 = (MallItem) r0;
    L6:
        if (r1 == null) goto L9;
        r2 = Long.valueOf(r1.getStock());
    L9:
        return CommonExtensionsKt.p(r2);
    L5:
        r1 = null;
        goto L6
    }

    public static final /* synthetic */ s0 r(DressItemBottomLabel r0) {
        return r0.a;
    }

    private final void s() {
        if ((this.b instanceof MallItem) == false) goto L17;
        long r0 = getCount();
        k.Y(this);
        if (r0 <= 0) goto L7;
        this.a.b.setImageResource(R.drawable.dress_limit_count_icon);
        this.a.c.setText(x0.l(R.string.dress_product_limit_count, new Object[]{Long.valueOf(r0)}));
        this.a.c.requestFocus();
        this.a.c.setSelected(true);
        return;
    L7:
        MallBaseItem r1 = this.b;
        if ((r1 instanceof MallItem) == false) goto L10;
        MallItem r2 = (MallItem) r1;
    L11:
        if (r2 == null) goto L13;
        long r3 = r2.getDownTimestamp();
    L15:
        if (r3 <= 0) goto L17;
        this.a.b.setImageResource(R.drawable.dress_limit_time_icon);
        this.a.c.requestFocus();
        this.a.c.setSelected(true);
        u(r3);
        return;
    L13:
        r3 = 0;
        goto L15
    L10:
        r2 = null;
    L17:
        k.E(this);
    }

    private final void u(long r5) {
        long r6 = r5 - (s1.l() / ((long) 1000));
        this.c = CountDownTimerSet.a.h(r6, new a(this));
    }

    private final void z() {
        c r0 = this.c;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        this.c = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        s();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c r0 = this.c;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        this.c = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.pause();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public final void setData(@Nullable MallBaseItem r2) {
        if (Intrinsics.c(this.b, r2) == true) goto L8;
        c r0 = this.c;
        if (r0 == null) goto L7;
        r0.stop();
    L7:
        this.c = null;
    L8:
        this.b = r2;
        s();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 != 0) goto L7;
        c r2 = this.c;
        if (r2 == null) goto L9;
        r2.a();
        return;
    L9:
        return;
    L7:
        z();
    }
}
