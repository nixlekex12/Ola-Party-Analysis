package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class a implements androidx.core.internal.view.b {
    private final int a;
    private final int b;
    private final int c;
    private CharSequence d;
    private CharSequence e;
    private Intent f;
    private char g;
    private int h;
    private char i;
    private int j;
    private Drawable k;
    private Context l;
    private MenuItem.OnMenuItemClickListener m;
    private CharSequence n;
    private CharSequence o;
    private ColorStateList p;
    private PorterDuff.Mode q;
    private boolean r;
    private boolean s;
    private int t;

    public a(Context r1, int r2, int r3, int r4, int r5, CharSequence r6) {
        this.h = 4096;
        this.j = 4096;
        this.t = 16;
        this.l = r1;
        this.a = r3;
        this.b = r2;
        this.c = r5;
        this.d = r6;
    }

    private void c() {
        Drawable r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.r == false) goto L7;
    L8:
        Drawable r1 = androidx.core.graphics.drawable.a.r(r0);
        this.k = r1;
        Drawable r2 = r1.mutate();
        this.k = r2;
        if (this.r == false) goto L12;
        androidx.core.graphics.drawable.a.o(r2, this.p);
    L12:
        if (this.s == false) goto L17;
        androidx.core.graphics.drawable.a.p(this.k, this.q);
        return;
    L17:
        return;
    L7:
        if (this.s == true) goto L8;
    }

    @Override // androidx.core.internal.view.b
    public androidx.core.view.b a() {
        return null;
    }

    @Override // androidx.core.internal.view.b
    public androidx.core.internal.view.b b(androidx.core.view.b r1) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    public androidx.core.internal.view.b d(int r1) {
        throw new UnsupportedOperationException();
    }

    public androidx.core.internal.view.b e(View r1) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    public androidx.core.internal.view.b f(int r1) {
        setShowAsAction(r1);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.i;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.k;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.p;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence r0 = this.e;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.d;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        if ((this.t & 1) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        if ((this.t & 2) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        if ((this.t & 16) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        if ((this.t & 8) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider r1) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(int r1) {
        return d(r1);
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(View r1) {
        return e(r1);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char r1) {
        this.i = Character.toLowerCase(r1);
        return this;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char r1, int r2) {
        this.i = Character.toLowerCase(r1);
        this.j = KeyEvent.normalizeMetaState(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean r2) {
        int r0 = this.t & (-2);
        this.t = (r2 ? 1 : 0) | r0;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean r2) {
        int r0 = this.t & (-3);
        if (r2 == false) goto L5;
        int r3 = 2;
    L6:
        this.t = r3 | r0;
        return this;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence r1) {
        return setContentDescription(r1);
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public androidx.core.internal.view.b setContentDescription(CharSequence r1) {
        this.n = r1;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean r2) {
        int r0 = this.t & (-17);
        if (r2 == false) goto L5;
        int r3 = 16;
    L6:
        this.t = r3 | r0;
        return this;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int r2) {
        this.k = ContextCompat.getDrawable(this.l, r2);
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable r1) {
        this.k = r1;
        c();
        return this;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public MenuItem setIconTintList(@Nullable ColorStateList r1) {
        this.p = r1;
        this.r = true;
        c();
        return this;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode r1) {
        this.q = r1;
        this.s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent r1) {
        this.f = r1;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char r1) {
        this.g = r1;
        return this;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char r1, int r2) {
        this.g = r1;
        this.h = KeyEvent.normalizeMetaState(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener r1) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener r1) {
        this.m = r1;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char r1, char r2) {
        this.g = r1;
        this.i = Character.toLowerCase(r2);
        return this;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public MenuItem setShortcut(char r1, char r2, int r3, int r4) {
        this.g = r1;
        this.h = KeyEvent.normalizeMetaState(r3);
        this.i = Character.toLowerCase(r2);
        this.j = KeyEvent.normalizeMetaState(r4);
        return this;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public void setShowAsAction(int r1) {
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setShowAsActionFlags(int r1) {
        return f(r1);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int r2) {
        this.d = this.l.getResources().getString(r2);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence r1) {
        this.d = r1;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence r1) {
        this.e = r1;
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence r1) {
        return setTooltipText(r1);
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public androidx.core.internal.view.b setTooltipText(CharSequence r1) {
        this.o = r1;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean r3) {
        int r1 = 8;
        int r0 = this.t & 8;
        if (r3 == false) goto L5;
        r1 = 0;
    L5:
        this.t = r0 | r1;
        return this;
    }
}
