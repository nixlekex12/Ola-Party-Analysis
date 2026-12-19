package com.yy.hiyo.tools.revenue.turntable.ui;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class TurnTableView extends YYRelativeLayout {
    private List<com.yy.hiyo.tools.revenue.turntable.b> a;
    private d b;
    private RecycleImageView c;
    private ProgressBar d;
    private View f;
    private View g;
    private RecycleImageView h;
    private RelativeLayout i;

    class a implements View.OnClickListener {
        final /* synthetic */ TurnTableView a;

        a(TurnTableView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (TurnTableView.S(this.a) == null) goto L6;
            TurnTableView r3 = this.a;
            TurnTableView.U(r3, TurnTableView.T(r3));
            TurnTableView.S(this.a).a();
            return;
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ TurnTableView a;

        b(TurnTableView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            if (TurnTableView.S(this.a) == null) goto L6;
            TurnTableView.S(this.a).onFinished();
            return;
        }
    }

    public class c implements Interpolator {
        final /* synthetic */ TurnTableView a;

        public c(TurnTableView r1) {
            this.a = r1;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float r6) {
            return ((float) (Math.cos(((double) (r6 + 1.0f)) * 3.141592653589793d) / 0.800000011920929d)) + 1.0f;
        }
    }

    public interface d {
        void a();

        void onFinished();
    }

    public TurnTableView(@NonNull Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.a = new ArrayList();
        setBackgroundResource(R.color.transparent);
        initView();
    }

    static /* synthetic */ d S(TurnTableView r0) {
        return r0.b;
    }

    static /* synthetic */ RecycleImageView T(TurnTableView r0) {
        return r0.c;
    }

    static /* synthetic */ void U(TurnTableView r0, View r1) {
        r0.d0(r1);
    }

    private void X(View r8, List<com.yy.hiyo.tools.revenue.turntable.b> r9) {
        if (r9 == null) goto L31;
        int r0 = 0;
        int r1 = r9.size();
    L4:
        if (r0 >= r1) goto L35;
        com.yy.hiyo.tools.revenue.turntable.b r2 = r9.get(r0);
        if (r0 != 0) goto L10;
        TurnTableItemView r4 = (TurnTableItemView) r8.findViewById(com.live.party.R.id.iv_gift_first);
        StringBuilder r5 = new StringBuilder();
    L8:
        r5.append(r2.b());
        r5.append(x1.s(w0.d(43.0f)));
        r4.setGift(r5.toString());
        r4.setCount(r2.a());
    L30:
        r0 = r0 + 1;
        goto L4
    L10:
        if (r0 != 1) goto L13;
        r4 = (TurnTableItemView) r8.findViewById(com.live.party.R.id.iv_gift_two);
        r5 = new StringBuilder();
        goto L8
    L13:
        if (r0 != 2) goto L16;
        r4 = (TurnTableItemView) r8.findViewById(com.live.party.R.id.iv_gift_third);
        r5 = new StringBuilder();
        goto L8
    L16:
        if (r0 != 3) goto L19;
        r4 = (TurnTableItemView) r8.findViewById(com.live.party.R.id.iv_gift_four);
        r5 = new StringBuilder();
        goto L8
    L19:
        if (r0 != 4) goto L22;
        r4 = (TurnTableItemView) r8.findViewById(com.live.party.R.id.iv_gift_five);
        r5 = new StringBuilder();
        goto L8
    L22:
        if (r0 != 5) goto L25;
        r4 = (TurnTableItemView) r8.findViewById(com.live.party.R.id.iv_gift_six);
        r5 = new StringBuilder();
        goto L8
    L25:
        if (r0 != 6) goto L28;
        r4 = (TurnTableItemView) r8.findViewById(com.live.party.R.id.iv_gift_seven);
        r5 = new StringBuilder();
        goto L8
    L28:
        if (r0 != 7) goto L30;
        r4 = (TurnTableItemView) r8.findViewById(com.live.party.R.id.iv_gift_eight);
        r5 = new StringBuilder();
        goto L8
    L35:
        return;
    }

    private void Z(View r6) {
        AnimatorSet r0 = f.a();
        com.yy.base.ani.a.c(r0, r6, "");
        ObjectAnimator r2 = g.b(r6, "scaleX", new float[]{0.0f, 1.1f, 1.0f});
        ObjectAnimator r7 = g.b(r6, "scaleY", new float[]{0.0f, 1.1f, 1.0f});
        r0.setDuration(300);
        r0.setInterpolator(new AccelerateInterpolator());
        r0.play(r2).with(r7);
        r0.start();
    }

    private void d0(View r6) {
        AnimatorSet r0 = f.a();
        com.yy.base.ani.a.c(r0, r6, "");
        ObjectAnimator r2 = g.b(r6, "scaleX", new float[]{0.8f, 1.0f});
        ObjectAnimator r7 = g.b(r6, "scaleY", new float[]{0.8f, 1.0f});
        r0.setDuration(300);
        r0.setInterpolator(new DecelerateInterpolator());
        r0.play(r2).with(r7);
        r0.start();
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(com.live.party.R.layout.view_turntable_content_channel, this);
        this.f = findViewById(com.live.party.R.id.turntable_inner);
        this.g = findViewById(com.live.party.R.id.turntable_target);
        Z(this.f);
        this.i = (RelativeLayout) this.g.findViewById(com.live.party.R.id.rl_turntable_pointer);
        this.g.setVisibility(8);
        ((YYRelativeLayout) this.f.findViewById(com.live.party.R.id.rl_turntable_pointer_bg)).setVisibility(0);
        this.c = (RecycleImageView) this.f.findViewById(com.live.party.R.id.iv_turntable_pointer);
        this.h = (RecycleImageView) this.g.findViewById(com.live.party.R.id.iv_turntable_pointer);
        this.c.setVisibility(0);
        this.d = (ProgressBar) this.f.findViewById(com.live.party.R.id.pb_turntable);
        this.c.setOnClickListener(new a(this));
    }

    public void V() {
        RecycleImageView r0 = this.c;
        if (r0 == null) goto L6;
        com.yy.base.imageloader.g.P(r0, com.live.party.R.drawable.turntable_hago);
        this.c.setEnabled(false);
        return;
    }

    public void W() {
        ProgressBar r0 = this.d;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    public void Y(boolean r3) {
        RecycleImageView r0 = this.c;
        if (r0 == null) goto L9;
        if (r3 == false) goto L6;
        int r1 = com.live.party.R.drawable.turntable_go;
    L7:
        com.yy.base.imageloader.g.P(r0, r1);
        this.c.setEnabled(r3);
        return;
    L6:
        r1 = com.live.party.R.drawable.turntable_hago;
        goto L7
    }

    public void b0() {
        ProgressBar r0 = this.d;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        return;
    }

    public void c0(int r7) {
        if (this.g != null) goto L5;
        return;
    L5:
        if (this.f == null) goto L27;
        List<com.yy.hiyo.tools.revenue.turntable.b> r0 = this.a;
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.size() < r7) goto L29;
        this.f.setVisibility(8);
        int r1 = 0;
        this.g.setVisibility(0);
        this.h.setEnabled(false);
        this.h.setBackgroundResource(com.live.party.R.drawable.turntable_hago);
        ArrayList r2 = new ArrayList();
        ArrayList r3 = new ArrayList();
        int r4 = this.a.size();
        int r5 = 0;
    L11:
        if (r5 >= r4) goto L17;
        com.yy.hiyo.tools.revenue.turntable.b r6 = this.a.get(r5);
        if (r5 < r7) goto L15;
        r2.add(r6);
    L16:
        r5 = r5 + 1;
        goto L11
    L15:
        r3.add(r6);
        goto L16
    L17:
        int r8 = r3.size();
    L18:
        if (r1 >= r8) goto L20;
        r2.add((com.yy.hiyo.tools.revenue.turntable.b) r3.get(r1));
        r1 = r1 + 1;
        goto L18
    L20:
        X(this.g, r2);
        ObjectAnimator r9 = g.b(this.i, "rotation", new float[]{0.0f, 960.0f});
        r9.setInterpolator(new c(this));
        r9.setDuration(3000);
        r9.start();
        r9.addListener(new b(this));
        return;
    L29:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setContent(List<com.yy.hiyo.tools.revenue.turntable.b> r2) {
        if (r2 == null) goto L7;
        this.a.clear();
        this.a.addAll(r2);
        View r3 = this.f;
        if (r3 == null) goto L8;
        X(r3, this.a);
        return;
    L8:
        return;
    }

    public void setOnOperationCallback(d r1) {
        this.b = r1;
    }
}
