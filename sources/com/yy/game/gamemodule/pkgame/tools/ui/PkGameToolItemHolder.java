package com.yy.game.gamemodule.pkgame.tools.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.game.databinding.d0;
import com.yy.weight.textview.StrokeTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
final class PkGameToolItemHolder extends BaseItemBinder.ViewHolder<com.yy.game.gamemodule.pkgame.tools.g> {

    @NotNull
    private final d0 b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ PkGameToolItemHolder a;

        public a(PkGameToolItemHolder r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            StrokeTextView r0 = PkGameToolItemHolder.t(this.a).c;
            Intrinsics.checkNotNullExpressionValue(r0, "bind.toolCoolDownBg");
            com.yy.weight.extensions.k.E(r0);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ PkGameToolItemHolder a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        public b(PkGameToolItemHolder r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            StrokeTextView r0 = PkGameToolItemHolder.t(this.a).c;
            StringBuilder r1 = new StringBuilder();
            r1.append(this.b - this.c);
            r1.append('s');
            r0.setText(r1.toString());
        }
    }

    public PkGameToolItemHolder(@NotNull ViewGroup r2, @NotNull d0 r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "bind");
        super(r3.b());
        this.b = r3;
    }

    public /* synthetic */ PkGameToolItemHolder(ViewGroup r3, d0 r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L9;
        Context r7 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
        LayoutInflater r0 = LayoutInflater.from(r7);     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L7
        r4 = d0.c(r0, r3, false);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r8 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r4 = d0.c(r8, r3, false);
    L9:
        this(r3, r4);
    }

    public static /* synthetic */ void s(View r0) {
        w(r0);
    }

    public static final /* synthetic */ d0 t(PkGameToolItemHolder r0) {
        return r0.b;
    }

    public static final /* synthetic */ void u(PkGameToolItemHolder r0, com.yy.game.gamemodule.pkgame.tools.g r1) {
        r0.x(r1);
    }

    private static final void w(View r1) {
        ToastUtils.n(r1.getContext(), x0.k(R.string.pkgame_tools_cool_down));
    }

    private final void x(com.yy.game.gamemodule.pkgame.tools.g r7) {
        StrokeTextView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "bind.toolCoolDownBg");
        com.yy.weight.extensions.k.Y(r0);
        int r1 = Math.max(1, (int) (((r7.i() + r7.e()) - System.currentTimeMillis()) / ((long) 1000)));
        int r2 = 0;
        m.l("PkGameToolPanelView", "startCoolDownAnim coolDownSeconds:" + r1 + ", data:" + r7, new Object[0]);
        StrokeTextView r8 = this.b.c;
        StringBuilder r3 = new StringBuilder();
        r3.append(r1);
        r3.append('s');
        r8.setText(r3.toString());
    L4:
        if (r2 >= r1) goto L6;
        u.X(new b(this, r1, r2), ((long) r2) * 1000);
        r2 = r2 + 1;
        goto L4
    L6:
        u.X(new a(this), ((long) 500) + (((long) r1) * 1000));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.game.gamemodule.pkgame.tools.g r1) {
        v(r1);
    }

    public void v(@NotNull final com.yy.game.gamemodule.pkgame.tools.g r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        FrameLayout r0 = this.b.b();
        Intrinsics.checkNotNullExpressionValue(r0, "bind.root");
        com.yy.weight.extensions.k.O(r0, 0.0f, 1, null);
        ViewGroup.LayoutParams r1 = this.b.b.getLayoutParams();
        if (r7.j() == 2) goto L5;
        float r2 = 44;
    L6:
        r1.height = w0.d(r2);
        FrameLayout r3 = this.b.b;
        r3.setLayoutParams(r3.getLayoutParams());
        RecycleImageView r4 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r4, "bind.toolIcon");
        com.yy.weight.extensions.k.q(r4, r7.g(), 40, 40);
        FrameLayout r5 = this.b.b();
        if (r7.e() <= 0) goto L9;
        long r6 = 500;
    L10:
        com.yy.weight.extensions.k.j(r5, r6, new AnonymousClass1(r7, this));
        this.b.c.setOnClickListener(new h());
        if (r7.e() > 0) goto L13;
    L15:
        StrokeTextView r8 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r8, "bind.toolCoolDownBg");
        com.yy.weight.extensions.k.E(r8);
        return;
    L13:
        if ((System.currentTimeMillis() - r7.i()) >= r7.e()) goto L15;
        x(r7);
        StrokeTextView r9 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r9, "bind.toolCoolDownBg");
        com.yy.weight.extensions.k.Y(r9);
        return;
    L9:
        r6 = 50;
        goto L10
    L5:
        r2 = 36;
        goto L6
    }
}
