package com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.KSnack;

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.live.party.R;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public View a;
    private LayoutInflater b;
    private RelativeLayout c;
    private Button d;
    private TextView e;
    private com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.KSnack.b f;
    private Animation g;
    private Animation h;

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.KSnack.a$a, reason: collision with other inner class name */
    class RunnableC2102a implements Runnable {
        final /* synthetic */ a a;

        RunnableC2102a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a();
        }
    }

    class b implements Animation.AnimationListener {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            this.a.a.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r2) {
            this.a.a.setVisibility(0);
        }
    }

    class c implements Animation.AnimationListener {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            this.a.a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r2) {
            this.a.a.setVisibility(0);
        }
    }

    public a(ViewGroup r1, Context r2) {
        b(r1, r2);
    }

    private void b(ViewGroup r4, Context r5) {
        LayoutInflater r6 = (LayoutInflater) r5.getApplicationContext().getSystemService("layout_inflater");
        this.b = r6;
        View r7 = r6.inflate(R.layout.layout_snack_normal, null);
        this.a = r7;
        r7.setVisibility(8);
        ViewCompat.c1(this.a, 999.0f);
        r4.addView(this.a, 0, new ViewGroup.LayoutParams(-1, -2));
        this.c = (RelativeLayout) this.a.findViewById(R.id.normal_snack_bar_rlv);
        this.e = (TextView) this.a.findViewById(R.id.snack_bar_txt_message);
        this.d = (Button) this.a.findViewById(R.id.snack_bar_btn_action);
        this.g = com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.Animations.a.C2101a.a();
        this.h = com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.Animations.a.b.a();
    }

    public void a() {
        this.h.setAnimationListener(new c(this));
        this.a.startAnimation(this.h);
        com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.KSnack.b r0 = this.f;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    public a c(@NonNull String r3, @NonNull View.OnClickListener r4) {
        this.d.setVisibility(0);
        this.d.setText(r3);
        this.d.setOnClickListener(r4);
        return this;
    }

    public a d(@NonNull @ColorRes int r3) {
        this.c.getBackground().setColorFilter(this.c.getContext().getResources().getColor(r3), PorterDuff.Mode.SRC);
        return this;
    }

    public a e(@NonNull @ColorRes int r3) {
        Button r0 = this.d;
        r0.setTextColor(r0.getContext().getResources().getColor(r3));
        return this;
    }

    public a f(@NonNull int r5) {
        new Handler().postDelayed(new RunnableC2102a(this), r5);
        return this;
    }

    public a g(@NonNull String r2) {
        if (r2 != null) goto L4;
        r2 = "n/a";
    L4:
        this.e.setText(r2);
        return this;
    }

    public a h(@NonNull @ColorRes int r3) {
        TextView r0 = this.e;
        r0.setTextColor(r0.getContext().getResources().getColor(r3));
        return this;
    }

    public void i() {
        this.g.setAnimationListener(new b(this));
        this.a.startAnimation(this.g);
        com.yy.hiyo.mixmodule.feedback.widget.ksnack_lib.KSnack.b r0 = this.f;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }
}
