package com.yy.appbase.growth;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import androidx.lifecycle.u;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.service.home.PlayTabData;
import com.yy.appbase.service.home.PlayTabType;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.y;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbsExperiment extends e {

    @Nullable
    private GrowthExperimentController d;

    @Nullable
    private d f;

    @NotNull
    private final kotlin.j g;
    private boolean h;

    @Nullable
    private PlayTabData i;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;

    @Nullable
    private PlayTabType k;

    public static final class a implements DefaultWindow.a, u<com.yy.appbase.service.home.b> {

        @NotNull
        private final AbsExperiment a;

        @Nullable
        private String b;

        @Nullable
        private PageType c;

        public a(@NotNull AbsExperiment r3) {
            Intrinsics.checkNotNullParameter(r3, "mExperiment");
            this.a = r3;
            AbstractWindow r4 = r3.s();
            if (r4 == null) goto L5;
            String r5 = r4.getName();
        L6:
            this.b = r5;
            c0 r6 = ServiceManagerProxy.d();
            if (r6 == null) goto L10;
            r6.d(com.yy.appbase.service.home.a.class, new c(this));
            return;
        L10:
            return;
        L5:
            r5 = null;
            goto L6
        }

        public static /* synthetic */ void a(a r0, com.yy.appbase.service.home.a r1) {
            g(r0, r1);
        }

        private static final void g(a r1, com.yy.appbase.service.home.a r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (r1.c != null) goto L6;
            r1.c = r2.Ta();
            return;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(@Nullable DefaultWindow r6) {
            String r0 = this.b;
            String r1 = null;
            if (r6 == null) goto L5;
            String r2 = r6.getName();
        L7:
            if (Intrinsics.c(r0, r2) == true) goto L17;
            AbsExperiment r3 = this.a;
            String r4 = this.b;
            if (r6 == null) goto L11;
            String r5 = r6.getName();
        L12:
            PageType r7 = this.c;
            r3.J(r4, r5, r7, r7);
            if (r6 == null) goto L15;
            r1 = r6.getName();
        L15:
            this.b = r1;
            return;
        L11:
            r5 = null;
            goto L12
        L17:
            return;
        L5:
            r2 = null;
            goto L7
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            q.h(this, r1);
        }

        @Nullable
        public final String j() {
            return this.b;
        }

        public void k(@Nullable com.yy.appbase.service.home.b r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            if (this.c != r5.getType()) goto L6;
            return;
        L6:
            if (this.b != null) goto L12;
            AbstractWindow r0 = this.a.s();
            if (r0 == null) goto L10;
            String r1 = r0.getName();
        L11:
            this.b = r1;
            goto L12
        L10:
            r1 = null;
        L12:
            AbsExperiment r2 = this.a;
            String r3 = this.b;
            r2.J(r3, r3, this.c, r5.getType());
            this.c = r5.getType();
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void n(DefaultWindow r1) {
            q.d(this, r1);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(com.yy.appbase.service.home.b r1) {
            k(r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            q.j(this, r1);
        }
    }

    public AbsExperiment() {
        this.g = kotlin.k.b(new AbsExperiment$mWindowChangeListener$2(this));
        this.j = new com.yy.base.event.kvo.helper.a(this);
    }

    private final boolean C(String r2) {
        AbstractWindow r0 = s();
        if (r0 == null) goto L5;
        String r1 = r0.getName();
    L7:
        return Intrinsics.c(com.yy.appbase.constant.b.b(r1), r2);
    L5:
        r1 = null;
        goto L7
    }

    private static final void M(AbsExperiment r2, com.yy.appbase.service.home.a r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r3.Kh().k(r2.u());
        PlayTabData r4 = r3.SG();
        r2.i = r4;
        if (r4 == null) goto L6;
        r2.j.d(r4);
        return;
    }

    private static final void R(AbsExperiment r1, com.yy.appbase.service.home.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.Kh().o(r1.u());
    }

    public static /* synthetic */ void n(AbsExperiment r0, com.yy.appbase.service.home.a r1) {
        M(r0, r1);
    }

    public static /* synthetic */ void o(AbsExperiment r0, com.yy.appbase.service.home.a r1) {
        R(r0, r1);
    }

    @KvoMethodAnnotation(name = "tab", sourceClass = PlayTabData.class)
    private final void onPlayTabChanged(com.yy.base.event.kvo.b r3) {
        PlayTabType r4 = ((PlayTabData) r3.t()).getTab();
        if (r4 == null) goto L6;
        String r0 = u().j();
        H(r0, r0, this.k, r4);
        this.k = r4;
        return;
    }

    private final a u() {
        return (a) this.g.getValue();
    }

    protected final boolean A() {
        if (C("HomePageNew#Play") == true) goto L5;
    L7:
        return false;
    L5:
        if (this.k != PlayTabType.LIVE) goto L7;
        return true;
    }

    protected final boolean B() {
        if (C("HomePageNew#Play") == true) goto L5;
    L7:
        return false;
    L5:
        if (this.k != PlayTabType.PARTY) goto L7;
        return true;
    }

    public final boolean D() {
        if (this.h == true) goto L5;
    L9:
        return false;
    L5:
        if (com.yy.base.env.l.F() == false) goto L9;
        if (com.yy.base.g.f == false) goto L9;
        return true;
    }

    public abstract void E(@NotNull Message r1);

    @Nullable
    public abstract Object F(@NotNull Message r1);

    public abstract void G(@NotNull y r1);

    protected void H(@Nullable String r1, @Nullable String r2, @Nullable PlayTabType r3, @Nullable PlayTabType r4) {
    }

    protected abstract void I();

    protected void J(@Nullable String r1, @Nullable String r2, @Nullable PageType r3, @Nullable PageType r4) {
    }

    public final void K() {
        com.yy.base.logger.m.l(f(), "recycle experiment", new Object[0]);
        d r0 = this.f;
        if (r0 == null) goto L5;
        r0.z();
    L5:
        I();
    }

    protected final void L() {
        DefaultWindow.addGlobalMonitor(u());
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.d(com.yy.appbase.service.home.a.class, new com.yy.appbase.growth.a(this));
        return;
    }

    @NotNull
    public final AbsExperiment N(@Nullable GrowthExperimentController r1) {
        this.d = r1;
        return this;
    }

    public final void O(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "creator");
        this.f = r2;
    }

    public final void P(boolean r1) {
        this.h = r1;
    }

    protected final void Q() {
        DefaultWindow.removeGlobalMonitor(u());
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.d(com.yy.appbase.service.home.a.class, new b(this));
    L6:
        if (this.i == null) goto L9;
        this.j.a();
        return;
    }

    @Nullable
    public final Activity p() {
        GrowthExperimentController r0 = this.d;
        if (r0 == null) goto L7;
        com.yy.framework.core.m r1 = r0.getEnvironment();
        if (r1 == null) goto L7;
        Context r2 = r1.getContext();
    L8:
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        return (Activity) r2;
    L7:
        r2 = null;
        goto L8
    }

    @NotNull
    public final Context q() {
        GrowthExperimentController r0 = this.d;
        if (r0 == null) goto L7;
        com.yy.framework.core.m r1 = r0.getEnvironment();
        if (r1 == null) goto L7;
        Context r2 = r1.getContext();
    L8:
        if (r2 != null) goto L11;
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        return r3;
    L11:
        return r2;
    L7:
        r2 = null;
        goto L8
    }

    @Nullable
    public final GrowthExperimentController r() {
        return this.d;
    }

    @Nullable
    public final AbstractWindow s() {
        GrowthExperimentController r0 = this.d;
        if (r0 == null) goto L9;
        com.yy.framework.core.m r1 = r0.getEnvironment();
        if (r1 == null) goto L9;
        com.yy.framework.core.ui.f r2 = r1.k2();
        if (r2 == null) goto L9;
        return r2.f();
    L9:
        return null;
    }

    @Nullable
    public final com.yy.framework.core.ui.dialog.frame.h t() {
        GrowthExperimentController r0 = this.d;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getDialogLinkManager();
    }

    @Nullable
    public final com.yy.framework.core.ui.f v() {
        GrowthExperimentController r0 = this.d;
        if (r0 == null) goto L7;
        com.yy.framework.core.m r1 = r0.getEnvironment();
        if (r1 == null) goto L7;
        return r1.k2();
    L7:
        return null;
    }

    protected final boolean w() {
        AbstractWindow r0 = s();
        if (r0 == null) goto L5;
        String r1 = r0.getName();
    L7:
        return com.yy.appbase.constant.b.c(r1);
    L5:
        r1 = null;
        goto L7
    }

    protected final boolean x() {
        if (B() == false) goto L5;
    L10:
        return true;
    L5:
        if (A() == true) goto L10;
        if (C("HomePageNew#Channel") == true) goto L10;
        return false;
    }

    protected final boolean y() {
        return C("HomePageNew#Chat");
    }

    protected final boolean z() {
        if (C("HomePageNew#Play") == false) goto L9;
        PlayTabType r0 = this.k;
        if (r0 != PlayTabType.TODAY) goto L7;
    L8:
        return true;
    L7:
        if (r0 == PlayTabType.GAME) goto L8;
    L9:
        return false;
    }
}
