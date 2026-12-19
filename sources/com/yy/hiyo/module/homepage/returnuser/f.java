package com.yy.hiyo.module.homepage.returnuser;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.game.base.bean.GameInfo;
import net.ihago.act.api.returnusers.ActionInfo;

/* JADX INFO: loaded from: classes8.dex */
public class f extends l {
    private View a;
    private j b;
    private d c;
    private com.yy.hiyo.module.homepage.returnuser.a d;
    private Runnable f;

    class a implements Runnable {
        final /* synthetic */ f a;

        /* JADX INFO: renamed from: com.yy.hiyo.module.homepage.returnuser.f$a$a, reason: collision with other inner class name */
        class C2118a extends com.yy.appbase.callback.f {
            final /* synthetic */ a a;

            C2118a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator r2) {
                f.V(this.a.a).setVisibility(8);
                if (f.W(this.a.a) == null) goto L6;
                f.W(this.a.a).a();
                return;
            }
        }

        a(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.V(this.a) == null) goto L6;
            f.V(this.a).U(new C2118a(this));
            return;
        }
    }

    public f(Context r2, int r3, ActionInfo r4, GameInfo r5) {
        super(r2);
        this.f = new a(this);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        X(r2, r3, r4, r5);
    }

    public static /* synthetic */ void U(f r0, ValueAnimator r1) {
        r0.Y(r1);
    }

    static /* synthetic */ d V(f r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.hiyo.module.homepage.returnuser.a W(f r0) {
        return r0.d;
    }

    private void X(Context r5, int r6, ActionInfo r7, GameInfo r8) {
        YYLinearLayout r0 = new YYLinearLayout(r5);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r0.setOrientation(1);
        this.a = new YYView(r5);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-1, 0);
        r1.weight = 1.0f;
        this.a.setLayoutParams(r1);
        r0.addView(this.a);
        j r2 = new j(r5);
        this.b = r2;
        r2.g0(r6, r7, r8);
        this.b.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        r0.addView(this.b);
        setContent(r0);
        setBackgroundColor(x0.b(R.color.color_black_50));
    }

    private /* synthetic */ void Y(ValueAnimator r2) {
        setBackgroundColor(Color.argb((int) (((Float) r2.getAnimatedValue()).floatValue() * 255.0f), 0, 0, 0));
    }

    private void dimBg(boolean r2) {
        if (r2 == false) goto L5;
        ValueAnimator r3 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 0.5f});
    L6:
        com.yy.base.ani.a.c(r3, this, "");
        r3.addUpdateListener(new e(this));
        r3.start();
        return;
    L5:
        r3 = com.yy.base.ani.h.ofFloat(new float[]{0.5f, 0.0f});
        goto L6
    }

    public void Z(boolean r4, int r5) {
        d r0 = new d(getContext());
        this.c = r0;
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.c.X(r4, r5);
        setContent(this.c);
        setBackgroundColor(x0.b(R.color.transparent));
        u.X(this.f, 2000);
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        u.Y(this.f);
        dimBg(false);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        dimBg(true);
    }

    public void setIReturnViewCallback(com.yy.hiyo.module.homepage.returnuser.a r2) {
        this.d = r2;
        j r0 = this.b;
        if (r0 == null) goto L6;
        r0.setIReturnViewCallback(r2);
        return;
    }
}
