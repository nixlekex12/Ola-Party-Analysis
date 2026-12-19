package com.yy.hiyo.channel.plugins.cloudgame;

import android.content.Context;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class y extends YYRelativeLayout {

    @NotNull
    public static final a c = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.cloudgame.databinding.f a;

    @NotNull
    private final b b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements Runnable {
        private long a;
        final /* synthetic */ y b;

        b(y r1) {
            this.b = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.isAttachToWindow() == true) goto L5;
            return;
        L5:
            long r0 = this.a + ((((long) kotlin.ranges.l.l(new IntRange(0, 10), Random.Default)) * 100) + 1000);
            this.a = r0;
            int r1 = (int) ((Math.atan(r0 / 3000.0d) / 1.5707963267948966d) * ((double) 100));
            y.S(this.b).h.setProgress(r1);
            YYTextView r2 = y.S(this.b).i;
            StringBuilder r8 = new StringBuilder();
            r8.append(r1);
            r8.append('%');
            r2.setText(x0.l(R.string.downloading_progress, new Object[]{r8.toString()}));
            com.yy.base.thread.c.f(1, this, 1000);
        }
    }

    static {
        c = new a(null);
    }

    public y(@NotNull Context r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "gid");
        super(r5);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.cloudgame.databinding.f r8 = com.yy.hiyo.channel.plugins.cloudgame.databinding.f.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…meStatusBinding::inflate)");
        this.a = r8;
        this.b = new b(this);
        T(r6);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.cloudgame.databinding.f.c(r9, this, true);
        goto L7
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.cloudgame.databinding.f S(y r0) {
        return r0.a;
    }

    private final void T(String r3) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L7;
        GameInfo r2 = r1.getGameInfoByGid(r3);
    L8:
        if (r2 != null) goto L11;
        com.yy.base.logger.m.d("CloudGameLoadingView", "init game info is null: " + r3, new Object[0]);
        return;
    L11:
        this.a.g.setText(r2.getGname());
        com.yy.base.imageloader.g.Q(this.a.d, r2.getIconUrl());
        return;
    L7:
        r2 = null;
        goto L8
    }

    private final void W() {
        X();
        this.a.i.setText(x0.l(R.string.downloading_progress, new Object[]{"0%"}));
        this.a.h.setProgress(0);
        com.yy.base.thread.c.e(1, this.b);
    }

    private final void X() {
        com.yy.base.thread.c.g(1, this.b, null);
    }

    public final void U() {
        this.a.f.setVisibility(8);
        this.a.b.setVisibility(0);
    }

    public final void V() {
        this.a.f.setVisibility(0);
        this.a.b.setVisibility(8);
        W();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.logger.m.l("CloudGameLoadingView", "onDetachedFromWindow", new Object[0]);
        X();
    }
}
