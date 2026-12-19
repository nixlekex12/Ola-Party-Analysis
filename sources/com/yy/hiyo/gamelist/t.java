package com.yy.hiyo.gamelist;

import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.gamelist.desktopredpoint.r;
import com.yy.hiyo.gamelist.home.data.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class t extends com.yy.framework.core.k {

    @SourceDebugExtension
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            y.g();
            com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
            if (r0 == null) goto L6;
            r0.deleteGameInfoFile();
            return;
        }
    }

    public t(@Nullable com.yy.framework.core.m r1) {
        super(r1);
    }

    private final void tO(boolean r1) {
        if (r1 == true) goto L4;
        return;
    L4:
        if (u.O() == false) goto L6;
        u.S(new a());
        return;
    L6:
        y.g();
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L12;
        r2.deleteGameInfoFile();
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        int r0 = r3.what;
        if (r0 != com.yy.hiyo.gamelist.base.constants.b.c()) goto L9;
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Boolean");
        tO(((Boolean) r4).booleanValue());
        return;
    L9:
        if (r0 != com.yy.hiyo.gamelist.base.constants.b.b()) goto L13;
        r.i().s();
        return;
    }
}
