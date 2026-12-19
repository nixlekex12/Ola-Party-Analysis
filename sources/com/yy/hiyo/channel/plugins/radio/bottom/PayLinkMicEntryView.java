package com.yy.hiyo.channel.plugins.radio.bottom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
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
public final class PayLinkMicEntryView extends AbsLinkMicEntryView {

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.databinding.b i;
    private int j;

    @JvmOverloads
    public PayLinkMicEntryView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.radio.databinding.b r7 = com.yy.hiyo.channel.plugins.radio.databinding.b.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Cha…kMicAnimBinding::inflate)");
        this.i = r7;
        r7.k.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.radio.databinding.b.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ PayLinkMicEntryView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.databinding.b Q3(PayLinkMicEntryView r0) {
        return r0.i;
    }

    private final void R3() {
        if (z3() == false) goto L6;
        return;
    L6:
        if (y3() == true) goto L8;
    L10:
        CircleImageView r0 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatarIcon");
        com.yy.weight.extensions.k.E(r0);
        return;
    L8:
        if (this.j <= 0) goto L10;
        w3(new PayLinkMicEntryView$checkShowTopOneAvatar$1(this));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView
    public void B3(int r6) {
        this.j = r6;
        int r0 = R.string.radio_link_mic_setting_audience_tips;
        if (r6 > 0) goto L5;
        YYLinearLayout r7 = this.i.l;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.waitCountTextLy");
        com.yy.weight.extensions.k.E(r7);
        RecycleImageView r8 = this.i.d;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.linkMicIcon");
        com.yy.weight.extensions.k.Y(r8);
        if (y3() == false) goto L17;
        YYTextView r9 = this.i.j;
        r0 = R.string.radio_link_mic_setting_tips;
    L18:
        r9.setText(x0.k(r0));
        R3();
        return;
    L17:
        r9 = this.i.j;
        goto L18
    L5:
        if (r6 <= 99) goto L7;
        YYTextView r3 = this.i.k;
        String r4 = "99";
    L8:
        r3.setText(r4);
        if (z3() == true) goto L11;
        YYLinearLayout r5 = this.i.l;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.waitCountTextLy");
        com.yy.weight.extensions.k.Y(r5);
    L11:
        RecycleImageView r2 = this.i.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.linkMicIcon");
        com.yy.weight.extensions.k.E(r2);
        com.yy.hiyo.channel.cbase.channelhiido.f.a.N0(r6);
        if (y3() == false) goto L17;
        r9 = this.i.j;
        r0 = R.string.btn_view_channels;
        goto L18
    L7:
        r3 = this.i.k;
        r4 = String.valueOf(r6);
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView
    public void C3(@NotNull String r3, @NotNull f r4, @NotNull com.yy.hiyo.mvp.base.i r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "presenter");
        Intrinsics.checkNotNullParameter(r5, "owner");
        super.C3(r3, r4, r5);
        Long r6 = ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class)).getAnchorLinkMicPrice(r3).f();
        if (r6 != null) goto L5;
        r6 = 0L;
    L5:
        long r0 = r6.longValue();
        P3(r4.N(), r0);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView
    public void K3(@NotNull LiveData<Integer> r2, @NotNull com.yy.hiyo.mvp.base.i r3) {
        Intrinsics.checkNotNullParameter(r2, "waitCount");
        Intrinsics.checkNotNullParameter(r3, "owner");
        super.K3(r2, r3);
        YYLinearLayout r4 = this.i.l;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.waitCountTextLy");
        com.yy.weight.extensions.k.E(r4);
        RecycleImageView r5 = this.i.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.linkMicIcon");
        com.yy.weight.extensions.k.Y(r5);
        if (y3() == false) goto L5;
        YYTextView r6 = this.i.j;
        int r7 = R.string.btn_view_channels;
    L6:
        r6.setText(x0.k(r7));
        return;
    L5:
        r6 = this.i.j;
        r7 = R.string.radio_link_mic_setting_audience_tips;
        goto L6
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
        YYLinearLayout r0 = this.i.l;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.waitCountTextLy");
        com.yy.weight.extensions.k.E(r0);
        YYSvgaImageView r3 = this.i.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.avatarSvga");
        com.yy.weight.extensions.k.Y(r3);
        YYSvgaImageView r4 = this.i.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.avatarSvga");
        com.yy.hiyo.dyres.inner.d r6 = com.yy.hiyo.linkmic.base.a.a;
        Intrinsics.checkNotNullExpressionValue(r6, "link_mic_speak");
        ViewExtensionsKt.k(r4, r6);
        this.i.c.A();
        CircleImageView r7 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.avatarIcon");
        com.yy.weight.extensions.k.Y(r7);
        CircleImageView r8 = this.i.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.avatarIcon");
        com.yy.weight.extensions.k.q(r8, r5, 36, 36);
        super.M3(r5);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView
    public void O3() {
        com.yy.base.logger.m.l("LinkMicBottom", "stopWaitAnim", new Object[0]);
        this.i.c.J(true);
        YYSvgaImageView r0 = this.i.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatarSvga");
        com.yy.weight.extensions.k.E(r0);
        if (y3() == true) goto L5;
    L7:
        R3();
        ViewParent r1 = this.i.c.getParent();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r2 = (ViewGroup) r1;
        r2.setClipChildren(true);
        r2.setClipToPadding(true);
        return;
    L5:
        if (this.j <= 0) goto L7;
        YYLinearLayout r3 = this.i.l;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.waitCountTextLy");
        com.yy.weight.extensions.k.Y(r3);
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView
    public void P3(boolean r5, long r6) {
        if (r6 <= 0) goto L5;
        this.i.i.setText(String.valueOf(r6));
        YYImageView r7 = this.i.g;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.linkMicPriceSettingIv");
        com.yy.weight.extensions.k.Y(r7);
    L7:
        if (r5 == true) goto L9;
        YYLinearLayout r8 = this.i.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.linkMicPriceSettingLy");
        com.yy.weight.extensions.k.Y(r8);
        YYTextView r9 = this.i.j;
        int r10 = R.string.radio_link_mic_setting_audience_tips;
    L10:
        r9.setText(x0.k(r10));
        return;
    L9:
        YYLinearLayout r11 = this.i.h;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.linkMicPriceSettingLy");
        com.yy.weight.extensions.k.E(r11);
        r9 = this.i.j;
        r10 = R.string.radio_link_mic_setting_tips;
        goto L10
    L5:
        this.i.i.setText(x0.k(R.string.short_tips_free));
        YYImageView r12 = this.i.g;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.linkMicPriceSettingIv");
        com.yy.weight.extensions.k.E(r12);
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.AbsLinkMicEntryView
    public void setIconBackgroundResource(int r1) {
    }
}
