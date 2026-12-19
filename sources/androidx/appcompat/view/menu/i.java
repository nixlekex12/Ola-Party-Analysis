package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class i extends androidx.appcompat.view.menu.c implements MenuItem {
    private final androidx.core.internal.view.b d;
    private Method e;

    private class a extends androidx.core.view.b {
        final ActionProvider d;
        final /* synthetic */ i e;

        a(i r1, Context r2, ActionProvider r3) {
            this.e = r1;
            super(r2);
            this.d = r3;
        }

        @Override // androidx.core.view.b
        public boolean a() {
            return this.d.hasSubMenu();
        }

        @Override // androidx.core.view.b
        public View c() {
            return this.d.onCreateActionView();
        }

        @Override // androidx.core.view.b
        public boolean e() {
            return this.d.onPerformDefaultAction();
        }

        @Override // androidx.core.view.b
        public void f(SubMenu r3) {
            this.d.onPrepareSubMenu(this.e.d(r3));
        }
    }

    @RequiresApi
    private class b extends a implements ActionProvider.VisibilityListener {
        private androidx.core.view.b.InterfaceC0050b f;
        final /* synthetic */ i g;

        b(i r1, Context r2, ActionProvider r3) {
            this.g = r1;
            super(r1, r2, r3);
        }

        @Override // androidx.core.view.b
        public boolean b() {
            return this.d.isVisible();
        }

        @Override // androidx.core.view.b
        public View d(MenuItem r2) {
            return this.d.onCreateActionView(r2);
        }

        @Override // androidx.core.view.b
        public boolean g() {
            return this.d.overridesItemVisibility();
        }

        @Override // androidx.core.view.b
        public void j(androidx.core.view.b.InterfaceC0050b r2) {
            this.f = r2;
            ActionProvider r0 = this.d;
            if (r2 == null) goto L5;
            b r3 = this;
        L6:
            r0.setVisibilityListener(r3);
            return;
        L5:
            r3 = null;
            goto L6
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean r2) {
            androidx.core.view.b.InterfaceC0050b r0 = this.f;
            if (r0 == null) goto L6;
            r0.onActionProviderVisibilityChanged(r2);
            return;
        }
    }

    static class c extends FrameLayout implements androidx.appcompat.view.c {
        final CollapsibleActionView a;

        /* JADX WARN: Multi-variable type inference failed */
        c(View r2) {
            super(r2.getContext());
            this.a = (CollapsibleActionView) r2;
            addView(r2);
        }

        View a() {
            return (View) this.a;
        }

        @Override // androidx.appcompat.view.c
        public void onActionViewCollapsed() {
            this.a.onActionViewCollapsed();
        }

        @Override // androidx.appcompat.view.c
        public void onActionViewExpanded() {
            this.a.onActionViewExpanded();
        }
    }

    private class d implements MenuItem.OnActionExpandListener {
        private final MenuItem.OnActionExpandListener a;
        final /* synthetic */ i b;

        d(i r1, MenuItem.OnActionExpandListener r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem r3) {
            return this.a.onMenuItemActionCollapse(this.b.c(r3));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem r3) {
            return this.a.onMenuItemActionExpand(this.b.c(r3));
        }
    }

    private class e implements MenuItem.OnMenuItemClickListener {
        private final MenuItem.OnMenuItemClickListener a;
        final /* synthetic */ i b;

        e(i r1, MenuItem.OnMenuItemClickListener r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem r3) {
            return this.a.onMenuItemClick(this.b.c(r3));
        }
    }

    public i(Context r1, androidx.core.internal.view.b r2) {
        super(r1);
        if (r2 == null) goto L7;
        this.d = r2;
        return;
    L7:
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.d.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        androidx.core.view.b r0 = this.d.a();
        if ((r0 instanceof a) == true) goto L5;
        return null;
    L5:
        return ((a) r0).d;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View r0 = this.d.getActionView();
        if ((r0 instanceof c) == true) goto L5;
        return r0;
    L5:
        return ((c) r0).a();
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.d.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.d.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.d.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.d.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.d.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return d(this.d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.d.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.d.getTooltipText();
    }

    public void h(boolean r7) {
    L7:
        e = move-exception;
        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e);
        return;
    L3:
        if (this.e != null) goto L5;
        this.e = this.d.getClass().getDeclaredMethod("setExclusiveCheckable", new Class[]{Boolean.TYPE});     // Catch: Exception -> L7
    L5:
        this.e.invoke(this.d, new Object[]{Boolean.valueOf(r7)});     // Catch: Exception -> L7
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.d.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.d.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.d.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.d.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider r3) {
        b r0 = new b(this, this.a, r3);
        androidx.core.internal.view.b r1 = this.d;
        if (r3 != null) goto L6;
        r0 = null;
    L6:
        r1.b(r0);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int r3) {
        this.d.setActionView(r3);
        View r4 = this.d.getActionView();
        if ((r4 instanceof CollapsibleActionView) == false) goto L5;
        this.d.setActionView(new c(r4));
    L5:
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View r2) {
        if ((r2 instanceof CollapsibleActionView) == false) goto L5;
        r2 = new c(r2);
    L5:
        this.d.setActionView(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char r2) {
        this.d.setAlphabeticShortcut(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char r2, int r3) {
        this.d.setAlphabeticShortcut(r2, r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean r2) {
        this.d.setCheckable(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean r2) {
        this.d.setChecked(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence r2) {
        this.d.setContentDescription(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean r2) {
        this.d.setEnabled(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int r2) {
        this.d.setIcon(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable r2) {
        this.d.setIcon(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList r2) {
        this.d.setIconTintList(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode r2) {
        this.d.setIconTintMode(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent r2) {
        this.d.setIntent(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char r2) {
        this.d.setNumericShortcut(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char r2, int r3) {
        this.d.setNumericShortcut(r2, r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener r3) {
        androidx.core.internal.view.b r0 = this.d;
        if (r3 == null) goto L5;
        d r1 = new d(this, r3);
    L6:
        r0.setOnActionExpandListener(r1);
        return this;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener r3) {
        androidx.core.internal.view.b r0 = this.d;
        if (r3 == null) goto L5;
        e r1 = new e(this, r3);
    L6:
        r0.setOnMenuItemClickListener(r1);
        return this;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char r2, char r3) {
        this.d.setShortcut(r2, r3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char r2, char r3, int r4, int r5) {
        this.d.setShortcut(r2, r3, r4, r5);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int r2) {
        this.d.setShowAsAction(r2);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int r2) {
        this.d.setShowAsActionFlags(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int r2) {
        this.d.setTitle(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence r2) {
        this.d.setTitle(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence r2) {
        this.d.setTitleCondensed(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence r2) {
        this.d.setTooltipText(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean r2) {
        return this.d.setVisible(r2);
    }
}
