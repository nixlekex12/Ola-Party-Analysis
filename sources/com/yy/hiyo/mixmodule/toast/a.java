package com.yy.hiyo.mixmodule.toast;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.toast.g;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private View a;
    private TextView b;
    private final List<g> c;
    private g d;
    private Runnable e;

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.toast.a$a, reason: collision with other inner class name */
    class RunnableC2109a implements Runnable {
        final /* synthetic */ a a;

        RunnableC2109a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            g r0 = a.a(this.a);
            if (r0 != null) goto L5;
            a.b(this.a, null);
            a.c(this.a);
            return;
        L5:
            a.d(this.a, r0);
            a.b(this.a, r0);
        }
    }

    public a(@NonNull Context r3) {
        this.c = new ArrayList(5);
        this.e = new RunnableC2109a(this);
        View r4 = LayoutInflater.from(r3).inflate(R.layout.layout_bottom_global_toast, null);
        this.a = r4;
        this.b = (TextView) r4.findViewById(R.id.toast_msg);
    }

    static /* synthetic */ g a(a r0) {
        return r0.h();
    }

    static /* synthetic */ g b(a r0, g r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void c(a r0) {
        r0.f();
    }

    static /* synthetic */ void d(a r0, g r1) {
        r0.j(r1);
    }

    private void f() {
        if (this.a.getVisibility() != 0) goto L6;
        this.a.setVisibility(8);
        return;
    }

    private void g(g r5) {
        Iterator<g> r0 = this.c.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().d < r5.d) goto L9;
        r1 = r1 + 1;
    L9:
        this.c.add(r1, r5);
    }

    @Nullable
    private g h() {
        if (this.c.isEmpty() == false) goto L7;
        return null;
    L7:
        return this.c.remove(0);
    }

    private void j(@NonNull g r4) {
        this.b.setText(r4.a);
        if (this.a.getVisibility() == 0) goto L5;
        this.a.setVisibility(0);
    L5:
        u.X(this.e, r4.b);
    }

    public View e() {
        return this.a;
    }

    public void i(boolean r2) {
        TextView r0 = this.b;
        if (r0 == null) goto L6;
        r0.setSingleLine(r2);
        return;
    }

    public void k(g r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r7.a) == false) goto L7;
        return;
    L7:
        if (r7.equals(this.d) == false) goto L10;
        this.d = r7;
        u.Z(this.e);
        u.X(this.e, r7.b);
        return;
    L10:
        int r0 = this.c.indexOf(r7);
        if (r0 < 0) goto L19;
        g r1 = this.c.get(r0);
        long r2 = r1.b;
        long r3 = r7.b;
        if (r2 >= r3) goto L15;
        r2 = r3;
    L15:
        r1.b = r2;
        r7.b = r2;
        if (r1.d < r7.d) goto L18;
        return;
    L18:
        this.c.remove(r1);
    L19:
        g(r7);
        if (this.d != null) goto L24;
        this.e.run();
        return;
    }
}
