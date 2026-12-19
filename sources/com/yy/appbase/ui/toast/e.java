package com.yy.appbase.ui.toast;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    private YYTextView a;
    private final List<g> b;
    private g c;
    private Runnable d;

    class a implements Runnable {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            g r0 = e.a(this.a);
            if (r0 != null) goto L5;
            e.b(this.a, null);
            e.c(this.a);
            return;
        L5:
            e.d(this.a, r0);
            e.b(this.a, r0);
        }
    }

    public e(@NonNull Context r3) {
        this.b = new ArrayList(5);
        this.d = new a(this);
        this.a = (YYTextView) LayoutInflater.from(r3).inflate(R.layout.layout_global_toast, null);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-1, -2);
        r4.gravity = 49;
        this.a.setLayoutParams(r4);
        this.a.setBackgroundColor(x0.b(R.color.warn_toast_bg));
        this.a.setEllipsize(TextUtils.TruncateAt.END);
    }

    static /* synthetic */ g a(e r0) {
        return r0.h();
    }

    static /* synthetic */ g b(e r0, g r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ void c(e r0) {
        r0.f();
    }

    static /* synthetic */ void d(e r0, g r1) {
        r0.k(r1);
    }

    private void f() {
        if (this.a.getVisibility() != 0) goto L6;
        this.a.setVisibility(8);
        return;
    }

    private void g(g r5) {
        Iterator<g> r0 = this.b.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().d < r5.d) goto L9;
        r1 = r1 + 1;
    L9:
        this.b.add(r1, r5);
    }

    @Nullable
    private g h() {
        if (this.b.isEmpty() == false) goto L7;
        return null;
    L7:
        return this.b.remove(0);
    }

    private void k(@NonNull g r4) {
        this.a.setBackgroundColor(r4.c);
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.a.getLayoutParams();
        if (r0 == null) goto L8;
        float r1 = r0.topMargin;
        float r2 = r4.e;
        if (r1 == r2) goto L8;
        r0.topMargin = (int) r2;
        this.a.setLayoutParams(r0);
    L8:
        if ((this.a.getContext() instanceof Activity) == false) goto L10;
        t.j((Activity) this.a.getContext(), this.a);
    L10:
        this.a.setText(r4.a);
        if (this.a.getVisibility() == 0) goto L13;
        this.a.setVisibility(0);
    L13:
        u.X(this.d, r4.b);
    }

    public View e() {
        return this.a;
    }

    public void i(g r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r2.a) == false) goto L7;
        return;
    L7:
        if (r2.equals(this.c) == false) goto L10;
        u.Z(this.d);
        this.d.run();
        return;
    L10:
        this.b.remove(r2);
    }

    public void j(boolean r2) {
        YYTextView r0 = this.a;
        if (r0 == null) goto L6;
        r0.setSingleLine(r2);
        return;
    }

    public void l(g r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r6.a) == false) goto L7;
        return;
    L7:
        if (r6.equals(this.c) == false) goto L10;
        this.c = r6;
        u.Z(this.d);
        u.X(this.d, r6.b);
        return;
    L10:
        int r0 = this.b.indexOf(r6);
        if (r0 < 0) goto L16;
        g r1 = this.b.get(r0);
        long r2 = Math.max(r1.b, r6.b);
        r1.b = r2;
        r6.b = r2;
        if (r1.d < r6.d) goto L15;
        return;
    L15:
        this.b.remove(r1);
    L16:
        g(r6);
        if (this.c != null) goto L21;
        this.d.run();
        return;
    }
}
