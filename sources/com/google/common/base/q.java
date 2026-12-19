package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class q {
    private final u a;
    private boolean b;
    private long c;
    private long d;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[TimeUnit.values().length];
            a = r0;
            r0[TimeUnit.NANOSECONDS.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            a[TimeUnit.MICROSECONDS.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            a[TimeUnit.MILLISECONDS.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            a[TimeUnit.SECONDS.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            a[TimeUnit.MINUTES.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            a[TimeUnit.HOURS.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            a[TimeUnit.DAYS.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    q() {
        this.a = u.b();
    }

    private static String a(TimeUnit r1) {
        switch(a.a[r1.ordinal()]) {
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        return "d";
    L8:
        return "h";
    L10:
        return "min";
    L12:
        return "s";
    L14:
        return "ms";
    L16:
        return "μs";
    L18:
        return "ns";
    L5:
        throw new AssertionError();
    }

    private static TimeUnit b(long r7) {
        TimeUnit r0 = TimeUnit.DAYS;
        TimeUnit r1 = TimeUnit.NANOSECONDS;
        if (r0.convert(r7, r1) <= 0) goto L5;
        return r0;
    L5:
        TimeUnit r2 = TimeUnit.HOURS;
        if (r2.convert(r7, r1) <= 0) goto L8;
        return r2;
    L8:
        TimeUnit r3 = TimeUnit.MINUTES;
        if (r3.convert(r7, r1) <= 0) goto L11;
        return r3;
    L11:
        TimeUnit r4 = TimeUnit.SECONDS;
        if (r4.convert(r7, r1) <= 0) goto L14;
        return r4;
    L14:
        TimeUnit r5 = TimeUnit.MILLISECONDS;
        if (r5.convert(r7, r1) <= 0) goto L17;
        return r5;
    L17:
        TimeUnit r6 = TimeUnit.MICROSECONDS;
        if (r6.convert(r7, r1) <= 0) goto L20;
        return r6;
    L20:
        return r1;
    }

    public static q c() {
        return new q().g();
    }

    public static q d() {
        return new q();
    }

    private long f() {
        if (this.b == false) goto L6;
        return (this.a.a() - this.d) + this.c;
    L6:
        return this.c;
    }

    public long e(TimeUnit r4) {
        return r4.convert(f(), TimeUnit.NANOSECONDS);
    }

    @CanIgnoreReturnValue
    public q g() {
        o.w(!this.b, "This stopwatch is already running.");
        this.b = true;
        this.d = this.a.a();
        return this;
    }

    @CanIgnoreReturnValue
    public q h() {
        long r0 = this.a.a();
        o.w(this.b, "This stopwatch is already stopped.");
        this.b = false;
        this.c += r0 - this.d;
        return this;
    }

    public String toString() {
        long r0 = f();
        TimeUnit r2 = b(r0);
        String r1 = n.c(r0 / TimeUnit.NANOSECONDS.convert(1, r2));
        String r3 = a(r2);
        StringBuilder r4 = new StringBuilder((String.valueOf(r1).length() + 1) + String.valueOf(r3).length());
        r4.append(r1);
        r4.append(" ");
        r4.append(r3);
        return r4.toString();
    }
}
