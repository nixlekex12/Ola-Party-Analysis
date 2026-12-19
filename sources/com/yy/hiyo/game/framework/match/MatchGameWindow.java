package com.yy.hiyo.game.framework.match;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.x;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
public class MatchGameWindow extends DefaultWindow {
    public d a;
    public h b;
    public c c;
    public x d;

    public MatchGameWindow(Context r1, g0 r2, AbstractWindow.WindowLayerType r3, GameInfo r4) {
        super(r1, r2, r3, "MatchGame");
        this.b = new h(r1);
        this.d = x.a(this);
        if ((r2 instanceof d) == false) goto L5;
        this.a = (d) r2;
    L5:
        setWindowType(101);
        setOnClickListener(new e());
    }

    private static /* synthetic */ void Ac(View r0) {
    }

    public static /* synthetic */ void uc(View r0) {
        Ac(r0);
    }

    public void Bc(GameInfo r5) {
        h r0 = this.b;
        if (r0 == null) goto L9;
        ViewParent r1 = r0.getParent();
        if ((r1 instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) r1).removeView(this.b);
    L7:
        getBaseLayer().addView(this.b, new RelativeLayout.LayoutParams(-1, -1));
        setPushAnimationType(3);
        this.b.pc(r5);
        return;
    }

    public void Cc(GameInfo r2, CharSequence r3, long r4) {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.m8(r2, r3, r4);
        return;
    }

    public void Ec(int r2) {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.C9(r2);
        return;
    }

    public void Fc(GameInfo r2) {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.p7(r2);
        return;
    }

    public void Ic(int r2) {
        h r0 = this.b;
        if (r0 == null) goto L6;
        r0.qc(r2);
        return;
    }

    public void J9(boolean r2, int r3) {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.J9(r2, r3);
        return;
    }

    public void Jc(boolean r2, int r3) {
        c r0 = this.c;
        if (r0 == null) goto L8;
        if (r2 == false) goto L6;
        r0.A8(r3);
        return;
    L6:
        r0.Bb(r3);
        return;
    }

    public void Kc(UserInfoKS r2) {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.m2(r2);
        return;
    }

    public void R0(int r2) {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.R0(r2);
        return;
    }

    public void T3() {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.T3();
        return;
    }

    public void Ta(UserInfoKS r2) {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.Ta(r2);
        return;
    }

    public c getGameMatchPager() {
        return this.c;
    }

    public d getMatchGameUICallbacks() {
        return this.a;
    }

    public void hideLoading() {
        h r0 = this.b;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    public boolean j7() {
        c r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.j7();
    }

    public void mb() {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.mb();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.Y1();
        return;
    }

    public void q9() {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.q9();
        return;
    }

    public void qb() {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.qb();
        return;
    }

    public void setMatchAnimEndListener(com.yy.base.callback.a<Boolean> r2) {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.setMatchAnimEndListener(r2);
        return;
    }

    public void setMatchGameUICallbacks(d r1) {
        this.a = r1;
    }

    public void t8(GameDef.MatchStatus r2, String r3) {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.t8(r2, r3);
        return;
    }

    public void wc() {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.u7();
        return;
    }

    public void xc(GameInfo r4) {
        if (this.c != null) goto L5;
        this.c = this.a.Wd(r4);
    L5:
        Object r5 = this.c;
        if ((r5 instanceof View) == false) goto L12;
        ViewParent r6 = ((View) r5).getParent();
        if ((r6 instanceof ViewGroup) == false) goto L10;
        ((ViewGroup) r6).removeView((View) this.c);
    L10:
        getBaseLayer().addView((View) this.c, new RelativeLayout.LayoutParams(-1, -1));
        setPushAnimationType(3);
        return;
    }

    public void y0(int r2) {
        c r0 = this.c;
        if (r0 == null) goto L6;
        r0.y0(r2);
        return;
    }
}
