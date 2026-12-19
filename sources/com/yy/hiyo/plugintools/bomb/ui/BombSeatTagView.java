package com.yy.hiyo.plugintools.bomb.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.base.bean.l0;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import com.yy.hiyo.plugintools.base.bomb.STATUS;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BombSeatTagView extends YYConstraintLayout implements com.yy.hiyo.channel.cbase.plugintools.b {

    @NotNull
    private final com.yy.hiyo.plugintools.databinding.m d;

    @NotNull
    private final kotlin.j f;

    @Nullable
    private BombModuleData g;

    @Nullable
    private l0 h;

    public BombSeatTagView(@NotNull Context r5) {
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
        this.f = kotlin.k.b(new BombSeatTagView$binder$2(this));
        r7.b.setBackgroundResource(R.drawable.icon_bomb_tag);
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
        if (this.h == null) goto L18;
        BombModuleData r0 = this.g;
        if (r0 == null) goto L18;
        Intrinsics.e(r0);
        if (r0.getStatus() == STATUS.FIRST_SEAT.getValue()) goto L11;
        com.yy.weight.extensions.k.E(this);
        return;
    L11:
        BombModuleData r1 = this.g;
        Intrinsics.e(r1);
        long r2 = r1.getFirstSeatUid();
        l0 r3 = this.h;
        Intrinsics.e(r3);
        if (r2 != r3.uid()) goto L16;
        BombModuleData r4 = this.g;
        Intrinsics.e(r4);
        com.yy.base.event.kvo.list.a<Integer> r5 = r4.getSeatData().getSelectSeatList();
        l0 r6 = this.h;
        Intrinsics.e(r6);
        if (r5.contains(Integer.valueOf(r6.index())) == false) goto L16;
        com.yy.weight.extensions.k.Y(this);
        return;
    L16:
        com.yy.weight.extensions.k.E(this);
        return;
    L18:
        com.yy.weight.extensions.k.E(this);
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
    L13:
        getBinder().a();
        this.h = null;
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "key_bomb_status", sourceClass = BombModuleData.class)
    public final void onStatusChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (((Integer) r2.o()) == null) goto L6;
        r3();
        return;
    }

    @KvoMethodAnnotation(name = "key_bomb_first_seat", sourceClass = BombModuleData.class)
    public final void onUserUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (((Long) r2.o()) == null) goto L6;
        r3();
        return;
    }

    public final void setPunishmentData(@NotNull BombModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.g = r2;
        getBinder().d(r2);
    }
}
