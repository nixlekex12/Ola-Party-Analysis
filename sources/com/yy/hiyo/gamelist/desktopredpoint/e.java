package com.yy.hiyo.gamelist.desktopredpoint;

import android.util.Log;
import com.yy.appbase.im.SessionUnread;
import com.yy.appbase.kvomodule.module.ImModule;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class e implements com.yy.hiyo.gamelist.desktopredpoint.a {
    private com.yy.hiyo.gamelist.desktopredpoint.b a;
    private final com.yy.appbase.kvomodule.callback.a b;

    class a implements com.yy.appbase.kvomodule.callback.a {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.kvomodule.callback.a
        public void a(SessionUnread r3) {
            e.e(this.a).i(UnreadType.IM, r3.getCount());     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.d("MainHandler", "onUnReadChange error: " + Log.getStackTraceString(e), new Object[0]);
        }
    }

    class b implements com.yy.appbase.kvomodule.e.a {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.kvomodule.e.a
        public void a() {
            ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).C(e.f(this.a), true);
        }
    }

    class c implements Function1<ServerUnreadBean, Unit> {
        final /* synthetic */ JSONObject a;
        final /* synthetic */ e b;

        c(e r1, JSONObject r2) {
            this.b = r1;
            this.a = r2;
        }

        public Unit a(ServerUnreadBean r5) {
            if (r5 == null) goto L13;
            e.e(this.b).f(r5.getMax());
            if (r5.getType() != 1) goto L9;
            e.e(this.b).a(UnreadType.SERVER, r5.getCount());
            return null;
        L9:
            if (r5.getType() != 2) goto L13;
            e.e(this.b).i(UnreadType.SERVER, r5.getCount());
            return null;
        L13:
            if (this.a.has("im") == false) goto L15;
        L18:
            return null;
        L15:
            if (this.a.has("friend") == true) goto L18;
            e.e(this.b).a(UnreadType.PUSH, 1);
            goto L18
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ServerUnreadBean r1) {
            return a(r1);
        }
    }

    public e(com.yy.hiyo.gamelist.desktopredpoint.b r2) {
        this.b = new a(this);
        this.a = r2;
    }

    public static /* synthetic */ void c(JSONObject r0, Function1 r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void d(Function1 r0, ServerUnreadBean r1) {
        h(r0, r1);
    }

    static /* synthetic */ com.yy.hiyo.gamelist.desktopredpoint.b e(e r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.appbase.kvomodule.callback.a f(e r0) {
        return r0.b;
    }

    private void g(final JSONObject r2, final Function1<ServerUnreadBean, Unit> r3) {
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.gamelist.desktopredpoint.c(r2, r3));
    }

    private static /* synthetic */ void h(Function1 r0, ServerUnreadBean r1) {
        r0.invoke(r1);
    }

    private static /* synthetic */ void i(JSONObject r4, final Function1 r5) {
        final ServerUnreadBean r3 = null;
        if (r4.has("pushsdk") == true) goto L12;
    L10:
        com.yy.base.taskexecutor.u.W(new d(r5, r3));
        return;
    L12:
        JSONObject r6 = com.yy.base.utils.json.a.f(r4.optString("pushsdk"));     // Catch: Exception -> L8
        if (r6.has("redpoint") == false) goto L10;
        r3 = (ServerUnreadBean) com.yy.base.utils.json.a.j(r6.optString("redpoint"), ServerUnreadBean.class);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.a
    public void a(JSONObject r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (com.yy.base.g.t == false) goto L7;
        return;
    L7:
        g(r2, new c(this, r2));
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.a
    public void b() {
        this.a.h();
        this.a.d();
        if (com.yy.appbase.kvomodule.e.o() == false) goto L5;
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).C(this.b, true);
        return;
    L5:
        com.yy.appbase.kvomodule.e.a(new b(this));
    }
}
