package com.yy.hiyo.component.publicscreen.theme.themepack;

import com.yy.hiyo.component.publicscreen.r0;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j {

    @NotNull
    public static final a a = null;

    @Nullable
    private static SoftReference<com.yy.hiyo.component.publicscreen.theme.themepack.a> b;

    @Nullable
    private static SoftReference<b> c;

    @Nullable
    private static com.yy.hiyo.component.publicscreen.theme.c d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final com.yy.hiyo.component.publicscreen.theme.c a(int r2) {
            if (r2 != 1) goto L9;
            SoftReference r0 = j.a();
            if (r0 == null) goto L8;
            com.yy.hiyo.component.publicscreen.theme.themepack.a r1 = (com.yy.hiyo.component.publicscreen.theme.themepack.a) r0.get();
            if (r1 == null) goto L8;
            return r1;
        L8:
            com.yy.hiyo.component.publicscreen.theme.themepack.a r3 = new com.yy.hiyo.component.publicscreen.theme.themepack.a(r2);
            j.d(new SoftReference(r3));
            return r3;
        L9:
            SoftReference r4 = j.b();
            if (r4 == null) goto L13;
            b r5 = (b) r4.get();
            if (r5 == null) goto L13;
            return r5;
        L13:
            b r6 = new b(r2);
            j.e(new SoftReference(r6));
            return r6;
        }

        public static /* synthetic */ com.yy.hiyo.component.publicscreen.theme.c c(a r7, int r8, boolean r9, boolean r10, boolean r11, boolean r12, boolean r13, int r14, Object r15) {
            if ((r14 & 32) == 0) goto L5;
            boolean r6 = false;
        L7:
            return r7.b(r8, r9, r10, r11, r12, r6);
        L5:
            r6 = r13;
            goto L7
        }

        @NotNull
        public final com.yy.hiyo.component.publicscreen.theme.c b(int r8, boolean r9, boolean r10, boolean r11, boolean r12, boolean r13) {
            if (r8 != 1) goto L11;
            if (r10 == false) goto L6;
            Object r4 = f.class;
        L21:
            com.yy.hiyo.component.publicscreen.theme.c r5 = j.c();
            if (r5 != null) goto L24;
        L26:
            com.yy.hiyo.component.publicscreen.theme.c r6 = a(r8);
            if (r8 == 1) goto L39;
            if (r8 == 19) goto L36;
            if (r8 == 14) goto L33;
            if (r8 == 15) goto L32;
            com.yy.hiyo.component.publicscreen.theme.c r14 = new k(r8, r6);
        L46:
            j.f(r14);
            return r14;
        L32:
            r14 = new com.yy.hiyo.component.publicscreen.theme.f(r8, r6);
            goto L46
        L33:
            if (r9 == false) goto L35;
            r14 = new r0(r8, r9, r9, r6);
            goto L46
        L35:
            r14 = new k(r8, r6);
            goto L46
        L36:
            if (r13 == false) goto L38;
            r14 = new i(r8, r6);
            goto L46
        L38:
            r14 = new h(r8, r6);
            goto L46
        L39:
            if (r10 == false) goto L41;
            r14 = new f(r8, r6);
            goto L46
        L41:
            if (r11 == false) goto L43;
            r14 = new d(r8, r6);
            goto L46
        L43:
            if (r12 == false) goto L45;
            r14 = new e(r8, r6);
            goto L46
        L45:
            r14 = new g(r8, r6);
            goto L46
        L24:
            if (Intrinsics.c(r5.getClass(), r4) == false) goto L26;
            return r5;
        L6:
            if (r11 == false) goto L8;
            r4 = d.class;
            goto L21
        L8:
            if (r12 == false) goto L10;
            r4 = e.class;
            goto L21
        L10:
            r4 = g.class;
            goto L21
        L11:
            if (r8 != 14) goto L14;
            if (r9 == false) goto L14;
            r4 = r0.class;
        L14:
            if (r8 != 15) goto L16;
            r4 = com.yy.hiyo.component.publicscreen.theme.f.class;
            goto L21
        L16:
            if (r8 != 19) goto L20;
            if (r13 == false) goto L19;
            r4 = i.class;
            goto L21
        L19:
            r4 = h.class;
            goto L21
        L20:
            r4 = k.class;
            goto L21
        }
    }

    static {
        a = new a(null);
    }

    public static final /* synthetic */ SoftReference a() {
        return b;
    }

    public static final /* synthetic */ SoftReference b() {
        return c;
    }

    public static final /* synthetic */ com.yy.hiyo.component.publicscreen.theme.c c() {
        return d;
    }

    public static final /* synthetic */ void d(SoftReference r0) {
        b = r0;
    }

    public static final /* synthetic */ void e(SoftReference r0) {
        c = r0;
    }

    public static final /* synthetic */ void f(com.yy.hiyo.component.publicscreen.theme.c r0) {
        d = r0;
    }
}
