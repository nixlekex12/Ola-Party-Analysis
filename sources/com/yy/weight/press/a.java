package com.yy.weight.press;

import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.AnimRes;
import androidx.annotation.NonNull;
import com.live.party.R;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private View a;
    private Animation b;
    private Animation c;

    /* JADX INFO: renamed from: com.yy.weight.press.a$a, reason: collision with other inner class name */
    class C2727a extends b {
        final /* synthetic */ a a;

        C2727a(a r1) {
            this.a = r1;
            super(null);
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r2, MotionEvent r3) {
            if (r2.getTag(R.id.clear_scale) != this) goto L7;
            this.a.g(r3);
            return false;
        L7:
            return false;
        }
    }

    private static class b implements View.OnTouchListener {
        private b() {
        }

        /* synthetic */ b(com.yy.weight.press.b r1) {
            this();
        }
    }

    public a(@NonNull View r2, boolean r3) {
        this.a = r2;
        if (r3 == false) goto L6;
        C2727a r4 = new C2727a(this);
        this.a.setTag(R.id.clear_scale, r4);
        this.a.setOnTouchListener(r4);
        return;
    }

    public static void a(@NonNull View r2) {
        new a(r2, true);
    }

    private void b(Animation r2) {
        if (r2 == null) goto L7;
        View r0 = this.a;
        if (r0 == null) goto L8;
        r0.startAnimation(r2);
        return;
    L8:
        return;
    }

    public static void c(View r2) {
        r2.setTag(R.id.clear_scale, null);
    }

    private synchronized Animation d(int r3) {
        monitor-enter(this);
        View r0 = this.a;     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        Animation r4 = AnimationUtils.loadAnimation(r0.getContext(), r3);     // Catch: Throwable -> L11
        r4.setDuration(80);     // Catch: Throwable -> L11
        r4.setFillAfter(true);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r4;
    L9:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    @AnimRes
    protected int e(MotionEvent r1) {
        return R.anim.btn_click_to_zoom_out_anim;
    }

    @AnimRes
    protected int f(MotionEvent r1) {
        return R.anim.btn_click_to_zoom_in_anim;
    }

    public void g(MotionEvent r3) {
        if (this.a == null) goto L21;
        int r0 = r3.getAction() & 255;
        if (r0 == 0) goto L16;
        if (r0 == 1) goto L12;
        if (r0 == 3) goto L12;
        return;
    L12:
        if (this.c != null) goto L14;
        this.c = d(f(r3));
    L14:
        Animation r4 = this.c;
    L19:
        b(r4);
        return;
    L16:
        if (this.b != null) goto L18;
        this.b = d(e(r3));
    L18:
        r4 = this.b;
        goto L19
    }
}
