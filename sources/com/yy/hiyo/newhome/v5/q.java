package com.yy.hiyo.newhome.v5;

import android.os.SystemClock;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class q {
    private long a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Function0 a;

        public a(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImageListView.n.a();
            this.a.invoke();
        }
    }

    public q() {
    }

    private final boolean a() {
        if (com.yy.base.utils.g.e() == true) goto L5;
        return false;
    L5:
        if (d1.l("image_auto_recycle", 0) != 2) goto L9;
        return true;
    L9:
        return false;
    }

    public final void b(@NotNull Function0<Unit> r8) {
        Intrinsics.checkNotNullParameter(r8, "next");
        if (a() == false) goto L7;
        com.yy.base.logger.m.l("HomeV5.TrimMemory", "handleTrimMemory return by closeRecovery!", new Object[0]);
        return;
    L7:
        if (com.yy.base.g.r == true) goto L11;
        com.yy.base.logger.m.l("HomeV5.TrimMemory", "handleTrimMemory return by not FinishAfterFiveSecond!", new Object[0]);
        return;
    L11:
        if (com.yy.base.env.l.t0 == true) goto L14;
        com.yy.base.logger.m.l("HomeV5.TrimMemory", "handleTrimMemory return by not LowMemWarn!", new Object[0]);
        return;
    L14:
        boolean r0 = com.yy.base.g.t;
        long r5 = this.a;
        if (r0 == false) goto L23;
        if (r5 <= 0) goto L29;
        if ((SystemClock.uptimeMillis() - this.a) >= 120000) goto L29;
        com.yy.base.logger.m.l("HomeV5.TrimMemory", "handleTrimMemory return by last handle in 120s!", new Object[0]);
        return;
    L29:
        if (d1.l("hometabrecycle", 2) == 1) goto L31;
    L34:
        com.yy.base.logger.m.l("HomeV5.TrimMemory", "onTrimMemory", new Object[0]);
        if (d1.l("hometabrecycle", 2) <= 0) goto L41;
        com.yy.base.logger.m.l("HomeV5.TrimMemory", "handleTrimMemory release pages!", new Object[0]);
        this.a = SystemClock.uptimeMillis();
        if (u.O() == false) goto L39;
        ImageListView.n.a();
        r8.invoke();
        return;
    L39:
        u.W(new a(r8));
        return;
    L41:
        return;
    L31:
        if (p1.E(com.yy.base.env.l.l()) == false) goto L34;
        com.yy.base.logger.m.l("HomeV5.TrimMemory", "handleTrimMemory return by not in channel!", new Object[0]);
        return;
    L23:
        if (r5 <= 0) goto L29;
        if ((SystemClock.uptimeMillis() - this.a) >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L29;
        com.yy.base.logger.m.l("HomeV5.TrimMemory", "handleTrimMemory return by last handlein 30s!", new Object[0]);
    }
}
