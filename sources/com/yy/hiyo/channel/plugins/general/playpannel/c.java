package com.yy.hiyo.channel.plugins.general.playpannel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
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
public final class c extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.general.databinding.l d;

    public c(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.general.databinding.l r6 = com.yy.hiyo.channel.plugins.general.databinding.l.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…SeatViewBinding::inflate)");
        this.d = r6;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.channel.plugins.general.databinding.l.b(r7, this);
        goto L7
    }

    @NotNull
    public final RoundImageView getAvatar() {
        RoundImageView r0 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivAvatar");
        return r0;
    }

    @NotNull
    public final RoundImageView getAvatarBg() {
        RoundImageView r0 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatarBg");
        return r0;
    }

    public final int getDefaultTop() {
        int r0 = this.d.l.getHeight();
        View r1 = this.d.getRoot();
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.getTop();
    L6:
        View r4 = this.d.getRoot();
        if (r4 == null) goto L10;
        r2 = r4.getBottom();
    L10:
        return (r2 - r3) - (r0 * 2);
    L5:
        r3 = 0;
        goto L6
    }

    @NotNull
    public final YYConstraintLayout getEmptySeat() {
        YYConstraintLayout r0 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.emptyWaitGroup");
        return r0;
    }

    @NotNull
    public final RecycleImageView getEmptySeatIcon() {
        RecycleImageView r0 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivSeatIcon");
        return r0;
    }

    @Nullable
    public final View getMiniRoot() {
        return this.d.l;
    }

    public final int getMoveMaxTop() {
        int r0 = this.d.l.getHeight();
        View r1 = this.d.getRoot();
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.getTop();
    L6:
        View r4 = this.d.getRoot();
        if (r4 == null) goto L10;
        r2 = r4.getBottom();
    L10:
        return (r2 - r3) - r0;
    L5:
        r3 = 0;
        goto L6
    }

    @NotNull
    public final YYTextView getSpeakNick() {
        YYTextView r0 = this.d.o;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvNick");
        return r0;
    }

    @NotNull
    public final RecycleImageView getTipIconView() {
        RecycleImageView r0 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.miniStatusIco");
        return r0;
    }

    @NotNull
    public final YYTextView getTipView() {
        YYTextView r0 = this.d.n;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.playTypeTip");
        return r0;
    }

    @NotNull
    public final ImageListView getWaitSeatListView() {
        ImageListView r0 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.imageList");
        return r0;
    }

    @NotNull
    public final YYTextView getWaitSeatNumView() {
        YYTextView r0 = this.d.p;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvOnWaitNum");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
