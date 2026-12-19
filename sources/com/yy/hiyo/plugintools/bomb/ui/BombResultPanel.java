package com.yy.hiyo.plugintools.bomb.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class BombResultPanel {

    @NotNull
    public static final a g = null;

    @NotNull
    private final Context a;

    @NotNull
    private final com.yy.hiyo.plugintools.bomb.callback.b b;

    @NotNull
    private final BombModuleData c;

    @NotNull
    private final kotlin.j d;

    @Nullable
    private AbsChannelWindow e;

    @NotNull
    private final kotlin.j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ BombResultPanel a;

        b(BombResultPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
            super.N8(r1, r2);
            this.a.d().R1();
        }
    }

    static {
        g = new a(null);
    }

    public BombResultPanel(@NotNull Context r2, @NotNull com.yy.hiyo.plugintools.bomb.callback.b r3, @NotNull BombModuleData r4) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = kotlin.k.b(new BombResultPanel$mPanel$2(this));
        this.f = kotlin.k.b(new BombResultPanel$content$2(this));
        b();
    }

    public static /* synthetic */ void a(View r0) {
        c(r0);
    }

    private final void b() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        g().setListener(new b(this));
        r0.addRule(12);
        g().setShowAnim(g().createBottomShowAnimation());
        g().setHideAnim(g().createBottomHideAnimation());
        g().setContent(e(), r0);
        e().setOnClickListener(new f());
    }

    private static final void c(View r0) {
    }

    private final l e() {
        return (l) this.f.getValue();
    }

    private final com.yy.framework.core.ui.l g() {
        return (com.yy.framework.core.ui.l) this.d.getValue();
    }

    @NotNull
    public final com.yy.hiyo.plugintools.bomb.callback.b d() {
        return this.b;
    }

    @NotNull
    public final Context f() {
        return this.a;
    }

    @NotNull
    public final ViewGroup h() {
        return e();
    }

    public final void i() {
        AbsChannelWindow r0 = this.e;
        if (r0 == null) goto L8;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(g(), true);
        return;
    L9:
        return;
    }

    public final void j(@Nullable AbsChannelWindow r3) {
        this.e = r3;
        e().setData(this.c);
        g().showBlackMask(true);
        if (r3 == null) goto L8;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L9;
        r4.xc(g(), true);
        return;
    L9:
        return;
    }
}
