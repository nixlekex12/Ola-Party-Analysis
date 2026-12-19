package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class m<A, B> {
    private final com.bumptech.glide.util.h<b<A>, B> a;

    class a extends com.bumptech.glide.util.h<b<A>, B> {
        final /* synthetic */ m e;

        a(m r1, long r2) {
            this.e = r1;
            super(r2);
        }

        @Override // com.bumptech.glide.util.h
        protected /* bridge */ /* synthetic */ void l(@NonNull Object r1, @Nullable Object r2) {
            p((b) r1, r2);
        }

        protected void p(@NonNull b<A> r1, @Nullable B r2) {
            r1.c();
        }
    }

    @VisibleForTesting
    static final class b<A> {
        private static final Queue<b<?>> d = null;
        private int a;
        private int b;
        private A c;

        static {
            d = com.bumptech.glide.util.m.g(0);
        }

        private b() {
        }

        static <A> b<A> a(A r2, int r3, int r4) {
            Queue<b<?>> r0 = d;
            monitor-enter(r0);
            b<A> r1 = (b) r0.poll();     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            if (r1 != null) goto L8;
            r1 = new b();
        L8:
            r1.b(r2, r3, r4);
            return r1;
        L10:
            th = move-exception;
            throw th;
        }

        private void b(A r1, int r2, int r3) {
            this.c = r1;
            this.b = r2;
            this.a = r3;
        }

        public void c() {
            Queue<b<?>> r0 = d;
            monitor-enter(r0);
            r0.offer(this);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof b) == false) goto L12;
            b r5 = (b) r4;
            if (this.b == r5.b) goto L7;
            return false;
        L7:
            if (this.a == r5.a) goto L9;
            return false;
        L9:
            if (this.c.equals(r5.c) == false) goto L15;
            return true;
        L15:
            return false;
        L12:
            return false;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.c.hashCode();
        }
    }

    public m(long r2) {
        this.a = new a(this, r2);
    }

    @Nullable
    public B a(A r1, int r2, int r3) {
        b<A> r4 = b.a(r1, r2, r3);
        B r5 = this.a.h(r4);
        r4.c();
        return r5;
    }

    public void b(A r1, int r2, int r3, B r4) {
        b<A> r5 = b.a(r1, r2, r3);
        this.a.m(r5, r4);
    }
}
