package com.yy.hiyo.game.framework.match;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class h extends YYFrameLayout {

    @Nullable
    private a a;

    @NotNull
    private final com.yy.hiyo.game.framework.databinding.h b;

    @NotNull
    private final Runnable c;

    public interface a {
        @NotNull
        List<String> a();

        void c();
    }

    public h(@Nullable Context r5) {
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.game.framework.databinding.h r7 = com.yy.hiyo.game.framework.databinding.h.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Mat…ngLayoutBinding::inflate)");
        this.b = r7;
        lc();
        this.c = new f(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.game.framework.databinding.h.c(r8, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(h r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void hc(h r0) {
        jc(r0);
    }

    private static final void jc(h r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b.f.setVisibility(0);
    }

    private final void lc() {
        this.b.f.setOnClickListener(new g(this));
    }

    private static final void mc(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.a;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    @Nullable
    public final a getListener() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        u.X(this.c, 3000);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.h.c();
        u.Y(this.c);
    }

    public void pc(@NotNull GameInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "gameInfo");
        com.yy.base.imageloader.g.Q(this.b.b, r3.getIconUrl());
        this.b.c.setText(r3.getGname());
        a r4 = this.a;
        if (r4 == null) goto L6;
        this.b.h.a(r4.a());
        this.b.h.b();
        return;
    }

    public void qc(int r7) {
        YYTextView r0 = this.b.i;
        d0 r1 = d0.a;
        String r2 = x0.k(R.string.game_percent);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.game_percent)");
        String r3 = String.format(r2, Arrays.copyOf(new Object[]{String.valueOf(r7)}, 1));
        Intrinsics.checkNotNullExpressionValue(r3, "format(format, *args)");
        r0.setText(r3);
        this.b.d.setProgress(r7);
    }

    public final void setListener(@Nullable a r1) {
        this.a = r1;
    }
}
