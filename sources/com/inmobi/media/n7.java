package com.inmobi.media;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class n7 implements n5.a {

    @NotNull
    public final String a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;

    @NotNull
    public final WeakReference<Context> f;

    @NotNull
    public final AtomicBoolean g;

    public n7(@NotNull Context r2, @NotNull String r3, long r4, long r6, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        this.a = r3;
        this.b = r4;
        this.c = r6;
        this.d = r8;
        this.e = r9;
        this.f = new WeakReference(r2);
        this.g = new AtomicBoolean(false);
        b();
    }

    public static final void a(n7 r11, Context r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Intrinsics.checkNotNullParameter(r12, "$context");
        if (r11.g.get() == false) goto L5;
        return;
    L5:
        Intrinsics.checkNotNullParameter(r12, "context");
        if (r11.g.get() == true) goto L9;
        nc r0 = nc.a;
        int r1 = u1.b(r0.e(), null, null, null, null, null, null, 63, null);
        h7 r2 = r0.e();
        r2.getClass();
        s7.a(u1.a(r2, "hasLoggerFinished=1", null, null, null, null, Integer.valueOf(r1), 30, null), new m7(r11, r12));
    L9:
        r7.a.a(nc.a.e(), Calendar.getInstance().getTimeInMillis() - r11.c, r11.e);
    }

    public static final void a(n7 r1, Context r2, String r3, g7 r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$context");
        Intrinsics.checkNotNullParameter(r3, "$url");
        Intrinsics.checkNotNullParameter(r4, "$updatedData");
        r1.a(r2, r3, r4);
    }

    @Override // com.inmobi.media.n5.a
    public void a() {
        b();
    }

    @WorkerThread
    public final void a(final Context r20, final String r21, g7 r22) {
        if (this.g.get() == false) goto L5;
        return;
    L5:
        boolean r7 = false;
        if (r22.d != 0) goto L8;
    L11:
        boolean r3 = true;
    L12:
        if (r3 == false) goto L49;
        fa r4 = new o7(r21, r22).b();
        List r5 = null;
        if (r4.d() == false) goto L29;
        int r13 = r22.c + 1;
        if (r13 >= this.d) goto L18;
        boolean r6 = true;
    L19:
        if (r6 == false) goto L29;
        ca r8 = r4.c;
        if (r8 != null) goto L23;
        g4 r9 = null;
    L25:
        if (r9 == g4.u) goto L27;
        r7 = true;
    L27:
        if (r7 == false) goto L29;
        final g7 r10 = new g7(r22.a, r22.b, r13, System.currentTimeMillis(), false, 0, 48);
        nc.a.e().b2(r10);
        r7.a r2 = r7.a;
        long r11 = this.b;
        Runnable r12 = new vi(this, r20, r21, r10);
        Intrinsics.checkNotNullParameter(r12, "runnable");
        r7.b.schedule(r12, r11, TimeUnit.MILLISECONDS);
        return;
    L23:
        r9 = r8.a;
        goto L25
    L18:
        r6 = false;
    L29:
        s7.a(r22.a);
        nc.a.e().a(r22);
        Context r1 = this.f.get();
        if (r1 == null) goto L56;
        r7.a r14 = r7.a;
        Intrinsics.checkNotNullParameter(r1, "context");
        String r15 = r1.getFilesDir() + "/logging";
        Intrinsics.checkNotNullParameter(r15, "directoryPath");
        File r16 = new File(r15);
        if (r16.exists() == true) goto L35;
    L42:
        r5 = kotlin.collections.r.m();
    L43:
        Iterator r17 = r5.iterator();
    L45:
        if (r17.hasNext() == false) goto L57;
        String r18 = (String) r17.next();
        h7 r19 = nc.a.e();
        r19.getClass();
        Intrinsics.checkNotNullParameter(r18, "fileName");
        if ((!u1.a(r19, "filename=\"" + r18 + '\"', null, null, null, null, null, 62, null).isEmpty()) == true) goto L45;
        s7.a(r18);
        goto L45
    L57:
        return;
    L35:
        if (r16.isDirectory() == false) goto L42;
        String[] r23 = r16.list();
        if (r23 == null) goto L41;
        r5 = kotlin.collections.j.h0(r23);
    L41:
        if (r5 != null) goto L43;
    L56:
        return;
    L49:
        return;
    L8:
        if ((System.currentTimeMillis() - r22.d) >= this.b) goto L11;
        r3 = false;
        goto L12
    }

    public final void b() {
        final Context r0 = this.f.get();
        if (r0 == null) goto L7;
        r7.a.a(new ui(this, r0));
        return;
    }
}
