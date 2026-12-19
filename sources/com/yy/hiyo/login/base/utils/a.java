package com.yy.hiyo.login.base.utils;

import android.os.Bundle;
import android.os.Message;
import com.yy.appbase.abtest.newab.d;
import com.yy.appbase.account.b;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final ArrayList<Integer> b = null;
    private static boolean c;

    static {
        a = new a();
        b = r.g(new Integer[]{31, 32, 33, 34, 35, 36, 37, 38});
    }

    private a() {
    }

    @JvmStatic
    public static final boolean a(int r2) {
        if (a.c(r2) == false) goto L6;
        Bundle r0 = new Bundle();
        r0.putInt("type_from_key", r2);
        f(r0);
        return true;
    L6:
        return false;
    }

    private final boolean b(int r2) {
        if (d.w().matchB() == false) goto L5;
        return true;
    L5:
        if (b.contains(Integer.valueOf(r2)) == false) goto L10;
        return false;
    L10:
        return true;
    }

    @JvmStatic
    public static final void e(int r2) {
        Bundle r0 = new Bundle();
        r0.putInt("type_from_key", r2);
        f(r0);
    }

    @JvmStatic
    public static final void f(@NotNull Bundle r3) {
        Intrinsics.checkNotNullParameter(r3, "bundle");
        m.l("GuestLoginUtils", "login guest bundle: %d", new Object[]{r3});
        Message r0 = new Message();
        r0.what = com.yy.framework.core.d.MSG_SHOW_LOGIN_GUIDE_DIALOG;
        r0.setData(r3);
        v.r().v(r0);
    }

    @JvmStatic
    public static final void g(@NotNull Bundle r3, @NotNull com.yy.hiyo.login.base.m r4) {
        Intrinsics.checkNotNullParameter(r3, "bundle");
        Intrinsics.checkNotNullParameter(r4, "callback");
        m.l("GuestLoginUtils", "login guest bundle: %d", new Object[]{r3});
        Message r0 = new Message();
        r0.what = com.yy.framework.core.d.MSG_SHOW_LOGIN_GUIDE_DIALOG;
        r0.setData(r3);
        r0.obj = r4;
        v.r().v(r0);
    }

    public final boolean c(int r2) {
        if (b.r() == true) goto L5;
    L7:
        return false;
    L5:
        if (b(r2) == false) goto L7;
        return true;
    }

    public final void d(boolean r1) {
        c = r1;
    }
}
