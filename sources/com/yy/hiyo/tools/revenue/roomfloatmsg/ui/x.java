package com.yy.hiyo.tools.revenue.roomfloatmsg.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class x extends d {

    @NotNull
    private final com.yy.hiyo.tools.revenue.databinding.g y;

    public static final class a implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ x a;

        a(x r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(x r0) {
            c(r0);
        }

        private static final void c(x r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r1.exit();
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r5) {
            Intrinsics.checkNotNullParameter(r5, "followStatus");
            this.a.getMUiCallback().z9(this.a.getFloatMsgInfo());
            com.yy.hiyo.channel.cbase.channelhiido.a.a.W();
            final x r0 = this.a;
            com.yy.base.taskexecutor.u.X(new w(r0), 1000);
            return com.yy.hiyo.relation.base.follow.view.a.C2278a.a(this, r5);
        }
    }

    public x(@NotNull Context r4, @NotNull com.yy.hiyo.tools.revenue.roomfloatmsg.a r5, @NotNull com.yy.hiyo.channel.module.follow.bean.a r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "msgInfo");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r4, r5, r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.tools.revenue.databinding.g r10 = com.yy.hiyo.tools.revenue.databinding.g.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Flo…llowViewBinding::inflate)");
        this.y = r10;
        setLlContainer(r10.b);
        S3();
        ViewGroup r11 = getLlContainer();
        if (r11 == null) goto L10;
        r11.setOnClickListener(new u());
    L10:
        r10.c.setClickInterceptor(new a(this));
        r10.d.setOnClickListener(new v(this));
        if ((getFloatMsgInfo() instanceof com.yy.hiyo.channel.module.follow.bean.a) == false) goto L20;
        com.yy.appbase.roomfloat.a r12 = getFloatMsgInfo();
        if ((r12 instanceof com.yy.hiyo.channel.module.follow.bean.a) == false) goto L15;
        com.yy.hiyo.channel.module.follow.bean.a r13 = (com.yy.hiyo.channel.module.follow.bean.a) r12;
    L16:
        if (r13 == null) goto L18;
        long r14 = r13.f();
    L19:
        setMDuration(r14);
        goto L20
    L18:
        r14 = 10000;
        goto L19
    L15:
        r13 = null;
    L20:
        K3();
        L3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r15 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r10 = com.yy.hiyo.tools.revenue.databinding.g.b(r15, this);
        goto L7
    }

    public static /* synthetic */ void O3(View r0) {
        Q3(r0);
    }

    public static /* synthetic */ void P3(x r0, View r1) {
        R3(r0, r1);
    }

    private static final void Q3(View r0) {
    }

    private static final void R3(x r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.exit();
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d
    public void J3() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.X();
    }

    public final void S3() {
        if ((getFloatMsgInfo() instanceof com.yy.hiyo.channel.module.follow.bean.a) == false) goto L8;
        com.yy.appbase.roomfloat.a r0 = getFloatMsgInfo();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.module.follow.bean.FloatMsgFollowInfo");
        UserInfoKS r1 = ((com.yy.hiyo.channel.module.follow.bean.a) r0).c0();
        if (r1 == null) goto L8;
        com.yy.base.imageloader.g.R(this.y.f, r1.avatar, R.drawable.ico_hago);
        this.y.c.lc(r1.uid, com.yy.hiyo.relation.base.follow.c.a.b("7"));
    L8:
        if (TextUtils.isEmpty(getFloatMsgInfo().d()) == true) goto L10;
        this.y.g.setText(getFloatMsgInfo().d());
        this.y.g.setVisibility(0);
    L10:
        this.y.h.setText(getFloatMsgInfo().z());
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d
    public void show() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Y();
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d
    public void u3() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.X();
    }
}
