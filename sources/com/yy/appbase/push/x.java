package com.yy.appbase.push;

import android.content.SharedPreferences;
import com.yy.appbase.push.tips.PushPermissionTipManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class x {

    @NotNull
    public static final x a = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PushPermissionTipManager.Source.values().length];
            r0[PushPermissionTipManager.Source.HOME_PAGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    static {
        a = new x();
    }

    private x() {
    }

    private final boolean a(PushPermissionTipManager.Source r9) {
        if (r9 != PushPermissionTipManager.Source.HOME_PAGE) goto L11;
        long r2 = com.yy.base.env.l.u();
        com.yy.base.logger.m.l("PushPermissionTipSetting", "foreGroundRunTime = " + r2, new Object[0]);
        int r0 = b() * 1000;
        if (r0 == 0) goto L11;
        if (r2 >= r0) goto L11;
        com.yy.base.logger.m.l("PushPermissionTipSetting", "前台停留时间不满足, " + r2 + " < " + r0, new Object[0]);
        return false;
    L11:
        if ((System.currentTimeMillis() - y.a().getLong("last_permission_dialog_show_time", 0)) <= c(r9)) goto L14;
        return true;
    L14:
        return false;
    }

    private final int b() {
        com.yy.appbase.abtest.i r0 = com.yy.appbase.abtest.newab.d.E.getTest();
        if (Intrinsics.c(r0, com.yy.appbase.abtest.newab.a.f) == false) goto L6;
        return 60;
    L6:
        if (Intrinsics.c(r0, com.yy.appbase.abtest.newab.a.g) == false) goto L9;
        return 120;
    L9:
        if (Intrinsics.c(r0, com.yy.appbase.abtest.newab.a.h) == false) goto L11;
        return 180;
    L11:
        return 0;
    }

    private final int c(PushPermissionTipManager.Source r2) {
        if (a.a[r2.ordinal()] != 1) goto L5;
        return 259200000;
    L5:
        return 86400000;
    }

    public final boolean d() {
        return y.a().getBoolean("is_home_page_first_show", true);
    }

    public final boolean e(@NotNull PushPermissionTipManager.Source r4) {
        Intrinsics.checkNotNullParameter(r4, "source");
        if (y.a().getInt("permission_dialog_show_count", 0) < 5) goto L6;
        return false;
    L6:
        return a(r4);
    }

    public final void f() {
        SharedPreferences.Editor r0 = y.a().edit();
        r0.putBoolean("is_home_page_first_show", false);
        r0.apply();
    }

    public final void g(@NotNull PushPermissionTipManager.Source r4) {
        Intrinsics.checkNotNullParameter(r4, "source");
        SharedPreferences.Editor r5 = y.a().edit();
        r5.putLong("last_permission_dialog_show_time", System.currentTimeMillis());
        r5.putInt("permission_dialog_show_count", y.a().getInt("permission_dialog_show_count", 0) + 1);
        r5.apply();
    }
}
