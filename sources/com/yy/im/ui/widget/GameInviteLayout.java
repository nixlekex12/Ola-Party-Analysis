package com.yy.im.ui.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes9.dex */
public class GameInviteLayout extends YYLinearLayout implements GameInviteCardLayout.d {
    private d a;
    private MessageGameLayout.b b;
    private final int c;
    private final int d;
    private final int f;
    private final int g;

    class a implements Animation.AnimationListener {
        final /* synthetic */ GameInviteLayout a;

        a(GameInviteLayout r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            this.a.setVisibility(8);
            this.a.removeAllViews();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ LinearLayout.LayoutParams b;
        final /* synthetic */ int c;
        final /* synthetic */ LinearLayout.LayoutParams d;
        final /* synthetic */ int f;
        final /* synthetic */ GameInviteCardLayout g;
        final /* synthetic */ GameInviteCardLayout h;
        final /* synthetic */ ViewGroup.LayoutParams i;
        final /* synthetic */ int j;
        final /* synthetic */ GameInviteLayout k;

        b(GameInviteLayout r1, boolean r2, LinearLayout.LayoutParams r3, int r4, LinearLayout.LayoutParams r5, int r6, GameInviteCardLayout r7, GameInviteCardLayout r8, ViewGroup.LayoutParams r9, int r10) {
            this.k = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
            this.j = r10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r10) {
            if (this.a == false) goto L7;
            this.b.leftMargin = ((-this.c) * ((Integer) r10.getAnimatedValue()).intValue()) / 400;
            this.d.width = GameInviteLayout.r(this.k) + ((this.f * ((Integer) r10.getAnimatedValue()).intValue()) / 400);
            this.g.d0(((Integer) r10.getAnimatedValue()).intValue(), true);
            if (((Integer) r10.getAnimatedValue()).intValue() <= 200) goto L11;
            GameInviteCardLayout r0 = this.h;
        L10:
            r0.setAlpha((1.0f - ((((Integer) r10.getAnimatedValue()).intValue() * 1.0f) / 400.0f)) + 0.2f);
        L11:
            this.i.width = GameInviteLayout.s(this.k) - ((this.j * ((Integer) r10.getAnimatedValue()).intValue()) / 400);
            this.k.setLayoutParams(this.i);
            this.g.setLayoutParams(this.d);
            this.h.setLayoutParams(this.b);
            return;
        L7:
            this.b.width = GameInviteLayout.r(this.k) + ((this.f * ((Integer) r10.getAnimatedValue()).intValue()) / 400);
            this.h.d0(((Integer) r10.getAnimatedValue()).intValue(), true);
            if (((Integer) r10.getAnimatedValue()).intValue() <= 200) goto L11;
            r0 = this.g;
            goto L10
        }
    }

    class c implements Animator.AnimatorListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ GameInviteCardLayout b;
        final /* synthetic */ LinearLayout.LayoutParams c;
        final /* synthetic */ GameInviteCardLayout d;
        final /* synthetic */ GameInviteLayout f;

        c(GameInviteLayout r1, boolean r2, GameInviteCardLayout r3, LinearLayout.LayoutParams r4, GameInviteCardLayout r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            if (this.a == false) goto L5;
            this.f.removeView(this.b);
            LinearLayout.LayoutParams r3 = this.c;
            r3.leftMargin = 0;
            this.d.setLayoutParams(r3);
        L6:
            GameInviteLayout.u(this.f);
            return;
        L5:
            this.f.removeView(this.d);
            goto L6
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    public interface d {
        void u();
    }

    public GameInviteLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public GameInviteLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.c = a1.f().b(280);
        int r4 = getResources().getDisplayMetrics().widthPixels;
        int r5 = getResources().getDisplayMetrics().heightPixels;
        if (r4 <= r5) goto L5;
        r4 = r5;
    L5:
        this.g = w0.d(158.0f);
        this.d = r4 - a1.f().b(32);
        this.f = ((r4 - a1.f().b(32)) - a1.f().b(12)) / 2;
    }

    private boolean B(String r5) {
        int r1 = 0;
    L4:
        if (r1 >= getChildCount()) goto L12;
        GameInviteCardLayout r2 = (GameInviteCardLayout) getChildAt(r1);
        if (TextUtils.isEmpty(r2.getPkId()) == true) goto L11;
        if (r2.getPkId().equals(r5) == false) goto L11;
        return true;
    L11:
        r1 = r1 + 1;
        goto L4
    L12:
        return false;
    }

