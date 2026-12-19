package com.duowan.hiyo.dress.utils;

import android.os.SystemClock;
import com.live.party.R;
import com.yy.base.taskexecutor.i;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class CountDownTimerSet {

    @NotNull
    public static final CountDownTimerSet a = null;

    @Nullable
    private static i b;
    private static boolean c;

    @NotNull
    private static final j d = null;

    private static final class CountDownTimerImp implements c {
        private final long a;

        @NotNull
        private final b b;
        private int c;

        @Nullable
        private Long d;

        public CountDownTimerImp(long r2, @NotNull b r4) {
            Intrinsics.checkNotNullParameter(r4, "listener");
            this.a = r2;
            this.b = r4;
            this.c = 1;
        }

        public static final /* synthetic */ b b(CountDownTimerImp r0) {
            return r0.b;
        }

        @Override // com.duowan.hiyo.dress.utils.c
        public void a() {
            this.c = 1;
            CountDownTimerSet.b(CountDownTimerSet.a);
        }

        public final int c() {
            return this.c;
        }

        public final void d(long r4) {
            final long r0 = (this.a - r4) / ((long) 1000);
            Long r5 = this.d;
            if (r5 != null) goto L6;
        L7:
            this.d = Long.valueOf(r0);
            k.w(this, new CountDownTimerSet$CountDownTimerImp$onCountDown$1(this, r0));
        L9:
            if (r0 > 0) goto L12;
            stop();
            return;
        L12:
            return;
        L6:
            if (r5.longValue() == r0) goto L9;
            goto L7
        }

        @Override // com.duowan.hiyo.dress.utils.c
        public void pause() {
            this.c = 2;
        }

        @Override // com.duowan.hiyo.dress.utils.c
        public void stop() {
            this.c = 3;
            CountDownTimerSet.a.j(this);
        }
    }

    static {
        a = new CountDownTimerSet();
        d = kotlin.k.b(CountDownTimerSet$listenerList$2.INSTANCE);
    }

    private CountDownTimerSet() {
    }

    public static /* synthetic */ void a() {
        d();
    }

    public static final /* synthetic */ void b(CountDownTimerSet r0) {
        r0.i();
    }

    private final i c() {
        if (b != null) goto L5;
        b = u.j(new a(), 1000, false);
    L5:
        i r0 = b;
        Intrinsics.e(r0);
        return r0;
    }

    private static final void d() {
        a.g();
    }

    private final CopyOnWriteArrayList<WeakReference<CountDownTimerImp>> f() {
        return (CopyOnWriteArrayList) d.getValue();
    }

    private final void g() {
        if (f().isEmpty() == false) goto L9;
        i r0 = b;
        if (r0 == null) goto L7;
        r0.stop();
    L7:
        b = null;
        return;
    L9:
        r.H(f(), CountDownTimerSet$onCountDown$1.INSTANCE);
        int r1 = 0;
        Iterator<T> r2 = f().iterator();
    L11:
        if (r2.hasNext() == false) goto L17;
        CountDownTimerImp r3 = (CountDownTimerImp) ((WeakReference) r2.next()).get();
        if (r3 == null) goto L11;
        if (r3.c() != 1) goto L11;
        r1 = r1 + 1;
        r3.d(SystemClock.elapsedRealtime());
        goto L11
    L17:
        if (r1 != 0) goto L27;
        k();
        return;
    }

    private final void i() {
        if (c == true) goto L5;
    L6:
        c().start();
        c = true;
        return;
    L5:
        if (b == null) goto L6;
    }

    private final void k() {
        c = false;
        i r0 = b;
        if (r0 == null) goto L6;
        r0.stop();
    L6:
        if (f().isEmpty() == false) goto L9;
        b = null;
        return;
    }

    @NotNull
    public final String e(long r6) {
        long r0 = s1.f.a(r6);
        if (r0 <= 0) goto L5;
        String r7 = x0.l(R.string.dress_product_limit_time_day_label, new Object[]{Long.valueOf(r0)});
        String r8 = "{\n            ResourceUt…        \"$days\"\n        }";
    L6:
        Intrinsics.checkNotNullExpressionValue(r7, r8);
        return r7;
    L5:
        r7 = s1.d(r6);
        r8 = "{\n            TimeUtils.…(remainSeconds)\n        }";
        goto L6
    }

    @NotNull
    public final c h(long r5, @NotNull b r7) {
        Intrinsics.checkNotNullParameter(r7, "listener");
        CountDownTimerImp r6 = new CountDownTimerImp(SystemClock.elapsedRealtime() + (r5 * ((long) 1000)), r7);
        f().add(new WeakReference(r6));
        r6.d(SystemClock.elapsedRealtime());
        i();
        return r6;
    }

    public final void j(@NotNull final c r3) {
        Intrinsics.checkNotNullParameter(r3, "timer");
        r.H(f(), new CountDownTimerSet$stopCountDown$1(r3));
        if (f().isEmpty() == false) goto L6;
        k();
        return;
    }
}
