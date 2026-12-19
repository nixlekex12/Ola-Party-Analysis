package com.yy.appbase.permission.helper;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.u;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    private static HashMap<String, com.yy.appbase.permission.helper.a> a;

    class a implements com.yy.appbase.permission.helper.a {
        a() {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r1) {
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.appbase.permission.helper.a a;
        final /* synthetic */ Activity b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ String f;
        final /* synthetic */ String[] g;
        final /* synthetic */ boolean h;
        final /* synthetic */ com.yy.appbase.permission.i i;

        b(com.yy.appbase.permission.helper.a r1, Activity r2, String r3, String r4, String r5, String[] r6, boolean r7, com.yy.appbase.permission.i r8) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
            this.i = r8;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r6 = String.valueOf(System.currentTimeMillis());
            g.a().put(r6, this.a);
            new f(this.b).o(this.c, this.d, this.f, r6, this.g, this.h, this.i);
        }
    }

    static {
        a = new HashMap();
    }

    static /* synthetic */ HashMap a() {
        return a;
    }

    public static com.yy.appbase.permission.helper.a b(String r1) {
        return a.remove(r1);
    }

    public static boolean c(@NonNull Activity r0, @NonNull String... r1) {
        List<String> r2 = com.yy.appbase.permission.b.e(r0, r1);
        if (r2 != null) goto L5;
        return true;
    L5:
        if (r2.size() <= 0) goto L11;
        return false;
    L11:
        return true;
    }

    public static boolean d(@NonNull Activity r0, @NonNull String... r1) {
        List<String> r2 = com.yy.appbase.permission.b.d(r0, r1);
        if (r2 != null) goto L5;
        return true;
    L5:
        if (r2.size() <= 0) goto L11;
        return false;
    L11:
        return true;
    }

    public static boolean e(String[] r1) {
        return com.yy.appbase.permission.e.g.equals(r1);
    }

    public static boolean f(String[] r1) {
        return com.yy.appbase.permission.e.k.equals(r1);
    }

    public static boolean g(String[] r1) {
        return com.yy.appbase.permission.e.f.equals(r1);
    }

    public static boolean h(String[] r1) {
        return com.yy.appbase.permission.e.h.equals(r1);
    }

    public static boolean i(String[] r1) {
        return com.yy.appbase.permission.e.a.equals(r1);
    }

    public static void j(@NonNull Activity r8, String r9, String r10, String r11, @NonNull String[] r12, @NonNull com.yy.appbase.permission.helper.a r13) {
        k(r8, r9, r10, r11, r12, false, null, r13);
    }

    public static void k(@NonNull Activity r10, String r11, String r12, String r13, @NonNull String[] r14, boolean r15, @Nullable com.yy.appbase.permission.i r16, @NonNull com.yy.appbase.permission.helper.a r17) {
        if (r17 != null) goto L4;
        com.yy.appbase.permission.helper.a r2 = new a();
    L5:
        u.W(new b(r2, r10, r11, r12, r13, r14, r15, r16));
        return;
    L4:
        r2 = r17;
        goto L5
    }
}
