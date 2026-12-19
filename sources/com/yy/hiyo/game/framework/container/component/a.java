package com.yy.hiyo.game.framework.container.component;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.hiyo.game.framework.container.ui.loading.d;
import com.yy.hiyo.game.framework.container.ui.loading.e;
import com.yy.hiyo.game.framework.core.gameview.c;
import com.yy.hiyo.game.framework.f;
import com.yy.hiyo.game.framework.k;
import com.yy.hiyo.game.framework.wight.g;
import com.yy.hiyo.game.service.bean.j;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements com.yy.hiyo.game.framework.core.gameview.b {
    private boolean a;
    protected c b;
    com.yy.hiyo.game.loading.a c;
    private final String d;
    private g f;
    private ViewGroup g;

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.container.component.a$a, reason: collision with other inner class name */
    class C1827a extends d {
        final /* synthetic */ a t;

        C1827a(a r1, Context r2) {
            this.t = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d
        public void p0(View r1, SVGAImageView r2, RecycleImageView r3, YYTextView r4) {
            super.p0(r1, r2, r3, r4);
            r1.setBackgroundColor(x0.b(R.color.color_99272735));
            r4.setVisibility(0);
            r3.setScaleType(ImageView.ScaleType.FIT_END);
            r3.setAlpha(0.8f);
            r1.findViewById(R.id.v_divider).setVisibility(0);
        }
    }

    class b implements d.c {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public /* synthetic */ List a() {
            return e.b(this);
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public com.yy.hiyo.dyres.inner.d b() {
            return f.f;
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public void c() {
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public /* synthetic */ long d() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public int e() {
            return 0;
        }
    }

    public a(String r2, com.yy.hiyo.game.loading.a r3) {
        this.a = true;
        this.d = r2;
        this.c = r3;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void A() {
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void A0() {
        com.yy.hiyo.game.loading.a r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getView() == null) goto L12;
        this.c.getView().setVisibility(8);
        this.c.onHide();
        ViewParent r1 = this.c.getView().getParent();
        if ((r1 instanceof ViewGroup) == false) goto L9;
        ((ViewGroup) r1).removeView(this.c.getView());
    L9:
        this.c = null;
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void B0() {
        g r0 = this.f;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void E(String r9, String r10, String r11, IGameDialogCallback r12) {
        if (this.f != null) goto L5;
        this.f = new g();
    L5:
        ViewGroup r0 = this.g;
        if (r0 == null) goto L9;
        this.f.c(r0.getContext(), r9, r10, r11, null, r12);
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void M2() {
        j();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    @NotNull
    public Context O9() {
        return this.g.getContext();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void Y() {
        g();
    }

    public String a() {
        return this.d;
    }

    public void b(Context r2, GameInfo r3) {
        com.yy.hiyo.game.loading.a r0 = this.c;
        if (r0 != null) goto L5;
    L10:
        com.yy.hiyo.game.loading.a r1 = this.c;
        if (r1 != null) goto L13;
    L18:
        com.yy.hiyo.game.loading.a r4 = this.c;
        if (r4 != null) goto L21;
    L24:
        C1827a r5 = new C1827a(this, r2);
        this.c = r5;
        if ((r5 instanceof d) == false) goto L34;
        r5.setCallBack(new b(this));
        if (r3.isWebIndineGame() == false) goto L29;
        ((d) this.c).q0(r3);
        return;
    L29:
        ((d) this.c).n0(r3);
        return;
    L34:
        return;
    L21:
        if (r4.b3() == true) goto L23;
        return;
    L23:
        if (this.c.getView() == null) goto L24;
        return;
    L13:
        if (r1.getView() == null) goto L18;
        if (this.c.b3() == false) goto L18;
        this.c.getView().setVisibility(0);
        return;
    L5:
        if (r0.b3() == true) goto L10;
        if (this.c.getView() == null) goto L31;
        this.c.getView().setVisibility(8);
        return;
    }

    public boolean c() {
        return this.a;
    }

    public void d() {
        if (this.a == false) goto L9;
        m.l("OpenGameViewComponent", "GameWindowLife onActivityPause", new Object[0]);
        c r1 = this.b;
        if (r1 == null) goto L7;
        r1.s(6);
    L7:
        this.a = false;
        return;
    }

    public void e() {
        if (this.a == true) goto L9;
        m.l("OpenGameViewComponent", "GameWindowLife onActivityResume", new Object[0]);
        c r0 = this.b;
        if (r0 == null) goto L7;
        r0.s(5);
    L7:
        this.a = true;
        return;
    }

    public void f(ViewGroup r5, j r6) {
        if (r5 != null) goto L7;
        String r7 = "组件游戏容器为空！";
    L5:
        k.c("componentGame", r7, true);
        return;
    L7:
        if (r6 != null) goto L9;
        r7 = "传入组件游戏的context为空！";
        goto L5
    L9:
        r5.removeAllViews();
        k.b("componentGame", "创建组件游戏view成功");
        com.yy.hiyo.game.loading.a r1 = this.c;
        if (r1 != null) goto L12;
    L16:
        YYFrameLayout r2 = new YYFrameLayout(r5.getContext());
        this.g = r2;
        r5.addView(r2, new ViewGroup.LayoutParams(-1, -1));
        b(this.g.getContext(), r6.getGameInfo());
        com.yy.hiyo.game.loading.a r8 = this.c;
        if (r8 == null) goto L23;
        r5.addView(r8.getView(), new ViewGroup.LayoutParams(-1, -1));
        this.c.onShow();
        com.yy.hiyo.game.loading.a r9 = this.c;
        if (r9 == null) goto L21;
        RecycleImageView r10 = r9.getGameLoadingBackground();
    L22:
        i(r10, 0);
        goto L23
    L21:
        r10 = null;
    L23:
        c r11 = this.b;
        if (r11 == null) goto L27;
        r11.s(1);
        return;
    L27:
        return;
    L12:
        if (r1.getView() == null) goto L16;
        ViewParent r3 = this.c.getView().getParent();
        if ((r3 instanceof ViewGroup) == false) goto L16;
        ((ViewGroup) r3).removeView(this.c.getView());
        goto L16
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void f9() {
        h();
    }

    public void g() {
        m.l("OpenGameViewComponent", "GameWindowLife onDetached", new Object[0]);
        c r0 = this.b;
        if (r0 == null) goto L5;
        this.g = null;
        r0.s(4);
    L5:
        B0();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    @Nullable
    public com.yy.appbase.common.c getCommonCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    @NotNull
    public ViewGroup getContainer() {
        return this.g;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    @Nullable
    public e0 getViewPanelLayer() {
        return null;
    }

    public void h() {
        c r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        B0();
        return;
    L5:
        if (this.a == false) goto L7;
        r0.s(3);
        this.a = false;
        goto L7
    }

    public abstract void i(RecycleImageView r1, int r2);

    public void j() {
        c r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.a == true) goto L9;
        r0.s(2);
        this.a = true;
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.b
    public void setGameWindowCallback(@Nullable c r1) {
        this.b = r1;
    }
}
