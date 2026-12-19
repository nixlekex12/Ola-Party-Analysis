package com.yy.hiyo.channel.module.recommend.category;

import android.os.Build;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.mvp.base.r;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends r implements j {

    @Nullable
    private ChannelCategoryListWindow b;

    @Nullable
    private i c;
    private boolean d;

    @NotNull
    private String f;

    public d(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.f = "";
    }

    private static final void AO(final d r4, final List r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        ChannelCategoryListWindow r0 = r4.b;
        if (r0 == null) goto L13;
        final ChannelCategoryListPage r1 = r0.getPage();
        if (r1 == null) goto L14;
        if (r5 != null) goto L8;
        return;
    L8:
        if (r4.d == false) goto L10;
        long r2 = 100;
    L11:
        u.X(new c(r1, r5, r4), r2);
        return;
    L10:
        r2 = 200;
        goto L11
    L14:
        return;
    }

    private static final void BO(ChannelCategoryListPage r1, List r2, d r3) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.setData(r2);
        ChannelCategoryListWindow r4 = r3.b;
        if (r4 == null) goto L8;
        ChannelCategoryListPage r5 = r4.getPage();
        if (r5 == null) goto L9;
        r5.Bc();
        return;
    L9:
        return;
    }

    private static final void CO(d r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChannelCategoryListWindow r3 = r1.b;
        if (r3 == null) goto L9;
        ChannelCategoryListPage r4 = r3.getPage();
        if (r4 == null) goto L10;
        if (r2 == null) goto L11;
        r4.Mc(r2);
        return;
    L11:
        return;
    L10:
        return;
    }

    private final void DO() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "second_pg_show").p("topentrance_gid", this.f));
    }

    private final void EO() {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        StatusBarManager.INSTANCE.setTransparentState(getActivity(), false);
        return;
    }

    public static /* synthetic */ void xO(d r0, List r1) {
        AO(r0, r1);
    }

    public static /* synthetic */ void yO(d r0, List r1) {
        CO(r0, r1);
    }

    public static /* synthetic */ void zO(ChannelCategoryListPage r0, List r1, d r2) {
        BO(r0, r1, r2);
    }

    @Override // com.yy.hiyo.channel.module.recommend.category.j
    public void h() {
        i r0 = this.c;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        String r0 = null;
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.what);
    L6:
        int r2 = com.yy.appbase.a.d.j0;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L21;
        int r3 = r5.arg1;
        Object r6 = r5.obj;
        if ((r6 instanceof String) == false) goto L14;
        r0 = (String) r6;
    L14:
        if (r0 != null) goto L16;
        r0 = "";
    L16:
        this.f = r0;
        ChannelCategoryListWindow r7 = this.b;
        if (r7 == null) goto L19;
        this.mWindowMgr.p(false, r7);
    L19:
        FragmentActivity r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        this.b = new ChannelCategoryListWindow(r4, r3, this.f, this);
        i r8 = new i();
        r8.e().j(vO().G2(), new a(this));
        r8.g().j(vO().G2(), new b(this));
        this.c = r8;
        r8.d(r3);
        this.mWindowMgr.r(this.b, true);
        return;
    L21:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.category.j
    public void onBack() {
        this.mWindowMgr.p(true, this.b);
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
        this.c = null;
        this.d = false;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        EO();
        this.d = true;
        DO();
    }

    @Override // com.yy.hiyo.channel.module.recommend.category.j
    public void rA(@NotNull com.yy.appbase.recommend.bean.c r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = EnterParam.obtain(r3.getId(), 64);
        v.r().v(r0);
    }
}
