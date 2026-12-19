package com.yy.hiyo.gamelist.desktopredpoint;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class h implements com.yy.hiyo.gamelist.desktopredpoint.a {
    private final b a;
    private boolean b;

    class a implements Function1<ServerUnreadBean, Unit> {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        public Unit a(ServerUnreadBean r4) {
            if (r4 == null) goto L11;
            h.e(this.a).f(r4.getMax());
            if (r4.getType() != 1) goto L9;
            h.e(this.a).a(UnreadType.SERVER, r4.getCount());
            return null;
        L9:
            if (r4.getType() != 2) goto L11;
            h.e(this.a).i(UnreadType.SERVER, r4.getCount());
        L11:
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ServerUnreadBean r1) {
            return a(r1);
        }
    }

    h(b r1) {
        this.a = r1;
    }

    public static /* synthetic */ void c(Function1 r0, ServerUnreadBean r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void d(JSONObject r0, Function1 r1) {
        h(r0, r1);
    }

    static /* synthetic */ b e(h r0) {
        return r0.a;
    }

    private void f(final JSONObject r2, final Function1<ServerUnreadBean, Unit> r3) {
        com.yy.base.taskexecutor.u.q(new f(r2, r3));
    }

    private static /* synthetic */ void g(Function1 r0, ServerUnreadBean r1) {
        r0.invoke(r1);
    }

    private static /* synthetic */ void h(JSONObject r3, final Function1 r4) {
        final ServerUnreadBean r1 = null;
        JSONObject r5 = com.yy.base.utils.json.a.f(r3.optString("pushsdk"));     // Catch: Exception -> L7
        if (r5.has("redpoint") == false) goto L9;
        r1 = (ServerUnreadBean) com.yy.base.utils.json.a.j(r5.optString("redpoint"), ServerUnreadBean.class);     // Catch: Exception -> L7
    L9:
        com.yy.base.taskexecutor.u.W(new g(r4, r1));
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.a
    public void a(JSONObject r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.b == true) goto L8;
        return;
    L8:
        if (r3.has("pushsdk") == false) goto L10;
        f(r3, new a(this));
        return;
    L10:
        this.a.a(UnreadType.PUSH, 1);
    }

    @Override // com.yy.hiyo.gamelist.desktopredpoint.a
    public void b() {
        this.b = true;
    }
}
