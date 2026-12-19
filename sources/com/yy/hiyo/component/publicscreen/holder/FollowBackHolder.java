package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowBackMsg;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.follow.ERelation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class FollowBackHolder extends d<FollowBackMsg> {

    @NotNull
    private final com.yy.hiyo.component.publicscreen.databinding.h r;

    public FollowBackHolder(@NotNull com.yy.hiyo.component.publicscreen.databinding.h r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b(), false);
        this.r = r3;
    }

    public static /* synthetic */ void e0(FollowBackMsg r0, FollowBackHolder r1, View r2) {
        i0(r0, r1, r2);
    }

    public static /* synthetic */ void f0(FollowBackHolder r0, FollowBackMsg r1, View r2) {
        k0(r0, r1, r2);
    }

    public static /* synthetic */ void g0(FollowBackHolder r0, FollowBackMsg r1, View r2) {
        j0(r0, r1, r2);
    }

    private static final void i0(final FollowBackMsg r6, final FollowBackHolder r7, View r8) {
        Intrinsics.checkNotNullParameter(r6, "$it");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).Bd(r6.getUid(), com.yy.hiyo.relation.base.follow.c.a.b("12"), new FollowBackHolder$bindView$1$1$1(r6, r7), FollowBackHolder$bindView$1$1$2.INSTANCE);
    }

    private static final void j0(FollowBackHolder r0, FollowBackMsg r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$it");
        r0.m0(r1);
    }

    private static final void k0(FollowBackHolder r0, FollowBackMsg r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$it");
        r0.m0(r1);
    }

    private final void m0(FollowBackMsg r4) {
        if (this.d == null) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.k;
        r0.obj = Long.valueOf(r4.getUid());
        com.yy.hiyo.component.publicscreen.callback.e r5 = this.d;
        Intrinsics.e(r5);
        r5.b(r0);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        h0((FollowBackMsg) r1, r2);
    }

    public void h0(@Nullable final FollowBackMsg r4, int r5) {
        super.A(r4, r5);
        if (r4 == null) goto L20;
        UserInfoKS r6 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r4.getUid());
        Intrinsics.checkNotNullExpressionValue(r6, "serviceOf<IUserInfoService>().getUserInfo(it.uid)");
        if (com.yy.appbase.extensions.f.f(r6) == true) goto L7;
    L9:
        String r0 = r6.avatar;
    L10:
        com.yy.base.imageloader.g.C(this.r.b, r0, 30, 30);
        this.r.f.setText(r6.nick);
        if (r4.getRelation() != ERelation.RELATION_FAN.getValue()) goto L17;
        RecycleImageView r7 = this.r.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.ivFollow");
        if ((!r4.getClicked()) == false) goto L15;
        int r1 = 0;
    L16:
        r7.setVisibility(r1);
    L18:
        this.r.c.setOnClickListener(new r1(r4, this));
        this.r.b.setOnClickListener(new s1(this, r4));
        this.r.f.setOnClickListener(new t1(this, r4));
        return;
    L15:
        r1 = 8;
        goto L16
    L17:
        RecycleImageView r8 = this.r.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.ivFollow");
        com.yy.weight.extensions.k.E(r8);
        goto L18
    L7:
        if (CommonExtensionsKt.k(r6.avatar3d) == false) goto L9;
        r0 = r6.avatar3d;
        goto L10
    }

    @NotNull
    public final com.yy.hiyo.component.publicscreen.databinding.h l0() {
        return this.r;
    }
}
