package com.yy.hiyo.tools.revenue.actweb.ui;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.yy.appbase.data.o;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.tools.revenue.actweb.g;
import com.yy.hiyo.tools.revenue.databinding.b0;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class BaseWebActPanel extends YYConstraintLayout {

    @NotNull
    public static final a v = null;

    @NotNull
    private final Context d;

    @NotNull
    private final com.yy.hiyo.tools.revenue.actweb.c f;

    @NotNull
    private final ViewPager.OnPageChangeListener g;

    @NotNull
    private final l.f h;
    private final boolean i;
    private final int j;

    @NotNull
    private final b0 k;

    @NotNull
    private List<o> l;

    @NotNull
    private final List<o> m;

    @Nullable
    private g n;

    @NotNull
    private final com.yy.appbase.ui.adapter.c o;
    private boolean p;

    @Nullable
    private o q;

    @Nullable
    private DefaultWindow r;
    private int s;

    @NotNull
    private final j t;

    @Nullable
    private l.d u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements AdaptiveSlidingTabLayout.c {
        final /* synthetic */ BaseWebActPanel a;

        b(BaseWebActPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.c
        public void b(int r1) {
        }

        @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.c
        public void c(int r3) {
            boolean r0 = false;
            if (r3 >= 0) goto L5;
        L7:
            if (r0 == false) goto L9;
            BaseWebActPanel r1 = this.a;
            r1.setCurrentTab(r1.getTabs().get(r3));
        L9:
            this.a.B3();
            return;
        L5:
            if (r3 >= this.a.getTabs().size()) goto L7;
            r0 = true;
            goto L7
        }
    }

    static {
        v = new a(null);
    }

    public BaseWebActPanel(@NotNull Context r3, @NotNull com.yy.hiyo.tools.revenue.actweb.c r4, @NotNull ViewPager.OnPageChangeListener r5, @NotNull l.f r6, boolean r7, int r8) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "onPageChangeListener");
        Intrinsics.checkNotNullParameter(r6, "listener");
        super(r3);
        this.d = r3;
        this.f = r4;
        this.g = r5;
        this.h = r6;
        this.i = r7;
        this.j = r8;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        b0 r11 = b0.c(r10, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Lay…ontainerBinding::inflate)");
        this.k = r11;
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.o = new com.yy.appbase.ui.adapter.c();
        this.t = k.b(new BaseWebActPanel$mPanel$2(this));
        v3();
        w3();
        u3();
        getMPanel().setListener(this.h);
        getMPanel().setInterceptorBackKeyEventCallback(new com.yy.hiyo.tools.revenue.actweb.ui.b(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = b0.c(r12, this, true);
        goto L7
    }

    private static final void D3(BaseWebActPanel r1, Ref$IntRef r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$defaultTab");
        r1.k.c.d(r2.element);
    }

    private final l getMPanel() {
        return (l) this.t.getValue();
    }

    public static /* synthetic */ boolean r3(BaseWebActPanel r0) {
        return t3(r0);
    }

    public static /* synthetic */ void s3(BaseWebActPanel r0, Ref$IntRef r1) {
        D3(r0, r1);
    }

    private final void setCurrentTab(int r5) {
        m.l("BaseWebActPanel", "setCurrentTab " + r5, new Object[0]);
        this.k.c.i(r5, false);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.c("BaseWebActPanel", "setCurrentTab", e, new Object[0]);
    }

    private static final boolean t3(BaseWebActPanel r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        l.d r0 = r2.u;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        boolean r1 = r0.a();
    L6:
        if (r1 == true) goto L8;
    L10:
        return false;
    L8:
        if (r2.p == true) goto L10;
        return true;
    L5:
        r1 = true;
        goto L6
    }

    private final void u3() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, this.s);
        r0.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r0);
        this.k.d.addOnPageChangeListener(this.g);
        this.k.c.setTabClickListener(new b(this));
        this.k.d.setAdapter(this.o);
        this.k.d.setCallback(this.f);
        b0 r1 = this.k;
        AdaptiveSlidingTabLayout r2 = r1.c;
        WebScrollerViewPager r3 = r1.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.viewPager");
        r2.setupViewPager(r3);
    }

    public void B3() {
    }

    public final void C3(@Nullable List<? extends o> r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "webId");
        if (r6 == null) goto L5;
        this.l.clear();
        this.l.addAll(r6);
    L5:
        this.o.d(r6);
        this.m.clear();
        g r0 = this.n;
        if (r0 == null) goto L8;
        r0.d();
    L8:
        final Ref$IntRef r1 = new Ref$IntRef();
        if (r6 == null) goto L20;
        int r2 = 0;
        Iterator<T> r8 = r6.iterator();
    L12:
        if (r8.hasNext() == false) goto L20;
        Object r3 = r8.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L16;
        r.v();
    L16:
        o r5 = (o) r3;
        this.m.add(r5);
        if (Intrinsics.c(r5.a(), r7) == false) goto L19;
        r1.element = r2;
    L19:
        r2 = r4;
    L20:
        g r9 = this.n;
        if (r9 == null) goto L23;
        this.k.c.setTabAdapter(r9);
    L23:
        y3();
        if (r1.element != this.k.c.getCurTabIdx()) goto L26;
    L33:
        this.g.onPageSelected(r1.element);
        return;
    L26:
        if (this.k.c.getCurTabIdx() < 0) goto L28;
    L30:
        int r10 = this.o.getCount();
        int r11 = r1.element;
        if (r10 <= r11) goto L38;
        setCurrentTab(r11);
        u.X(new com.yy.hiyo.tools.revenue.actweb.ui.a(this, r1), 500);
        return;
    L38:
        return;
    L28:
        if (r1.element != 0) goto L30;
        goto L30
    }

    @NotNull
    protected final b0 getBinding() {
        return this.k;
    }

    @NotNull
    public final com.yy.hiyo.tools.revenue.actweb.c getCallback() {
        return this.f;
    }

    @Nullable
    public final o getCurrentItemData() {
        if (this.k.c.getCurTabIdx() < this.l.size()) goto L5;
        return null;
    L5:
        return this.l.get(this.k.c.getCurTabIdx());
    }

    @Nullable
    protected final o getCurrentTab() {
        return this.q;
    }

    public final boolean getFullScreenMode() {
        return this.p;
    }

    protected final int getHalfScreenH() {
        return this.s;
    }

    @NotNull
    public final l.f getListener() {
        return this.h;
    }

    @NotNull
    public final Context getMContext() {
        return this.d;
    }

    @NotNull
    public final ViewPager.OnPageChangeListener getOnPageChangeListener() {
        return this.g;
    }

    public final int getStatusBarHeightWithDefault() {
        return this.j;
    }

    @Nullable
    protected final g getTabAdapter() {
        return this.n;
    }

    @NotNull
    protected final List<o> getTabs() {
        return this.m;
    }

    public final boolean getTranslucent() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected final void setCurrentTab(@Nullable o r1) {
        this.q = r1;
    }

    public final void setFullScreenMode(boolean r1) {
        this.p = r1;
    }

    protected final void setHalfScreenH(int r1) {
        this.s = r1;
    }

    public final void setInterceptorBackKeyEventCallback(@NotNull l.d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.u = r2;
    }

    protected final void setTabAdapter(@Nullable g r1) {
        this.n = r1;
    }

    public void v3() {
        this.n = new g(this.m);
    }

    public void w3() {
        this.s = (int) (w0.f() * 0.671875f);
    }

    public final void x(@Nullable DefaultWindow r3) {
        this.r = r3;
        if (r3 == null) goto L8;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L9;
        r4.xc(getMPanel(), true);
        return;
    L9:
        return;
    }

    public final void y3() {
        this.o.notifyDataSetChanged();
    }

    public boolean z3(int r1, @Nullable KeyEvent r2) {
        return false;
    }
}
