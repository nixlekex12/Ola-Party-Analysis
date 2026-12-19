package com.yy.hiyo.channel.guide.manager;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.guide.queue.MutualTaskQueue;
import com.yy.hiyo.channel.cbase.guide.queue.d;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LineQueueManager implements com.yy.hiyo.channel.guide.callback.a, com.yy.hiyo.channel.guide.callback.b, t {

    @NotNull
    public static final b m = null;

    @NotNull
    private final j a;

    @NotNull
    private final List<com.yy.hiyo.channel.guide.game.b> b;

    @NotNull
    private Map<String, com.yy.hiyo.channel.guide.bean.a> c;

    @NotNull
    private List<String> d;

    @NotNull
    private List<String> f;

    @NotNull
    private List<String> g;
    private int h;
    private boolean i;
    private boolean j;
    private boolean k;

    @Nullable
    private DefaultWindow.a l;

    public static final class a implements DefaultWindow.a {
        final /* synthetic */ LineQueueManager a;

        a(LineQueueManager r1) {
            this.a = r1;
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
        public void e(@Nullable DefaultWindow r2) {
            q.i(this, r2);
            if (r2 == null) goto L5;
            String r3 = r2.getName();
        L7:
            if (Intrinsics.c("ChannelWindow", r3) == false) goto L10;
            this.a.g();
            return;
        L10:
            return;
        L5:
            r3 = null;
            goto L7
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void f(@NotNull DefaultWindow r4) {
            Intrinsics.checkNotNullParameter(r4, "window");
            m.l("LineQueueManager", "WindowMonitor onHidden %s", new Object[]{r4.getName()});
            if (Intrinsics.c("ChannelWindow", r4.getName()) == false) goto L6;
            this.a.f();
            return;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void n(DefaultWindow r1) {
            q.d(this, r1);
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

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        m = new b(null);
    }

    public LineQueueManager() {
        this.a = k.b(LineQueueManager$queue$2.INSTANCE);
        this.b = new ArrayList();
        this.c = new LinkedHashMap();
        this.d = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        z.i().p(a0.A0, this);
        z.i().p(a0.z0, this);
        z.i().p(a0.y0, this);
        z.i().p(a0.x0, this);
        z.i().p(a0.B0, this);
        z.i().p(a0.C0, this);
        a r0 = new a(this);
        this.l = r0;
        DefaultWindow.addGlobalMonitor(r0);
    }

    private final void c() {
        String r0 = (String) r.j0(this.d);
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.c.containsKey(r0) == false) goto L11;
        com.yy.hiyo.channel.guide.bean.a r1 = this.c.get(r0);
        if (r1 == null) goto L12;
        e2(r1.c());
        return;
    L12:
        return;
    }

    private final MutualTaskQueue e() {
        return (MutualTaskQueue) this.a.getValue();
    }

    private final void j() {
        z.i().t(a0.A0, this);
        z.i().t(a0.z0, this);
        z.i().t(a0.y0, this);
        z.i().t(a0.x0, this);
        z.i().t(a0.B0, this);
        z.i().t(a0.C0, this);
    }

    @Override // com.yy.hiyo.channel.guide.callback.a
    public void Q2(@NotNull String r6, @NotNull IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r6, "reqJson");
        Intrinsics.checkNotNullParameter(r7, "callback");
        com.yy.hiyo.channel.guide.game.a r8 = (com.yy.hiyo.channel.guide.game.a) com.yy.base.utils.json.a.j(r6, com.yy.hiyo.channel.guide.game.a.class);
        String r0 = r8.b();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r7.callGame(JsonParam.Companion.b(-1, "illegal id"));
        return;
    L12:
        Iterator<T> r2 = this.b.iterator();
    L14:
        if (r2.hasNext() == false) goto L18;
        Object r3 = r2.next();
        if (Intrinsics.c(((com.yy.hiyo.channel.guide.game.b) r3).a().b(), r8.b()) == false) goto L14;
    L20:
        if (((com.yy.hiyo.channel.guide.game.b) r3) != null) goto L22;
        Intrinsics.checkNotNullExpressionValue(r8, RemoteMessageConst.MessageBody.PARAM);
        this.b.add(new com.yy.hiyo.channel.guide.game.b(r8, r7));
        return;
    L22:
        r7.callGame(JsonParam.Companion.b(-2, "already add id"));
        m.l("LineQueueManager", "pushGameTask fail " + r8.b(), new Object[0]);
        return;
    L18:
        r3 = null;
        goto L20
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.guide.callback.b
    public void a(@NotNull com.yy.hiyo.channel.guide.bean.a r4) {
        Intrinsics.checkNotNullParameter(r4, "taskItemManager");
        String r5 = r4.c().getId();
        m.l("LineQueueManager", "finish id " + r5, new Object[0]);
        this.g.add(r5);
        this.c.remove(r5);
        this.d.remove(r5);
        c();
    }

    @Override // com.yy.hiyo.channel.guide.callback.b
    public boolean b(@NotNull com.yy.hiyo.channel.cbase.guide.queue.a r2) {
        Intrinsics.checkNotNullParameter(r2, "task");
        return Intrinsics.c(r2, e().j());
    }

    @Override // com.yy.hiyo.channel.guide.callback.a
    public void c3(@NotNull String r6, @NotNull IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r6, "reqJson");
        Intrinsics.checkNotNullParameter(r7, "callback");
        com.yy.hiyo.channel.guide.game.c r8 = (com.yy.hiyo.channel.guide.game.c) com.yy.base.utils.json.a.j(r6, com.yy.hiyo.channel.guide.game.c.class);
        String r0 = r8.a();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L13;
        JsonParam<?> r9 = JsonParam.Companion.b(-1, "illegal id");
    L11:
        r7.callGame(r9);
        return;
    L13:
        Iterator<T> r2 = this.b.iterator();
    L15:
        if (r2.hasNext() == false) goto L19;
        Object r3 = r2.next();
        if (Intrinsics.c(((com.yy.hiyo.channel.guide.game.b) r3).a().b(), r8.a()) == false) goto L15;
    L20:
        com.yy.hiyo.channel.guide.game.b r4 = (com.yy.hiyo.channel.guide.game.b) r3;
        if (r4 == null) goto L23;
        r4.b();
        this.b.remove(r4);
        m.l("LineQueueManager", "callApp onFinish " + r4.a().b(), new Object[0]);
    L23:
        r9 = JsonParam.Companion.c("");
        goto L11
    L19:
        r3 = null;
        goto L20
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    public void d() {
        e().e();
        this.f.clear();
        this.g.clear();
        this.c.clear();
        this.d.clear();
        this.b.clear();
    }

    @Override // com.yy.hiyo.channel.guide.callback.a
    @Nullable
    public com.yy.hiyo.channel.guide.callback.c e2(@NotNull com.yy.hiyo.channel.guide.composequeue.b r12) {
        Intrinsics.checkNotNullParameter(r12, "listener");
        m.l("LineQueueManager", "push id " + r12.getId(), new Object[0]);
        if (r12.getId().length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        return null;
    L9:
        String r1 = (String) r.j0(this.d);
        if (this.f.contains(r12.getId()) == false) goto L12;
    L26:
        m.l("LineQueueManager", "push id return removeIdList contains " + r12.getId(), new Object[0]);
        return null;
    L12:
        if (this.g.contains(r12.getId()) == true) goto L26;
        if (Intrinsics.c(r12.getId(), r1) == false) goto L22;
        m.l("LineQueueManager", "push add new " + r12.getId() + "size " + this.d.size(), new Object[0]);
        this.h = this.h + 1;
        com.yy.hiyo.channel.guide.bean.a r2 = this.c.get(r12.getId());
        if (r2 != null) goto L19;
        r2 = new com.yy.hiyo.channel.guide.bean.a(r12, this);
    L19:
        r2.e(new d(r12.getId(), this.h, 0, r12.a(), 4, null));
        MutualTaskQueue r3 = e();
        d r4 = r2.d();
        Intrinsics.e(r4);
        r2.f(r3.c(r4, r12));
        this.f.add(r12.getId());
        this.d.remove(r12.getId());
        c();
        return r2;
    L22:
        if (this.c.containsKey(r12.getId()) == true) goto L25;
        this.c.put(r12.getId(), new com.yy.hiyo.channel.guide.bean.a(r12, this));
    L25:
        return this.c.get(r12.getId());
    L5:
        r0 = false;
        goto L7
    }

    public void f() {
        m.l("LineQueueManager", "onPause", new Object[0]);
        com.yy.hiyo.channel.cbase.guide.queue.a r1 = e().j();
        e().m();
        if ((r1 instanceof com.yy.hiyo.channel.cbase.guide.queue.c) == false) goto L8;
        com.yy.hiyo.channel.cbase.guide.queue.c r2 = (com.yy.hiyo.channel.cbase.guide.queue.c) r1;
        if ((r2.a() instanceof com.yy.hiyo.channel.guide.composequeue.b) == false) goto L9;
        m.l("LineQueueManager", "onPause otherViewShow " + r2.b().d(), new Object[0]);
        ((com.yy.hiyo.channel.guide.composequeue.b) r2.a()).c();
        return;
    L9:
        return;
    }

    public void g() {
        m.l("LineQueueManager", "onResume", new Object[0]);
        e().l();
    }

    public void h() {
        m.l("LineQueueManager", "onStart", new Object[0]);
        e().r();
        c();
    }

    public final void i(@NotNull List<String> r6) {
        Intrinsics.checkNotNullParameter(r6, "idList");
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r6.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Object r2 = r1.next();
        if ((!this.g.contains((String) r2)) == false) goto L4;
        r0.add(r2);
        goto L4
    L8:
        this.f.clear();
        e().e();
        m.l("LineQueueManager", "registerIdList  registerIdList " + r6 + " /\n ids : " + r0, new Object[0]);
        this.d.addAll(r0);
        h();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        int r5 = r4.a;
        if (r5 != a0.A0) goto L8;
        this.i = false;
    L22:
        m.l("LineQueueManager", "notify diyIsOpen  " + this.i + " , dressIsOpen " + this.j + "  channelProfuileIsOpen " + this.k, new Object[0]);
        if (this.i == false) goto L25;
    L30:
        f();
        return;
    L25:
        if (this.j == true) goto L30;
        if (this.k == true) goto L30;
        g();
        return;
    L8:
        if (r5 != a0.z0) goto L11;
        this.i = true;
        goto L22
    L11:
        if (r5 != a0.y0) goto L14;
        this.j = false;
        goto L22
    L14:
        if (r5 != a0.x0) goto L17;
        this.j = true;
        goto L22
    L17:
        if (r5 != a0.B0) goto L20;
        this.k = true;
        goto L22
    L20:
        if (r5 != a0.C0) goto L22;
        this.k = false;
        goto L22
    }

    @Override // com.yy.hiyo.channel.guide.callback.a
    public void onDestroy() {
        DefaultWindow.removeGlobalMonitor(this.l);
        ((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).gm(this);
        d();
        j();
    }
}
