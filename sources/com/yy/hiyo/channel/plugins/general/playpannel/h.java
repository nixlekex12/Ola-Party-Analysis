package com.yy.hiyo.channel.plugins.general.playpannel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class h extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.general.databinding.m d;

    @Nullable
    private View f;

    public h(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.general.databinding.m r6 = com.yy.hiyo.channel.plugins.general.databinding.m.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…MiniViewBinding::inflate)");
        this.d = r6;
        r3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.channel.plugins.general.databinding.m.b(r7, this);
        goto L7
    }

    private final void r3() {
        this.f = this.d.getRoot();
    }

    public final int getDefaultTop() {
        int r0 = this.d.d.getHeight();
        View r1 = this.f;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.getTop();
    L6:
        View r4 = this.f;
        if (r4 == null) goto L10;
        r2 = r4.getBottom();
    L10:
        return (r2 - r3) - (r0 * 2);
    L5:
        r3 = 0;
        goto L6
    }

    @NotNull
    public final RoundImageView getFirstAvatarView() {
        RoundImageView r0 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatarFirstSeat");
        return r0;
    }

    @Nullable
    public final View getMiniRoot() {
        return this.d.d;
    }

    public final int getMoveMaxTop() {
        int r0 = this.d.d.getHeight();
        View r1 = this.f;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.getTop();
    L6:
        View r4 = this.f;
        if (r4 == null) goto L10;
        r2 = r4.getBottom();
    L10:
        return (r2 - r3) - r0;
    L5:
        r3 = 0;
        goto L6
    }

    @NotNull
    public final YYTextView getOnlineNumView() {
        YYTextView r0 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.seatNum");
        return r0;
    }

    @NotNull
    public final RoundImageView getSecondAvatarView() {
        RoundImageView r0 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatarSecondSeat");
        return r0;
    }

    @NotNull
    public final RecycleImageView getTipIconView() {
        RecycleImageView r0 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.miniStatusIco");
        return r0;
    }

    @NotNull
    public final YYTextView getTipView() {
        YYTextView r0 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.playTypeTip");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
