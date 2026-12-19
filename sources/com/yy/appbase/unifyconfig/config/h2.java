package com.yy.appbase.unifyconfig.config;

import androidx.annotation.WorkerThread;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class h2 extends a {

    @NotNull
    private final Map<String, List<com.yy.appbase.util.p<Long>>> a;

    public h2() {
        this.a = new LinkedHashMap();
    }

    public static /* synthetic */ int a(RangeJsonData r0, RangeJsonData r1) {
        return b(r0, r1);
    }

    private static final int b(RangeJsonData r2, RangeJsonData r3) {
        return Intrinsics.i(r2.getFrom(), r3.getFrom());
    }

    @WorkerThread
    public final synchronized long c(@NotNull String r12) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r12, "region");     // Catch: Throwable -> L24
        List<com.yy.appbase.util.p<Long>> r13 = this.a.get(r12);     // Catch: Throwable -> L24
        long r0 = -1;
        if (r13 == null) goto L22;
        ArrayList r2 = new ArrayList(kotlin.collections.r.w(r13, 10));     // Catch: Throwable -> L24
        Iterator<T> r3 = r13.iterator();     // Catch: Throwable -> L24
    L7:
        if (r3.hasNext() == false) goto L9;
        com.yy.appbase.util.p r4 = (com.yy.appbase.util.p) r3.next();     // Catch: Throwable -> L24
        long r7 = ((Number) r4.d()).longValue();     // Catch: Throwable -> L24
        Object r5 = r4.c();     // Catch: Throwable -> L24
        Intrinsics.checkNotNullExpressionValue(r5, "it.lower");     // Catch: Throwable -> L24
        r2.add(Long.valueOf((r7 - ((Number) r5).longValue()) + 1));     // Catch: Throwable -> L24
        goto L7
    L9:
        long r6 = kotlin.collections.r.M0(r2);     // Catch: Throwable -> L24
        if (r6 != 0) goto L14;
        monitor-exit(this);
        return -1;
    L14:
        long r8 = Random.Default.nextLong(r6);     // Catch: Throwable -> L24
        Iterator<com.yy.appbase.util.p<Long>> r14 = r13.iterator();     // Catch: Throwable -> L24
    L16:
        if (r14.hasNext() == false) goto L22;
        com.yy.appbase.util.p<Long> r9 = r14.next();     // Catch: Throwable -> L24
        long r10 = ((Number) r9.d()).longValue();     // Catch: Throwable -> L24
        Object r11 = r9.c();     // Catch: Throwable -> L24
        Intrinsics.checkNotNullExpressionValue(r11, "range.lower");     // Catch: Throwable -> L24
        long r15 = (r10 - ((Number) r11).longValue()) + 1;     // Catch: Throwable -> L24
        if (r8 < r15) goto L19;
        r8 = r8 - r15;
        goto L16
    L19:
        r0 = ((Number) r9.c()).longValue() + r8;
    L22:
        monitor-exit(this);
        return r0;
    L24:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_ZOMBIE_ACCOUNT;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r13) {
        if (r13 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return;
    L11:
        List r14 = com.yy.base.utils.json.a.i(r13, ChannelZombieJsonData.class);
        if (r14 == null) goto L56;
        Iterator r15 = r14.iterator();
    L15:
        if (r15.hasNext() == false) goto L79;
        ChannelZombieJsonData r3 = (ChannelZombieJsonData) r15.next();
        ArrayList r4 = new ArrayList();
        if ((!r3.getAccountRange().isEmpty()) == false) goto L32;
        Iterator r5 = kotlin.collections.r.J0(r3.getAccountRange(), new g2()).iterator();
    L20:
        if (r5.hasNext() == false) goto L32;
        RangeJsonData r6 = (RangeJsonData) r5.next();
        if (r6.getFrom() > r6.getTo()) goto L23;
        if (r4.isEmpty() == true) goto L26;
        com.yy.appbase.util.p r7 = (com.yy.appbase.util.p) kotlin.collections.r.t0(r4);
        Object r8 = r7.d();
        Intrinsics.checkNotNullExpressionValue(r8, "lastRange.upper");
        if (((Number) r8).longValue() < r6.getFrom()) goto L31;
        r4.remove(kotlin.collections.r.o(r4));
        Comparable r9 = r7.c();
        Object r10 = r7.d();
        Intrinsics.checkNotNullExpressionValue(r10, "lastRange.upper");
        r4.add(new com.yy.appbase.util.p(r9, Long.valueOf(Math.max(((Number) r10).longValue(), r6.getTo()))));
        goto L20
    L31:
        com.yy.appbase.util.p r11 = new com.yy.appbase.util.p(Long.valueOf(r6.getFrom()), Long.valueOf(r6.getTo()));
    L27:
        r4.add(r11);
        goto L20
    L26:
        r11 = new com.yy.appbase.util.p(Long.valueOf(r6.getFrom()), Long.valueOf(r6.getTo()));
        goto L27
    L23:
        com.yy.base.logger.m.l("ChannelZombieAccountCon", "invalid config", new Object[0]);
    L32:
        ArrayList r12 = new ArrayList();
        Iterator<Long> r16 = r3.getAccount().iterator();
    L34:
        if (r16.hasNext() == false) goto L44;
        long r17 = r16.next().longValue();
        Iterator r18 = r4.iterator();
    L37:
        if (r18.hasNext() == false) goto L41;
        if (((com.yy.appbase.util.p) r18.next()).a(Long.valueOf(r17)) == false) goto L37;
        boolean r19 = true;
    L42:
        if (r19 == true) goto L34;
        r12.add(Long.valueOf(r17));
        goto L34
    L41:
        r19 = false;
        goto L42
    L44:
        Iterator r20 = r12.iterator();
    L46:
        if (r20.hasNext() == false) goto L48;
        long r21 = ((Number) r20.next()).longValue();
        r4.add(new com.yy.appbase.util.p(Long.valueOf(r21), Long.valueOf(r21)));
        goto L46
    L48:
        com.yy.base.logger.m.l("ChannelZombieAccountCon", "region:" + r3.getRegion() + " range:" + r4, new Object[0]);
        monitor-enter(this);
        this.a.put(r3.getRegion(), r4);     // Catch: Throwable -> L53
        Unit r22 = Unit.a;     // Catch: Throwable -> L53
        monitor-exit(this);
    L53:
        th = move-exception;
        throw th;
    L79:
        return;
    L56:
        return;
    L5:
        if (kotlin.text.h.C(r13) == true) goto L8;
        r2 = false;
        goto L9
    }
}
