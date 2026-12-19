package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyGetLuckyBagMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class h1 extends d<FamilyGetLuckyBagMsg> {

    @NotNull
    private final View r;
    private final boolean s;

    @NotNull
    private final String t;

    @Nullable
    private final YYThemeTextView u;

    @Nullable
    private final YYThemeTextView v;

    @NotNull
    private final androidx.lifecycle.u<com.yy.hiyo.channel.base.bean.family.b> w;

    public h1(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "rootView");
        super(r2, false);
        this.r = r2;
        this.s = r3;
        if (r3 == false) goto L5;
        String r4 = "2";
    L6:
        this.t = r4;
        YYThemeTextView r5 = (YYThemeTextView) r2.findViewById(R.id.msg_get_btn);
        this.u = r5;
        this.v = (YYThemeTextView) r2.findViewById(R.id.msg_content);
        this.w = new f1(this);
        if (r5 == null) goto L10;
        r5.setOnClickListener(new g1(this));
        return;
    L10:
        return;
    L5:
        r4 = "1";
        goto L6
    }

    public static /* synthetic */ void e0(h1 r0, View r1) {
        g0(r0, r1);
    }

    public static /* synthetic */ void f0(h1 r0, com.yy.hiyo.channel.base.bean.family.b r1) {
        i0(r0, r1);
    }

    private static final void g0(h1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.component.publicscreen.callback.e r4 = r2.d;
        if (r4 == null) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.V;
        r4.b(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "blessing_bag_message_click").p("pg_location", r2.t));
        return;
    }

    private static final void i0(h1 r7, com.yy.hiyo.channel.base.bean.family.b r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (r8 != null) goto L7;
        FamilyGetLuckyBagMsg r9 = r7.E();
        Intrinsics.checkNotNullExpressionValue(r9, "itemMsg");
        k0(r7, r9, null, true, 2, null);
        return;
    L7:
        if (Intrinsics.c(r8.b(), r7.E().getBagId()) == true) goto L9;
    L12:
        FamilyGetLuckyBagMsg r10 = r7.E();
        Intrinsics.checkNotNullExpressionValue(r10, "itemMsg");
        k0(r7, r10, null, true, 2, null);
        return;
    L9:
        if (r8.e() == true) goto L12;
        FamilyGetLuckyBagMsg r1 = r7.E();
        Intrinsics.checkNotNullExpressionValue(r1, "itemMsg");
        StringBuilder r0 = new StringBuilder();
        r0.append(r8.f());
        r0.append('/');
        r0.append(r8.a());
        r7.j0(r1, r0.toString(), false);
    }

    private final void j0(FamilyGetLuckyBagMsg r2, String r3, boolean r4) {
        if (kotlin.text.h.C(r3) == false) goto L7;
        YYThemeTextView r5 = this.v;
        if (r5 == null) goto L14;
        com.yy.weight.extensions.k.J(r5);
    L14:
        r2.setValue("alreadyReceived", Boolean.valueOf(r4));
        return;
    L7:
        YYThemeTextView r0 = this.v;
        if (r0 == null) goto L10;
        com.yy.weight.extensions.k.Y(r0);
    L10:
        YYThemeTextView r1 = this.v;
        if (r1 == null) goto L14;
        r1.setText(r3);
        goto L14
    }

    static /* synthetic */ void k0(h1 r0, FamilyGetLuckyBagMsg r1, String r2, boolean r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.j0(r1, r2, r3);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        h0((FamilyGetLuckyBagMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void N() {
        super.N();
        com.yy.base.logger.m.l("FamilyGetLuckyBagHolder", "onViewDetachedFromWindow", new Object[0]);
        com.yy.hiyo.channel.base.service.f0 r0 = (com.yy.hiyo.channel.base.service.f0) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.f0.class);
        if (r0 == null) goto L7;
        androidx.lifecycle.t<com.yy.hiyo.channel.base.bean.family.b> r1 = r0.l9();
        if (r1 == null) goto L7;
        r1.o(this.w);
    L7:
        this.q.a();
    }

    public void h0(@NotNull FamilyGetLuckyBagMsg r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "newData");
        super.A(r2, r3);
        this.q.e(RemoteMessageConst.MessageBody.MSG, r2);
        if (this.k == null) goto L9;
        com.yy.hiyo.channel.base.service.f0 r4 = (com.yy.hiyo.channel.base.service.f0) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.f0.class);
        if (r4 == null) goto L9;
        androidx.lifecycle.t<com.yy.hiyo.channel.base.bean.family.b> r5 = r4.l9();
        if (r5 == null) goto L9;
        r5.j(this.k, this.w);
    L9:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "blessing_bag_message_show").p("pg_location", this.t));
    }

    @KvoMethodAnnotation(name = "alreadyReceived", sourceClass = FamilyGetLuckyBagMsg.class, thread = 1)
    public final void onGetLuckyBagStatusUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        if (E().getAlreadyReceived() == false) goto L7;
        YYThemeTextView r3 = this.u;
        if (r3 == null) goto L12;
        r3.setEnabled(false);
        int r0 = R.drawable.shape_family_get_lucky_bag_btn_gray;
    L10:
        r3.setBackgroundResource(r0);
        return;
    L12:
        return;
    L7:
        r3 = this.u;
        if (r3 == null) goto L13;
        r3.setEnabled(true);
        r0 = R.drawable.shape_family_get_lucky_bag_btn;
        goto L10
    }
}
