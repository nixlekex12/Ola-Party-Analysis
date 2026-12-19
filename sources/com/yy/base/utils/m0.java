package com.yy.base.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class m0 {

    @NotNull
    public static final a e = null;

    @NotNull
    private static final String f = null;
    private final int a;

    @NotNull
    private final List<String> b;

    @NotNull
    private final String c;

    @NotNull
    private final SharedPreferences d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
        f = "Dkey_6343cci";
    }

    public m0(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "fileName");
        this.a = r4;
        this.b = new ArrayList();
        this.c = r3 + f;
        this.d = g1.a.e(com.yy.base.b.a(), r3, 0);
        com.yy.base.f.e(new j0(this));
    }

    public static /* synthetic */ void a(m0 r0) {
        e(r0);
    }

    public static /* synthetic */ void b(m0 r0, String r1, boolean r2) {
        n(r0, r1, r2);
    }

    public static /* synthetic */ void c(m0 r0, String r1, int r2) {
        p(r0, r1, r2);
    }

    public static /* synthetic */ void d(m0 r0) {
        l(r0);
    }

    private static final void e(m0 r9) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        monitor-enter(r9);
        String r3 = com.yy.base.utils.filestorage.b.l().t(true, r9.c);     // Catch: Throwable -> L22
        if (r3 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue(r3, "diskData");     // Catch: Throwable -> L22
        List r0 = kotlin.text.h.J0(r3, new String[]{","}, false, 0, 6, null);     // Catch: Throwable -> L22
    L8:
        if (r0 == null) goto L10;
        int r1 = r0.size();     // Catch: Throwable -> L22
    L11:
        if (r1 <= 0) goto L19;
        Intrinsics.e(r0);     // Catch: Throwable -> L22
        Iterator r2 = r0.iterator();     // Catch: Throwable -> L22
    L14:
        if (r2.hasNext() == false) goto L19;
        String r4 = (String) r2.next();     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(r4) == true) goto L14;
        r9.b.add(r4);     // Catch: Throwable -> L22
    L19:
        Unit r5 = Unit.a;     // Catch: Throwable -> L22
        monitor-exit(r9);
        return;
    L10:
        r1 = 0;
        goto L11
    L7:
        r0 = null;
    L22:
        th = move-exception;
        throw th;
    }

    private final void f(String r3) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.b.contains(r3) == true) goto L6;
    L8:
        Unit r4 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L6:
        if (Intrinsics.c(r3, this.b.get(0)) == true) goto L8;
        this.b.remove(r3);     // Catch: Throwable -> L11
        this.b.add(0, r3);     // Catch: Throwable -> L11
        k();     // Catch: Throwable -> L11
        goto L8
    }

    private final void g(String r3) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.b.size() < this.a) goto L8;
        List<String> r0 = this.b;     // Catch: Throwable -> L12
        r0.remove(r0.size() - 1);     // Catch: Throwable -> L12
        if (Intrinsics.c(r3, kotlin.collections.r.t0(this.b)) == true) goto L8;
        j((String) kotlin.collections.r.t0(this.b));     // Catch: Throwable -> L12
    L8:
        this.b.add(0, r3);     // Catch: Throwable -> L12
        Unit r4 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(this);
        k();
    }

    private final void k() {
        com.yy.base.f.e(new i0(this));
    }

    private static final void l(m0 r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        monitor-enter(r6);
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L17
        int r2 = 0;
        Iterator<T> r1 = r6.b.iterator();     // Catch: Throwable -> L17
    L6:
        if (r1.hasNext() == false) goto L14;
        Object r3 = r1.next();     // Catch: Throwable -> L17
        int r5 = r2 + 1;     // Catch: Throwable -> L17
        if (r2 >= 0) goto L10;
        kotlin.collections.r.v();     // Catch: Throwable -> L17
    L10:
        r0.append((String) r3);     // Catch: Throwable -> L17
        if (r2 == (r6.b.size() - 1)) goto L13;
        r0.append(",");     // Catch: Throwable -> L17
    L13:
        r2 = r5;
        goto L6
    L14:
        com.yy.base.utils.filestorage.b.l().D(true, r0.toString(), r6.c);     // Catch: Throwable -> L17
        Unit r4 = Unit.a;     // Catch: Throwable -> L17
        monitor-exit(r6);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    private static final void n(m0 r1, String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g(r2);
        if (r1.h(r2, !r3) != r3) goto L5;
        return;
    L5:
        SharedPreferences.Editor r4 = r1.d.edit();
        r4.putBoolean(r2, r3);
        r4.apply();
    }

    private static final void p(m0 r1, String r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g(r2);
        if (r1.i(r2, r3 - 1) != r3) goto L5;
        return;
    L5:
        SharedPreferences.Editor r4 = r1.d.edit();
        r4.putInt(r2, r3);
        r4.apply();
    }

    public final boolean h(@Nullable String r2, boolean r3) {
        if (r2 != null) goto L4;
    L8:
        return r3;
    L4:
        if (Intrinsics.c("", r2) == true) goto L8;
        f(r2);
        return this.d.getBoolean(r2, r3);
    }

    public final int i(@Nullable String r2, int r3) {
        if (r2 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return r3;
    L10:
        f(r2);
        return this.d.getInt(r2, r3);
    L4:
        if (r2.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    public final void j(@Nullable String r2) {
        if (this.d.contains(r2) == true) goto L5;
        return;
    L5:
        SharedPreferences.Editor r0 = this.d.edit();
        r0.remove(r2);
        r0.apply();
    }

    public final void m(@Nullable final String r2, final boolean r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (Intrinsics.c("", r2) == true) goto L9;
        com.yy.base.f.e(new l0(this, r2, r3));
        return;
    }

    public final void o(@Nullable final String r2, final int r3) {
        if (r2 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        com.yy.base.f.e(new k0(this, r2, r3));
        return;
    L4:
        if (r2.length() == 0) goto L7;
        r0 = false;
        goto L8
    }
}
