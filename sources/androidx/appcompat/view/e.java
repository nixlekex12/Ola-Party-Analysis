package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class e extends b implements androidx.appcompat.view.menu.f.a {
    private Context c;
    private ActionBarContextView d;
    private b.a f;
    private WeakReference<View> g;
    private boolean h;
    private boolean i;
    private androidx.appcompat.view.menu.f j;

    public e(Context r1, ActionBarContextView r2, b.a r3, boolean r4) {
        this.c = r1;
        this.d = r2;
        this.f = r3;
        androidx.appcompat.view.menu.f r5 = new androidx.appcompat.view.menu.f(r2.getContext()).setDefaultShowAsAction(1);
        this.j = r5;
        r5.setCallback(this);
        this.i = r4;
    }

    @Override // androidx.appcompat.view.b
    public void a() {
        if (this.h == false) goto L5;
        return;
    L5:
        this.h = true;
        this.f.d(this);
    }

    @Override // androidx.appcompat.view.b
    public View b() {
        WeakReference<View> r0 = this.g;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    @Override // androidx.appcompat.view.b
    public Menu c() {
        return this.j;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater d() {
        return new g(this.d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence e() {
        return this.d.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.d.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void i() {
        this.f.c(this, this.j);
    }

    @Override // androidx.appcompat.view.b
    public boolean j() {
        return this.d.j();
    }

    @Override // androidx.appcompat.view.b
    public void k(View r2) {
        this.d.setCustomView(r2);
        if (r2 == null) goto L5;
        WeakReference<View> r0 = new WeakReference(r2);
    L6:
        this.g = r0;
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // androidx.appcompat.view.b
    public void l(int r2) {
        m(this.c.getString(r2));
    }

    @Override // androidx.appcompat.view.b
    public void m(CharSequence r2) {
        this.d.setSubtitle(r2);
    }

    @Override // androidx.appcompat.view.b
    public void o(int r2) {
        p(this.c.getString(r2));
    }

    @Override // androidx.appcompat.view.menu.f.a
    public boolean onMenuItemSelected(@NonNull androidx.appcompat.view.menu.f r1, @NonNull MenuItem r2) {
        return this.f.b(this, r2);
    }

    @Override // androidx.appcompat.view.menu.f.a
    public void onMenuModeChange(@NonNull androidx.appcompat.view.menu.f r1) {
        i();
        this.d.l();
    }

    @Override // androidx.appcompat.view.b
    public void p(CharSequence r2) {
        this.d.setTitle(r2);
    }

    @Override // androidx.appcompat.view.b
    public void q(boolean r2) {
        super.q(r2);
        this.d.setTitleOptional(r2);
    }
}
