package com.yy.hiyo.festival.screen.room;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.base.widget.FestivalCropBgView;
import com.yy.hiyo.channel.base.widget.FestivalCropWebPView;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ScreenBgView extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.festival.databinding.a a;

    @JvmOverloads
    public ScreenBgView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.festival.databinding.a r7 = com.yy.hiyo.channel.plugins.festival.databinding.a.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…enBgViewBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.festival.databinding.a.b(r8, this);
        goto L7
    }

    public final void gc(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        if (o.r(r6) == false) goto L5;
        FestivalCropBgView r0 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.cropBgView");
        k.E(r0);
        FestivalCropWebPView r1 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.webpBgView");
        k.Y(r1);
        ImageView r2 = this.a.c;
    L6:
        g.C(r2, r6, 360, 830);
        return;
    L5:
        FestivalCropBgView r3 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.cropBgView");
        k.Y(r3);
        FestivalCropWebPView r4 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.webpBgView");
        k.E(r4);
        r2 = this.a.b;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
