package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class r extends n implements SubMenu {
    private final androidx.core.internal.view.c e;

    r(Context r1, androidx.core.internal.view.c r2) {
        super(r1, r2);
        this.e = r2;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.e.clearHeader();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return c(this.e.getItem());
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int r2) {
        this.e.setHeaderIcon(r2);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable r2) {
        this.e.setHeaderIcon(r2);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int r2) {
        this.e.setHeaderTitle(r2);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence r2) {
        this.e.setHeaderTitle(r2);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View r2) {
        this.e.setHeaderView(r2);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int r2) {
        this.e.setIcon(r2);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable r2) {
        this.e.setIcon(r2);
        return this;
    }
}
