package com.yy.hiyo.mixmodule.base.discover;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class RotateListView extends YYLinearLayout {
    private boolean a;
    private d b;
    private final int[] c;
    private final List<RoundImageView> d;
    private int f;
    private int g;
    private int h;
    private long i;
    private final List<com.yy.hiyo.mixmodule.base.discover.b> j;

    class a implements Runnable {
        final /* synthetic */ RoundImageView a;
        final /* synthetic */ com.yy.hiyo.mixmodule.base.discover.b b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ RotateListView f;

        a(RotateListView r1, RoundImageView r2, com.yy.hiyo.mixmodule.base.discover.b r3, int r4, int r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            RotateListView.r(this.f, this.a, this.b, this.c, this.d);
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ RoundImageView a;
        final /* synthetic */ com.yy.hiyo.mixmodule.base.discover.b b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ RotateListView f;

        b(RotateListView r1, RoundImageView r2, com.yy.hiyo.mixmodule.base.discover.b r3, int r4, int r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r4) {
            super.onAnimationEnd(r4);
            RotateListView.s(this.f, this.a, this.b, this.c);
            RotateListView.u(this.f, this.a, this.d);
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ int a;
        final /* synthetic */ RotateListView b;

        c(RotateListView r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            if (this.a == (RotateListView.z(this.b) - 1)) goto L5;
            return;
        L5:
            if (RotateListView.A(this.b) == null) goto L9;
            RotateListView.A(this.b).b();
            return;
        }
    }

    public interface d {
        void b();
    }

    public RotateListView(Context r5) {
        super(r5);
        this.c = new int[]{getContext().getResources().getColor(R.color.home_recommend_bg_1), getContext().getResources().getColor(R.color.home_recommend_bg_2), getContext().getResources().getColor(R.color.home_recommend_bg_3), getContext().getResources().getColor(R.color.home_recommend_bg_4), getContext().getResources().getColor(R.color.home_recommend_bg_5)};
        this.d = new ArrayList(4);
        this.f = 0;
        this.g = 0;
        this.h = 4;
        this.j = new ArrayList(this.h);
        E(r5);
    }

    public RotateListView(Context r4, AttributeSet r5) {
        super(r4, r5);
        this.c = new int[]{getContext().getResources().getColor(R.color.home_recommend_bg_1), getContext().getResources().getColor(R.color.home_recommend_bg_2), getContext().getResources().getColor(R.color.home_recommend_bg_3), getContext().getResources().getColor(R.color.home_recommend_bg_4), getContext().getResources().getColor(R.color.home_recommend_bg_5)};
        this.d = new ArrayList(4);
        this.f = 0;
        this.g = 0;
        this.h = 4;
        this.j = new ArrayList(this.h);
        E(r4);
    }

    public RotateListView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.c = new int[]{getContext().getResources().getColor(R.color.home_recommend_bg_1), getContext().getResources().getColor(R.color.home_recommend_bg_2), getContext().getResources().getColor(R.color.home_recommend_bg_3), getContext().getResources().getColor(R.color.home_recommend_bg_4), getContext().getResources().getColor(R.color.home_recommend_bg_5)};
        this.d = new ArrayList(4);
        this.f = 0;
        this.g = 0;
        this.h = 4;
        this.j = new ArrayList(this.h);
        E(r3);
    }

    static /* synthetic */ d A(RotateListView r0) {
        return r0.b;
    }

    private void B() {
        int r0 = this.d.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L13;
        RoundImageView r3 = this.d.get(r2);
        if (r2 >= this.h) goto L10;
        if (r3.getVisibility() == 0) goto L12;
        r3.setVisibility(0);
    L12:
        r2 = r2 + 1;
        goto L3
    L10:
        if (r3.getVisibility() == 8) goto L12;
        r3.setVisibility(8);
        goto L12
    }

    private void C() {
        if (this.d.isEmpty() == false) goto L8;
        int r0 = 0;
    L6:
        if (r0 >= 4) goto L10;
        this.d.add(D(getContext(), this.c[r0]));
        r0 = r0 + 1;
        goto L6
    L10:
        return;
    }

    private RoundImageView D(Context r2, int r3) {
        if (this.f > 0) goto L6;
        this.f = x0.d(R.dimen.home_recommend_user_head_size);
    L6:
        if (this.g > 0) goto L8;
        this.g = x0.d(R.dimen.home_recommend_user_head_margin);
    L8:
        RoundImageView r0 = new RoundImageView(r2);
        r0.setType(0);
        r0.setLoadingColor(r3);
        int r4 = this.f;
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(r4, r4);
        int r6 = this.g;
        r5.leftMargin = r6;
        r5.rightMargin = r6;
        addView(r0, r5);
        return r0;
    }

    private void E(Context r1) {
    }

    private void F(RoundImageView r2, com.yy.hiyo.mixmodule.base.discover.b r3, int r4) {
        if (TextUtils.isEmpty(r3.b) == false) goto L5;
        g.P(r2, r3.c);
        return;
    L5:
        r2.setLoadingColor(r4);
        g.Q(r2, r3.b + x1.s(75));
    }

    private void H(RecycleImageView r5, int r6) {
        ObjectAnimator r1 = com.yy.base.ani.g.b(r5, "scaleX", new float[]{0.3f, 1.0f});
        ObjectAnimator r7 = com.yy.base.ani.g.b(r5, "scaleY", new float[]{0.3f, 1.0f});
        r1.setDuration(150);
        r7.setDuration(150);
        r1.setInterpolator(new AccelerateDecelerateInterpolator());
        r7.setInterpolator(new AccelerateDecelerateInterpolator());
        r7.addListener(new c(this, r6));
        r1.start();
        r7.start();
    }

    private void J(RoundImageView r11, com.yy.hiyo.mixmodule.base.discover.b r12, int r13, int r14) {
        ObjectAnimator r1 = com.yy.base.ani.g.b(r11, "scaleX", new float[]{1.0f, 0.3f});
        ObjectAnimator r0 = com.yy.base.ani.g.b(r11, "scaleY", new float[]{1.0f, 0.3f});
        r1.setDuration(150);
        r0.setDuration(150);
        r1.addListener(new b(this, r11, r12, r13, r14));
        r1.start();
        r0.start();
    }

    private void K(RoundImageView r8, com.yy.hiyo.mixmodule.base.discover.b r9, long r10, int r12, int r13) {
        u.X(new a(this, r8, r9, r12, r13), r10);
    }

    private void M() {
        if (r.f(this.j) == false) goto L5;
        return;
    L5:
        if (this.j.size() < this.h) goto L25;
        this.i = System.currentTimeMillis();
        int r0 = 0;
    L9:
        if (r0 >= this.h) goto L26;
        com.yy.hiyo.mixmodule.base.discover.b r3 = this.j.get(r0);
        RoundImageView r2 = this.d.get(r0);
        if (r2 == null) goto L19;
        r2.setTag(R.id.home_recommend_user_info_tag_id, r3);
        if (com.yy.appbase.ui.utils.a.b() == true) goto L16;
    L18:
        F(r2, r3, this.c[r0]);
        goto L19
    L16:
        if (this.a == false) goto L18;
        K(r2, r3, 90 * ((long) r0), this.c[r0], r0);
    L19:
        r0 = r0 + 1;
        goto L9
    L26:
        return;
    }

    static /* synthetic */ void r(RotateListView r0, RoundImageView r1, com.yy.hiyo.mixmodule.base.discover.b r2, int r3, int r4) {
        r0.J(r1, r2, r3, r4);
    }

    static /* synthetic */ void s(RotateListView r0, RoundImageView r1, com.yy.hiyo.mixmodule.base.discover.b r2, int r3) {
        r0.F(r1, r2, r3);
    }

    static /* synthetic */ void u(RotateListView r0, RecycleImageView r1, int r2) {
        r0.H(r1, r2);
    }

    static /* synthetic */ int z(RotateListView r0) {
        return r0.h;
    }

    public void L() {
        if (r.f(this.d) == true) goto L7;
        int r0 = Math.min(Math.min(this.j.size(), this.h), this.d.size());
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L9;
        RoundImageView r2 = this.d.get(r1);
        ViewCompat.e(r2).c();
        r2.setScaleX(1.0f);
        r2.setScaleY(1.0f);
        F(r2, this.j.get(r1), this.c[r1]);
        r1 = r1 + 1;
        goto L5
    L9:
        return;
    }

    public void N(List<com.yy.hiyo.mixmodule.base.discover.b> r2) {
        if (r.f(r2) == false) goto L5;
        return;
    L5:
        this.j.clear();
        this.j.addAll(r2);
        if (this.j.size() >= this.h) goto L8;
        this.h = this.j.size();
    L8:
        C();
        B();
        M();
    }

    public long getRemainTime() {
        long r0 = Math.abs(System.currentTimeMillis() - this.i);
        long r2 = (((long) this.h) * 150) - r0;
        if (r2 < 0) goto L5;
        return r2;
    L5:
        return 0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setCanAnim(boolean r1) {
        this.a = r1;
    }

    public void setItemCount(int r2) {
        if (r2 <= 4) goto L5;
        r2 = 4;
    L5:
        this.h = r2;
    }

    public void setRotateCallback(d r1) {
        this.b = r1;
    }
}
