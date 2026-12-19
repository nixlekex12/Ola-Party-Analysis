package com.yy.game.gamemodule.pkgame.tools.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.yy.base.logger.m;
import com.yy.game.databinding.f0;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkGameToolResultBar extends FrameLayout {

    @NotNull
    private final f0 a;

    @JvmOverloads
    public PkGameToolResultBar(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        f0 r7 = f0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Pkg…esultBarBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = f0.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ PkGameToolResultBar(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public final void setData(@NotNull List<Pair<com.yy.game.gamemodule.pkgame.tools.g, Integer>> r6) {
        Intrinsics.checkNotNullParameter(r6, "list");
        m.l("PkGameToolResultBar", "PkGameToolResultBar, setData list:" + r6, new Object[0]);
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Pair<com.yy.game.gamemodule.pkgame.tools.g, Integer> r0 = (Pair) r7.next();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        PkGameToolResultBarItem r1 = new PkGameToolResultBarItem(r2, null, 2, null);
        r1.a(r0);
        this.a.b.addView(r1);
        goto L4
    }
}
