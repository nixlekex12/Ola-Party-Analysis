package com.yy.game.gamemodule.teamgame.teammatch.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import com.live.party.R;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.ui.a$a, reason: collision with other inner class name */
    class RunnableC0951a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ YYTextView b;
        final /* synthetic */ YYTextView c;
        final /* synthetic */ YYLinearLayout d;
        final /* synthetic */ long f;
        final /* synthetic */ a g;

        RunnableC0951a(a r1, String r2, YYTextView r3, YYTextView r4, YYLinearLayout r5, long r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.g, this.a, this.b, this.c, this.d, this.f);
        }
    }

    public a() {
    }

    static /* synthetic */ void a(a r0, String r1, YYTextView r2, YYTextView r3, YYLinearLayout r4, long r5) {
        r0.b(r1, r2, r3, r4, r5);
    }

    private void b(String r5, YYTextView r6, YYTextView r7, YYLinearLayout r8, long r9) {
        if (r6 == null) goto L8;
        if (r7 == null) goto L9;
        if (r8 == null) goto L10;
        r8.setVisibility(0);
        SpannableString r10 = new SpannableString(r5 + "IMG" + ("" + r9));
        Drawable r11 = x0.e(R.drawable.bg_single_coin);
        r11.setBounds(0, 0, (int) (((float) r11.getIntrinsicWidth()) / 1.5f), (int) (((float) r11.getIntrinsicHeight()) / 1.5f));
        r10.setSpan(new ImageSpan(r11, 1), r5.length(), r5.length() + 3, 17);
        r6.setVisibility(0);
        r7.setVisibility(8);
        r8.setBackgroundToNull();
        r6.setText(r10);
        return;
    L10:
        return;
    L9:
        return;
    }

    private void c(String r13, YYTextView r14, YYTextView r15, YYLinearLayout r16, long r17, long r19) {
        if (r14 == null) goto L21;
        if (r15 == null) goto L22;
        if (r16 == null) goto L23;
        b(r13, r14, r15, r16, r17 - r19);
        if (r19 < 0) goto L10;
        int r0 = R.drawable.streak_win_bk;
    L11:
        r16.setBackgroundResource(r0);
        r15.setVisibility(0);
        if (r19 < 0) goto L14;
        String r1 = "#FFFFD700";
    L15:
        r15.setTextColor(Color.parseColor(r1));
        if (r19 < 0) goto L18;
        StringBuilder r2 = new StringBuilder();
        r2.append("+");
    L19:
        r2.append(r19);
        r15.setText(r2.toString());
        ObjectAnimator r3 = g.b(r15, View.SCALE_X.getName(), new float[]{1.0f, 1.5f, 0.6f, 1.0f});
        r3.setDuration(1000);
        ObjectAnimator r4 = g.b(r15, View.SCALE_Y.getName(), new float[]{1.0f, 1.5f, 0.6f, 1.0f});
        r4.setDuration(1000);
        ObjectAnimator r6 = g.b(r15, View.ALPHA.getName(), new float[]{1.0f, 0.0f});
        r6.setDuration(500);
        r6.setStartDelay(1000);
        AnimatorSet r5 = f.a();
        com.yy.base.ani.a.c(r5, r15, "");
        r5.playTogether(new Animator[]{r3, r4, r6});
        r5.start();
        u.X(new RunnableC0951a(this, r13, r14, r15, r16, r17), 1500);
        return;
    L18:
        r2 = new StringBuilder();
        r2.append("");
        goto L19
    L14:
        r1 = "#80FFFFFF";
        goto L15
    L10:
        r0 = R.drawable.streak_lose_bk;
        goto L11
    L23:
        return;
    L22:
        return;
    }

    public void d(String r1, YYTextView r2, YYTextView r3, YYLinearLayout r4, long r5, long r7, boolean r9) {
        if (r9 == false) goto L4;
        c(r1, r2, r3, r4, r5, r7);
        return;
    L4:
        b(r1, r2, r3, r4, r5);
    }
}
