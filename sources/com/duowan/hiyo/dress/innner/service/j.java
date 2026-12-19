package com.duowan.hiyo.dress.innner.service;

import androidx.annotation.WorkerThread;
import com.yy.base.taskexecutor.u;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.GetTabsRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class j {
    private long a;

    @NotNull
    private final Map<Integer, k> b;

    public j(long r1) {
        this.a = r1;
        this.b = new LinkedHashMap();
    }

    @WorkerThread
    @NotNull
    public final GetTabsRes a(int r6) {
        if (u.O() == true) goto L5;
    L9:
        Map<Integer, k> r0 = this.b;
        Integer r1 = Integer.valueOf(r6);
        k r2 = r0.get(r1);
        if (r2 != null) goto L13;
        r2 = new k(this.a, r6);
        r0.put(r1, r2);
    L13:
        return r2.e();
    L5:
        if (com.yy.base.utils.g.e() == true) goto L8;
        com.yy.base.logger.m.d("FTDressTabsCache", "getTabRes 不能在 UI 线程中调用", new Object[0]);
        goto L9
    L8:
        throw new IllegalStateException("getTabRes 不能在 UI 线程中调用");
    }

    public final void b(long r3) {
        Iterator<T> r0 = this.b.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((k) r0.next()).h(r3);
        goto L4
    }

    public final void c(int r6, @NotNull GetTabsRes r7) {
        Intrinsics.checkNotNullParameter(r7, "res");
        Map<Integer, k> r0 = this.b;
        Integer r1 = Integer.valueOf(r6);
        k r2 = r0.get(r1);
        if (r2 != null) goto L5;
        r2 = new k(this.a, r6);
        r0.put(r1, r2);
    L5:
        r2.i(r7);
    }
}
