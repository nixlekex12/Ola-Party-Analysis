package com.yy.hiyo.channel.module.recommend.v4;

import android.os.Bundle;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.EnterParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class m extends com.yy.hiyo.mvp.base.r implements com.yy.hiyo.channel.module.recommend.base.q {

    @Nullable
    private ChannelMoreListWindow b;

    @Nullable
    private ChannelMoreListBaseVM c;

    @Nullable
    private CategoryChannelListVM d;
    private boolean f;
    private int g;

    @Nullable
    private String h;

    public m(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.g = 58;
    }

    public static /* synthetic */ void AO(m r0, List r1) {
        PO(r0, r1);
    }

    public static /* synthetic */ void BO(m r0, Boolean r1) {
        MO(r0, r1);
    }

    public static /* synthetic */ void CO(m r0, Boolean r1) {
        OO(r0, r1);
    }

    public static /* synthetic */ void DO(m r0, List r1) {
        JO(r0, r1);
    }

    public static /* synthetic */ void EO(m r0) {
        NO(r0);
    }

    public static /* synthetic */ void FO(m r0) {
        TO(r0);
    }

    public static /* synthetic */ void GO(ChannelMoreListPage r0, List r1) {
        KO(r0, r1);
    }

    public static /* synthetic */ void HO(m r0, List r1) {
        LO(r0, r1);
    }

    public static /* synthetic */ void IO(ChannelMoreListPage r0, List r1) {
        QO(r0, r1);
    }

    private static final void JO(m r3, final List r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ChannelMoreListWindow r0 = r3.b;
        if (r0 == null) goto L13;
        final ChannelMoreListPage r1 = r0.getPage();
        if (r1 == null) goto L14;
        if (r4 != null) goto L8;
        return;
    L8:
        if (r3.f == false) goto L10;
        long r2 = 0;
    L11:
        com.yy.base.taskexecutor.u.X(new c(r1, r4), r2);
        return;
    L10:
        r2 = 150;
        goto L11
    L14:
        return;
    }

    private static final void KO(ChannelMoreListPage r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        r1.hideAllStatus();
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.setData(r2);
    }

    private static final void LO(m r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChannelMoreListWindow r3 = r1.b;
        if (r3 == null) goto L9;
        ChannelMoreListPage r4 = r3.getPage();
        if (r4 == null) goto L10;
        if (r2 == null) goto L11;
        r4.uc(r2);
        return;
    L11:
        return;
    L10:
        return;
    }

    private static final void MO(final m r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L10;
        r3.booleanValue();
        if (r2.f == false) goto L7;
        long r0 = 0;
    L8:
        com.yy.base.taskexecutor.u.X(new b(r2), r0);
        return;
    L7:
        r0 = 200;
        goto L8
    }

    private static final void NO(m r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChannelMoreListWindow r2 = r1.b;
        if (r2 == null) goto L8;
        ChannelMoreListPage r3 = r2.getPage();
        if (r3 == null) goto L9;
        r3.xc();
        return;
    L9:
        return;
    }

    private static final void OO(m r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ChannelMoreListWindow r2 = r0.b;
        if (r2 == null) goto L8;
        ChannelMoreListPage r3 = r2.getPage();
        if (r3 == null) goto L9;
        r3.showError();
        return;
    L9:
        return;
    }

    private static final void PO(m r3, final List r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ChannelMoreListWindow r0 = r3.b;
        if (r0 == null) goto L13;
        final ChannelMoreListPage r1 = r0.getPage();
        if (r1 == null) goto L14;
        if (r4 != null) goto L8;
        return;
    L8:
        if (r3.f == false) goto L10;
        long r2 = 0;
    L11:
        com.yy.base.taskexecutor.u.X(new k(r1, r4), r2);
        return;
    L10:
        r2 = 150;
        goto L11
    L14:
        return;
    }

    private static final void QO(ChannelMoreListPage r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        r1.hideAllStatus();
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.setData(r2);
    }

    private static final void RO(m r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChannelMoreListWindow r3 = r1.b;
        if (r3 == null) goto L9;
        ChannelMoreListPage r4 = r3.getPage();
        if (r4 == null) goto L10;
        if (r2 == null) goto L11;
        r4.uc(r2);
        return;
    L11:
        return;
    L10:
        return;
    }

    private static final void SO(final m r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L10;
        r3.booleanValue();
        if (r2.f == false) goto L7;
        long r0 = 0;
    L8:
        com.yy.base.taskexecutor.u.X(new l(r2), r0);
        return;
    L7:
        r0 = 200;
        goto L8
    }

    private static final void TO(m r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChannelMoreListWindow r2 = r1.b;
        if (r2 == null) goto L8;
        ChannelMoreListPage r3 = r2.getPage();
        if (r3 == null) goto L9;
        r3.xc();
        return;
    L9:
        return;
    }

    private static final void UO(m r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ChannelMoreListWindow r2 = r0.b;
        if (r2 == null) goto L8;
        ChannelMoreListPage r3 = r2.getPage();
        if (r3 == null) goto L9;
        r3.showError();
        return;
    L9:
        return;
    }

    public static /* synthetic */ void xO(m r0, Boolean r1) {
        UO(r0, r1);
    }

    public static /* synthetic */ void yO(m r0, Boolean r1) {
        SO(r0, r1);
    }

    public static /* synthetic */ void zO(m r0, List r1) {
        RO(r0, r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.q
    public void P1(@NotNull com.yy.appbase.recommend.bean.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        this.h = r3.getId();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        EnterParam r5 = EnterParam.obtain(r3.getId(), this.g);
        r5.joinChannel = r4;
        r0.obj = r5;
        com.yy.framework.core.v.r().v(r0);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.q
    public void h() {
        ChannelMoreListBaseVM r0 = this.c;
        if (r0 == null) goto L5;
        r0.n();
    L5:
        CategoryChannelListVM r1 = this.d;
        if (r1 == null) goto L9;
        r1.k();
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r7) {
        super.handleMessage(r7);
        if (r7 == null) goto L5;
        Integer r0 = Integer.valueOf(r7.what);
    L6:
        int r1 = com.yy.appbase.a.d.c0;
        if (r0 != null) goto L10;
    L30:
        int r2 = com.yy.appbase.a.d.e0;
        if (r0 != null) goto L34;
        return;
    L34:
        if (r0.intValue() != r2) goto L49;
        Object r8 = r7.obj;
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.Int");
        int r9 = ((Integer) r8).intValue();
        ChannelMoreListWindow r3 = this.b;
        if (r3 == null) goto L38;
        this.mWindowMgr.p(false, r3);
    L38:
        FragmentActivity r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        this.b = new ChannelMoreListWindow(r4, this);
        CategoryChannelListVM r5 = new CategoryChannelListVM();
        r5.f().j(vO().G2(), new g(this));
        r5.i().j(vO().G2(), new h(this));
        r5.h().j(vO().G2(), new i(this));
        r5.g().j(vO().G2(), new j(this));
        this.d = r5;
        ChannelMoreListWindow r6 = this.b;
        if (r6 == null) goto L43;
        ChannelMoreListPage r10 = r6.getPage();
        if (r10 == null) goto L43;
        r10.showLoading();
    L43:
        CategoryChannelListVM r11 = this.d;
        if (r11 == null) goto L46;
        r11.d(r9);
    L46:
        this.mWindowMgr.r(this.b, true);
        return;
    L49:
        return;
    L10:
        if (r0.intValue() != r1) goto L30;
        Long r12 = (Long) r7.obj;
        Bundle r13 = r7.getData();
        ChannelMoreListWindow r14 = this.b;
        if (r14 == null) goto L14;
        this.mWindowMgr.p(false, r14);
    L14:
        FragmentActivity r15 = getContext();
        Intrinsics.checkNotNullExpressionValue(r15, "context");
        this.b = new ChannelMoreListWindow(r15, this);
        if (r13 == null) goto L18;
        this.g = r13.getInt("channel_more_list_source_entry", 58);
    L18:
        if (r12 == null) goto L20;
        long r16 = r12.longValue();
    L21:
        ModuleChannelListVM r17 = new ModuleChannelListVM(r16);
        this.c = r17;
        r17.g().j(vO().G2(), new a(this));
        r17.j().j(vO().G2(), new d(this));
        r17.i().j(vO().G2(), new e(this));
        r17.h().j(vO().G2(), new f(this));
        ChannelMoreListWindow r18 = this.b;
        if (r18 == null) goto L26;
        ChannelMoreListPage r19 = r18.getPage();
        if (r19 == null) goto L26;
        r19.showLoading();
    L26:
        ChannelMoreListBaseVM r20 = this.c;
        if (r20 == null) goto L29;
        r20.e();
    L29:
        this.mWindowMgr.r(this.b, true);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_distribute_pg _show"));
        return;
    L20:
        r16 = 0;
        goto L21
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.q
    public void onBack() {
        this.mWindowMgr.p(true, this.b);
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
        this.c = null;
        this.d = null;
        this.f = false;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        this.f = true;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.q
    public void u0() {
        if (this.h == null) goto L9;
        long r0 = com.yy.appbase.account.b.n();
        boolean r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class)).tm(this.h).t3().x4(r0);
        ChannelMoreListWindow r2 = this.b;
        if (r2 == null) goto L7;
        r2.uc(this.h, r1);
    L7:
        this.h = null;
        return;
    }
}
