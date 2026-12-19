package com.yy.hiyo.matchlist;

import com.yy.base.utils.d1;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MaskMatchService implements com.yy.hiyo.matchlistbase.a, com.yy.framework.core.t {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final CopyOnWriteArrayList<com.yy.hiyo.matchlistbase.callback.a> b;

    @NotNull
    private final Object c;

    @NotNull
    private final Map<Long, Integer> d;

    @NotNull
    private final a f;

    @SourceDebugExtension
    public static final class a implements com.yy.hiyo.matchlistbase.ac.a {
        final /* synthetic */ MaskMatchService a;

        a(MaskMatchService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.matchlistbase.ac.a
        public void a(boolean r12) {
            Object r0 = MaskMatchService.c(this.a);
            MaskMatchService r1 = this.a;
            monitor-enter(r0);
            Iterator r2 = MaskMatchService.d(r1).iterator();     // Catch: Throwable -> L29
        L6:
            if (r2.hasNext() == false) goto L26;
            com.yy.hiyo.matchlistbase.callback.a r3 = (com.yy.hiyo.matchlistbase.callback.a) r2.next();     // Catch: Throwable -> L29
            boolean r4 = true;
            if (r12 == false) goto L9;
            if (MaskMatchService.b(r1).get(Long.valueOf(r3.getUid())) == null) goto L21;
            Object r6 = MaskMatchService.b(r1).get(Long.valueOf(r3.getUid()));     // Catch: Throwable -> L29
            Intrinsics.e(r6);     // Catch: Throwable -> L29
            if (((Number) r6).intValue() > 0) goto L21;
            Object r13 = MaskMatchService.b(r1).get(Long.valueOf(r3.getUid()));     // Catch: Throwable -> L29
            Intrinsics.e(r13);     // Catch: Throwable -> L29
            if (((Number) r13).intValue() <= 0) goto L18;
            r4 = false;
        L18:
            Object r14 = MaskMatchService.b(r1).get(Long.valueOf(r3.getUid()));     // Catch: Throwable -> L29
            Intrinsics.e(r14);     // Catch: Throwable -> L29
            r3.a(r4, ((Number) r14).intValue());     // Catch: Throwable -> L29
            monitor-exit(r0);
            return;
        L21:
            int r7 = d1.l("key_mask_open_num" + com.yy.appbase.account.b.n() + r3.getUid(), 0);     // Catch: Throwable -> L29
            MaskMatchService.b(r1).put(Long.valueOf(r3.getUid()), Integer.valueOf(r7));     // Catch: Throwable -> L29
            if (r7 <= 0) goto L25;
            r4 = false;
        L25:
            r3.a(r4, r7);     // Catch: Throwable -> L29
            goto L6
        L9:
            r3.a(true, 0);     // Catch: Throwable -> L29
            r1.e(r3.getUid());     // Catch: Throwable -> L29
            goto L6
        L26:
            MaskMatchService.d(r1).clear();     // Catch: Throwable -> L29
            Unit r15 = Unit.a;     // Catch: Throwable -> L29
            monitor-exit(r0);
            return;
        L29:
            th = move-exception;
            throw th;
        }
    }

    public MaskMatchService() {
        this.a = kotlin.k.b(MaskMatchService$mMatchService$2.INSTANCE);
        this.b = new CopyOnWriteArrayList();
        this.c = new Object();
        this.d = new LinkedHashMap();
        z.i().p(com.yy.framework.core.e.r, this);
        this.f = new a(this);
    }

    public static final /* synthetic */ Map b(MaskMatchService r0) {
        return r0.d;
    }

    public static final /* synthetic */ Object c(MaskMatchService r0) {
        return r0.c;
    }

    private final void clear() {
        this.d.clear();
    }

    public static final /* synthetic */ CopyOnWriteArrayList d(MaskMatchService r0) {
        return r0.b;
    }

    @Override // com.yy.hiyo.matchlistbase.a
    public void QA(long r7) {
        int r0 = d1.l("key_mask_open_num_common" + com.yy.appbase.account.b.n(), 1);
        this.d.put(Long.valueOf(r7), Integer.valueOf(r0));
        d1.w("key_mask_open_num" + com.yy.appbase.account.b.n() + r7, r0);
        StringBuilder r8 = new StringBuilder();
        r8.append("key_mask_open_num_common");
        r8.append(com.yy.appbase.account.b.n());
        d1.w(r8.toString(), r0 + 1);
    }

    public void e(long r6) {
        this.d.put(Long.valueOf(r6), 0);
        d1.w("key_mask_open_num" + com.yy.appbase.account.b.n() + r6, 0);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r2) {
        if (r2 == null) goto L4;
        Integer r3 = Integer.valueOf(r2.a);
    L5:
        int r0 = com.yy.framework.core.e.r;
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.intValue() != r0) goto L12;
        clear();
        return;
    L12:
        return;
    L4:
        r3 = null;
        goto L5
    }
}
