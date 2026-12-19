package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class f extends ActionMode {
    final Context a;
    final b b;

    @RestrictTo
    public static class a implements b.a {
        final ActionMode.Callback a;
        final Context b;
        final ArrayList<f> c;
        final androidx.collection.h<Menu, Menu> d;

        public a(Context r1, ActionMode.Callback r2) {
            this.b = r1;
            this.a = r2;
            this.c = new ArrayList();
            this.d = new androidx.collection.h();
        }

        private Menu f(Menu r4) {
            Menu r0 = this.d.get(r4);
            if (r0 != null) goto L6;
            n r1 = new n(this.b, (androidx.core.internal.view.a) r4);
            this.d.put(r4, r1);
            return r1;
        L6:
            return r0;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(b r2, Menu r3) {
            return this.a.onCreateActionMode(e(r2), f(r3));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b r4, MenuItem r5) {
            return this.a.onActionItemClicked(e(r4), new androidx.appcompat.view.menu.i(this.b, (androidx.core.internal.view.b) r5));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b r2, Menu r3) {
            return this.a.onPrepareActionMode(e(r2), f(r3));
        }

        @Override // androidx.appcompat.view.b.a
        public void d(b r2) {
            this.a.onDestroyActionMode(e(r2));
        }

        public ActionMode e(b r5) {
            int r0 = this.c.size();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L10;
            f r2 = this.c.get(r1);
            if (r2 == null) goto L9;
            if (r2.b != r5) goto L9;
            return r2;
        L9:
            r1 = r1 + 1;
            goto L3
        L10:
            f r3 = new f(this.b, r5);
            this.c.add(r3);
            return r3;
        }
    }

    public f(Context r1, b r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.b.a();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.b.b();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new n(this.a, (androidx.core.internal.view.a) this.b.c());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.b.d();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.b.e();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.b.g();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.b.h();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.b.i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.b.j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View r2) {
        this.b.k(r2);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int r2) {
        this.b.l(r2);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence r2) {
        this.b.m(r2);
    }

    @Override // android.view.ActionMode
    public void setTag(Object r2) {
        this.b.n(r2);
    }

    @Override // android.view.ActionMode
    public void setTitle(int r2) {
        this.b.o(r2);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence r2) {
        this.b.p(r2);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean r2) {
        this.b.q(r2);
    }
}
