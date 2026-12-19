package com.yy.hiyo.channel.component.profile.entranceshow;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.imageloader.view.WebPImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.channel.base.bean.h0;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.weight.image.RoundImageView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class EntranceShowView extends YYFrameLayout {
    private com.yy.hiyo.channel.component.profile.entranceshow.listener.b a;
    private View b;
    private WebPImageView c;
    private SVGAImageView d;
    private RoundImageView f;
    private RecycleImageView g;
    private YYTextView h;
    private YYTextView i;
    private ObjectAnimator j;
    private ObjectAnimator k;
    private UserTagsLayout l;
    private int m;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ String a;
        final /* synthetic */ EntranceShowView b;

        a(EntranceShowView r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void a(a r0) {
            r0.b();
        }

        private /* synthetic */ void b() {
            if (EntranceShowView.jc(this.b) == null) goto L6;
            EntranceShowView.jc(this.b).x5();
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            com.yy.base.taskexecutor.u.W(new y(this));
            com.yy.base.logger.m.l("EntranceShowView", "updateView load svga fail url:%s", new Object[]{this.a});
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r1) {
            EntranceShowView.gc(this.b).A();
            EntranceShowView.hc(this.b);
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ EntranceShowView a;

        b(EntranceShowView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            super.onAnimationEnd(r1);
            if (EntranceShowView.jc(this.a) == null) goto L6;
            EntranceShowView.jc(this.a).Z2();
            return;
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ EntranceShowView a;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (EntranceShowView.jc(this.a.a) == null) goto L6;
                EntranceShowView.jc(this.a.a).x5();
                return;
            }
        }

        c(EntranceShowView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            super.onAnimationEnd(r1);
            if (EntranceShowView.jc(this.a) == null) goto L6;
            com.yy.base.taskexecutor.u.W(new a(this));
            return;
        }
    }

    public EntranceShowView(Context r2) {
        this(r2, null);
    }

    public EntranceShowView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public EntranceShowView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        initView(r1);
        this.m = w0.j(r1);
    }

    static /* synthetic */ SVGAImageView gc(EntranceShowView r0) {
        return r0.d;
    }

    @NonNull
    private ObjectAnimator getExitAnim() {
        float r0 = -this.m;
        if (e0.i() == false) goto L5;
        r0 = this.m;
    L5:
        ObjectAnimator r1 = ObjectAnimator.ofPropertyValuesHolder(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.0f}), PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{0.0f, r0})});
        r1.setInterpolator(new LinearInterpolator());
        r1.setDuration(333);
        r1.addListener(new c(this));
        return r1;
    }

    private ObjectAnimator getStartEnterAnim() {
        float r0 = this.m;
        if (e0.i() == false) goto L5;
        r0 = -this.m;
    L5:
        ObjectAnimator r1 = ObjectAnimator.ofPropertyValuesHolder(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 1.0f}), PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{r0, 0.0f})});
        r1.setInterpolator(new LinearInterpolator());
        r1.setDuration(400);
        r1.addListener(new b(this));
        return r1;
    }

    static /* synthetic */ void hc(EntranceShowView r0) {
        r0.mc();
    }

    private void initView(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.layout_entrance_show_channel, this);
        this.b = this;
        this.c = (WebPImageView) findViewById(R.id.bg_iv);
        this.d = (SVGAImageView) findViewById(R.id.bg_svga);
        this.f = (RoundImageView) findViewById(R.id.avatar_img);
        this.g = (RecycleImageView) findViewById(R.id.medal_img);
        this.h = (YYTextView) findViewById(R.id.username_tv);
        this.i = (YYTextView) findViewById(R.id.entrance_tips_tv);
        this.l = (UserTagsLayout) findViewById(R.id.userTagLayout);
        setLayoutParams(new RelativeLayout.LayoutParams(w0.d(270.0f), w0.d(50.0f)));
    }

    static /* synthetic */ com.yy.hiyo.channel.component.profile.entranceshow.listener.b jc(EntranceShowView r0) {
        return r0.a;
    }

    private void lc(LinearLayout.LayoutParams r1, int r2) {
        r1.setMarginStart(r2);
    }

    private void mc() {
        if (this.j != null) goto L5;
        this.j = getStartEnterAnim();
    L5:
        this.j.start();
        setAlpha(1.0f);
        setVisibility(0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void pc() {
        if (this.k != null) goto L5;
        this.k = getExitAnim();
    L5:
        this.k.start();
    }

    public void qc(int r2, int r3, boolean r4, boolean r5) {
        RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
        r0.topMargin = r2;
        r0.leftMargin = r3;
        if (r4 == false) goto L5;
        float r6 = 75.0f;
    L6:
        r0.height = w0.d(r6);
        this.b.setLayoutParams(r0);
        if (r4 == false) goto L13;
        LinearLayout.LayoutParams r7 = (LinearLayout.LayoutParams) this.f.getLayoutParams();
        r7.width = w0.d(25.0f);
        r7.height = w0.d(25.0f);
        if (r5 == false) goto L11;
        float r8 = 20.0f;
    L12:
        lc(r7, w0.d(r8));
        this.f.setLayoutParams(r7);
        LinearLayout.LayoutParams r9 = (LinearLayout.LayoutParams) this.g.getLayoutParams();
        lc(r9, w0.d(6.0f));
        this.g.setLayoutParams(r9);
        LinearLayout.LayoutParams r10 = (LinearLayout.LayoutParams) this.h.getLayoutParams();
        lc(r10, w0.d(6.0f));
        this.h.setLayoutParams(r10);
        goto L13
    L11:
        r8 = 15.0f;
    L13:
        RoundImageView r11 = this.f;
        if (r5 == false) goto L16;
        r11.setType(1);
        this.f.setBorderPxRadius(w0.d(4.0f));
        return;
    L16:
        r11.setType(0);
        return;
    L5:
        r6 = 50.0f;
        goto L6
    }

    public void setEntranceShowViewCallback(com.yy.hiyo.channel.component.profile.entranceshow.listener.b r1) {
        this.a = r1;
    }

    public void uc(String r13, String r14, String r15, h0 r16, String r17, List<e2> r18, long r19) {
        com.yy.base.imageloader.g.R(this.f, r13 + x1.s(75), com.yy.appbase.ui.utils.b.a(0));
        if (r16 != null) goto L5;
    L7:
        this.g.setVisibility(8);
    L8:
        if (r18 != null) goto L10;
        this.l.setVisibility(8);
    L12:
        if (p1.E(r15) == false) goto L14;
        this.c.setBackgroundResource(R.drawable.entrance_show_bg);
    L25:
        mc();
    L26:
        this.h.setText(r14);
        if (TextUtils.isEmpty(r17) == true) goto L29;
        this.i.setText(r17);
        YYTextView r1 = this.h;
        Typeface r2 = Typeface.defaultFromStyle(1);
    L30:
        r1.setTypeface(r2);
        this.h.requestLayout();
        return;
    L29:
        this.i.setText(x0.k(R.string.tips_enter));
        r1 = this.h;
        r2 = Typeface.defaultFromStyle(0);
        goto L30
    L14:
        if (r15.endsWith("svga") == false) goto L16;
        this.d.setVisibility(0);
        this.c.setVisibility(8);
        com.yy.framework.core.ui.svga.i.l(this.d, r15, new a(this, r15));
        goto L26
    L16:
        this.d.setVisibility(8);
        this.c.setVisibility(0);
        this.c.setLoopCount(1);
        if (r15.endsWith("webp") == true) goto L19;
        String r3 = r15 + x1.q(270, 50);
    L21:
        if (r15.endsWith(".anim.webp") == false) goto L23;
        r3 = r15 + "?anim=1";
    L23:
        com.yy.base.imageloader.g.Q(this.c, r3);
        goto L25
    L19:
        r3 = r15;
        goto L21
    L10:
        this.l.t(r18, UserTagLocation.LOCATION_INSHOW.getLocation(), r19, com.yy.appbase.f.c);
        goto L12
    L5:
        if (p1.E(r16.g()) == true) goto L7;
        com.yy.base.imageloader.g.Q(this.g, r16.g());
        LinearLayout.LayoutParams r5 = (LinearLayout.LayoutParams) this.g.getLayoutParams();
        r5.height = w0.d(r16.c() >> 1);
        r5.width = w0.d(r16.h() >> 1);
        this.g.setLayoutParams(r5);
        this.g.setVisibility(0);
        goto L8
    }
}
