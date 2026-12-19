package com.yy.hiyo.relation.symbol.widget;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.data.FriendSymbolInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.cpadvanced.SelectAFriendSignReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SymbolUpgradeDialog implements com.yy.framework.core.ui.dialog.frame.f {
    private final long a;

    @NotNull
    private final FriendSymbolInfo b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final List<String> f;
    private final boolean g;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h h;
    private com.yy.hiyo.relation.databinding.b i;
    private Dialog j;

    public SymbolUpgradeDialog(long r2, @NotNull FriendSymbolInfo r4, @NotNull String r5, @NotNull String r6, @NotNull List<String> r7, boolean r8, @NotNull com.yy.framework.core.ui.dialog.frame.h r9) {
        Intrinsics.checkNotNullParameter(r4, "symbolInfo");
        Intrinsics.checkNotNullParameter(r5, "titleText");
        Intrinsics.checkNotNullParameter(r6, "subTitleText");
        Intrinsics.checkNotNullParameter(r7, "emojiUrls");
        Intrinsics.checkNotNullParameter(r9, "dialogManager");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
    }

    public static /* synthetic */ void a(SymbolUpgradeDialog r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(SymbolUpgradeDialog r0, View r1) {
        f(r0, r1);
    }

    public static final /* synthetic */ long c(SymbolUpgradeDialog r2) {
        return r2.a;
    }

    private final void d(List<String> r13) {
        com.yy.hiyo.relation.databinding.b r2 = null;
        if (r13.isEmpty() == false) goto L18;
        com.yy.hiyo.relation.databinding.b r14 = this.i;
        if (r14 != null) goto L7;
        Intrinsics.x("binding");
        r14 = null;
    L7:
        YYView r15 = r14.c;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.divider1");
        k.E(r15);
        com.yy.hiyo.relation.databinding.b r16 = this.i;
        if (r16 != null) goto L10;
        Intrinsics.x("binding");
        r16 = null;
    L10:
        YYView r17 = r16.d;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.divider2");
        k.E(r17);
        com.yy.hiyo.relation.databinding.b r18 = this.i;
        if (r18 != null) goto L13;
        Intrinsics.x("binding");
        r18 = null;
    L13:
        YYLinearLayout r19 = r18.j;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.rewardContainer");
        k.E(r19);
        com.yy.hiyo.relation.databinding.b r110 = this.i;
        if (r110 != null) goto L16;
        Intrinsics.x("binding");
    L17:
        YYTextView r111 = r2.k;
        Intrinsics.checkNotNullExpressionValue(r111, "binding.tvReward");
        k.E(r111);
        return;
    L16:
        r2 = r110;
        goto L17
    L18:
        Iterator<T> r112 = r13.iterator();
        int r3 = 0;
    L20:
        if (r112.hasNext() == false) goto L39;
        Object r4 = r112.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L24;
        r.v();
    L24:
        String r6 = (String) r4;
        Dialog r7 = this.j;
        if (r7 != null) goto L27;
        Intrinsics.x("realDialog");
        r7 = null;
    L27:
        YYImageView r8 = new YYImageView(r7.getContext());
        if (r3 != 0) goto L30;
        int r9 = 0;
    L31:
        com.yy.hiyo.relation.databinding.b r10 = this.i;
        if (r10 != null) goto L34;
        Intrinsics.x("binding");
        r10 = null;
    L34:
        YYLinearLayout r11 = r10.j;
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(CommonExtensionsKt.d(70).intValue(), CommonExtensionsKt.d(70).intValue());
        r12.setMarginStart(r9);
        Unit r20 = Unit.a;
        r11.addView(r8, r12);
        com.yy.base.imageloader.g.C(r8, r6, 70, 70);
        r3 = r5;
        goto L20
    L30:
        r9 = CommonExtensionsKt.d(15).intValue();
        goto L31
    }

    private final void e() {
        com.yy.hiyo.relation.databinding.b r0 = this.i;
        com.yy.hiyo.relation.databinding.b r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        r0.h.setOnClickListener(new e(this));
        com.yy.hiyo.relation.databinding.b r2 = this.i;
        if (r2 != null) goto L8;
        Intrinsics.x("binding");
    L9:
        r1.b.setOnClickListener(new f(this));
        return;
    L8:
        r1 = r2;
        goto L9
    }

    private static final void f(SymbolUpgradeDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.h.a();
    }

    private static final void g(final SymbolUpgradeDialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.h.a();
        SelectAFriendSignReq r4 = new SelectAFriendSignReq.Builder().peer_uid(Long.valueOf(r2.a)).friend_sign_type(Integer.valueOf(r2.b.getType())).build();
        p0.a r0 = p0.a;
        Object r1 = net.ihago.ymicro.srv.cpadvanced.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r4, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.ymicro.srv.cpadvanced.a) ((l) r1)).c(r4).a().a(new SymbolUpgradeDialog$initListener$2$1(r2)).a(SymbolUpgradeDialog$initListener$2$2.INSTANCE);
    }

    private final void h() {
        e();
        String r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).avatar;
        com.yy.hiyo.relation.databinding.b r2 = this.i;
        com.yy.hiyo.relation.databinding.b r3 = null;
        if (r2 != null) goto L5;
        Intrinsics.x("binding");
        r2 = null;
    L5:
        com.yy.base.imageloader.g.C(r2.f, r1, 60, 60);
        String r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(this.a).avatar;
        com.yy.hiyo.relation.databinding.b r4 = this.i;
        if (r4 != null) goto L8;
        Intrinsics.x("binding");
        r4 = null;
    L8:
        com.yy.base.imageloader.g.C(r4.g, r0, 60, 60);
        com.yy.hiyo.relation.databinding.b r5 = this.i;
        if (r5 != null) goto L11;
        Intrinsics.x("binding");
        r5 = null;
    L11:
        com.yy.base.imageloader.g.C(r5.i, this.b.getSymbolIcon(), 60, 60);
        com.yy.hiyo.relation.databinding.b r6 = this.i;
        if (r6 != null) goto L14;
        Intrinsics.x("binding");
        r6 = null;
    L14:
        r6.m.setText(this.c);
        com.yy.hiyo.relation.databinding.b r7 = this.i;
        if (r7 != null) goto L17;
        Intrinsics.x("binding");
        r7 = null;
    L17:
        r7.l.setText(this.d);
        d(this.f);
        com.yy.hiyo.relation.databinding.b r8 = this.i;
        if (r8 != null) goto L20;
        Intrinsics.x("binding");
    L21:
        YYTextView r9 = r3.b;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.btnConfirm");
        if (this.g == false) goto L24;
        int r10 = 0;
    L25:
        r9.setVisibility(r10);
        return;
    L24:
        r10 = 8;
        goto L25
    L20:
        r3 = r8;
        goto L21
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ int getId() {
        return com.yy.framework.core.ui.dialog.frame.e.b(this);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r5) {
        Intrinsics.checkNotNullParameter(r5, "dialog");
        this.j = r5;
        LayoutInflater r0 = LayoutInflater.from(r5.getContext());
        Window r1 = r5.getWindow();
        com.yy.hiyo.relation.databinding.b r2 = null;
        if (r1 == null) goto L5;
        View r3 = r1.getDecorView();
    L7:
        if ((r3 instanceof ViewGroup) == false) goto L9;
        ViewGroup r4 = (ViewGroup) r3;
    L10:
        com.yy.hiyo.relation.databinding.b r6 = com.yy.hiyo.relation.databinding.b.c(r0, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(\n            Lay…iewGroup, false\n        )");
        this.i = r6;
        if (r6 != null) goto L13;
        Intrinsics.x("binding");
        r6 = null;
    L13:
        YYConstraintLayout r7 = r6.b();
        com.yy.hiyo.relation.databinding.b r8 = this.i;
        if (r8 != null) goto L16;
        Intrinsics.x("binding");
    L17:
        r5.setContentView(r7, r2.b().getLayoutParams());
        h();
        return;
    L16:
        r2 = r8;
        goto L17
    L9:
        r4 = null;
        goto L10
    L5:
        r3 = null;
        goto L7
    }
}
