package com.yy.hiyo.proto;

import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface d {

    public static final class a implements d {

        @NotNull
        public static final a a = null;

        static {
            a = new a();
        }

        private a() {
        }
    }

    public static final class b implements d {

        @NotNull
        public static final b a = null;

        static {
            a = new b();
        }

        private b() {
        }
    }

    @JvmInline
    public static final class c implements d {
        private final long a;

        private /* synthetic */ c(long r1) {
            this.a = r1;
        }

        public static final /* synthetic */ c a(long r1) {
            return new c(r1);
        }

        public static long b(long r0) {
            return r0;
        }

        public static /* synthetic */ long c(long r0, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L6;
            r0 = com.yy.hiyo.proto.callback.c.b();
        L6:
            return b(r0);
        }

        public static boolean d(long r4, Object r6) {
            if ((r6 instanceof c) == true) goto L6;
            return false;
        L6:
            if (r4 == ((c) r6).g()) goto L8;
            return false;
        L8:
            return true;
        }

        public static int e(long r0) {
            return androidx.privacysandbox.ads.adservices.adselection.b.a(r0);
        }

        public static String f(long r2) {
            return "ENABLE(ttl=" + r2 + ')';
        }

        public boolean equals(Object r3) {
            return d(this.a, r3);
        }

        public final /* synthetic */ long g() {
            return this.a;
        }

        public int hashCode() {
            return e(this.a);
        }

        public String toString() {
            return f(this.a);
        }
    }
}
