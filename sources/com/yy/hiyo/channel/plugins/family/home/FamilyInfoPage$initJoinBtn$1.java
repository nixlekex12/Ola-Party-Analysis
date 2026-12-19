package com.yy.hiyo.channel.plugins.family.home;

import android.content.Context;
import android.os.Message;
import android.view.View;
import biz.CInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.component.common.dialog.JoinPanel;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyInfoPage$initJoinBtn$1 implements com.yy.appbase.callback.b<q> {
    final /* synthetic */ FamilyInfoPage a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ FamilyInfoPage a;

        public a(FamilyInfoPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            FamilyInfoPage.i(this.a).Zs();
        }
    }

    FamilyInfoPage$initJoinBtn$1(FamilyInfoPage r1) {
        this.a = r1;
    }

    public static /* synthetic */ void a(FamilyInfoPage r0, FamilyInfoPage$initJoinBtn$1 r1, q r2, View r3) {
        g(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(FamilyInfoPage$initJoinBtn$1 r0, View r1) {
        f(r0, r1);
    }

    public static final /* synthetic */ void c(FamilyInfoPage$initJoinBtn$1 r0) {
        r0.d();
    }

    private final void d() {
        EnterParam r0 = EnterParam.of(FamilyInfoPage.l(this.a).a()).Z(0).a0(new EntryInfo(FirstEntType.FAMILY, null, null, 6, null)).o0("pluginType", 1).V();
        Intrinsics.checkNotNullExpressionValue(r0, "of(param.cid)\n          …                 .build()");
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        r1.obj = r0;
        v.r().v(r1);
        u.X(new a(this.a), 1000);
    }

    private static final void f(FamilyInfoPage$initJoinBtn$1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d();
        com.yy.hiyo.channel.plugins.family.base.g.a.u("1");
    }

    private static final void g(final FamilyInfoPage r2, final FamilyInfoPage$initJoinBtn$1 r3, final q r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "this$1");
        Intrinsics.checkNotNullParameter(r4, "$data");
        Context r0 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        JoinPanel r6 = new JoinPanel(r0);
        r6.o(new FamilyInfoPage$initJoinBtn$1$onSuccess$2$1$1(r3, r4, r2));
        r6.n(FamilyInfoPage$initJoinBtn$1$onSuccess$2$1$2.INSTANCE);
        r6.p(FamilyInfoPage.l(r2).a());
        com.yy.hiyo.channel.plugins.family.base.g.a.u("0");
    }

    @Override // com.yy.appbase.callback.b
    public /* bridge */ /* synthetic */ void O1(q r1, Object[] r2) {
        e(r1, r2);
    }

    @Override // com.yy.appbase.callback.b
    public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
        Intrinsics.checkNotNullParameter(r3, "ext");
    }

    public void e(@NotNull final q r3, @NotNull Object... r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r4, "ext");
        if (com.yy.appbase.util.u.j(this.a) == false) goto L6;
        return;
    L6:
        if (r3.b() == false) goto L17;
        com.yy.hiyo.channel.plugins.family.base.c r5 = r3.a();
        if (r5 == null) goto L12;
        CInfo r6 = r5.a();
        if (r6 == null) goto L12;
        String r7 = r6.cid;
    L14:
        if (Intrinsics.c(r7, FamilyInfoPage.l(this.a).a()) == false) goto L16;
        YYConstraintLayout r8 = FamilyInfoPage.h(this.a).f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.bottomLayout");
        k.Y(r8);
        FamilyInfoPage.h(this.a).z.setText(x0.k(R.string.title_enter_family));
        FamilyInfoPage.h(this.a).g.setOnClickListener(new i(this));
        return;
    L16:
        YYConstraintLayout r9 = FamilyInfoPage.h(this.a).i;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.contentLayout");
        r9.setPadding(0, 0, 0, 0);
        YYConstraintLayout r10 = FamilyInfoPage.h(this.a).f;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.bottomLayout");
        k.E(r10);
        return;
    L12:
        r7 = null;
        goto L14
    L17:
        YYConstraintLayout r11 = FamilyInfoPage.h(this.a).f;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.bottomLayout");
        k.Y(r11);
        YYView r12 = FamilyInfoPage.h(this.a).g;
        final FamilyInfoPage r0 = this.a;
        r12.setOnClickListener(new j(r0, this, r3));
    }
}
