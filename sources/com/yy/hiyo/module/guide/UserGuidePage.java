package com.yy.hiyo.module.guide;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.userguide.UserGuideModuleData;
import com.yy.appbase.unifyconfig.config.ba;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.weight.viewpager.YYViewPager;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class UserGuidePage extends YYRelativeLayout {

    @NotNull
    public static final c c = null;

    @NotNull
    private final YYViewPager a;

    @NotNull
    private final PagerAdapter b;

    public static final class a extends PagerAdapter {
        final /* synthetic */ List<Object> h;
        final /* synthetic */ UserGuidePage i;

        a(List<? extends Object> r1, UserGuidePage r2) {
            this.h = r1;
            this.i = r2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r1, "container");
            Intrinsics.checkNotNullParameter(r3, "item");
            r1.removeView((View) r3);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.h.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r6, int r7) {
            Intrinsics.checkNotNullParameter(r6, "container");
            UserGuidePageItem r0 = new UserGuidePageItem(this.i.getContext());
            Object r1 = this.h.get(r7);
            boolean r3 = false;
            if ((r1 instanceof com.yy.appbase.service.userguide.b) == false) goto L9;
            com.yy.appbase.service.userguide.b r2 = (com.yy.appbase.service.userguide.b) r1;
            if (r7 != (this.h.size() - 1)) goto L7;
            r3 = true;
        L7:
            r0.U(r2, r3, r6.getHeight());
        L14:
            r6.addView(r0);
            return r0;
        L9:
            if ((r1 instanceof ba) == false) goto L14;
            ba r4 = (ba) r1;
            if (r7 != (this.h.size() - 1)) goto L13;
            r3 = true;
        L13:
            r0.V(r4, r3, r6.getHeight());
            goto L14
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "item");
            return Intrinsics.c(r2, r3);
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ List<Object> a;
        final /* synthetic */ YYTextView b;

        b(List<? extends Object> r1, YYTextView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            if (r2 != (this.a.size() - 1)) goto L5;
            YYTextView r3 = this.b;
            int r0 = 8;
        L6:
            r3.setVisibility(r0);
            return;
        L5:
            r3 = this.b;
            r0 = 0;
            goto L6
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new c(null);
    }

    public UserGuidePage(@Nullable Context r7) {
        super(r7);
        View.inflate(getContext(), R.layout.view_user_guide, this);
        View r8 = findViewById(R.id.vug_pager);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.vug_pager)");
        YYViewPager r9 = (YYViewPager) r8;
        this.a = r9;
        UserGuideModuleData r0 = ((com.yy.appbase.service.userguide.a) ServiceManagerProxy.getService(com.yy.appbase.service.userguide.a.class)).a();
        com.yy.base.event.kvo.list.a<ba> r1 = r0.getRemoteImages();
        if ((!r0.getRemoteImages().isEmpty()) == false) goto L5;
        d1.u("remote_user_guide_show", true);
    L5:
        a r2 = new a(r1, this);
        this.b = r2;
        r9.setAdapter(r2);
        ((UserGuideIndicator) findViewById(R.id.vug_indicator)).setViewPager(r9);
        YYTextView r10 = (YYTextView) findViewById(R.id.vug_skip);
        r10.setOnClickListener(new g());
        GradientDrawable r3 = new GradientDrawable();     // Catch: Exception -> L12
        if (r0.getRemoteImages().isEmpty() == false) goto L10;
        r3.setStroke(w0.d(0.5f), Color.parseColor(r0.getLocalSkipStrokeColor()));     // Catch: Exception -> L12
        r3.setCornerRadius(w0.d(5.0f));     // Catch: Exception -> L12
        r10.setBackground(r3);     // Catch: Exception -> L12
        int r4 = Color.parseColor(r0.getLocalSkipTextColor());     // Catch: Exception -> L12
    L9:
        r10.setTextColor(r4);     // Catch: Exception -> L12
    L14:
        this.a.addOnPageChangeListener(new b(r1, r10));
        return;
    L10:
        r3.setStroke(w0.d(0.5f), Color.parseColor(r0.getRemoteSkipStrokeColor()));     // Catch: Exception -> L12
        r3.setCornerRadius(w0.d(5.0f));     // Catch: Exception -> L12
        r10.setBackground(r3);     // Catch: Exception -> L12
        r4 = Color.parseColor(r0.getRemoteSkipTextColor());     // Catch: Exception -> L12
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuidePage", "init error " + Log.getStackTraceString(e), new Object[0]);
        goto L14
    }

    public UserGuidePage(@Nullable Context r6, @Nullable AttributeSet r7) {
        super(r6, r7);
        View.inflate(getContext(), R.layout.view_user_guide, this);
        View r8 = findViewById(R.id.vug_pager);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.vug_pager)");
        YYViewPager r9 = (YYViewPager) r8;
        this.a = r9;
        UserGuideModuleData r10 = ((com.yy.appbase.service.userguide.a) ServiceManagerProxy.getService(com.yy.appbase.service.userguide.a.class)).a();
        com.yy.base.event.kvo.list.a<ba> r0 = r10.getRemoteImages();
        if ((!r10.getRemoteImages().isEmpty()) == false) goto L5;
        d1.u("remote_user_guide_show", true);
    L5:
        a r1 = new a(r0, this);
        this.b = r1;
        r9.setAdapter(r1);
        ((UserGuideIndicator) findViewById(R.id.vug_indicator)).setViewPager(r9);
        YYTextView r11 = (YYTextView) findViewById(R.id.vug_skip);
        r11.setOnClickListener(new g());
        GradientDrawable r2 = new GradientDrawable();     // Catch: Exception -> L12
        if (r10.getRemoteImages().isEmpty() == false) goto L10;
        r2.setStroke(w0.d(0.5f), Color.parseColor(r10.getLocalSkipStrokeColor()));     // Catch: Exception -> L12
        r2.setCornerRadius(w0.d(5.0f));     // Catch: Exception -> L12
        r11.setBackground(r2);     // Catch: Exception -> L12
        int r12 = Color.parseColor(r10.getLocalSkipTextColor());     // Catch: Exception -> L12
    L9:
        r11.setTextColor(r12);     // Catch: Exception -> L12
    L14:
        this.a.addOnPageChangeListener(new b(r0, r11));
        return;
    L10:
        r2.setStroke(w0.d(0.5f), Color.parseColor(r10.getRemoteSkipStrokeColor()));     // Catch: Exception -> L12
        r2.setCornerRadius(w0.d(5.0f));     // Catch: Exception -> L12
        r11.setBackground(r2);     // Catch: Exception -> L12
        r12 = Color.parseColor(r10.getRemoteSkipTextColor());     // Catch: Exception -> L12
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuidePage", "init error " + Log.getStackTraceString(e), new Object[0]);
        goto L14
    }

    public UserGuidePage(@Nullable Context r5, @Nullable AttributeSet r6, int r7) {
        super(r5, r6, r7);
        View.inflate(getContext(), R.layout.view_user_guide, this);
        View r8 = findViewById(R.id.vug_pager);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.vug_pager)");
        YYViewPager r9 = (YYViewPager) r8;
        this.a = r9;
        UserGuideModuleData r10 = ((com.yy.appbase.service.userguide.a) ServiceManagerProxy.getService(com.yy.appbase.service.userguide.a.class)).a();
        com.yy.base.event.kvo.list.a<ba> r11 = r10.getRemoteImages();
        if ((!r10.getRemoteImages().isEmpty()) == false) goto L5;
        d1.u("remote_user_guide_show", true);
    L5:
        a r0 = new a(r11, this);
        this.b = r0;
        r9.setAdapter(r0);
        ((UserGuideIndicator) findViewById(R.id.vug_indicator)).setViewPager(r9);
        YYTextView r12 = (YYTextView) findViewById(R.id.vug_skip);
        r12.setOnClickListener(new g());
        GradientDrawable r1 = new GradientDrawable();     // Catch: Exception -> L12
        if (r10.getRemoteImages().isEmpty() == false) goto L10;
        r1.setStroke(w0.d(0.5f), Color.parseColor(r10.getLocalSkipStrokeColor()));     // Catch: Exception -> L12
        r1.setCornerRadius(w0.d(5.0f));     // Catch: Exception -> L12
        r12.setBackground(r1);     // Catch: Exception -> L12
        int r13 = Color.parseColor(r10.getLocalSkipTextColor());     // Catch: Exception -> L12
    L9:
        r12.setTextColor(r13);     // Catch: Exception -> L12
    L14:
        this.a.addOnPageChangeListener(new b(r11, r12));
        return;
    L10:
        r1.setStroke(w0.d(0.5f), Color.parseColor(r10.getRemoteSkipStrokeColor()));     // Catch: Exception -> L12
        r1.setCornerRadius(w0.d(5.0f));     // Catch: Exception -> L12
        r12.setBackground(r1);     // Catch: Exception -> L12
        r13 = Color.parseColor(r10.getRemoteSkipTextColor());     // Catch: Exception -> L12
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("UserGuidePage", "init error " + Log.getStackTraceString(e), new Object[0]);
        goto L14
    }

    public static /* synthetic */ void S(View r0) {
        T(r0);
    }

    private static final void T(View r1) {
        v.r().a(com.yy.framework.core.d.CLOSE_USER_GUIDE_PAGE);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((com.yy.appbase.service.userguide.a) ServiceManagerProxy.getService(com.yy.appbase.service.userguide.a.class)).xp(false);
    }
}
