package com.yy.game.gamemodule.simplegame.single.gameresult.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.FloatRange;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.game.gamemodule.simplegame.single.model.SingleGameResultData;
import com.yy.game.gamemodule.simplegame.single.model.SingleGameResultRankItem;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGameResultWindow extends DefaultWindow {
    private int A;
    private com.yy.game.gamemodule.simplegame.single.gameresult.a a;
    private View b;
    private View c;
    private View d;
    private SVGAImageView f;
    private YYTextView g;
    private YYTextView h;
    private YYTextView i;
    private YYTextView j;
    private YYTextView k;
    private YYTextView l;
    private ViewStub m;
    private SingleGameResultRankView n;
    private ConstraintLayout o;
    private ConstraintLayout p;
    private YYTextView q;
    private View r;
    private ImageView s;
    private TextView t;
    private View u;
    private View v;
    private TranslateAnimation w;
    private Set<View> x;
    private Set<View> y;
    private SingleGameResultData z;

    class a implements View.OnClickListener {
        final /* synthetic */ SingleGameResultWindow a;

        a(SingleGameResultWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            SingleGameResultWindow.uc(this.a);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ SingleGameResultWindow a;

        b(SingleGameResultWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (SingleGameResultWindow.wc(this.a) == null) goto L6;
            SingleGameResultWindow.wc(this.a).d();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ SingleGameResultWindow a;

        c(SingleGameResultWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (SingleGameResultWindow.wc(this.a) == null) goto L6;
            SingleGameResultWindow.wc(this.a).y();
            return;
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ SingleGameResultWindow a;

        d(SingleGameResultWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            m.l("SingleGameResultWindow", "mRankView onClick", new Object[0]);
            if (SingleGameResultWindow.wc(this.a) == null) goto L6;
            SingleGameResultWindow.wc(this.a).gG();
            return;
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ SingleGameResultData b;
        final /* synthetic */ SingleGameResultWindow c;

        e(SingleGameResultWindow r1, String r2, SingleGameResultData r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            SingleGameResultWindow.xc(this.c, this.a, this.b);
        }
    }

    class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SingleGameResultWindow a;

        f(SingleGameResultWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            m.e("SingleGameResultWindow", r2);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            if (SingleGameResultWindow.Ac(this.a) == null) goto L6;
            SingleGameResultWindow.Ac(this.a).setVisibility(0);
            SingleGameResultWindow.Ac(this.a).A();
            return;
        }
    }

    class g extends AnimatorListenerAdapter {
        final /* synthetic */ SingleGameResultWindow a;

        g(SingleGameResultWindow r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            super.onAnimationEnd(r1);
            SingleGameResultWindow.Ic(this.a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r5) {
            super.onAnimationStart(r5);
            Iterator r6 = SingleGameResultWindow.Bc(this.a).iterator();
        L4:
            if (r6.hasNext() == false) goto L6;
            View r0 = (View) r6.next();
            r0.setAlpha(0.0f);
            r0.setTranslationY(-r0.getMeasuredHeight());
            r0.setVisibility(0);
            goto L4
        L6:
            Iterator r7 = SingleGameResultWindow.Cc(this.a).iterator();
        L8:
            if (r7.hasNext() == false) goto L10;
            View r1 = (View) r7.next();
            r1.setAlpha(0.0f);
            r1.setTranslationY(r1.getMeasuredHeight());
            r1.setVisibility(0);
            goto L8
        L10:
            SingleGameResultWindow.Ec(this.a).setAlpha(0.0f);
            SingleGameResultWindow.Fc(this.a).setVisibility(0);
        }
    }

    class h implements ValueAnimator.AnimatorUpdateListener {
        private float a;
        private final float b;
        final /* synthetic */ SingleGameResultWindow c;

        h(SingleGameResultWindow r1) {
            this.c = r1;
            this.b = 0.01f;
        }

        private void a(@FloatRange float r3) {
            if ((r3 - this.a) < 0.01f) goto L6;
            this.a = r3;
            SingleGameResultWindow.Ec(this.c).setAlpha(r3);
            return;
        }

        private void b(@FloatRange float r5) {
            Iterator r0 = SingleGameResultWindow.Cc(this.c).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            View r1 = (View) r0.next();
            r1.setAlpha(r5);
            r1.setTranslationY(r1.getMeasuredHeight() * (1.0f - r5));
            goto L4
        }

        private void c(@FloatRange float r5) {
            Iterator r0 = SingleGameResultWindow.Bc(this.c).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            View r1 = (View) r0.next();
            r1.setAlpha(r5);
            r1.setTranslationY((-r1.getMeasuredHeight()) * (1.0f - r5));
            goto L4
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r1) {
            float r2 = ((Float) r1.getAnimatedValue()).floatValue();
            c(r2);
            b(r2);
            a(r2);
        }
    }

    private static class i implements Runnable {
        private WeakReference<SingleGameResultWindow> a;

        i(SingleGameResultWindow r2) {
            this.a = new WeakReference(r2);
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<SingleGameResultWindow> r0 = this.a;
            if (r0 == null) goto L8;
            SingleGameResultWindow r1 = r0.get();
            if (r1 == null) goto L9;
            SingleGameResultWindow.Jc(r1);
            return;
        L9:
            return;
        }
    }

    public SingleGameResultWindow(Context r2, com.yy.game.gamemodule.simplegame.single.gameresult.a r3) {
        super(r2, r3, "SingleGameResult");
        this.x = new HashSet(4);
        this.y = new HashSet(2);
        setWindowType(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        this.a = r3;
        this.A = w0.g(getContext());
        Mc();
        setNeedFullScreen(true);
    }

    static /* synthetic */ SVGAImageView Ac(SingleGameResultWindow r0) {
        return r0.f;
    }

    static /* synthetic */ Set Bc(SingleGameResultWindow r0) {
        return r0.x;
    }

    static /* synthetic */ Set Cc(SingleGameResultWindow r0) {
        return r0.y;
    }

    static /* synthetic */ View Ec(SingleGameResultWindow r0) {
        return r0.d;
    }

    static /* synthetic */ ConstraintLayout Fc(SingleGameResultWindow r0) {
        return r0.o;
    }

    static /* synthetic */ void Ic(SingleGameResultWindow r0) {
        r0.ad();
    }

    static /* synthetic */ void Jc(SingleGameResultWindow r0) {
        r0.Sc();
    }

    private boolean Kc(SingleGameResultData r2) {
        if (Uc(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (Yc(r2) == true) goto L8;
        return false;
    }

    private void Mc() {
        LayoutInflater.from(getContext()).inflate(R.layout.single_game_result_layout, getBaseLayer());
        this.o = (ConstraintLayout) findViewById(R.id.constraint_layout);
        this.p = (ConstraintLayout) findViewById(R.id.top_layout);
        this.b = findViewById(R.id.top_guide_line);
        this.c = findViewById(R.id.result_score_bg_bottom_line);
        this.d = findViewById(R.id.result_score_bg);
        this.f = (SVGAImageView) findViewById(R.id.result_svga);
        this.g = (YYTextView) findViewById(R.id.result_title);
        this.h = (YYTextView) findViewById(R.id.result_score);
        this.i = (YYTextView) findViewById(R.id.result_btn_share);
        View r0 = findViewById(R.id.result_share_layout);
        this.v = r0;
        com.yy.weight.press.a.a(r0);
        this.j = (YYTextView) findViewById(R.id.result_stage);
        YYTextView r1 = (YYTextView) findViewById(R.id.result_best_of_today);
        this.k = r1;
        FontUtils.FontType r2 = FontUtils.FontType.DINMittelschriftAlternate;
        r1.setTypeface(FontUtils.b(r2));
        this.l = (YYTextView) findViewById(R.id.result_beat_history);
        this.m = (ViewStub) findViewById(R.id.result_rank_layout);
        this.u = findViewById(R.id.result_btn_light);
        YYTextView r3 = (YYTextView) findViewById(R.id.btn_again);
        this.q = r3;
        com.yy.weight.press.a.a(r3);
        YYTextView r4 = this.q;
        FontUtils.FontType r5 = FontUtils.FontType.WenYueXinQingNianTi;
        r4.setTypeface(FontUtils.b(r5));
        this.g.setTypeface(FontUtils.b(r5));
        this.h.setTypeface(FontUtils.b(r2));
        Tc();
    }

    private int Nc(SingleGameResultData r2) {
        boolean r0 = Kc(r2);
        boolean r3 = Vc(r2);
        if (r0 == false) goto L9;
        if (r3 == false) goto L6;
        float r4 = this.A;
        float r1 = 0.15f;
    L8:
        return (int) (r4 * r1);
    L6:
        r4 = this.A;
        r1 = 0.2f;
        goto L8
    L9:
        if (r3 == false) goto L13;
        float r5 = this.A;
        float r6 = 0.1f;
    L12:
        return (int) (r5 * r6);
    L13:
        r5 = this.A;
        r6 = 0.25f;
        goto L12
    }

    private String Oc(SingleGameResultData r5) {
        if (r5 != null) goto L6;
        return "";
    L6:
        if (r5.globalRank == (-1)) goto L8;
        return "";
    L8:
        int r1 = r5.willInRank;
        if (r1 != 0) goto L11;
        int r2 = r5.overPeople;
        if (r2 <= 0) goto L17;
        return x0.l(R.string.game_result_tips_surpassed_people, new Object[]{Integer.valueOf(r2)});
    L17:
        if (r5.advances == true) goto L19;
        return "";
    L19:
        return x0.k(R.string.game_result_tips_make_progress);
    L11:
        return x0.l(R.string.game_result_tips_close_to_rank, new Object[]{Integer.valueOf(r1)});
    }

    private void Sc() {
        ViewCompat.e(this.r).b(0.0f).j(new LinearInterpolator()).i(300).o();
    }

    private void Tc() {
        this.v.setOnClickListener(new a(this));
        findViewById(R.id.img_btn_back).setOnClickListener(new b(this));
        this.q.setOnClickListener(new c(this));
        findViewById(R.id.result_rank_daily_board_entry_bg).setOnClickListener(new d(this));
    }

    private boolean Uc(SingleGameResultData r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (r1.bestHistoryScore == false) goto L6;
        return true;
    }

    private boolean Vc(SingleGameResultData r2) {
        if (r2 != null) goto L4;
    L6:
        return false;
    L4:
        if (r2.globalRank == (-1)) goto L6;
        return true;
    }

    private boolean Yc(SingleGameResultData r2) {
        if (r2 != null) goto L4;
    L8:
        return false;
    L4:
        if (Uc(r2) == true) goto L8;
        if (r2.bestDayScore == false) goto L8;
        return true;
    }

    private void ad() {
        if (Kc(this.z) == false) goto L5;
        ed(this.i.getWidth());
    L5:
        qd(this.z);
    }

    private void bd() {
        this.a.D3();
    }

    private void cd(String r4, SingleGameResultData r5) {
        if (this.r != null) goto L5;
        View r0 = ((ViewStub) findViewById(R.id.result_tips)).inflate();
        this.r = r0;
        this.s = (ImageView) r0.findViewById(R.id.result_tips_icon);
        this.t = (TextView) this.r.findViewById(R.id.result_tips_msg);
    L5:
        int[] r1 = new int[2];
        this.r.getLocationOnScreen(r1);
        this.r.setTranslationY(w0.g(getContext()) - r1[1]);
        this.r.setVisibility(0);
        ImageView r2 = this.s;
        if (Vc(r5) == false) goto L8;
        int r3 = R.drawable.single_game_ranked_icon;
    L9:
        r2.setImageResource(r3);
        this.t.setText(r4);
        ViewCompat.e(this.r).q(0.0f).j(new androidx.interpolator.view.animation.b()).i(500).o();
        postDelayed(new i(this), 4000);
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20024337").p("function_id", "show_float_layer").p("gid", r5.gameId).p("page_id", "2");
        if (ServiceManagerProxy.d() != null) goto L12;
        String r7 = null;
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("token", r7));
        return;
    L12:
        r7 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getAlgorithmTokenUrlencode();
        goto L13
    L8:
        r3 = R.drawable.single_game_surpassed_icon;
        goto L9
    }

    private void dd() {
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 1.0f});
        r0.addListener(new g(this));
        r0.addUpdateListener(new h(this));
        r0.setDuration(700).setInterpolator(new OvershootInterpolator());
        com.yy.base.ani.a.c(r0, this, "");
        r0.start();
    }

    private void ed(int r4) {
        this.u.setVisibility(0);
        this.u.setBackgroundResource(R.drawable.icon_game_invite_accept_light);
        TranslateAnimation r0 = new TranslateAnimation(0.0f, r4 + w0.d(80.0f), 0.0f, 0.0f);
        this.w = r0;
        r0.setFillAfter(false);
        this.w.setRepeatCount(-1);
        this.w.setDuration(500);
        this.w.setStartOffset(1000);
        this.u.startAnimation(this.w);
    }

    private void hd(SingleGameResultData r6) {
        if (Kc(r6) == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        YYTextView r3 = this.k;
        if (r0 == false) goto L12;
        int r4 = 8;
    L13:
        r3.setVisibility(r4);
        if (r0 == false) goto L16;
        return;
    L16:
        if (Build.VERSION.SDK_INT < 24) goto L18;
        Spanned r7 = com.bytedance.adsdk.ugeno.component.text.a.a(x0.l(R.string.game_result_best_of_today, new Object[]{Integer.valueOf(r6.bestDay)}), 0);
    L19:
        this.k.setText(r7);
        this.k.setVisibility(0);
        return;
    L18:
        r7 = Html.fromHtml(x0.l(R.string.game_result_best_of_today, new Object[]{Integer.valueOf(r6.bestDay)}));
        goto L19
    L12:
        r4 = 0;
        goto L13
    L5:
        if (Vc(r6) == true) goto L8;
        r0 = false;
        goto L9
    }

    private void id(SingleGameResultData r4) {
        this.l.setText(x0.l(R.string.game_result_best_history, new Object[]{Integer.valueOf(r4.bestHistory)}));
        this.y.add(this.q);
        this.y.add(this.l);
    }

    private void kd(SingleGameResultData r7) {
        boolean r0 = Kc(r7);
        YYTextView r1 = this.g;
        int r2 = 8;
        if (r0 == false) goto L5;
        int r4 = 0;
    L6:
        r1.setVisibility(r4);
        View r3 = this.v;
        if (r0 == false) goto L9;
        int r5 = 0;
    L10:
        r3.setVisibility(r5);
        if (r0 == false) goto L21;
        YYTextView r6 = this.g;
        if (r7.bestHistoryScore == false) goto L15;
        int r8 = R.drawable.game_result_best_record;
    L16:
        r6.setBackgroundResource(r8);
        YYTextView r9 = this.g;
        if (r7.bestHistoryScore == false) goto L19;
        int r10 = R.string.game_result_best_record;
    L20:
        r9.setText(r10);
        com.yy.framework.core.ui.svga.i.l(this.f, "single_game_result_new_record.svga", new f(this));
    L22:
        View r11 = this.v;
        if (r0 == false) goto L25;
        int r12 = 0;
    L26:
        r11.setVisibility(r12);
        this.h.setText(String.valueOf(r7.score));
        this.l.setText(x0.l(R.string.game_result_best_history, new Object[]{Integer.valueOf(r7.bestHistory)}));
        YYTextView r13 = this.j;
        if (r0 == true) goto L30;
        r2 = 0;
    L30:
        r13.setVisibility(r2);
        if (r0 == false) goto L33;
        this.v.setVisibility(0);
        this.h.setVisibility(0);
        YYTextView r14 = this.g;
    L34:
        r14.setVisibility(0);
        return;
    L33:
        this.h.setVisibility(0);
        r14 = this.j;
        goto L34
    L25:
        r12 = 8;
        goto L26
    L19:
        r10 = R.string.game_result_new_record;
        goto L20
    L15:
        r8 = R.drawable.game_result_daily_new_record;
        goto L16
    L21:
        ((ViewGroup.MarginLayoutParams) this.h.getLayoutParams()).topMargin = w0.d(32.0f);
        goto L22
    L9:
        r5 = 8;
        goto L10
    L5:
        r4 = 8;
        goto L6
    }

    private void pd(SingleGameResultData r5) {
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        r0.topMargin = Nc(r5);
        this.b.requestLayout();
        if (Kc(r5) == false) goto L5;
        View r6 = this.v;
    L11:
        androidx.constraintlayout.widget.b r1 = new androidx.constraintlayout.widget.b();     // Catch: Exception -> L8
        r1.l(this.p);     // Catch: Exception -> L8
        r1.n(this.c.getId(), 3, r6.getId(), 4);     // Catch: Exception -> L8
        r1.d(this.p);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.e("SingleGameResultWindow", e);
        return;
    L5:
        r6 = this.k;
        goto L11
    }

    private void qd(SingleGameResultData r5) {
        String r0 = Oc(r5);
        if (p1.E(r0) == false) goto L5;
        return;
    L5:
        postDelayed(new e(this, r0, r5), 200);
    }

    private void setRankData(List<SingleGameResultRankItem> r2) {
        SingleGameResultRankView r0 = this.n;
        if (r0 == null) goto L6;
        r0.setData(r2);
        return;
    }

    static /* synthetic */ void uc(SingleGameResultWindow r0) {
        r0.bd();
    }

    static /* synthetic */ com.yy.game.gamemodule.simplegame.single.gameresult.a wc(SingleGameResultWindow r0) {
        return r0.a;
    }

    static /* synthetic */ void xc(SingleGameResultWindow r0, String r1, SingleGameResultData r2) {
        r0.cd(r1, r2);
    }

    public void gd(SingleGameResultData r3) {
        this.x.add(findViewById(R.id.top_layout));
        this.z = r3;
        pd(r3);
        kd(r3);
        hd(r3);
        id(r3);
        dd();
    }

    public void od(SingleGameResultData r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        List<SingleGameResultRankItem> r0 = r4.ranks;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.isEmpty() == false) goto L10;
        return;
    L10:
        if (Vc(r4) == true) goto L12;
        return;
    L12:
        if (this.n != null) goto L17;
        m.l("SingleGameResultWindow", "show rank ui", new Object[0]);
        SingleGameResultRankView r5 = (SingleGameResultRankView) this.m.inflate();
        this.n = r5;
        r5.setAlpha(0.0f);
        ViewCompat.e(this.n).b(1.0f).o();
        setRankData(r0);
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        TranslateAnimation r0 = this.w;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }
}
