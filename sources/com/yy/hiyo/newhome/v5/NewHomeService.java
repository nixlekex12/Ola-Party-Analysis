package com.yy.hiyo.newhome.v5;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.newchannellist.TabType;
import com.yy.hiyo.newchannellist.f0;
import com.yy.hiyo.newhome.v5.navi.HomeContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NewHomeService implements d, t {

    @NotNull
    private final com.yy.framework.core.m a;

    @NotNull
    private final HomeData b;

    @NotNull
    private final q c;

    @NotNull
    private final kotlin.j d;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.newhome.v5.NewHomeService$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2202a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C2202a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newchannellist.h.class, new C2202a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.me.base.a.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public NewHomeService(@NotNull HomeContext r2, @NotNull com.yy.framework.core.m r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "env");
        this.a = r3;
        this.b = new HomeData();
        this.c = new q();
        this.d = kotlin.k.b(new NewHomeService$mDialogLinkManager$2(this));
        i();
        z.i().p(com.yy.framework.core.e.o, this);
        z.i().p(com.yy.framework.core.e.i, this);
    }

    public /* synthetic */ NewHomeService(HomeContext r1, com.yy.framework.core.m r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = r1.b();
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ com.yy.framework.core.m b(NewHomeService r0) {
        return r0.a;
    }

    private final com.yy.framework.core.ui.dialog.frame.h c() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.d.getValue();
    }

    private final void e() {
        this.c.b(new NewHomeService$handleTrimMemory$1(this));
    }

    private final void f() {
        HomeNaviType r0 = HomeNaviType.CHANNEL;
        h(r0);
        com.yy.appbase.useractionstat.b.p("" + r0);
    }

    private final void h(HomeNaviType r9) {
        com.yy.weight.extensions.k.w(this, new NewHomeService$toTab$1(this));
        NaviItemV5 r0 = d().getSelectedItem();
        Object r1 = null;
        if (r0 == null) goto L5;
        HomeNaviType r2 = r0.getType();
    L7:
        if (r2 != r9) goto L10;
        com.yy.base.logger.m.l("HomeV5.NewHomeService", "toTab " + r9 + ", do nothing", new Object[0]);
        return;
    L10:
        NaviItemV5 r3 = d().getSelectedItem();
        Iterator<T> r4 = d().getNaviItems().iterator();
    L12:
        if (r4.hasNext() == false) goto L19;
        Object r5 = r4.next();
        if (((NaviItemV5) r5).getType() != r9) goto L16;
        boolean r7 = true;
    L17:
        if (r7 == false) goto L12;
        r1 = r5;
        goto L19
    L16:
        r7 = false;
    L19:
        NaviItemV5 r6 = (NaviItemV5) r1;
        com.yy.base.logger.m.l("HomeV5.NewHomeService", "toTab from " + r3 + ", to " + r6, new Object[0]);
        if (r3 == null) goto L23;
        r3.setSelected(false);
    L23:
        if (r6 == null) goto L26;
        r6.setSelected(true);
    L26:
        d().setSelectedItem(r6);
        return;
    L5:
        r2 = null;
        goto L7
    }

    private final void i() {
        com.yy.base.logger.m.l("HomeV5.NewHomeService", "updateData", new Object[0]);
        List<NaviItemV5> r0 = ((c) ServiceManagerProxy.getService(c.class)).ns().f();
        HomeData r1 = d();
        ArrayList r2 = new ArrayList(r.w(r0, 10));
        Iterator<T> r3 = r0.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.add(p.a(((NaviItemV5) r3.next()).getType()));
        goto L4
    L6:
        r1.setNaviModules(r2);
        d().setNaviItems(r0);
        f();
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return d();
    }

    @Override // com.yy.hiyo.newhome.v5.d
    public void NG(@Nullable final com.yy.hiyo.newhome.v5.module.me.a r2) {
        h(HomeNaviType.ME);
        ServiceManagerProxy.b(new b(new NewHomeService$toMe$1(r2)));
    }

    @Override // com.yy.hiyo.newhome.v5.d
    public void V4(@Nullable Object r1) {
        h(HomeNaviType.CHAT);
    }

    @Override // com.yy.hiyo.newhome.v5.d
    public void WN() {
        this.a.k2().m(true);
    }

    @Override // com.yy.hiyo.newhome.v5.d
    public void ZK(@Nullable Object r1) {
        if (com.yy.base.env.l.H() == false) goto L5;
        HomeNaviType r2 = HomeNaviType.CHANNEL;
    L6:
        h(r2);
        return;
    L5:
        r2 = HomeNaviType.GAME;
        goto L6
    }

    @Override // com.yy.hiyo.newhome.v5.d
    @Nullable
    public IHomeTabModule ao(@NotNull HomeNaviType r1) {
        return d.a.a(this, r1);
    }

    @NotNull
    public HomeData d() {
        return this.b;
    }

    @Override // com.yy.hiyo.newhome.v5.d
    public void kI(@NotNull String r4, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "imageUrl");
        Intrinsics.checkNotNullParameter(r6, "jumpUrl");
        com.yy.base.logger.m.l("HomeV5.NewHomeService", "showAdDialog", new Object[0]);
        Context r0 = c().b.get();
        if (r0 != null) goto L5;
        r0 = com.yy.base.g.b;
    L5:
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        new com.yy.hiyo.newhome.homgdialog.ad.m(r0, new com.yy.hiyo.newhome.homgdialog.ad.n(r4, r5, r6)).show();
    }

    @Override // com.yy.hiyo.newhome.v5.d
    public void m5(@Nullable final TabType r2, @Nullable final f0 r3) {
        h(HomeNaviType.CHANNEL);
        ServiceManagerProxy.b(new a(new NewHomeService$toChannel$1(r2, r3)));
    }

    @Override // com.yy.hiyo.newhome.v5.d
    public void mJ(@Nullable Object r1) {
        h(HomeNaviType.DISCOVER);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != com.yy.framework.core.e.o) goto L6;
        e();
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.d
    @NotNull
    public com.yy.framework.core.ui.dialog.frame.h sq() {
        return c();
    }
}
