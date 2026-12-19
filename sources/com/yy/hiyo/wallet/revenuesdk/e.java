package com.yy.hiyo.wallet.revenuesdk;

import android.os.SystemClock;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.u;
import com.yy.yylite.commonbase.hiido.i;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final Map<String, a> b = null;

    private static final class a {

        @NotNull
        private String a;
        private int b;

        @Nullable
        private String c;
        private long d;

        @NotNull
        private Runnable e;

        public a(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "seq");
            this.a = r3;
            this.b = r4;
            this.d = SystemClock.uptimeMillis();
            Runnable r5 = new d(this);
            this.e = r5;
            u.r(r5, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        }

        public static /* synthetic */ void a(a r0) {
            e(r0);
        }

        private static final void e(a r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            r2.c = "timeout with 30s";
            e.a().remove(r2.a);
            e.c(r2.a, -10001, r2.c);
        }

        public final long b() {
            return SystemClock.uptimeMillis() - this.d;
        }

        public final int c() {
            return this.b;
        }

        public final void d() {
            u.Z(this.e);
        }
    }

    static {
        a = new e();
        b = new ConcurrentHashMap();
    }

    private e() {
    }

    public static final /* synthetic */ Map a() {
        return b;
    }

    @JvmStatic
    public static final void b(@NotNull String r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "seq");
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        a r0 = new a(r1, r2);
        b.put(r1, r0);
    }

    @JvmStatic
    public static final void c(@NotNull String r3, int r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r3, "seq");
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        a r6 = b.remove(r3);
        if (r6 == null) goto L12;
        r6.d();
        LinkedHashMap r0 = new LinkedHashMap();
        if (r5 == null) goto L10;
        String r7 = (String) r0.put("reason", r5);
    L10:
        i.J("revenuesdk/cmd/" + r6.c(), r6.b(), String.valueOf(r4), r0);
        return;
    }

    @JvmStatic
    public static final void d(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "seq");
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        a r4 = b.remove(r3);
        if (r4 == null) goto L9;
        r4.d();
        i.I("revenuesdk/cmd/" + r4.c(), r4.b(), "0");
        return;
    }
}
