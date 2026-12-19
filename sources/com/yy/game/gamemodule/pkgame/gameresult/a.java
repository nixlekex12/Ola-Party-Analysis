package com.yy.game.gamemodule.pkgame.gameresult;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private long a;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.a$a, reason: collision with other inner class name */
    class RunnableC0886a implements Runnable {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ TextView b;
        final /* synthetic */ TextView c;
        final /* synthetic */ TextView d;
        final /* synthetic */ View f;
        final /* synthetic */ String g;
        final /* synthetic */ long h;
        final /* synthetic */ long i;
        final /* synthetic */ a j;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.a$a$a, reason: collision with other inner class name */
        class RunnableC0887a implements Runnable {
            final /* synthetic */ RunnableC0886a a;

            /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.a$a$a$a, reason: collision with other inner class name */
            class RunnableC0888a implements Runnable {
                final /* synthetic */ RunnableC0887a a;

                RunnableC0888a(RunnableC0887a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    RunnableC0886a r0 = this.a.a;
                    a.a(r0.j, r0.c, r0.i);
                    TextView r1 = this.a.a.d;
                    if (r1 == null) goto L6;
                    r1.setVisibility(8);
                    return;
                }
            }

            RunnableC0887a(RunnableC0886a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0886a r0 = this.a;
                r0.b.setText(r0.g);
                RunnableC0886a r1 = this.a;
                View r2 = r1.f;
                if (r1.h < 0) goto L5;
                int r3 = R.drawable.streak_win_bk;
            L6:
                r2.setBackgroundResource(r3);
                RunnableC0886a r4 = this.a;
                a.a(r4.j, r4.c, r4.i - r4.h);
                this.a.c.setTextSize(17.0f);
                this.a.c.setTypeface(Typeface.DEFAULT_BOLD);
                this.a.d.setTextSize(17.0f);
                this.a.d.setTypeface(Typeface.DEFAULT_BOLD);
                this.a.d.setVisibility(0);
                RunnableC0886a r5 = this.a;
                TextView r6 = r5.d;
                if (r5.h < 0) goto L9;
                String r7 = "#FFFFD700";
            L10:
                r6.setTextColor(Color.parseColor(r7));
                RunnableC0886a r8 = this.a;
                TextView r9 = r8.d;
                if (r8.h < 0) goto L13;
                StringBuilder r10 = new StringBuilder();
                r10.append("+");
            L14:
                r10.append(this.a.h);
                r9.setText(r10.toString());
                ObjectAnimator r11 = ObjectAnimator.ofFloat(this.a.d, View.SCALE_X.getName(), new float[]{1.0f, 1.5f, 0.6f, 1.0f});
                r11.setDuration(1500);
                ObjectAnimator r12 = ObjectAnimator.ofFloat(this.a.d, View.SCALE_Y.getName(), new float[]{1.0f, 1.5f, 0.6f, 1.0f});
                r12.setDuration(1500);
                ObjectAnimator r13 = com.yy.base.ani.g.b(this.a.d, View.ALPHA.getName(), new float[]{1.0f, 0.0f});
                r13.setDuration(500);
                r13.setStartDelay(1000);
                AnimatorSet r14 = com.yy.base.ani.f.a();
                com.yy.base.ani.a.c(r14, this.a.d, "");
                r14.playTogether(new Animator[]{r11, r12, r13});
                r14.start();
                u.X(new RunnableC0888a(this), 2000);
                return;
            L13:
                r10 = new StringBuilder();
                r10.append("");
                goto L14
            L9:
                r7 = "#80FFFFFF";
                goto L10
            L5:
                r3 = R.drawable.streak_lose_bk;
                goto L6
            }
        }

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.a$a$b */
        class b implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ RunnableC0886a a;

            b(RunnableC0886a r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r1) {
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(z r1) {
                SVGAImageView r2 = this.a.a;
                if (r2 == null) goto L6;
                r2.A();
                return;
            }
        }

        RunnableC0886a(a r1, SVGAImageView r2, TextView r3, TextView r4, TextView r5, View r6, String r7, long r8, long r10) {
            this.j = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) goto L5;
            return;
        L5:
            if (this.b != null) goto L7;
            return;
        L7:
            if (this.c != null) goto L9;
            return;
        L9:
            if (this.d != null) goto L11;
            return;
        L11:
            if (this.f == null) goto L23;
            RunnableC0887a r0 = new RunnableC0887a(this);
            if (this.h < 0) goto L16;
            this.a.setVisibility(0);
            DyResLoader.a.k(this.a, com.yy.game.a.F, new b(this));
            u.X(r0, 1000);
            return;
        L16:
            r0.run();
            return;
        }
    }

    public a() {
    }

    static /* synthetic */ void a(a r0, TextView r1, long r2) {
        r0.b(r1, r2);
    }

    private void b(TextView r6, long r7) {
        if (r6 == null) goto L5;
        String r8 = " " + r7;
        SpannableString r0 = new SpannableString("IMG" + r8);
        Drawable r9 = x0.e(R.drawable.bg_single_coin);
        r9.setBounds(0, 0, (int) (((float) r9.getIntrinsicWidth()) / 1.5f), (int) (((float) r9.getIntrinsicHeight()) / 1.5f));
        r0.setSpan(new ImageSpan(r9, 1), 0, 3, 17);
        r0.setSpan(new ForegroundColorSpan(x0.b(R.color.white)), 3, r8.length() + 3, 17);
        r6.setText(r0);
        r6.setVisibility(0);
        return;
    }

    public void c(SVGAImageView r14, TextView r15, TextView r16, TextView r17, View r18, String r19, int r20, long r21, long r23) {
        RunnableC0886a r12 = new RunnableC0886a(this, r14, r15, r16, r17, r18, r19, r21, r23);
        long r3 = 1000 - (System.currentTimeMillis() - this.a);
        if (r3 <= 0) goto L5;
        u.X(r12, r3);
        return;
    L5:
        r12.run();
    }

    public void d() {
        this.a = System.currentTimeMillis();
    }
}
