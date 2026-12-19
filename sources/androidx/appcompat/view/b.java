package androidx.appcompat.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private Object a;
    private boolean b;

    public interface a {
        boolean a(b r1, Menu r2);

        boolean b(b r1, MenuItem r2);

        boolean c(b r1, Menu r2);

        void d(b r1);
    }

    public b() {
    }

    public abstract void a();

    public abstract View b();

    public abstract Menu c();

    public abstract MenuInflater d();

    public abstract CharSequence e();

    public Object f() {
        return this.a;
    }

    public abstract CharSequence g();

    public boolean h() {
        return this.b;
    }

    public abstract void i();

    public abstract boolean j();

    public abstract void k(View r1);

    public abstract void l(int r1);

    public abstract void m(CharSequence r1);

    public void n(Object r1) {
        this.a = r1;
    }

    public abstract void o(int r1);

    public abstract void p(CharSequence r1);

    public void q(boolean r1) {
        this.b = r1;
    }
}
