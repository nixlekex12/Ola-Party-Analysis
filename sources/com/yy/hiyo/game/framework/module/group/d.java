package com.yy.hiyo.game.framework.module.group;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.unifyconfig.config.h4;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.framework.module.group.gamegroup.module.UrlEncodeModule;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends com.yy.hiyo.game.framework.module.group.a {

    @NotNull
    public static final a e = null;

    @NotNull
    private final g b;

    @NotNull
    private final ConcurrentHashMap<String, com.yy.hiyo.game.framework.module.group.gamegroup.a> c;

    @NotNull
    private final b d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        public static /* synthetic */ void d(com.yy.hiyo.game.framework.module.group.gamegroup.e r0, b r1) {
            e(r0, r1);
        }

        private static final void e(com.yy.hiyo.game.framework.module.group.gamegroup.e r3, b r4) {
            Intrinsics.checkNotNullParameter(r3, "$groupNotification");
            Intrinsics.checkNotNullParameter(r4, "this$0");
            m.l("GGTAG_GameGroupHandler", "onGroupNotificationNotify " + r3, new Object[0]);
            r4.b().b().b(com.yy.base.utils.json.a.o(r3), AppNotifyGameDefine.GroupMsgNotify);
        }

        @Override // com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a
        public void a(@NotNull final com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            Intrinsics.checkNotNullParameter(r2, "groupNotification");
            Runnable r0 = new e(r2, this);
            if (u.O() == false) goto L5;
            u.q(r0);
            return;
        L5:
            r0.run();
        }

        @Override // com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a
        @NotNull
        public g b() {
            return this.a.f();
        }

        @Override // com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a
        public void c(@NotNull com.yy.hiyo.game.framework.module.group.gamegroup.e r4) {
            Intrinsics.checkNotNullParameter(r4, "groupRequestEntity");
            m.l("GGTAG_GameGroupHandler", "onResponseNotify " + r4, new Object[0]);
            IComGameCallAppCallBack r0 = r4.a();
            if (r0 == null) goto L5;
            r0.callGame(r4);
        L5:
            r4.f(null);
        }
    }

    static {
        e = new a(null);
    }

    public d(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "iGameGroupFunc");
        super(r2);
        this.b = r2;
        this.c = new ConcurrentHashMap();
        this.d = new b(this);
    }

    public static /* synthetic */ void b(com.yy.hiyo.game.framework.module.group.gamegroup.e r0, IComGameCallAppCallBack r1, d r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void c(Object r0, IComGameCallAppCallBack r1, d r2) {
        d(r0, r1, r2);
    }

    private static final void d(Object r3, final IComGameCallAppCallBack r4, final d r5) {
        Intrinsics.checkNotNullParameter(r4, "$callback");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        m.l("GGTAG_GameGroupHandler", "callApp reqJson:" + r3, new Object[0]);
        if ((r3 instanceof String) == false) goto L5;
        String r6 = (String) r3;
    L6:
        final com.yy.hiyo.game.framework.module.group.gamegroup.e r7 = (com.yy.hiyo.game.framework.module.group.gamegroup.e) com.yy.base.utils.json.a.j(r6, com.yy.hiyo.game.framework.module.group.gamegroup.e.class);
        u.W(new c(r7, r4, r5));
        return;
    L5:
        r6 = null;
        goto L6
    }

    private static final void e(com.yy.hiyo.game.framework.module.group.gamegroup.e r2, IComGameCallAppCallBack r3, d r4) {
        Intrinsics.checkNotNullParameter(r3, "$callback");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r2 == null) goto L14;
        r2.f(r3);
        String r5 = r2.b();
        if (r5 != null) goto L7;
        r5 = "";
    L7:
        ConcurrentHashMap<String, com.yy.hiyo.game.framework.module.group.gamegroup.a> r0 = r4.c;
        com.yy.hiyo.game.framework.module.group.gamegroup.a r1 = r0.get(r5);
        if (r1 != null) goto L13;
        r1 = new com.yy.hiyo.game.framework.module.group.gamegroup.d(r5);
        r1.b(r5, r4.d);
        com.yy.hiyo.game.framework.module.group.gamegroup.a r6 = r0.putIfAbsent(r5, r1);
        if (r6 == null) goto L13;
        r1 = r6;
    L13:
        r1.d(r2);
        return;
    L14:
        m.d("GGTAG_GameGroupHandler", "parse obj error!!!", new Object[0]);
    }

    @Override // com.yy.hiyo.game.framework.module.group.a
    public void a() {
        Collection<com.yy.hiyo.game.framework.module.group.gamegroup.a> r0 = this.c.values();
        Intrinsics.checkNotNullExpressionValue(r0, "mGroupCenters.values");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((com.yy.hiyo.game.framework.module.group.gamegroup.a) r1.next()).c();
        goto L4
    L6:
        this.c.clear();
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r2, @NotNull final IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        u.q(new com.yy.hiyo.game.framework.module.group.b(r2, r3, this));
    }

    @NotNull
    public final g f() {
        return this.b;
    }

    public final void g() {
        if (h4.b.a() == false) goto L5;
        String r0 = this.b.a();
        ConcurrentHashMap<String, com.yy.hiyo.game.framework.module.group.gamegroup.a> r1 = this.c;
        com.yy.hiyo.game.framework.module.group.gamegroup.c r2 = new com.yy.hiyo.game.framework.module.group.gamegroup.c(r0);
        r2.b(r0, this.d);
        r1.put(r0, r2);
    L5:
        UrlEncodeModule.a.d();
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.groupInterface;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.onGroupInterfaceCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.sendGroupReq";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.sendGroupReq.callback";
    }
}
