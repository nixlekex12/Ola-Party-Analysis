package com.yy.hiyo.channel.plugins.radio.lunmic.bottom;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.yy.appbase.data.o;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.i;
import com.yy.framework.core.ui.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends l {

    @NotNull
    public static final b i = null;

    @NotNull
    private final Function1<String, Unit> a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.databinding.f b;

    @NotNull
    private final View c;

    @NotNull
    private List<o> d;
    private int f;

    @NotNull
    private final com.yy.appbase.ui.adapter.c g;
    private boolean h;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.lunmic.bottom.a$a, reason: collision with other inner class name */
    public static final class C1632a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ a a;

        C1632a(a r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            if (r3 < a.V(this.a).c().size()) goto L5;
            return;
        L5:
            if (r3 == a.U(this.a)) goto L9;
            this.a.getListener().invoke(a.V(this.a).c().get(r3).a());
            a.W(this.a, r3);
            return;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull Context r5, boolean r6, @NotNull Function1<? super String, Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r7, "listener");
        super(r5);
        this.a = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.radio.lunmic.databinding.f r9 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.f.c(r2, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(null, Lay…ontainerBinding::inflate)");
        this.b = r9;
        View r10 = r9.b();
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root");
        this.c = r10;
        this.d = new ArrayList();
        this.f = -1;
        com.yy.appbase.ui.adapter.c r1 = new com.yy.appbase.ui.adapter.c();
        this.g = r1;
        this.h = true;
        setContent(r10);
        ViewGroup.LayoutParams r3 = r10.getLayoutParams();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r4 = (RelativeLayout.LayoutParams) r3;
        r4.width = -1;
        int r0 = CommonExtensionsKt.d(450).intValue();
        int r11 = (a1.f().e() * 4) / 5;
        if (r0 <= r11) goto L10;
        r0 = r11;
    L10:
        r4.height = r0;
        r4.addRule(12);
        r10.setLayoutParams(r4);
        r9.d.setAdapter(r1);
        r9.d.setOffscreenPageLimit(2);
        r9.d.addOnPageChangeListener(new C1632a(this));
        r9.b.setViewPager(r9.d);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        if (r6 == false) goto L13;
        r9.b.setTextSelectColor(i.e("#ffffff"));
        r9.b.setUnderlineHeight(0.0f);
        r9.b.setIndicatorHeight(0.0f);
        return;
    L13:
        r9.b.setTextSelectColor(i.e("#ffc102"));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r12 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r9 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.f.c(r12, null, false);
        goto L7
    }

    public static final /* synthetic */ int U(a r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.appbase.ui.adapter.c V(a r0) {
        return r0.g;
    }

    public static final /* synthetic */ void W(a r0, int r1) {
        r0.f = r1;
    }

    private final void X() {
        this.g.notifyDataSetChanged();
        this.b.b.r();
    }

    @NotNull
    public final Function1<String, Unit> getListener() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCurrentTab(int r5) {
        if (r5 >= this.g.c().size()) goto L8;
        this.h = false;
        m.l("AnchorLoopMicPanel", "setCurrentTab " + r5, new Object[0]);
        this.b.b.v(r5, false);
        if (r5 == this.f) goto L9;
        this.a.invoke(this.g.c().get(r5).a());
        this.f = r5;
        return;
    L9:
        return;
    }

    public final void setPageEntityList(@Nullable List<? extends o> r2) {
        if (r2 == null) goto L4;
        this.d.clear();
        this.d.addAll(r2);
    L4:
        this.g.d(r2);
        X();
        if (this.h == true) goto L7;
        return;
    L7:
        if (e0.i() == true) goto L9;
        return;
    L9:
        if (this.g.getCount() <= 0) goto L14;
        setCurrentTab(0);
        return;
    }
}
