package com.yy.hiyo.game.utils;

import android.app.Application;
import android.content.Context;
import com.yy.base.taskexecutor.u;
import com.yy.hago.xlog.g;
import com.yy.hiyo.game.framework.engine.cocos.GameMetaBoltHandler;
import com.yy.hiyo.game.framework.engine.cocos.GameProcessStartUp;
import com.yy.hiyo.virtualmetabolt.MetaBoltMsgService;

/* JADX INFO: loaded from: classes8.dex */
public class c {
    public InterfaceC1871c a;

    public interface a {
        void onCreate();
    }

    public interface b {
        void initHandler(String r1);

        void setMetaBoltProxy(InterfaceC1871c r1);
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.utils.c$c, reason: collision with other inner class name */
    public interface InterfaceC1871c {
        void register();
    }

    public c() {
    }

    private void a() {
        u.r(new com.yy.hiyo.game.utils.b(), 5000);
    }

    private void b(Context r5) {
        String r0 = com.yy.base.utils.filestorage.b.l().d(true, com.yy.base.env.b.a).getAbsolutePath();
        g.s(r5, r5.getPackageName(), com.yy.base.g.n, com.yy.base.utils.g.e(), r0);
    }

    public void c() {
        MetaBoltMsgService.a r1 = MetaBoltMsgService.Companion;     // Catch: Exception -> L6
        Object r0 = MetaBoltMsgService.class.newInstance();     // Catch: Exception -> L6
        if ((r0 instanceof InterfaceC1871c) == false) goto L11;
        ((InterfaceC1871c) r0).register();     // Catch: Exception -> L6
        this.a = (InterfaceC1871c) r0;     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public void d() {
        GameMetaBoltHandler.a r1 = GameMetaBoltHandler.Companion;     // Catch: Exception -> L6
        Object r0 = GameMetaBoltHandler.class.newInstance();     // Catch: Exception -> L6
        if ((r0 instanceof b) == false) goto L11;
        ((b) r0).initHandler("APP_TO_GAME_HANDLER");     // Catch: Exception -> L6
        ((b) r0).setMetaBoltProxy(this.a);     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public void e(Application r2) {
        b(r2);
        Object r3 = GameProcessStartUp.class.newInstance();     // Catch: Exception -> L7
        if ((r3 instanceof a) == false) goto L9;
        ((a) r3).onCreate();     // Catch: Exception -> L7
    L9:
        c();
        d();
        a();
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }
}
