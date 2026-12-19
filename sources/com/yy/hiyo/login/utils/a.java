package com.yy.hiyo.login.utils;

import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.yy.appbase.account.LoginTypeData;
import com.yy.base.logger.m;
import com.yy.hiyo.login.view.LoginSmallBtn;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: com.yy.hiyo.login.utils.a$a, reason: collision with other inner class name */
    class AnimationAnimationListenerC2068a implements Animation.AnimationListener {
        final /* synthetic */ LoginSmallBtn a;

        AnimationAnimationListenerC2068a(LoginSmallBtn r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            this.a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    private static boolean a(@NonNull LinearLayout r5, @NonNull LoginTypeData r6) {
        int r1 = 0;
    L4:
        if (r1 >= r5.getChildCount()) goto L21;
        if ((r5.getChildAt(r1) instanceof LoginSmallBtn) == false) goto L21;
        LoginSmallBtn r2 = (LoginSmallBtn) r5.getChildAt(r1);
        if (r2.getData() == null) goto L20;
        if (r6.getType() != r2.getData().b.getType()) goto L20;
        if (r2.getVisibility() != 0) goto L15;
        boolean r7 = true;
    L17:
        if (r7 == r6.isVisible()) goto L27;
        return true;
    L27:
        return false;
    L15:
        r7 = false;
    L20:
        r1 = r1 + 1;
    L21:
        return false;
    }

    private static void b(LoginSmallBtn r2, Boolean r3, Animation r4) {
        if (r3.booleanValue() == false) goto L5;
        r2.setVisibility(0);
        r4.setDuration(400);
    L6:
        r2.clearAnimation();
        r2.startAnimation(r4);
        return;
    L5:
        r4.setDuration(400);
        r4.setAnimationListener(new AnimationAnimationListenerC2068a(r2));
        goto L6
    }

    public static void c(LinearLayout r14, LoginTypeData r15) {
        int r0 = 0;
        if (r14 == null) goto L40;
        if (r15 == null) goto L40;
        if (a(r14, r15) == true) goto L10;
        return;
    L10:
        if (r15 == LoginTypeData.WHATSAPP) goto L12;
    L14:
        LoginSmallBtn r1 = null;
    L16:
        if (r0 >= r14.getChildCount()) goto L39;
        if ((r14.getChildAt(r0) instanceof LoginSmallBtn) == false) goto L47;
        LoginSmallBtn r2 = (LoginSmallBtn) r14.getChildAt(r0);
        if (r2.getData() == null) goto L38;
        if (r15 == r2.getData().b) goto L25;
        boolean r3 = r15.isVisible();
        if (r1 != null) goto L34;
        if (r3 == false) goto L33;
        Boolean r4 = Boolean.valueOf(r2.getData().b.isVisible());
        TranslateAnimation r13 = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
    L37:
        b(r2, r4, r13);
        goto L38
    L33:
        r4 = Boolean.valueOf(r2.getData().b.isVisible());
        r13 = new TranslateAnimation(1, -1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        goto L37
    L34:
        if (r3 == false) goto L36;
        r4 = Boolean.valueOf(r2.getData().b.isVisible());
        r13 = new TranslateAnimation(1, -1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        goto L37
    L36:
        r4 = Boolean.valueOf(r2.getData().b.isVisible());
        r13 = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        goto L37
    L25:
        if (r15.isVisible() == false) goto L27;
        Boolean r5 = Boolean.valueOf(r2.getData().b.isVisible());
        AlphaAnimation r6 = new AlphaAnimation(0.0f, 1.0f);
    L28:
        b(r2, r5, r6);
        r1 = r2;
        goto L38
    L27:
        r5 = Boolean.valueOf(r2.getData().b.isVisible());
        r6 = new AlphaAnimation(1.0f, 0.0f);
    L38:
        r0 = r0 + 1;
        goto L16
    L47:
        return;
    L39:
        return;
    L12:
        if (r15.isVisible() == false) goto L14;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "wa_show"));
    L40:
        m.w("LoginTypeContainerHelper", "updateLoginType ignore, container or loginType is null", new Object[0]);
    }
}
