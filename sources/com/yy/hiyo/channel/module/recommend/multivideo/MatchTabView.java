package com.yy.hiyo.channel.module.recommend.multivideo;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.module.recommend.databinding.i0;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MatchTabView extends YYFrameLayout {

    @NotNull
    private final i0 a;
    private final int b;
    private boolean c;

    @Nullable
    private t d;

    public static final class a implements t {
        final /* synthetic */ MatchTabView a;

        a(MatchTabView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            String r0 = x0.k(R.string.multi_video_match_female);
            boolean r1 = false;
            UserInfoKS r4 = r3.get(0);
            if (r4 != null) goto L5;
        L7:
            if (r1 == false) goto L9;
            r0 = x0.k(R.string.multi_video_match_male);
        L9:
            MatchTabView.gc(this.a).g.setText(r0);
            MatchTabView.gc(this.a).f.setText(r0);
            return;
        L5:
            if (r4.sex != 0) goto L7;
            r1 = true;
            goto L7
        }
    }

    @JvmOverloads
    public MatchTabView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public MatchTabView(@NotNull Context r6, @Nullable AttributeSet r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6, r7, r8);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r1 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        i0 r0 = i0.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Cha…MatchTabBinding::inflate)");
        this.a = r0;
        TypedArray r9 = r6.getTheme().obtainStyledAttributes(r7, new int[]{R.attr.tab_selected_icon, R.attr.tab_text, R.attr.tab_type, R.attr.tab_unselected_icon}, r8, 0);
        Intrinsics.checkNotNullExpressionValue(r9, "context.theme.obtainStyl…TabView, defStyleAttr, 0)");
        CharSequence r10 = r9.getText(1);
        Drawable r11 = r9.getDrawable(0);
        Drawable r3 = r9.getDrawable(3);
        this.b = r9.getInt(2, com.yy.hiyo.channel.module.recommend.multivideo.a.a.a());
        r9.recycle();
        r0.g.setText(r10);
        r0.f.setText(r10);
        r0.b.setImageDrawable(r11);
        r0.c.setImageDrawable(r3);
        r0.h.setVisibility(0);
        r0.d.setVisibility(8);
        r0.d.setScaleX(1.25f);
        r0.d.setScaleY(1.25f);
        setClipChildren(false);
        hc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r4 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        r0 = i0.b(r4, this);
        goto L7
    }

    public /* synthetic */ MatchTabView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ i0 gc(MatchTabView r0) {
        return r0.a;
    }

    private final void hc() {
        if (this.b != com.yy.hiyo.channel.module.recommend.multivideo.a.a.a()) goto L12;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        g0 r1 = (g0) r0.U(g0.class);
    L8:
        this.d = new a(this);
        if (r1 == null) goto L13;
        r1.EB(com.yy.appbase.account.b.n(), this.d);
        return;
    L13:
        return;
    L7:
        r1 = null;
        goto L8
    }

    public static /* synthetic */ void lc(MatchTabView r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.jc(r1, r2);
    }

    public final int getMatchType() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void jc(boolean r4, boolean r5) {
        this.c = r4;
        if (r4 == false) goto L7;
        this.a.d.setVisibility(0);
        this.a.h.setVisibility(8);
        if (r5 == false) goto L11;
        ObjectAnimator r6 = g.b(this.a.d, "scaleX", new float[]{1.25f, 1.5f, 1.25f});
        ObjectAnimator r7 = g.b(this.a.d, "scaleY", new float[]{1.25f, 1.5f, 1.25f});
        ObjectAnimator r0 = g.b(this.a.d, "alpha", new float[]{0.8f, 1.0f});
        r6.setInterpolator(new AccelerateDecelerateInterpolator());
        r7.setInterpolator(new AccelerateDecelerateInterpolator());
        r0.setInterpolator(new LinearInterpolator());
        r6.setDuration(300);
        r7.setDuration(300);
        r0.setDuration(100);
        r6.start();
        r7.start();
        r0.start();
        return;
    L11:
        return;
    L7:
        this.a.d.setVisibility(8);
        this.a.h.setVisibility(0);
        if (r5 == false) goto L13;
        this.a.h.setScaleX(0.8f);
        this.a.h.setScaleY(0.8f);
        this.a.h.setAlpha(0.5f);
        this.a.h.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(200).start();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        setMeasuredDimension(w0.d(104.0f), w0.d(112.0f));
    }
}
