package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.operation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.d1;
import com.yy.weight.bubble.BubbleStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GiftEffectLimitPopWindow {

    @NotNull
    private final Context a;

    @Nullable
    private com.yy.weight.bubble.g b;

    @NotNull
    private final com.yy.hiyo.channel.plugins.game.databinding.d c;

    @Nullable
    private Function1<? super Boolean, Unit> d;

    @Nullable
    private Integer e;

    @Nullable
    private String f;

    public GiftEffectLimitPopWindow(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this.a = r8;
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.game.databinding.d r9 = com.yy.hiyo.channel.plugins.game.databinding.d.c(r1);     // Catch: Exception -> L5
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
        r9 = com.yy.hiyo.channel.plugins.game.databinding.d.c(r10);
        goto L7
    }

    public static final /* synthetic */ Function1 a(GiftEffectLimitPopWindow r0) {
        return r0.d;
    }

    public static final /* synthetic */ String b(GiftEffectLimitPopWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ Integer c(GiftEffectLimitPopWindow r0) {
        return r0.e;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.game.databinding.d d(GiftEffectLimitPopWindow r0) {
        return r0.c;
    }

    public final void e() {
        com.yy.weight.bubble.g r0 = this.b;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        this.d = null;
    }

    public final void f(@NotNull View r2, int r3, @NotNull String r4, @NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, "anchor");
        Intrinsics.checkNotNullParameter(r4, "pluginId");
        Intrinsics.checkNotNullParameter(r5, "clickBlock");
        this.e = Integer.valueOf(r3);
        this.f = r4;
        this.d = r5;
        com.yy.weight.bubble.g r6 = this.b;
        if (r6 == null) goto L5;
        Boolean r7 = Boolean.valueOf(r6.isShowing());
    L7:
        if (com.yy.appbase.extension.a.a(r7) == false) goto L10;
        return;
    L10:
        if (r3 != 103) goto L15;
        if (Intrinsics.c(r4, "wangguojizhan_yuyinfang") == false) goto L15;
        String r8 = "key_wangguojizhan_limit_gift_effect";
    L19:
        if (d1.g(r8, false) == false) goto L21;
        YYImageView r9 = this.c.b;
        int r10 = R.drawable.icon_sync_on;
    L22:
        r9.setImageResource(r10);
        if (this.b != null) goto L25;
        this.b = new com.yy.weight.bubble.g(this.c.b(), this.c.b());
    L25:
        com.yy.weight.bubble.g r11 = this.b;
        if (r11 == null) goto L29;
        r11.r(r2, BubbleStyle.ArrowDirection.Up, CommonExtensionsKt.d(5).intValue());
        return;
    L29:
        return;
    L21:
        r9 = this.c.b;
        r10 = R.drawable.icon_sync_off;
    L15:
        if (r3 != 104) goto L17;
        r8 = "key_cloud_game_limit_gift_effect";
        goto L19
    L17:
        r8 = "key_bocai_limit_gift_effect";
        goto L19
    L5:
        r7 = null;
        goto L7
    }
}
