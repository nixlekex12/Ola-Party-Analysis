package com.yy.game.wight;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.AbstractWindow;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    protected Context a;
    protected FrameLayout b;
    protected View c;
    private boolean d;
    private b e;
    private boolean f;

    /* JADX INFO: renamed from: com.yy.game.wight.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC0992a implements View.OnClickListener {
        final /* synthetic */ a a;

        ViewOnClickListenerC0992a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (a.b(this.a) == false) goto L6;
            this.a.d();
            return;
        }
    }

    public interface b {
        void onDismiss();
    }

    public a(Context r3) {
        this.d = true;
        this.a = r3;
        YYFrameLayout r1 = new YYFrameLayout(r3);
        this.b = r1;
        r1.setBackgroundColor(-1728053248);
        this.b.setOnClickListener(new ViewOnClickListenerC0992a(this));
        View r4 = c(this.b);
        this.c = r4;
        if (r4 == null) goto L6;
        r4.setClickable(true);
        return;
    }

    static /* synthetic */ boolean b(a r0) {
        return r0.d;
    }

    protected abstract View c(FrameLayout r1);

    public void d() {
        if (this.b.getParent() != null) goto L5;
    L7:
        this.f = false;
        b r0 = this.e;
        if (r0 == null) goto L11;
        r0.onDismiss();
        return;
    L11:
        return;
    L5:
        if ((this.b.getParent() instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) this.b.getParent()).removeView(this.b);
        goto L7
    }

    public boolean e() {
        return this.f;
    }

    public void f(AbstractWindow r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (e() == false) goto L7;
        return;
    L7:
        r3.getExtLayer().addView(this.b, -1, -1);
        this.f = true;
    }
}
