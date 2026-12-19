package com.yy.hiyo.channel.plugins.radio;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.o9;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.u0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class w {

    @NotNull
    public static final w a = null;

    static {
        a = new w();
    }

    private w() {
    }

    public final boolean a() {
        if (com.yy.base.utils.g.e() == true) goto L5;
    L8:
        o9 r0 = (o9) UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_ENABLE_CONFIG);
        if (r0 == null) goto L11;
        Boolean r1 = Boolean.valueOf(r0.b());
    L13:
        return com.yy.appbase.extension.a.a(r1);
    L11:
        r1 = null;
        goto L13
    L5:
        if (com.yy.base.g.f == false) goto L8;
        return d1.g("key_radio_page_supprot_reuse", true);
    }

    public final void b(@NotNull View r7, @NotNull View r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.TO);
        if (Intrinsics.c(r7, r8) == false) goto L5;
        return;
    L5:
        ViewParent r0 = r7.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L8;
        ViewGroup r1 = (ViewGroup) r0;
    L9:
        if (r1 != null) goto L12;
        com.yy.base.logger.m.d("RadioUtil", "replaceSelfWithView to.parent == null", new Object[0]);
        return;
    L12:
        ViewGroup.LayoutParams r2 = r7.getLayoutParams();
        r8.setId(r7.getId());
        int r3 = r1.indexOfChild(r7);
        if (r7.getParent() == null) goto L24;
        if ((r7.getParent() instanceof ViewGroup) == false) goto L24;
        ViewParent r4 = r7.getParent();     // Catch: Exception -> L18
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L18
        ((ViewGroup) r4).removeView(r7);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L24;
        throw e;
    L24:
        if (r8.getParent() != null) goto L26;
    L34:
        if (r2 == null) goto L36;
        r1.addView(r8, r3, r2);
        return;
    L36:
        r1.addView(r8, r3);
        return;
    L26:
        if ((r8.getParent() instanceof ViewGroup) == false) goto L34;
        ViewParent r9 = r8.getParent();     // Catch: Exception -> L29
        Intrinsics.f(r9, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L29
        ((ViewGroup) r9).removeView(r8);     // Catch: Exception -> L29
    L29:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L34;
        throw e;
    L8:
        r1 = null;
        goto L9
    }

    public final void c(int r3) {
        Context r0 = com.yy.base.g.b;
        if (u0.f(r3) == false) goto L6;
        int r4 = R.string.short_tips_switch_to_auto;
    L12:
        ToastUtils.l(r0, r4);
        return;
    L6:
        if (u0.f(r3) == false) goto L8;
    L11:
        r4 = R.string.short_tips_switch_to_hd;
        goto L12
    L8:
        if (u0.g(r3) == true) goto L11;
        r4 = R.string.short_tips_switch_to_sd;
        goto L12
    }
}
