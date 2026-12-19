package com.snapchat.kit.sdk.a;

import androidx.annotation.NonNull;
import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.OpMetricFactory;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private final dagger.a<MetricQueue<OpMetric>> a;
    private final Map<EnumC0609a, Long> b;

    /* JADX INFO: renamed from: com.snapchat.kit.sdk.a.a$a, reason: collision with other inner class name */
    public static final enum EnumC0609a extends Enum<EnumC0609a> {
        public static final EnumC0609a a = null;
        public static final EnumC0609a b = null;
        public static final EnumC0609a c = null;
        private static final /* synthetic */ EnumC0609a[] d = null;

        static {
            EnumC0609a r0 = new EnumC0609a("REVOKE", 0);
            a = r0;
            EnumC0609a r1 = new EnumC0609a("REFRESH", 1);
            b = r1;
            EnumC0609a r3 = new EnumC0609a("GRANT", 2);
            c = r3;
            d = new EnumC0609a[]{r0, r1, r3};
        }

        private EnumC0609a(String r1, int r2) {
            super(r1, r2);
        }

        public static EnumC0609a valueOf(String r1) {
            return (EnumC0609a) Enum.valueOf(EnumC0609a.class, r1);
        }

        public static EnumC0609a[] values() {
            return (EnumC0609a[]) d.clone();
        }
    }

    public a(dagger.a<MetricQueue<OpMetric>> r1) {
        this.a = r1;
        this.b = new ConcurrentHashMap();
    }

    private String b(EnumC0609a r2) {
        return b(r2.toString().toLowerCase() + "TokenLatency");
    }

    private static String b(String r3) {
        return String.format("%s:login:%s", new Object[]{"1.6.1".replace('.', '_'), r3});
    }

    private static String c(EnumC0609a r1) {
        return b(r1.toString().toLowerCase() + "TokenFailure");
    }

    private static String d(EnumC0609a r1) {
        return b(r1.toString().toLowerCase() + "TokenRequest");
    }

    public synchronized void a(@NonNull EnumC0609a r5) {
        monitor-enter(this);
        this.a.get().push(OpMetricFactory.createCount(d(r5), 1));     // Catch: Throwable -> L6
        this.b.put(r5, Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void a(EnumC0609a r6, boolean r7) {
        monitor-enter(this);
        MetricQueue<OpMetric> r0 = this.a.get();     // Catch: Throwable -> L13
        if (r7 == false) goto L9;
        Long r8 = this.b.remove(r6);     // Catch: Throwable -> L13
        if (r8 == null) goto L11;
        OpMetric r9 = OpMetricFactory.createTimer(b(r6), System.currentTimeMillis() - r8.longValue());     // Catch: Throwable -> L13
    L8:
        r0.push(r9);     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return;
    L9:
        r9 = OpMetricFactory.createCount(c(r6), 1);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    public synchronized void a(@NonNull String r4) {
        monitor-enter(this);
        this.a.get().push(OpMetricFactory.createCount(b(r4), 1));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
