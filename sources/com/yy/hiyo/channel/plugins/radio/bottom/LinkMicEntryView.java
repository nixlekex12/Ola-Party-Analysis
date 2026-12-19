package com.yy.hiyo.channel.plugins.radio.bottom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LiveData;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LinkMicEntryView extends AbsLinkMicEntryView {

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.databinding.a i;

    @JvmOverloads
    public LinkMicEntryView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.radio.databinding.a r7 = com.yy.hiyo.channel.plugins.radio.databinding.a.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Cha…kMicAnimBinding::inflate)");
        this.i = r7;
        r7.f.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.radio.databinding.a.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ LinkMicEntryView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView
    public void B3(int r5) {
        if (r5 > 0) goto L5;
        YYLinearLayout r6 = this.i.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.waitCountTextLy");
        com.yy.weight.extensions.k.E(r6);
        RecycleImageView r7 = this.i.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.linkMicIcon");
        com.yy.weight.extensions.k.Y(r7);
        return;
    L5:
        if (r5 <= 99) goto L7;
        YYTextView r2 = this.i.f;
        String r3 = "99";
    L8:
        r2.setText(r3);
        YYLinearLayout r4 = this.i.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.waitCountTextLy");
        com.yy.weight.extensions.k.Y(r4);
        RecycleImageView r1 = this.i.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.linkMicIcon");
        com.yy.weight.extensions.k.E(r1);
        com.yy.hiyo.channel.cbase.channelhiido.f.a.N0(r5);
        return;
    L7:
        r2 = this.i.f;
        r3 = String.valueOf(r5);
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView
    public void K3(@NotNull LiveData<Integer> r2, @NotNull com.yy.hiyo.mvp.base.i r3) {
        Intrinsics.checkNotNullParameter(r2, "waitCount");
        Intrinsics.checkNotNullParameter(r3, "owner");
        super.K3(r2, r3);
        YYLinearLayout r4 = this.i.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.waitCountTextLy");
        com.yy.weight.extensions.k.E(r4);
        RecycleImageView r5 = this.i.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.linkMicIcon");
        com.yy.weight.extensions.k.Y(r5);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView
    public void M3(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "avatar");
        com.yy.base.logger.m.l("LinkMicBottom", "startWaitAnim", new Object[0]);
        ViewParent r1 = this.i.c.getParent();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r2 = (ViewGroup) r1;
        r2.setClipChildren(false);
        r2.setClipToPadding(false);
        YYSvgaImageView r0 = this.i.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatarSvga");
        com.yy.weight.extensions.k.Y(r0);
        YYSvgaImageView r3 = this.i.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.avatarSvga");
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.linkmic.base.a.a;
        Intrinsics.checkNotNullExpressionValue(r4, "link_mic_speak");
        ViewExtensionsKt.k(r3, r4);
        this.i.c.A();
        CircleImageView r6 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.avatarIcon");
        com.yy.weight.extensions.k.Y(r6);
        CircleImageView r7 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.avatarIcon");
        com.yy.weight.extensions.k.s(r7, r5 + x1.r());
        super.M3(r5);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView
    public void O3() {
        com.yy.base.logger.m.l("LinkMicBottom", "stopWaitAnim", new Object[0]);
        this.i.c.J(true);
        YYSvgaImageView r0 = this.i.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatarSvga");
        com.yy.weight.extensions.k.E(r0);
        CircleImageView r1 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.avatarIcon");
        com.yy.weight.extensions.k.E(r1);
        ViewParent r2 = this.i.c.getParent();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r3 = (ViewGroup) r2;
        r3.setClipChildren(true);
        r3.setClipToPadding(true);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView
    public void P3(boolean r1, long r2) {
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView
    public void setIconBackgroundResource(int r2) {
        this.i.d.setBackgroundResource(r2);
    }
}
