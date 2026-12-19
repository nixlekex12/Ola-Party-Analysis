package com.yy.appbase.unifyconfig.config.opt.thread;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.threadpool.ThreadPoolConfig;
import com.yy.base.taskexecutor.threadpool.ThreadPoolConfigs;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private ThreadPoolConfigs a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public b() {
        this.a = new ThreadPoolConfigs();
    }

    public static /* synthetic */ void a(b r0, String r1) {
        b(r0, r1);
    }

    private static final void b(b r4, String r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        int r2 = d1.l("key_thread_pool_config_ver", 0);
        int r3 = r4.a.ver;
        if (r2 >= r3) goto L10;
        d1.w("key_thread_pool_config_ver", r3);
        List<ThreadPoolConfig> r6 = r4.a.executors;
        Intrinsics.checkNotNullExpressionValue(r6, "data.executors");
        if ((!r6.isEmpty()) == false) goto L7;
        d1.u("key_need_refresh_thread_pool_config", true);
    L8:
        com.yy.base.utils.filestorage.b.l().D(true, r5, "ThreadPoolConfig");
        d1.u("ThreadPoolConfigValid", true);
        m.l("ThreadPoolConfig", "ThreadPoolConfig saveToFile success", new Object[0]);
        return;
    L7:
        d1.u("key_need_refresh_thread_pool_config", false);
        goto L8
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.THREAD_POOL_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable final String r7) {
        if (r7 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L21;
        Object r4 = com.yy.base.utils.json.a.j(r7, ThreadPoolConfigs.class);     // Catch: Exception -> L16
        Intrinsics.checkNotNullExpressionValue(r4, "parseJsonObject(configs,…dPoolConfigs::class.java)");     // Catch: Exception -> L16
        ThreadPoolConfigs r5 = (ThreadPoolConfigs) r4;     // Catch: Exception -> L16
        this.a = r5;     // Catch: Exception -> L16
        d1.u("key_thread_pool_opt", r5.enableOpt);     // Catch: Exception -> L16
        d1.x("key_thread_load_monitor_loop_interval", this.a.loopInterval);     // Catch: Exception -> L16
        d1.u("key_report_thread_pool_load_when_normal", this.a.reportDetailWhenNormal);     // Catch: Exception -> L16
        d1.u("key_thread_pool_monitor", this.a.enableMonitor1);     // Catch: Exception -> L16
        d1.w("key_thread_pool_monitor_sample_rate", this.a.monitorSamplingRate);     // Catch: Exception -> L16
        if (g.e() == false) goto L13;
        m.l("ThreadPoolConfig", "ThreadPoolConfig " + r7, new Object[0]);     // Catch: Exception -> L16
    L14:
        u.A().execute(new com.yy.appbase.unifyconfig.config.opt.thread.a(this, r7));     // Catch: Exception -> L16
        return;
    L13:
        m.l("ThreadPoolConfig", "ThreadPoolConfig:%d", new Object[]{Integer.valueOf(r7.length())});     // Catch: Exception -> L16
    L16:
        e = move-exception;
        m.d("ThreadPoolConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L21:
        return;
    L5:
        if (h.C(r7) == true) goto L8;
        r3 = false;
        goto L9
    }
}
