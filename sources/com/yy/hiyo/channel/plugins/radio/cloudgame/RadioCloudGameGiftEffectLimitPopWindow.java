package com.yy.hiyo.channel.plugins.radio.cloudgame;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.d1;
import com.yy.weight.bubble.BubbleStyle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RadioCloudGameGiftEffectLimitPopWindow {

    @NotNull
    private final Context a;

    @Nullable
    private com.yy.weight.bubble.g b;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.databinding.l c;

    public RadioCloudGameGiftEffectLimitPopWindow(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this.a = r8;
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.radio.databinding.l r9 = com.yy.hiyo.channel.plugins.radio.databinding.l.c(r1);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(context, …opWindowBinding::inflate)");
        this.c = r9;
        com.yy.weight.extensions.k.k(r9.b, 0, new AnonymousClass1(this), 1, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.channel.plugins.radio.databinding.l.c(r10);
        goto L7
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.databinding.l a(RadioCloudGameGiftEffectLimitPopWindow r0) {
        return r0.c;
    }

    public final void b(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "anchor");
        com.yy.weight.bubble.g r0 = this.b;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isShowing());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L10;
        return;
    L10:
        if (d1.g("key_radio_cloud_game_limit_gift_effect", false) == false) goto L12;
        YYImageView r2 = this.c.b;
        int r3 = R.drawable.icon_radio_cloud_game_gift_sync_on;
    L13:
        r2.setImageResource(r3);
        if (this.b != null) goto L16;
        this.b = new com.yy.weight.bubble.g(this.c.b(), this.c.b());
    L16:
        com.yy.weight.bubble.g r5 = this.b;
        if (r5 == null) goto L20;
        r5.r(r4, BubbleStyle.ArrowDirection.Up, CommonExtensionsKt.d(5).intValue());
        return;
    L20:
        return;
    L12:
        r2 = this.c.b;
        r3 = R.drawable.icon_radio_cloud_game_gift_sync_off;
        goto L13
    L5:
        r1 = null;
        goto L7
    }
}
