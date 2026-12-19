package com.yy.game.gamemodule.simplegame.single.gameresult.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.widget.ViewFlipper;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.gamemodule.simplegame.single.model.SingleGameResultRankItem;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGameResultRankItemView extends YYConstraintLayout {
    private SingleGameResultRankItem d;
    private YYTextView f;
    private YYTextView g;
    private CircleImageView h;
    private YYTextView i;
    private YYTextView j;
    private ViewFlipper k;
    private d l;

    class a implements Runnable {
        final /* synthetic */ SingleGameResultRankItemView a;

        a(SingleGameResultRankItemView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SingleGameResultRankItemView.r3(this.a) == null) goto L6;
            SingleGameResultRankItemView.r3(this.a).a();
            return;
        }
    }

    class b implements Animation.AnimationListener {
        int a;
        int b;
        final /* synthetic */ int c;
        final /* synthetic */ SingleGameResultRankItemView d;

        b(SingleGameResultRankItemView r1, int r2) {
            this.d = r1;
            this.c = r2;
            this.b = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            if (m.o() == true) goto L6;
            m.o();
        L6:
            if (this.a < this.b) goto L8;
            SingleGameResultRankItemView.s3(this.d).stopFlipping();
            SingleGameResultRankItemView.t3(this.d);
        L8:
            this.a++;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class c implements Runnable {
        final /* synthetic */ SingleGameResultRankItemView a;

        c(SingleGameResultRankItemView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup r1 = (ViewGroup) this.a.getParent();     // Catch: Exception -> L5
            SVGAImageView r2 = (SVGAImageView) ((ViewStub) this.a.findViewById(R.id.game_result_rank_item_svga_stub)).inflate();     // Catch: Exception -> L5
            r2.setLoops(1);     // Catch: Exception -> L5
            ViewGroup.LayoutParams r3 = r2.getLayoutParams();     // Catch: Exception -> L5
            r3.width = Math.min(r1.getWidth(), this.a.getWidth() * 2);     // Catch: Exception -> L5
            r3.height = Math.min(r1.getHeight(), this.a.getHeight() * 2);     // Catch: Exception -> L5
            r2.requestLayout();     // Catch: Exception -> L5
            DyResLoader.a.m(r2, com.yy.game.a.E, true);     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            m.d("SingleResultRankItem", "play svga error: %s", new Object[]{e.toString()});
        }
    }

    public interface d {
        void a();
    }

    public SingleGameResultRankItemView(Context r1, AttributeSet r2) {
        super(r1, r2);
        u3();
    }

    public SingleGameResultRankItemView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        u3();
    }

    static /* synthetic */ d r3(SingleGameResultRankItemView r0) {
        return r0.l;
    }

    static /* synthetic */ ViewFlipper s3(SingleGameResultRankItemView r0) {
        return r0.k;
    }

    static /* synthetic */ void t3(SingleGameResultRankItemView r0) {
        r0.y3();
    }

    private void u3() {
        View.inflate(getContext(), R.layout.single_game_result_rank_item, this);
        setClipChildren(false);
        this.f = (YYTextView) findViewById(R.id.result_rank);
        this.g = (YYTextView) findViewById(R.id.result_rank_rise);
        this.h = (CircleImageView) findViewById(R.id.result_rank_avatar);
        this.i = (YYTextView) findViewById(R.id.result_rank_name);
        YYTextView r0 = (YYTextView) findViewById(R.id.result_rank_score);
        this.j = r0;
        FontUtils.FontType r1 = FontUtils.FontType.WenYueXinQingNianTi;
        r0.setTypeface(FontUtils.b(r1));
        this.f.setTypeface(FontUtils.b(r1));
    }

    private void w3() {
        m.l("SingleResultRankItem", "play svga", new Object[0]);
        post(new c(this));
    }

    private void y3() {
        ViewFlipper r0 = this.k;
        if (r0 == null) goto L6;
        ViewCompat.e(r0).g(0.67f).h(0.67f).i(300).j(new AccelerateDecelerateInterpolator()).o();
        return;
    }

    private void z3(int r10) {
        this.k = (ViewFlipper) ((ViewStub) findViewById(R.id.result_rank_flipper_stub)).inflate();
        int r0 = Math.min(Math.abs(r10), 4);
        int r2 = this.d.rank;
        if (r10 <= 0) goto L5;
        int r3 = 1;
    L6:
        int r4 = x0.b(R.color.game_result_yellow);
        Typeface r5 = FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi);
        int r6 = r0;
    L7:
        if (r6 < 0) goto L9;
        YYTextView r7 = new YYTextView(getContext());
        r7.setTypeface(r5);
        r7.setTextColor(r4);
        r7.setText(String.valueOf((r3 * r6) + r2));
        r7.setTextSize(24.0f);
        r7.setIncludeFontPadding(false);
        this.k.addView(r7);
        r6 = r6 - 1;
        goto L7
    L9:
        this.f.setVisibility(4);
        this.k.setFlipInterval(400);
        ViewFlipper r1 = this.k;
        Context r8 = getContext();
        if (r10 <= 0) goto L12;
        int r9 = R.anim.result_rank_flipper_up_in;
    L13:
        r1.setInAnimation(r8, r9);
        ViewFlipper r11 = this.k;
        Context r12 = getContext();
        if (r10 <= 0) goto L16;
        int r13 = R.anim.result_rank_flipper_up_out;
    L17:
        r11.setOutAnimation(r12, r13);
        this.k.getInAnimation().setAnimationListener(new b(this, r0));
        this.k.startFlipping();
        return;
    L16:
        r13 = R.anim.result_rank_flipper_down_out;
        goto L17
    L12:
        r9 = R.anim.result_rank_flipper_down_in;
        goto L13
    L5:
        r3 = -1;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewFlipper r0 = this.k;
        if (r0 == null) goto L6;
        r0.stopFlipping();
        return;
    }

    public void setData(SingleGameResultRankItem r9) {
        if (r9 == null) goto L26;
        this.d = r9;
        if (r9.uid != com.yy.appbase.account.b.n()) goto L7;
        boolean r1 = true;
    L8:
        setActivated(r1);
        if (r1 == true) goto L11;
    L21:
        this.g.setVisibility(8);
    L22:
        m.l("SingleResultRankItem", "user uid: %s", new Object[]{Long.valueOf(r9.uid)});
        if (r1 == false) goto L25;
        w3();
        postDelayed(new a(this), 1500);
    L25:
        this.f.setText(String.valueOf(this.d.rank));
        g.R(this.h, this.d.avatar + x1.s(75), R.drawable.icon_avatar_default_female);
        this.i.setText(this.d.name);
        this.j.setText(String.valueOf(this.d.score));
        return;
    L11:
        if (this.d.changedRank == 0) goto L21;
        this.g.setBackgroundResource(R.drawable.result_rank_change);
        this.g.setVisibility(0);
        Drawable r2 = this.g.getBackground();
        if (this.d.changedRank <= 0) goto L15;
        int r3 = 1;
    L16:
        r2.setLevel(r3);
        this.g.setText(String.valueOf(Math.abs(this.d.changedRank)));
        YYTextView r4 = this.g;
        if (this.d.changedRank <= 0) goto L19;
        int r5 = R.color.result_rank_up;
    L20:
        r4.setTextColor(x0.b(r5));
        z3(this.d.changedRank);
        goto L22
    L19:
        r5 = R.color.result_rank_down;
        goto L20
    L15:
        r3 = 0;
        goto L16
    L7:
        r1 = false;
        goto L8
    L26:
        this.h.setImageResource(R.drawable.icon_avatar_default_female);
        this.g.setVisibility(4);
        this.i.setVisibility(4);
        this.j.setVisibility(4);
    }

    public void setRankItemListener(d r1) {
        this.l = r1;
    }

    public boolean v3() {
        SingleGameResultRankItem r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isMe() == false) goto L7;
        return true;
    }
}
