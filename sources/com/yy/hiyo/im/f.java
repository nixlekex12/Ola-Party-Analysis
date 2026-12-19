package com.yy.hiyo.im;

import android.content.Context;
import android.content.DialogInterface;
import com.live.party.R;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    public static /* synthetic */ void a(Function0 r0, DialogInterface r1) {
        d(r0, r1);
    }

    @JvmStatic
    public static final boolean b(@NotNull Context r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        if ((System.currentTimeMillis() - r5) <= s1.d.c(3)) goto L6;
        new com.yy.framework.core.ui.dialog.frame.h(r4).x(com.yy.appbase.ui.dialog.l.c().l(true).r(false).p(x0.k(R.string.im_revoke_out_of_date)).j());
        return true;
    L6:
        return false;
    }

    @JvmStatic
    public static final void c(@NotNull Context r4, @NotNull final Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        if (d1.g("key_im_revoke_first_guide_tip_showed", false) == true) goto L5;
        new com.yy.framework.core.ui.dialog.frame.h(r4).x(com.yy.appbase.ui.dialog.l.c().l(true).r(false).p(x0.k(R.string.tip_im_revoke_guide)).o(new e(r5)).j());
        d1.u("key_im_revoke_first_guide_tip_showed", true);
        return;
    L5:
        r5.invoke();
    }

    private static final void d(Function0 r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.invoke();
    }
}
