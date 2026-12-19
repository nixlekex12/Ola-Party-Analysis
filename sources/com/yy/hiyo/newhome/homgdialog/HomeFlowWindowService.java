package com.yy.hiyo.newhome.homgdialog;

import androidx.lifecycle.n;
import androidx.lifecycle.w;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.a0;
import com.yy.framework.core.ui.r;
import com.yy.framework.core.ui.z;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class HomeFlowWindowService implements com.yy.hiyo.newhome.v5.dialog.c, androidx.lifecycle.d {

    @NotNull
    public static final a d = null;

    @NotNull
    private final j a;

    @Nullable
    private WeakReference<com.yy.hiyo.newhome.v5.dialog.b> b;
    private boolean c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements a0 {
        final /* synthetic */ HomeFlowWindowService a;

        b(HomeFlowWindowService r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.a0
        public void b(@Nullable AbstractWindow r2) {
            if (r2 == null) goto L4;
            String r3 = r2.getName();
        L6:
            if (Intrinsics.c(r3, "HomePageNew") == false) goto L9;
            HomeFlowWindowService.c(this.a, false);
            return;
        L9:
            return;
        L4:
            r3 = null;
            goto L6
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            z.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            z.d(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.a0
        public void h(@Nullable AbstractWindow r2) {
            if (r2 == null) goto L4;
            String r3 = r2.getName();
        L6:
            if (Intrinsics.c(r3, "HomePageNew") == false) goto L9;
            HomeFlowWindowService.c(this.a, false);
            return;
        L9:
            return;
        L4:
            r3 = null;
            goto L6
        }

        @Override // com.yy.framework.core.ui.a0
        public void i(@Nullable AbstractWindow r3) {
            HomeFlowWindowService r0 = this.a;
            if (r3 == null) goto L5;
            String r4 = r3.getName();
        L6:
            HomeFlowWindowService.c(r0, Intrinsics.c(r4, "HomePageNew"));
            HomeFlowWindowService.d(this.a);
            return;
        L5:
            r4 = null;
            goto L6
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            z.f(this, r1);
        }
    }

    static {
        d = new a(null);
    }

    public HomeFlowWindowService() {
        this.a = k.b(HomeFlowWindowService$prepareShowList$2.INSTANCE);
        m r0 = ((com.yy.framework.service.g) ServiceManagerProxy.getService(com.yy.framework.service.g.class)).getEnv();
        if (r0 == null) goto L9;
        com.yy.framework.core.ui.f r1 = r0.k2();
        if (r1 == null) goto L9;
        AbstractWindow r2 = r1.f();
        if (r2 == null) goto L9;
        String r3 = r2.getName();
    L10:
        this.c = Intrinsics.c(r3, "HomePageNew");
        w.h().getLifecycle().a(this);
        e();
        return;
    L9:
        r3 = null;
        goto L10
    }

    public static /* synthetic */ void b(HomeFlowWindowService r0, com.yy.hiyo.newhome.v5.dialog.b r1) {
        i(r0, r1);
    }

    public static final /* synthetic */ void c(HomeFlowWindowService r0, boolean r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void d(HomeFlowWindowService r0) {
        r0.l();
    }

    private final void e() {
        r.addGlobalMonitor(new b(this));
    }

    private final List<com.yy.hiyo.newhome.v5.dialog.b> f() {
        return (List) this.a.getValue();
    }

    private final void h(com.yy.hiyo.newhome.v5.dialog.b r7) {
        Iterator<com.yy.hiyo.newhome.v5.dialog.b> r0 = f().iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L12;
        if (r0.next().getPriority().a() <= r7.getPriority().a()) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == true) goto L13;
        r2 = r2 + 1;
    L13:
        com.yy.base.logger.m.l("HomeFlowWindowService", "insert window " + r7 + ", index = " + r2, new Object[0]);
        List<com.yy.hiyo.newhome.v5.dialog.b> r1 = f();
        if (r2 != (-1)) goto L16;
        r1.add(r7);
        return;
    L16:
        r1.add(r2, r7);
        return;
    L8:
        r3 = false;
        goto L9
    L12:
        r2 = -1;
        goto L13
    }

    private static final void i(HomeFlowWindowService r1, com.yy.hiyo.newhome.v5.dialog.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h(r2);
        r1.n(r2);
    }

    private final void l() {
        if (this.c == true) goto L6;
        com.yy.base.logger.m.l("HomeFlowWindowService", "not in home page, just return", new Object[0]);
        return;
    L6:
        com.yy.hiyo.newhome.v5.dialog.b r0 = (com.yy.hiyo.newhome.v5.dialog.b) kotlin.collections.r.j0(f());
        if (r0 == null) goto L10;
        n(r0);
        return;
    }

    private final void n(com.yy.hiyo.newhome.v5.dialog.b r5) {
        com.yy.base.logger.m.l("HomeFlowWindowService", "try show window " + r5, new Object[0]);
        WeakReference<com.yy.hiyo.newhome.v5.dialog.b> r0 = this.b;
        com.yy.hiyo.newhome.v5.dialog.b r2 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.newhome.v5.dialog.b r1 = r0.get();
    L6:
        if (r1 == null) goto L12;
        StringBuilder r6 = new StringBuilder();
        r6.append("showing window is ");
        WeakReference<com.yy.hiyo.newhome.v5.dialog.b> r3 = this.b;
        if (r3 == null) goto L10;
        r2 = r3.get();
    L10:
        r6.append(r2);
        r6.append(", just return");
        com.yy.base.logger.m.l("HomeFlowWindowService", r6.toString(), new Object[0]);
        return;
    L12:
        this.b = new WeakReference(r5);
        com.yy.base.logger.m.l("HomeFlowWindowService", "real show window " + r5, new Object[0]);
        r5.show();
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // androidx.lifecycle.g
    public void L6(@NotNull n r2) {
        Intrinsics.checkNotNullParameter(r2, "owner");
        clear();
        w.h().getLifecycle().c(this);
    }

    @Override // androidx.lifecycle.g
    public void Z4(@NotNull n r2) {
        Intrinsics.checkNotNullParameter(r2, "owner");
        l();
    }

    public final void clear() {
        f().clear();
        WeakReference<com.yy.hiyo.newhome.v5.dialog.b> r0 = this.b;
        if (r0 == null) goto L7;
        com.yy.hiyo.newhome.v5.dialog.b r1 = r0.get();
        if (r1 == null) goto L7;
        r1.dismiss();
    L7:
        this.b = null;
    }

    @Override // com.yy.hiyo.newhome.v5.dialog.c
    public void eb(@Nullable com.yy.hiyo.newhome.v5.dialog.b r4, boolean r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        com.yy.base.logger.m.l("HomeFlowWindowService", "close window " + r4, new Object[0]);
        f().remove(r4);
        WeakReference<com.yy.hiyo.newhome.v5.dialog.b> r0 = this.b;
        if (r0 == null) goto L11;
        com.yy.hiyo.newhome.v5.dialog.b r1 = r0.get();
        if (r1 == null) goto L11;
        if (Intrinsics.c(r1.getPriority(), r4.getPriority()) == false) goto L11;
        r1.dismiss();
        this.b = null;
    L11:
        if (r5 == true) goto L13;
        return;
    L13:
        l();
    }

    @Override // androidx.lifecycle.g
    public /* synthetic */ void f7(n r1) {
        androidx.lifecycle.c.e(this, r1);
    }

    @Override // androidx.lifecycle.g
    public /* synthetic */ void jd(n r1) {
        androidx.lifecycle.c.f(this, r1);
    }

    @Override // androidx.lifecycle.g
    public /* synthetic */ void t5(n r1) {
        androidx.lifecycle.c.c(this, r1);
    }

    @Override // com.yy.hiyo.newhome.v5.dialog.c
    public void xA(@Nullable final com.yy.hiyo.newhome.v5.dialog.b r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        u.W(new c(this, r2));
    }

    @Override // androidx.lifecycle.g
    public /* synthetic */ void y8(n r1) {
        androidx.lifecycle.c.a(this, r1);
    }
}
