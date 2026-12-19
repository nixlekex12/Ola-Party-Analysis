package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class b implements l {
    protected Context a;
    protected Context b;
    protected f c;
    protected LayoutInflater d;
    protected LayoutInflater f;
    private l.a g;
    private int h;
    private int i;
    protected m j;
    private int k;

    public b(Context r1, int r2, int r3) {
        this.a = r1;
        this.d = LayoutInflater.from(r1);
        this.h = r2;
        this.i = r3;
    }

    protected void b(View r2, int r3) {
        ViewGroup r0 = (ViewGroup) r2.getParent();
        if (r0 == null) goto L5;
        r0.removeView(r2);
    L5:
        ((ViewGroup) this.j).addView(r2, r3);
    }

    public abstract void c(h r1, m.a r2);

    @Override // androidx.appcompat.view.menu.l
    public boolean collapseItemActionView(f r1, h r2) {
        return false;
    }

    public m.a d(ViewGroup r4) {
        return (m.a) this.d.inflate(this.i, r4, false);
    }

    protected boolean e(ViewGroup r1, int r2) {
        r1.removeViewAt(r2);
        return true;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean expandItemActionView(f r1, h r2) {
        return false;
    }

    public l.a f() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View g(h r2, View r3, ViewGroup r4) {
        if ((r3 instanceof m.a) == false) goto L5;
        m.a r5 = (m.a) r3;
    L6:
        c(r2, r5);
        return (View) r5;
    L5:
        r5 = d(r4);
        goto L6
    }

    @Override // androidx.appcompat.view.menu.l
    public int getId() {
        return this.k;
    }

    public m h(ViewGroup r4) {
        if (this.j != null) goto L6;
        m r5 = (m) this.d.inflate(this.h, r4, false);
        this.j = r5;
        r5.initialize(this.c);
        updateMenuView(true);
    L6:
        return this.j;
    }

    public void i(int r1) {
        this.k = r1;
    }

    @Override // androidx.appcompat.view.menu.l
    public void initForMenu(Context r1, f r2) {
        this.b = r1;
        this.f = LayoutInflater.from(r1);
        this.c = r2;
    }

    public abstract boolean j(int r1, h r2);

    @Override // androidx.appcompat.view.menu.l
    public void onCloseMenu(f r2, boolean r3) {
        l.a r0 = this.g;
        if (r0 == null) goto L6;
        r0.onCloseMenu(r2, r3);
        return;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.l
    public boolean onSubMenuSelected(q r2) {
        l.a r0 = this.g;
        f r3 = r2;
        if (r0 == null) goto L9;
        if (r2 != null) goto L8;
        r3 = this.c;
    L8:
        return r0.a(r3);
    L9:
        return false;
    }

    @Override // androidx.appcompat.view.menu.l
    public void setCallback(l.a r1) {
        this.g = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.l
    public void updateMenuView(boolean r10) {
        ViewGroup r11 = (ViewGroup) this.j;
        if (r11 != null) goto L5;
        return;
    L5:
        f r0 = this.c;
        int r1 = 0;
        if (r0 == null) goto L24;
        r0.flagActionItems();
        ArrayList<h> r2 = this.c.getVisibleItems();
        int r3 = r2.size();
        int r4 = 0;
        int r5 = 0;
    L8:
        if (r4 >= r3) goto L22;
        h r6 = r2.get(r4);
        if (j(r5, r6) == false) goto L21;
        View r7 = r11.getChildAt(r5);
        if ((r7 instanceof m.a) == false) goto L14;
        h r8 = ((m.a) r7).getItemData();
    L15:
        View r9 = g(r6, r7, r11);
        if (r6 == r8) goto L18;
        r9.setPressed(false);
        r9.jumpDrawablesToCurrentState();
    L18:
        if (r9 == r7) goto L20;
        b(r9, r5);
    L20:
        r5 = r5 + 1;
        goto L21
    L14:
        r8 = null;
    L21:
        r4 = r4 + 1;
        goto L8
    L22:
        r1 = r5;
    L24:
        if (r1 >= r11.getChildCount()) goto L28;
        if (e(r11, r1) == true) goto L24;
        r1 = r1 + 1;
        goto L24
    }
}
