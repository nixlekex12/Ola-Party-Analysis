package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class h implements androidx.core.internal.view.b {
    private View A;
    private androidx.core.view.b B;
    private MenuItem.OnActionExpandListener C;
    private boolean D;
    private ContextMenu.ContextMenuInfo E;
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private CharSequence e;
    private CharSequence f;
    private Intent g;
    private char h;
    private int i;
    private char j;
    private int k;
    private Drawable l;
    private int m;
    f n;
    private q o;
    private Runnable p;
    private MenuItem.OnMenuItemClickListener q;
    private CharSequence r;
    private CharSequence s;
    private ColorStateList t;
    private PorterDuff.Mode u;
    private boolean v;
    private boolean w;
    private boolean x;
    private int y;
    private int z;

    class a implements androidx.core.view.b.InterfaceC0050b {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // androidx.core.view.b.InterfaceC0050b
        public void onActionProviderVisibilityChanged(boolean r2) {
            h r3 = this.a;
            r3.n.onItemVisibleChanged(r3);
        }
    }

    h(f r2, int r3, int r4, int r5, int r6, CharSequence r7, int r8) {
        this.i = 4096;
        this.k = 4096;
        this.y = 16;
        this.n = r2;
        this.a = r4;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.z = r8;
    }

    private static void d(StringBuilder r0, int r1, int r2, String r3) {
        if ((r1 & r2) != r2) goto L6;
        r0.append(r3);
        return;
    }

    private Drawable e(Drawable r2) {
        if (r2 != null) goto L4;
    L16:
        return r2;
    L4:
        if (this.x == false) goto L16;
        if (this.v == false) goto L8;
    L9:
        r2 = androidx.core.graphics.drawable.a.r(r2).mutate();
        if (this.v == false) goto L13;
        androidx.core.graphics.drawable.a.o(r2, this.t);
    L13:
        if (this.w == false) goto L15;
        androidx.core.graphics.drawable.a.p(r2, this.u);
    L15:
        this.x = false;
        goto L16
    L8:
        if (this.w == false) goto L16;
        goto L9
    }

    boolean A() {
        if (this.n.isShortcutsVisible() == true) goto L5;
    L7:
        return false;
    L5:
        if (g() == 0) goto L7;
        return true;
    }

    public boolean B() {
        if ((this.z & 4) != 4) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.core.internal.view.b
    public androidx.core.view.b a() {
        return this.B;
    }

    @Override // androidx.core.internal.view.b
    public androidx.core.internal.view.b b(androidx.core.view.b r2) {
        androidx.core.view.b r0 = this.B;
        if (r0 == null) goto L5;
        r0.h();
    L5:
        this.A = null;
        this.B = r2;
        this.n.onItemsChanged(true);
        androidx.core.view.b r3 = this.B;
        if (r3 == null) goto L8;
        r3.j(new a(this));
    L8:
        return this;
    }

    public void c() {
        this.n.onItemActionRequestChanged(this);
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.z & 8) != 0) goto L6;
        return false;
    L6:
        if (this.A != null) goto L9;
        return true;
    L9:
        MenuItem.OnActionExpandListener r0 = this.C;
        if (r0 == null) goto L16;
        if (r0.onMenuItemActionCollapse(this) == true) goto L16;
        return false;
    L16:
        return this.n.collapseItemActionView(this);
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public boolean expandActionView() {
        if (j() == true) goto L5;
        return false;
    L5:
        MenuItem.OnActionExpandListener r0 = this.C;
        if (r0 == null) goto L12;
        if (r0.onMenuItemActionExpand(this) == true) goto L12;
        return false;
    L12:
        return this.n.expandItemActionView(this);
    }

    public int f() {
        return this.d;
    }

    char g() {
        if (this.n.isQwertyMode() == false) goto L6;
        return this.j;
    L6:
        return this.h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public View getActionView() {
        View r0 = this.A;
        if (r0 == null) goto L5;
        return r0;
    L5:
        androidx.core.view.b r1 = this.B;
        if (r1 == null) goto L9;
        View r2 = r1.d(this);
        this.A = r2;
        return r2;
    L9:
        return null;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.j;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable r0 = this.l;
        if (r0 == null) goto L7;
        return e(r0);
    L7:
        if (this.m == 0) goto L10;
        Drawable r1 = androidx.appcompat.content.res.a.b(this.n.getContext(), this.m);
        this.m = 0;
        this.l = r1;
        return e(r1);
    L10:
        return null;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.t;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence r0 = this.f;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.e;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.s;
    }

    String h() {
        char r0 = g();
        if (r0 != 0) goto L6;
        return "";
    L6:
        Resources r1 = this.n.getContext().getResources();
        StringBuilder r2 = new StringBuilder();
        if (ViewConfiguration.get(this.n.getContext()).hasPermanentMenuKey() == false) goto L10;
        r2.append(r1.getString(R.string.abc_prepend_shortcut_label));
    L10:
        if (this.n.isQwertyMode() == false) goto L12;
        int r3 = this.k;
    L13:
        d(r2, r3, 65536, r1.getString(R.string.abc_menu_meta_shortcut_label));
        d(r2, r3, 4096, r1.getString(R.string.abc_menu_ctrl_shortcut_label));
        d(r2, r3, 2, r1.getString(R.string.abc_menu_alt_shortcut_label));
        d(r2, r3, 1, r1.getString(R.string.abc_menu_shift_shortcut_label));
        d(r2, r3, 4, r1.getString(R.string.abc_menu_sym_shortcut_label));
        d(r2, r3, 8, r1.getString(R.string.abc_menu_function_shortcut_label));
        if (r0 != '\b') goto L16;
        int r4 = R.string.abc_menu_delete_shortcut_label;
    L23:
        r2.append(r1.getString(r4));
    L25:
        return r2.toString();
    L16:
        if (r0 != '\n') goto L18;
        r4 = R.string.abc_menu_enter_shortcut_label;
        goto L23
    L18:
        if (r0 == ' ') goto L20;
        r2.append(r0);
        goto L25
    L20:
        r4 = R.string.abc_menu_space_shortcut_label;
        goto L23
    L12:
        r3 = this.i;
        goto L13
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        if (this.o == null) goto L5;
        return true;
    L5:
        return false;
    }

    CharSequence i(m.a r1) {
        if (r1 == null) goto L7;
        if (r1.prefersCondensedTitle() == false) goto L7;
        return getTitleCondensed();
    L7:
        return getTitle();
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        if ((this.y & 1) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        if ((this.y & 2) != 2) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        if ((this.y & 16) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b r0 = this.B;
        if (r0 == null) goto L14;
        if (r0.g() == false) goto L14;
        if ((this.y & 8) == 0) goto L9;
    L11:
        return false;
    L9:
        if (this.B.b() == false) goto L11;
        return true;
    L14:
        if ((this.y & 8) == 0) goto L19;
        return false;
    L19:
        return true;
    }

    public boolean j() {
        if ((this.z & 8) != 0) goto L5;
        return false;
    L5:
        if (this.A != null) goto L10;
        androidx.core.view.b r0 = this.B;
        if (r0 == null) goto L10;
        this.A = r0.d(this);
    L10:
        if (this.A == null) goto L14;
        return true;
    L14:
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener r0 = this.q;
        if (r0 != null) goto L5;
    L7:
        f r1 = this.n;
        if (r1.dispatchMenuItemSelected(r1, this) == false) goto L10;
        return true;
    L10:
        Runnable r2 = this.p;
        if (r2 == null) goto L15;
        r2.run();
        return true;
    L15:
        if (this.g != null) goto L27;
    L20:
        androidx.core.view.b r3 = this.B;
        if (r3 != null) goto L23;
        return false;
    L23:
        if (r3.e() == false) goto L29;
        return true;
    L29:
        return false;
    L27:
        this.n.getContext().startActivity(this.g);     // Catch: ActivityNotFoundException -> L18
        return true;
    L18:
        e = move-exception;
        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
        goto L20
    L5:
        if (r0.onMenuItemClick(this) == false) goto L7;
        return true;
    }

    public boolean l() {
        if ((this.y & 32) != 32) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean m() {
        if ((this.y & 4) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean n() {
        if ((this.z & 1) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean o() {
        if ((this.z & 2) != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public androidx.core.internal.view.b p(int r4) {
        Context r0 = this.n.getContext();
        q(LayoutInflater.from(r0).inflate(r4, new LinearLayout(r0), false));
        return this;
    }

    public androidx.core.internal.view.b q(View r3) {
        this.A = r3;
        this.B = null;
        if (r3 != null) goto L5;
    L9:
        this.n.onItemActionRequestChanged(this);
        return this;
    L5:
        if (r3.getId() != (-1)) goto L9;
        int r0 = this.a;
        if (r0 <= 0) goto L9;
        r3.setId(r0);
        goto L9
    }

    public void r(boolean r2) {
        this.D = r2;
        this.n.onItemsChanged(false);
    }

    void s(boolean r4) {
        int r0 = this.y;
        int r1 = r0 & (-3);
        if (r4 == false) goto L5;
        int r5 = 2;
    L6:
        int r6 = r5 | r1;
        this.y = r6;
        if (r0 == r6) goto L10;
        this.n.onItemsChanged(false);
        return;
    L10:
        return;
    L5:
        r5 = 0;
        goto L6
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider r2) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(int r1) {
        return p(r1);
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(View r1) {
        return q(r1);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char r2) {
        if (this.j != r2) goto L5;
        return this;
    L5:
        this.j = Character.toLowerCase(r2);
        this.n.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char r2, int r3) {
        if (this.j == r2) goto L5;
    L7:
        this.j = Character.toLowerCase(r2);
        this.k = KeyEvent.normalizeMetaState(r3);
        this.n.onItemsChanged(false);
        return this;
    L5:
        if (this.k != r3) goto L7;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean r3) {
        int r0 = this.y;
        int r4 = r3 ? 1 : 0;
        int r5 = r4 | (r0 & (-2));
        this.y = r5;
        if (r0 == r5) goto L5;
        this.n.onItemsChanged(false);
    L5:
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean r2) {
        if ((this.y & 4) == 0) goto L5;
        this.n.setExclusiveItemChecked(this);
    L6:
        return this;
    L5:
        s(r2);
        goto L6
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence r1) {
        return setContentDescription(r1);
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public androidx.core.internal.view.b setContentDescription(CharSequence r2) {
        this.r = r2;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean r2) {
        if (r2 == false) goto L4;
        int r3 = this.y | 16;
    L5:
        this.y = r3;
        this.n.onItemsChanged(false);
        return this;
    L4:
        r3 = this.y & (-17);
        goto L5
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int r2) {
        this.l = null;
        this.m = r2;
        this.x = true;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable r2) {
        this.m = 0;
        this.l = r2;
        this.x = true;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public MenuItem setIconTintList(@Nullable ColorStateList r2) {
        this.t = r2;
        this.v = true;
        this.x = true;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode r2) {
        this.u = r2;
        this.w = true;
        this.x = true;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent r1) {
        this.g = r1;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char r2) {
        if (this.h != r2) goto L5;
        return this;
    L5:
        this.h = r2;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char r2, int r3) {
        if (this.h == r2) goto L5;
    L7:
        this.h = r2;
        this.i = KeyEvent.normalizeMetaState(r3);
        this.n.onItemsChanged(false);
        return this;
    L5:
        if (this.i != r3) goto L7;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener r1) {
        this.C = r1;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener r1) {
        this.q = r1;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char r1, char r2) {
        this.h = r1;
        this.j = Character.toLowerCase(r2);
        this.n.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public MenuItem setShortcut(char r1, char r2, int r3, int r4) {
        this.h = r1;
        this.i = KeyEvent.normalizeMetaState(r3);
        this.j = Character.toLowerCase(r2);
        this.k = KeyEvent.normalizeMetaState(r4);
        this.n.onItemsChanged(false);
        return this;
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public void setShowAsAction(int r3) {
        int r0 = r3 & 3;
        if (r0 != 0) goto L5;
    L11:
        this.z = r3;
        this.n.onItemActionRequestChanged(this);
        return;
    L5:
        if (r0 == 1) goto L11;
        if (r0 == 2) goto L11;
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setShowAsActionFlags(int r1) {
        return w(r1);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int r2) {
        return setTitle(this.n.getContext().getString(r2));
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence r3) {
        this.e = r3;
        this.n.onItemsChanged(false);
        q r0 = this.o;
        if (r0 == null) goto L5;
        r0.setHeaderTitle(r3);
    L5:
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence r2) {
        this.f = r2;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence r1) {
        return setTooltipText(r1);
    }

    @Override // androidx.core.internal.view.b, android.view.MenuItem
    public androidx.core.internal.view.b setTooltipText(CharSequence r2) {
        this.s = r2;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean r1) {
        if (y(r1) == false) goto L5;
        this.n.onItemVisibleChanged(this);
    L5:
        return this;
    }

    public void t(boolean r2) {
        int r0 = this.y & (-5);
        if (r2 == false) goto L5;
        int r3 = 4;
    L6:
        this.y = r3 | r0;
        return;
    L5:
        r3 = 0;
        goto L6
    }

    public String toString() {
        CharSequence r0 = this.e;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.toString();
    }

    public void u(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = this.y | 32;
    L5:
        this.y = r2;
        return;
    L4:
        r2 = this.y & (-33);
        goto L5
    }

    void v(ContextMenu.ContextMenuInfo r1) {
        this.E = r1;
    }

    public androidx.core.internal.view.b w(int r1) {
        setShowAsAction(r1);
        return this;
    }

    public void x(q r2) {
        this.o = r2;
        r2.setHeaderTitle(getTitle());
    }

    boolean y(boolean r4) {
        int r0 = this.y;
        int r1 = r0 & (-9);
        if (r4 == false) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 | r1;
        this.y = r6;
        if (r0 == r6) goto L10;
        return true;
    L10:
        return false;
    L5:
        r5 = 8;
        goto L6
    }

    public boolean z() {
        return this.n.getOptionalIconsVisible();
    }
}
