package com.duowan.hiyo.dress.innner.service;

import android.os.SystemClock;
import com.yy.base.utils.s1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    @NotNull
    public static final a a = null;
    private static long b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a() {
            if (l.b() > 0) goto L9;
            if (s1.k() <= 0) goto L11;
            return s1.k();
        L11:
            return SystemClock.elapsedRealtime();
        L9:
            return l.b();
        }

        public final void b(long r1) {
            l.c(r1);
        }
    }

    static {
        a = new a(null);
    }

    public static final /* synthetic */ void a(l r0) {
        throw null;
    }

    public static final /* synthetic */ long b() {
        return b;
    }

    public static final /* synthetic */ void c(long r0) {
        b = r0;
    }
}
