package com.yy.game.gamemodule.pkgame.tools.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.game.databinding.g0;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
final class PkGameToolResultBarItem extends FrameLayout {

    @NotNull
    private final g0 a;

    @JvmOverloads
    public PkGameToolResultBarItem(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        g0 r7 = g0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Pkg…tBarItemBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = g0.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ PkGameToolResultBarItem(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public final void a(@NotNull Pair<com.yy.game.gamemodule.pkgame.tools.g, Integer> r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        m.l("PkGameToolResultBar", "PkGameToolResultBarItem, setData " + r4, new Object[0]);
        RecycleImageView r0 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r0, "bind.icon");
        com.yy.weight.extensions.k.q(r0, r4.getFirst().g(), 44, 44);
        YYTextView r1 = this.a.c;
        if (r4.getSecond().intValue() > 999) goto L5;
        String r5 = "x " + r4.getSecond().intValue();
    L6:
        r1.setText(r5);
        return;
    L5:
        r5 = "x 999+";
        goto L6
    }
}
