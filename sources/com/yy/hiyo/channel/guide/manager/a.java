package com.yy.hiyo.channel.guide.manager;

import com.yy.appbase.abtest.newab.d;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements b {

    @NotNull
    public static final C1392a b = null;

    @NotNull
    private final List<com.yy.hiyo.channel.guide.callback.a> a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.guide.manager.a$a, reason: collision with other inner class name */
    public static final class C1392a {
        private C1392a() {
        }

        public /* synthetic */ C1392a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C1392a(null);
    }

    public a() {
        this.a = new ArrayList();
    }

    @Override // com.yy.hiyo.channel.guide.manager.b
    public void Q2(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "reqJson");
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (fu() == true) goto L6;
        r3.callGame(JsonParam.Companion.c("{\"status\": 0}"));
        return;
    L6:
        hs().Q2(r2, r3);
    }

    @Override // com.yy.hiyo.channel.guide.manager.b
    public void c3(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "reqJson");
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (fu() == true) goto L6;
        r3.callGame(JsonParam.Companion.c("{\"status\": 0}"));
        return;
    L6:
        hs().c3(r2, r3);
    }

    @Override // com.yy.hiyo.channel.guide.manager.b
    @Nullable
    public com.yy.hiyo.channel.guide.callback.c e2(@NotNull com.yy.hiyo.channel.guide.composequeue.b r2) {
        Intrinsics.checkNotNullParameter(r2, "task");
        if (fu() == true) goto L7;
        return null;
    L7:
        return hs().e2(r2);
    }

    @Override // com.yy.hiyo.channel.guide.manager.b
    public boolean fu() {
        return d.i0.matchB();
    }

    @Override // com.yy.hiyo.channel.guide.manager.b
    public void gm(@NotNull com.yy.hiyo.channel.guide.callback.a r2) {
        Intrinsics.checkNotNullParameter(r2, "manager");
        this.a.remove(r2);
    }

    @Override // com.yy.hiyo.channel.guide.manager.b
    @NotNull
    public com.yy.hiyo.channel.guide.callback.a hs() {
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((com.yy.hiyo.channel.guide.callback.a) r1).getClass(), LineQueueManager.class) == false) goto L4;
    L9:
        com.yy.hiyo.channel.guide.callback.a r2 = (com.yy.hiyo.channel.guide.callback.a) r1;
        if (r2 != null) goto L16;
        LineQueueManager r3 = new LineQueueManager();
        m.l("GuideTaskService", "createQueueManager LineQueueManager", new Object[0]);
        this.a.add(r3);
        return r3;
    L16:
        return r2;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.guide.manager.b
    public boolean z1() {
        return false;
    }
}
