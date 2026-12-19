package com.inmobi.media;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class n4 {

    @NotNull
    public static final n4 a = null;
    public static final int b = 0;

    @NotNull
    public static final kotlin.j c = null;

    @NotNull
    public static final kotlin.j d = null;

    @NotNull
    public static final kotlin.j e = null;

    public static final class a extends Lambda implements Function0<ScheduledThreadPoolExecutor> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public ScheduledThreadPoolExecutor invoke() {
            n4 r1 = n4.a;
            return new com.yy.base.taskexecutor.hook.c(2, new q5("ExecutorProvider.high"), "\u200bcom.inmobi.media.n4$a", "com.inmobi.media.n4$a#invoke");
        }
    }

    public static final class b extends Lambda implements Function0<u7> {
        public static final b a = null;

        static {
            a = new b();
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public u7 invoke() {
            return new u7();
        }
    }

    public static final class c extends Lambda implements Function0<ScheduledThreadPoolExecutor> {
        public static final c a = null;

        static {
            a = new c();
        }

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public ScheduledThreadPoolExecutor invoke() {
            return new com.yy.base.taskexecutor.hook.c(n4.b, new q5("ExecutorProvider.normal"), "\u200bcom.inmobi.media.n4$c", "com.inmobi.media.n4$c#invoke");
        }
    }

    static {
        a = new n4();
        b = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        c = kotlin.k.b(c.a);
        d = kotlin.k.b(a.a);
        e = kotlin.k.b(b.a);
    }

    public n4() {
    }

    @NotNull
    public final u7 a() {
        return (u7) e.getValue();
    }

    @NotNull
    public final ScheduledThreadPoolExecutor b() {
        return (ScheduledThreadPoolExecutor) c.getValue();
    }
}
