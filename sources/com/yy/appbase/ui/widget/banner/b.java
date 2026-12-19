package com.yy.appbase.ui.widget.banner;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.yy.base.taskexecutor.u;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b<T extends View> {
    protected Banner a;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a.Tc();
        }
    }

    public b() {
    }

    public void a(Banner r1) {
        this.a = r1;
        f();
    }

    public abstract T b(Context r1, int r2);

    public boolean c(int r1, @NonNull TextView r2) {
        return false;
    }

    public abstract int d();

    public void e(int r1, @NonNull T r2) {
    }

    public void f() {
        if (this.a == null) goto L6;
        u.W(new a(this));
        return;
    }

    public abstract void g(int r1, @NonNull View r2);

    public boolean h(int r1, @NonNull View r2, MotionEvent r3) {
        return false;
    }

    public void i(int r1, @NonNull T r2) {
    }
}
