package com.yy.hiyo.plugintools.budredhead.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.channel.base.bean.l0;
import com.yy.hiyo.plugintools.base.budredhead.BudRedheadModuleData;
import com.yy.hiyo.plugintools.base.budredhead.BudRedheadPunishmentData;
import com.yy.hiyo.plugintools.base.budredhead.STATUS;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PunishmentTagView extends YYConstraintLayout implements com.yy.hiyo.channel.cbase.plugintools.b {

    @NotNull
    private final com.yy.hiyo.plugintools.databinding.m d;

    @NotNull
    private final kotlin.j f;

    @Nullable
    private BudRedheadModuleData g;

    @Nullable
    private l0 h;

    public PunishmentTagView(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.plugintools.databinding.m r7 = com.yy.hiyo.plugintools.databinding.m.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…mentViewBinding::inflate)");
        this.d = r7;
        this.f = kotlin.k.b(new PunishmentTagView$binder$2(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.plugintools.databinding.m.c(r8, this, true);
        goto L7
    }

    private final com.yy.base.event.kvo.helper.a getBinder() {
        return (com.yy.base.event.kvo.helper.a) this.f.getValue();
    }

    private final void r3() {
        BudRedheadModuleData r0 = this.g;
        if (r0 != null) goto L5;
    L25:
        com.yy.weight.extensions.k.E(this);
        return;
    L5:
        if (this.h == null) goto L25;
        Intrinsics.e(r0);
        if (r0.getStatus() == STATUS.RESULT.getValue()) goto L11;
        com.yy.weight.extensions.k.E(this);
        return;
    L11:
        BudRedheadModuleData r1 = this.g;
        Intrinsics.e(r1);
        UserInfo r2 = r1.getPunishmentData().getUser();
        if (r2 == null) goto L14;
        Long r3 = r2.uid;
    L15:
        l0 r4 = this.h;
        Intrinsics.e(r4);
        long r5 = r4.uid();
        if (r3 != null) goto L19;
    L23:
        com.yy.weight.extensions.k.E(this);
        return;
    L19:
        if (r3.longValue() != r5) goto L23;
        BudRedheadModuleData r6 = this.g;
        Intrinsics.e(r6);
        com.yy.base.event.kvo.list.a<Integer> r7 = r6.getSeatData().getSelectSeatList();
        l0 r8 = this.h;
        Intrinsics.e(r8);
        if (r7.contains(Integer.valueOf(r8.index())) == false) goto L23;
        com.yy.weight.extensions.k.Y(this);
        return;
    L14:
        r3 = null;
        goto L15
    }

    @Override // com.yy.hiyo.channel.cbase.plugintools.b
    public void c(@NotNull l0 r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.h = r2;
        r3();
    }

    @Override // com.yy.hiyo.channel.cbase.plugintools.b
    public void destroy() {
        if (getParent() != null) goto L5;
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "key_bud_redhead_cp_type", sourceClass = BudRedheadModuleData.class)
    public final void onBudPlayTypeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.booleanValue() == false) goto L7;
        YYImageView r4 = this.d.b;
        int r0 = R.drawable.icon_bud_redhead_new;
    L8:
        r4.setBackgroundResource(r0);
        return;
    L7:
        r4 = this.d.b;
        r0 = R.drawable.icon_bud_redhead;
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getBinder().a();
        this.h = null;
        this.g = null;
    }

    @KvoMethodAnnotation(name = "key_bud_redhead_status", sourceClass = BudRedheadModuleData.class)
    public final void onStatusChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (((Integer) r2.o()) == null) goto L6;
        r3();
        return;
    }

    @KvoMethodAnnotation(name = "key_punishment_user", sourceClass = BudRedheadPunishmentData.class)
    public final void onUserUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (((UserInfo) r2.o()) == null) goto L6;
        r3();
        return;
    }

    public final void setPunishmentData(@NotNull BudRedheadModuleData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.g = r3;
        getBinder().d(r3);
        getBinder().d(r3.getPunishmentData());
        getBinder().d(r3.getSeatData());
    }
}
