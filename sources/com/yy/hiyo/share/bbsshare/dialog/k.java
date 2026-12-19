package com.yy.hiyo.share.bbsshare.dialog;

import android.app.Dialog;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.share.base.m;
import com.yy.socialplatformbase.data.BBSShareData;
import com.yy.socialplatformbase.data.ShareData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class k implements com.yy.framework.core.ui.dialog.frame.f {

    @Nullable
    private BBSShareData a;

    public k(@NotNull ShareData r2) {
        Intrinsics.checkNotNullParameter(r2, "shareData");
        this.a = r2.getBBSShareData();
    }

    public static /* synthetic */ void a(Dialog r0, k r1, View r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void c(Dialog r0, k r1, View r2) {
        d(r0, r1, r2);
    }

    private static final void d(Dialog r3, k r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "$this_apply");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r3.dismiss();
        v r6 = v.r();
        int r7 = com.yy.appbase.a.s.a;
        BBSShareData r8 = r4.a;
        if (r8 == null) goto L6;
        String r9 = r8.getTagId();
        if (r9 == null) goto L6;
    L7:
        r6.e(r7, new w0(r9, 9, true));
        v.r().a(m.a);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "create_success_pop_go_square_click"));
        return;
    L6:
        r9 = "";
        goto L7
    }

    private static final void e(Dialog r0, k r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$this_apply");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        v.r().a(m.a);
        StringBuilder r3 = new StringBuilder();
        BBSShareData r4 = r1.a;
        if (r4 == null) goto L5;
        String r5 = r4.getJumpLink();
    L6:
        r3.append(r5);
        r3.append("&openGameSource=22");
        String r6 = r3.toString();
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r6);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "create_success_pop_again_click"));
        return;
    L5:
        r5 = null;
        goto L6
    }

    private static final void f(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$this_apply");
        r0.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.w0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r4) {
        if (r4 == null) goto L5;
        com.yy.hiyo.share.databinding.b r0 = com.yy.hiyo.share.databinding.b.c(r4.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(layoutInflater)");
        r4.setContentView(r0.b());
        r0.d.setOnClickListener(new h(r4, this));
        r0.c.setOnClickListener(new i(r4, this));
        r0.b.setOnClickListener(new j(r4));
        return;
    }
}
