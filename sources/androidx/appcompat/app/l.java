package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.j1;
import androidx.appcompat.widget.j2;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class l extends ActionBar {
    final j1 a;
    final Window.Callback b;
    final AppCompatDelegateImpl.g c;
    boolean d;
    private boolean e;
    private boolean f;
    private ArrayList<ActionBar.a> g;
    private final Runnable h;
    private final Toolbar.e i;

    class a implements Runnable {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.B();
        }
    }

    class b implements Toolbar.e {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // androidx.appcompat.widget.Toolbar.e
        public boolean onMenuItemClick(MenuItem r3) {
            return this.a.b.onMenuItemSelected(0, r3);
        }
    }

    private final class c implements androidx.appcompat.view.menu.l.a {
        private boolean a;
        final /* synthetic */ l b;

        c(l r1) {
            this.b = r1;
        }

        @Override // androidx.appcompat.view.menu.l.a
        public boolean a(@NonNull androidx.appcompat.view.menu.f r3) {
            this.b.b.onMenuOpened(108, r3);
            return true;
        }

        @Override // androidx.appcompat.view.menu.l.a
        public void onCloseMenu(@NonNull androidx.appcompat.view.menu.f r2, boolean r3) {
            if (this.a == false) goto L5;
            return;
        L5:
            this.a = true;
            this.b.a.m();
            this.b.b.onPanelClosed(108, r2);
            this.a = false;
        }
    }

    private final class d implements androidx.appcompat.view.menu.f.a {
        final /* synthetic */ l a;

        d(l r1) {
            this.a = r1;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public boolean onMenuItemSelected(@NonNull androidx.appcompat.view.menu.f r1, @NonNull MenuItem r2) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public void onMenuModeChange(@NonNull androidx.appcompat.view.menu.f r5) {
            if (this.a.a.c() == false) goto L6;
            this.a.b.onPanelClosed(108, r5);
            return;
        L6:
            if (this.a.b.onPreparePanel(0, null, r5) == false) goto L10;
            this.a.b.onMenuOpened(108, r5);
            return;
        }
    }

    private class e implements AppCompatDelegateImpl.g {
        final /* synthetic */ l a;

        e(l r1) {
            this.a = r1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.g
        public boolean a(int r2) {
            if (r2 != 0) goto L8;
            l r3 = this.a;
            if (r3.d == true) goto L9;
            r3.a.f();
            this.a.d = true;
            return false;
        L9:
            return false;
        L8:
            return false;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.g
        public View onCreatePanelView(int r2) {
            if (r2 == 0) goto L4;
            return null;
        L4:
            return new View(this.a.a.getContext());
        }
    }

    l(@NonNull Toolbar r4, @Nullable CharSequence r5, @NonNull Window.Callback r6) {
        this.g = new ArrayList();
        this.h = new a(this);
        b r0 = new b(this);
        this.i = r0;
        androidx.core.util.h.g(r4);
        j2 r1 = new j2(r4, false);
        this.a = r1;
        this.b = (Window.Callback) androidx.core.util.h.g(r6);
        r1.setWindowCallback(r6);
        r4.setOnMenuItemClickListener(r0);
        r1.setWindowTitle(r5);
        this.c = new e(this);
    }

    private Menu A() {
        if (this.e == true) goto L6;
        this.a.w(new c(this), new d(this));
        this.e = true;
    L6:
        return this.a.q();
    }

    void B() {
        Menu r0 = A();
        if ((r0 instanceof androidx.appcompat.view.menu.f) == false) goto L5;
        androidx.appcompat.view.menu.f r1 = (androidx.appcompat.view.menu.f) r0;
    L6:
        if (r1 == null) goto L20;
        r1.stopDispatchingItemsChanged();
    L20:
        r0.clear();     // Catch: Throwable -> L16
        if (this.b.onCreatePanelMenu(0, r0) == true) goto L11;
    L12:
        r0.clear();     // Catch: Throwable -> L16
    L13:
        if (r1 == null) goto L22;
        r1.startDispatchingItemsChanged();
        return;
    L22:
        return;
    L11:
        if (this.b.onPreparePanel(0, null, r0) == true) goto L13;
    L16:
        th = move-exception;
        if (r1 == null) goto L19;
        r1.startDispatchingItemsChanged();
    L19:
        throw th;
    L5:
        r1 = null;
        goto L6
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean f() {
        return this.a.d();
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean g() {
        if (this.a.h() == false) goto L6;
        this.a.collapseActionView();
        return true;
    L6:
        return false;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(boolean r4) {
        if (r4 != this.f) goto L5;
        return;
    L5:
        this.f = r4;
        int r0 = this.g.size();
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L8;
        this.g.get(r1).onMenuVisibilityChanged(r4);
        r1 = r1 + 1;
        goto L6
    }

    @Override // androidx.appcompat.app.ActionBar
    public int i() {
        return this.a.n();
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context j() {
        return this.a.getContext();
    }

    @Override // androidx.appcompat.app.ActionBar
    public CharSequence k() {
        return this.a.getTitle();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void l() {
        this.a.setVisibility(8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean m() {
        this.a.s().removeCallbacks(this.h);
        ViewCompat.p0(this.a.s(), this.h);
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void n(Configuration r1) {
        super.n(r1);
    }

    @Override // androidx.appcompat.app.ActionBar
    void o() {
        this.a.s().removeCallbacks(this.h);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean p(int r5, KeyEvent r6) {
        Menu r0 = A();
        if (r0 == null) goto L13;
        if (r6 == null) goto L6;
        int r2 = r6.getDeviceId();
    L7:
        boolean r3 = true;
        if (KeyCharacterMap.load(r2).getKeyboardType() != 1) goto L11;
        r3 = false;
    L11:
        r0.setQwertyMode(r3);
        return r0.performShortcut(r5, r6, 0);
    L6:
        r2 = -1;
        goto L7
    L13:
        return false;
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean q(KeyEvent r2) {
        if (r2.getAction() != 1) goto L5;
        r();
    L5:
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean r() {
        return this.a.b();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void s(@Nullable Drawable r2) {
        this.a.setBackgroundDrawable(r2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void t(boolean r1) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public void u(Drawable r2) {
        this.a.p(r2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void v(boolean r1) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public void w(CharSequence r2) {
        this.a.setTitle(r2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void x(CharSequence r2) {
        this.a.setWindowTitle(r2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void y() {
        this.a.setVisibility(0);
    }
}
