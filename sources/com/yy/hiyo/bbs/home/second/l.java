package com.yy.hiyo.bbs.home.second;

import android.os.Message;
import com.yy.framework.core.ui.AbstractWindow;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends com.yy.hiyo.mvp.base.r implements v {

    @Nullable
    private FollowingPageWindow b;

    @Nullable
    private m c;

    @NotNull
    private final List<String> d;

    public l(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.d = new ArrayList();
    }

    public static /* synthetic */ void AO(l r0, Boolean r1) {
        FO(r0, r1);
    }

    public static /* synthetic */ void BO(FollowingPageWindow r0, List r1) {
        DO(r0, r1);
    }

    private static final void CO(l r1, final List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        final FollowingPageWindow r3 = r1.b;
        if (r3 == null) goto L7;
        if (r2 == null) goto L8;
        com.yy.base.taskexecutor.u.X(new k(r3, r2), 200);
        return;
    L8:
        return;
    }

    private static final void DO(FollowingPageWindow r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.setData(r2);
    }

    private static final void EO(l r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        FollowingPageWindow r3 = r1.b;
        if (r3 == null) goto L7;
        if (r2 == null) goto L8;
        r3.Jc(r2);
        return;
    L8:
        return;
    }

    private static final void FO(l r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        boolean r3 = r2.booleanValue();
        FollowingPageWindow r4 = r1.b;
        if (r3 == false) goto L6;
        if (r4 == null) goto L9;
        r4.Jc(kotlin.collections.r.m());
        return;
    L9:
        return;
    L6:
        if (r4 == null) goto L11;
        r4.showError();
        return;
    }

    private static final void GO(l r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        FollowingPageWindow r2 = r0.b;
        if (r2 == null) goto L6;
        r2.Ec();
        return;
    }

    public static /* synthetic */ void xO(l r0, List r1) {
        EO(r0, r1);
    }

    public static /* synthetic */ void yO(l r0, Boolean r1) {
        GO(r0, r1);
    }

    public static /* synthetic */ void zO(l r0, List r1) {
        CO(r0, r1);
    }

    @Override // com.yy.hiyo.bbs.home.second.v
    public void fO(@NotNull com.yy.hiyo.bbs.home.bean.b r4) {
        Intrinsics.checkNotNullParameter(r4, "bean");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "follow_pg2_click"));
        com.yy.hiyo.bbs.home.header.e.a.d(r4);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r9) {
        super.handleMessage(r9);
        if (r9 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L21;
        FollowingPageWindow r3 = this.b;
        if (r3 == null) goto L12;
        this.mWindowMgr.p(false, r3);
    L12:
        Object r10 = r9.obj;
        if ((r10 instanceof List) == false) goto L15;
        List r11 = (List) r10;
    L16:
        this.d.clear();
        List<String> r1 = this.d;
        if (r11 != null) goto L19;
        r11 = kotlin.collections.r.m();
    L19:
        r1.addAll(r11);
        this.b = new FollowingPageWindow(this.mContext, this, null, 4, null);
        m r12 = new m();
        r12.d().j(vO().G2(), new g(this));
        r12.h().j(vO().G2(), new h(this));
        r12.e().j(vO().G2(), new i(this));
        r12.f().j(vO().G2(), new j(this));
        this.c = r12;
        r12.j(this.d);
        this.mWindowMgr.r(this.b, true);
        return;
    L15:
        r11 = null;
        goto L16
    L21:
        return;
    L5:
        if (r9.what != com.yy.hiyo.bbs.base.c.d) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.home.second.v
    public void loadMore() {
        m r0 = this.c;
        if (r0 == null) goto L6;
        r0.i();
        return;
    }

    @Override // com.yy.hiyo.bbs.home.second.v
    public void onBack() {
        this.mWindowMgr.p(true, this.b);
        this.b = null;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        this.b = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r3) {
        super.onWindowShown(r3);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "follow_pg2_show"));
    }

    @Override // com.yy.hiyo.bbs.home.second.v
    public void refresh() {
        m r0 = this.c;
        if (r0 == null) goto L6;
        r0.j(this.d);
        return;
    }
}