    private boolean C(String r3, int r4) {
        if (getChildCount() <= 0) goto L10;
        GameInviteCardLayout r5 = (GameInviteCardLayout) getChildAt(0);
        if (TextUtils.isEmpty(r5.getPkId()) == false) goto L7;
        return false;
    L7:
        if (r5.getPkId().equals(r3) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    private void E(boolean r17) {
        if (getChildCount() >= 2) goto L5;
        return;
    L5:
        GameInviteCardLayout r12 = (GameInviteCardLayout) getChildAt(0);
        LinearLayout.LayoutParams r3 = (LinearLayout.LayoutParams) r12.getLayoutParams();
        GameInviteCardLayout r13 = (GameInviteCardLayout) getChildAt(1);
        LinearLayout.LayoutParams r14 = (LinearLayout.LayoutParams) r13.getLayoutParams();
        ViewGroup.LayoutParams r9 = getLayoutParams();
        int r0 = this.d;
        int r1 = this.c;
        int r10 = r0 - r1;
        int r2 = this.f;
        int r6 = r1 - r2;
        int r4 = r2 + a1.f().b(10);
        ValueAnimator r15 = getValueAnimator();
        r15.addUpdateListener(new b(this, r17, r3, r4, r14, r6, r13, r12, r9, r10));
        r15.addListener(new c(this, r17, r12, r14, r13));
        r15.start();
    }

    private ValueAnimator getValueAnimator() {
        ValueAnimator r0 = h.ofInt(new int[]{0, 400});
        r0.setDuration(400);
        r0.setRepeatCount(0);
        r0.setRepeatMode(1);
        com.yy.base.ani.a.c(r0, this, "");
        return r0;
    }

    static /* synthetic */ int r(GameInviteLayout r0) {
        return r0.f;
    }

    static /* synthetic */ int s(GameInviteLayout r0) {
        return r0.d;
    }

    static /* synthetic */ void u(GameInviteLayout r0) {
        r0.z();
    }

    private void z() {
        if (getChildCount() != 0) goto L8;
        d r0 = this.a;
        if (r0 == null) goto L9;
        r0.u();
        return;
    L9:
        return;
    }

    public void A(boolean r2) {
        if (r2 == false) goto L4;
        Animation r3 = AnimationUtils.loadAnimation(getContext(), R.anim.game_invite_layout_exit_anim);
        r3.setInterpolator(new DecelerateInterpolator());
        startAnimation(r3);
        r3.setAnimationListener(new a(this));
        return;
    L4:
        setVisibility(8);
        removeAllViews();
    }

    public void D(GameInfo r3, String r4, int r5) {
        if (B(r4) == true) goto L6;
        return;
    L6:
        if (getChildCount() != 1) goto L11;
        ((GameInviteCardLayout) getChildAt(0)).c0();
        d r6 = this.a;
        if (r6 == null) goto L18;
        r6.u();
        return;
    L18:
        return;
    L11:
        if (getChildCount() <= 1) goto L20;
        boolean r7 = C(r4, r5);
        if (r7 == false) goto L15;
        View r8 = getChildAt(0);
    L16:
        ((GameInviteCardLayout) r8).c0();
        E(r7);
        return;
    L15:
        r8 = getChildAt(1);
        goto L16
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.im.ui.widget.GameInviteCardLayout.d
    public void h(int r7, boolean r8, GameInfo r9, String r10, GameInviteCardLayout r11, boolean r12) {
        if (r7 == 2) goto L5;
        D(r9, r10, 1);
    L5:
        MessageGameLayout.b r13 = this.b;
        if (r13 == null) goto L9;
        r13.b();
        this.b.a(r7, r8, r9, r10, r12);
        return;
    }

    public void setExitGameInviteListener(d r1) {
        this.a = r1;
    }

    public void setGameOperateListener(MessageGameLayout.b r1) {
        this.b = r1;
    }

    public void setJoinGame(String r4) {
        int r0 = 0;
    L4:
        if (r0 >= getChildCount()) goto L12;
        GameInviteCardLayout r1 = (GameInviteCardLayout) getChildAt(r0);
        if (r1.getPkId().equals(r4) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        r1.f0();
        return;
    }
}
