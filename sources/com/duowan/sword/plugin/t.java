package com.duowan.sword.plugin;

import android.app.Application;
import com.google.android.flexbox.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class t {

    @NotNull
    public static final t a = null;

    @JvmField
    @Nullable
    public static Application b;
    private static volatile int c;

    @JvmField
    @NotNull
    public static String d;

    @JvmField
    @NotNull
    public static String e;

    @JvmField
    @Nullable
    public static d f;

    @JvmField
    @Nullable
    public static a g;

    @JvmField
    @Nullable
    public static f h;

    @JvmField
    @Nullable
    public static l i;

    @JvmField
    @Nullable
    public static c j;

    @JvmField
    public static boolean k;

    @JvmField
    @NotNull
    public static String l;

    @NotNull
    private static String m;

    @JvmField
    @Nullable
    public static String n;

    @JvmField
    @NotNull
    public static String o;

    @JvmField
    public static boolean p;

    @JvmField
    public static int q;

    @NotNull
    private static final List<m> r = null;

    @JvmField
    public static int s;

    static {
        a = new t();
        d = "com.yy.hiyo";
        e = "19ef3a0db08c4e059d00fc60f28f5210";
        k = true;
        l = BuildConfig.VERSION_NAME;
        m = "";
        o = "root";
        r = new ArrayList();
        s = 1;
    }

    private t() {
    }

    @JvmStatic
    public static final boolean e() {
        if (f() == false) goto L5;
    L8:
        return true;
    L5:
        if (h() == true) goto L8;
        return false;
    }

    @JvmStatic
    public static final boolean f() {
        if (c == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @JvmStatic
    public static final boolean g() {
        if (c != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @JvmStatic
    public static final boolean h() {
        if (c != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public final void a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        r.add(r2);
    }

    public final void b() {
        f = null;
        g = null;
        h = null;
        i = null;
        j = null;
        l = BuildConfig.VERSION_NAME;
        o = BuildConfig.VERSION_NAME;
        j("");
        p = false;
        c = 0;
        s = 1;
        r.clear();
    }

    @NotNull
    public final String c() {
        return m;
    }

    public final int d() {
        return c;
    }

    public final void i(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        r.remove(r2);
    }

    public final void j(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "value");
        m = r3;
        Iterator<T> r0 = r.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((m) r0.next()).onSceneChange(r3);
        goto L4
    }

    public final void k(int r1) {
        c = r1;
    }
}
