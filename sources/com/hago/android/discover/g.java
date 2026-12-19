package com.hago.android.discover;

import androidx.annotation.AnyThread;
import androidx.annotation.WorkerThread;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class g {

    @NotNull
    public static final g a = null;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;
    private static final int e = 0;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ List a;

        public a(List r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isEmpty() == true) goto L6;
            List<Long> r0 = g.a.a();
            ArrayList r1 = new ArrayList();
            r1.addAll(r0);
            r1.addAll(this.a);
            List r2 = r.Z(r1);
            String r3 = com.yy.base.utils.json.a.o(new DiscoverFilterUidData(System.currentTimeMillis(), r2));
            com.yy.base.utils.filestorage.b.l().D(true, r3, "discover_filter_uid.json");
            return;
        }
    }

    static {
        a = new g();
        int r0 = (int) (((double) (a1.f().m() - w0.d(30.0f))) / 1.48d);
        b = r0;
        c = (r0 * 175) / 220;
        d = (int) (((double) r0) * 0.24d);
        e = (int) (((double) r0) * 0.369d);
    }

    private g() {
    }

    @WorkerThread
    @NotNull
    public final List<Long> a() {
        DiscoverFilterUidData r0 = (DiscoverFilterUidData) com.yy.base.utils.json.a.j(com.yy.base.utils.filestorage.b.l().t(true, "discover_filter_uid.json"), DiscoverFilterUidData.class);
        if (r0 != null) goto L6;
    L9:
        return r.m();
    L6:
        if (s1.r(System.currentTimeMillis(), r0.getTimestamp()) == true) goto L10;
        com.yy.base.utils.filestorage.b.l().D(true, "", "discover_filter_uid.json");
        goto L9
    L10:
        return r0.getUidList();
    }

    public final int b() {
        return e;
    }

    public final int c() {
        return c;
    }

    public final int d() {
        return d;
    }

    public final int e() {
        return b;
    }

    @AnyThread
    public final void f(@NotNull List<Long> r5) {
        Intrinsics.checkNotNullParameter(r5, "uidList");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(r5), 0, r0.a());
    }
}
