package com.yy.hiyo.im.view;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface d {

    public static final class a {

        @NotNull
        public static final C1977a j = null;

        @JvmField
        public boolean a;

        @JvmField
        public boolean b;

        @JvmField
        public boolean c;

        @JvmField
        public boolean d;

        @JvmField
        public boolean e;

        @JvmField
        public boolean f;

        @JvmField
        public boolean g;

        @JvmField
        public boolean h;

        @JvmField
        public int i;

        /* JADX INFO: renamed from: com.yy.hiyo.im.view.d$a$a, reason: collision with other inner class name */
        public static final class C1977a {
            private C1977a() {
            }

            public /* synthetic */ C1977a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            j = new C1977a(null);
        }

        public a(int r1) {
            this.i = r1;
        }

        public /* synthetic */ a(int r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = 0;
        L5:
            this(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final int a() {
            ?? r0 = this.d;
            int r1 = r0;
            if (this.a == false) goto L5;
            r1 = r0 + 1;
        L5:
            int r2 = r1;
            if (this.b == false) goto L8;
            r2 = r1 + 1;
        L8:
            int r3 = r2;
            if (this.c == false) goto L11;
            r3 = r2 + 1;
        L11:
            int r4 = r3;
            if (this.e == false) goto L14;
            r4 = r3 + 1;
        L14:
            int r5 = r4;
            if (this.f == false) goto L17;
            r5 = r4 + 1;
        L17:
            int r6 = r5;
            if (this.g == false) goto L21;
            r6 = r5 + 1;
        L21:
            if (this.h == true) goto L23;
            return r6;
        L23:
            return r6 + 1;
        }
    }

    public interface b {

        public static final class a {
            public static void a(@NotNull b r0) {
            }
        }

        void a();

        void b();

        void c();

        void d();

        void e();

        void f();

        void g();

        void w0();
    }
}
