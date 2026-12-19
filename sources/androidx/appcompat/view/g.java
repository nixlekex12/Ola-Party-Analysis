package androidx.appcompat.view;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.h2;
import androidx.appcompat.widget.k1;
import androidx.core.view.l0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class g extends MenuInflater {
    static final Class<?>[] e = null;
    static final Class<?>[] f = null;
    final Object[] a;
    final Object[] b;
    Context c;
    private Object d;

    private static class a implements MenuItem.OnMenuItemClickListener {
        private static final Class<?>[] c = null;
        private Object a;
        private Method b;

        static {
            c = new Class[]{MenuItem.class};
        }

        public a(Object r5, String r6) {
            this.a = r5;
            Class<?> r7 = r5.getClass();
            this.b = r7.getMethod(r6, c);     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            InflateException r1 = new InflateException("Couldn't resolve menu item onClick handler " + r6 + " in class " + r7.getName());
            r1.initCause(e);
            throw r1;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem r6) {
        L8:
            e = move-exception;
            throw new RuntimeException(e);
        L3:
            if (this.b.getReturnType() == Boolean.TYPE) goto L5;
            this.b.invoke(this.a, new Object[]{r6});     // Catch: Exception -> L8
            return true;
        L5:
            return ((Boolean) this.b.invoke(this.a, new Object[]{r6})).booleanValue();
        }
    }

    private class b {
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D;
        private PorterDuff.Mode E;
        final /* synthetic */ g F;
        private Menu a;
        private int b;
        private int c;
        private int d;
        private int e;
        private boolean f;
        private boolean g;
        private boolean h;
        private int i;
        private int j;
        private CharSequence k;
        private CharSequence l;
        private int m;
        private char n;
        private int o;
        private char p;
        private int q;
        private int r;
        private boolean s;
        private boolean t;
        private boolean u;
        private int v;
        private int w;
        private String x;
        private String y;
        private String z;

        public b(g r1, Menu r2) {
            this.F = r1;
            this.a = r2;
            h();
        }

        private char c(String r2) {
            if (r2 != null) goto L6;
            return 0;
        L6:
            return r2.charAt(0);
        }

        private <T> T e(String r3, Class<?>[] r4, Object[] r5) {
            Constructor<?> r6 = Class.forName(r3, false, this.F.c.getClassLoader()).getConstructor(r4);     // Catch: Exception -> L5
            r6.setAccessible(true);     // Catch: Exception -> L5
            return (T) r6.newInstance(r5);
        L5:
            e = move-exception;
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + r3, e);
            return null;
        }

        private void i(MenuItem r6) {
            MenuItem r0 = r6.setChecked(this.s).setVisible(this.t).setEnabled(this.u);
            boolean r2 = false;
            if (this.r < 1) goto L5;
            boolean r1 = true;
        L6:
            r0.setCheckable(r1).setTitleCondensed(this.l).setIcon(this.m);
            int r3 = this.v;
            if (r3 < 0) goto L10;
            r6.setShowAsAction(r3);
        L10:
            if (this.z == null) goto L17;
            if (this.F.c.isRestricted() == true) goto L15;
            r6.setOnMenuItemClickListener(new a(this.F.b(), this.z));
            goto L17
        L15:
            throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
        L17:
            if (this.r >= 2) goto L19;
        L24:
            String r4 = this.x;
            if (r4 == null) goto L27;
            r6.setActionView((View) e(r4, g.e, this.F.a));
            r2 = true;
        L27:
            int r5 = this.w;
            if (r5 <= 0) goto L32;
            if (r2 == true) goto L31;
            r6.setActionView(r5);
            goto L32
        L31:
            Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
        L32:
            androidx.core.view.b r7 = this.A;
            if (r7 == null) goto L35;
            l0.a(r6, r7);
        L35:
            l0.c(r6, this.B);
            l0.g(r6, this.C);
            l0.b(r6, this.n, this.o);
            l0.f(r6, this.p, this.q);
            PorterDuff.Mode r8 = this.E;
            if (r8 == null) goto L38;
            l0.e(r6, r8);
        L38:
            ColorStateList r9 = this.D;
            if (r9 == null) goto L42;
            l0.d(r6, r9);
            return;
        L42:
            return;
        L19:
            if ((r6 instanceof androidx.appcompat.view.menu.h) == false) goto L22;
            ((androidx.appcompat.view.menu.h) r6).t(true);
            goto L24
        L22:
            if ((r6 instanceof androidx.appcompat.view.menu.i) == false) goto L24;
            ((androidx.appcompat.view.menu.i) r6).h(true);
            goto L24
        L5:
            r1 = false;
            goto L6
        }

        public void a() {
            this.h = true;
            i(this.a.add(this.b, this.i, this.j, this.k));
        }

        public SubMenu b() {
            this.h = true;
            SubMenu r0 = this.a.addSubMenu(this.b, this.i, this.j, this.k);
            i(r0.getItem());
            return r0;
        }

        public boolean d() {
            return this.h;
        }

        public void f(AttributeSet r4) {
            TypedArray r5 = this.F.c.obtainStyledAttributes(r4, new int[]{R.attr.enabled, R.attr.id, R.attr.visible, R.attr.menuCategory, R.attr.orderInCategory, R.attr.checkableBehavior});
            this.b = r5.getResourceId(1, 0);
            this.c = r5.getInt(3, 0);
            this.d = r5.getInt(4, 0);
            this.e = r5.getInt(5, 0);
            this.f = r5.getBoolean(2, true);
            this.g = r5.getBoolean(0, true);
            r5.recycle();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void g(AttributeSet r7) {
            h2 r8 = h2.u(this.F.c, r7, new int[]{R.attr.icon, R.attr.enabled, R.attr.id, R.attr.checked, R.attr.visible, R.attr.menuCategory, R.attr.orderInCategory, R.attr.title, R.attr.titleCondensed, R.attr.alphabeticShortcut, R.attr.numericShortcut, R.attr.checkable, R.attr.onClick, com.live.party.R.attr.actionLayout, com.live.party.R.attr.actionProviderClass, com.live.party.R.attr.actionViewClass, com.live.party.R.attr.alphabeticModifiers, com.live.party.R.attr.contentDescription, com.live.party.R.attr.iconTint, com.live.party.R.attr.iconTintMode, com.live.party.R.attr.numericModifiers, com.live.party.R.attr.showAsAction, com.live.party.R.attr.tooltipText});
            this.i = r8.n(2, 0);
            int r0 = r8.k(5, this.c);
            this.j = (r0 & (-65536)) | (r8.k(6, this.d) & 65535);
            this.k = r8.p(7);
            this.l = r8.p(8);
            this.m = r8.n(0, 0);
            this.n = c(r8.o(9));
            this.o = r8.k(16, 4096);
            this.p = c(r8.o(10));
            this.q = r8.k(20, 4096);
            if (r8.s(11) == false) goto L5;
            int r1 = r8.a(11, false);
        L6:
            this.r = r1;
            this.s = r8.a(3, false);
            this.t = r8.a(4, this.f);
            boolean r2 = true;
            this.u = r8.a(1, this.g);
            this.v = r8.k(21, -1);
            this.z = r8.o(12);
            this.w = r8.n(13, 0);
            this.x = r8.o(15);
            String r3 = r8.o(14);
            this.y = r3;
            if (r3 != null) goto L11;
            r2 = false;
        L11:
            if (r2 == true) goto L13;
        L17:
            if (r2 == false) goto L19;
            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
        L19:
            this.A = null;
        L20:
            this.B = r8.p(17);
            this.C = r8.p(22);
            if (r8.s(19) == false) goto L23;
            this.E = k1.e(r8.k(19, -1), this.E);
        L25:
            if (r8.s(18) == false) goto L27;
            this.D = r8.c(18);
        L28:
            r8.w();
            this.h = false;
            return;
        L27:
            this.D = null;
            goto L28
        L23:
            this.E = null;
            goto L25
        L13:
            if (this.w != 0) goto L17;
            if (this.x != null) goto L17;
            this.A = (androidx.core.view.b) e(r3, g.f, this.F.b);
            goto L20
        L5:
            r1 = this.e;
            goto L6
        }

        public void h() {
            this.b = 0;
            this.c = 0;
            this.d = 0;
            this.e = 0;
            this.f = true;
            this.g = true;
        }
    }

    static {
        Class<?>[] r0 = {Context.class};
        e = r0;
        f = r0;
    }

    public g(Context r3) {
        super(r3);
        this.c = r3;
        Object[] r0 = {r3};
        this.a = r0;
        this.b = r0;
    }

    private Object a(Object r2) {
        if ((r2 instanceof Activity) == false) goto L6;
        return r2;
    L6:
        if ((r2 instanceof ContextWrapper) == true) goto L8;
        return r2;
    L8:
        return a(((ContextWrapper) r2).getBaseContext());
    }

    private void c(XmlPullParser r13, AttributeSet r14, Menu r15) throws XmlPullParserException, IOException {
        b r0 = new b(this, r15);
        int r16 = r13.getEventType();
    L4:
        if (r16 == 2) goto L5;
        r16 = r13.next();
        if (r16 != 1) goto L4;
    L12:
        String r8 = null;
        boolean r6 = false;
        boolean r7 = false;
    L13:
        if (r6 == true) goto L56;
        if (r16 == 1) goto L55;
        if (r16 != 2) goto L18;
        if (r7 == true) goto L53;
        String r17 = r13.getName();
        if (r17.equals("group") == false) goto L47;
        r0.f(r14);
        goto L53
    L47:
        if (r17.equals("item") == false) goto L50;
        r0.g(r14);
        goto L53
    L50:
        if (r17.equals("menu") == false) goto L52;
        c(r13, r14, r0.b());
        goto L53
    L52:
        r8 = r17;
        r7 = true;
    L53:
        r16 = r13.next();
        goto L13
    L18:
        if (r16 != 3) goto L53;
        String r18 = r13.getName();
        if (r7 == false) goto L26;
        if (r18.equals(r8) == false) goto L26;
        r8 = null;
        r7 = false;
    L26:
        if (r18.equals("group") == false) goto L29;
        r0.h();
        goto L53
    L29:
        if (r18.equals("item") == false) goto L39;
        if (r0.d() == true) goto L53;
        androidx.core.view.b r19 = r0.A;
        if (r19 != null) goto L35;
    L37:
        r0.a();
        goto L53
    L35:
        if (r19.a() == false) goto L37;
        r0.b();
        goto L53
    L39:
        if (r18.equals("menu") == false) goto L53;
        r6 = true;
        goto L53
    L55:
        throw new RuntimeException("Unexpected end of document");
    L56:
        return;
    L5:
        String r110 = r13.getName();
        if (r110.equals("menu") == false) goto L9;
        r16 = r13.next();
        goto L12
    L9:
        throw new RuntimeException("Expecting menu, got " + r110);
    }

    Object b() {
        if (this.d != null) goto L6;
        this.d = a(this.c);
    L6:
        return this.d;
    }

    @Override // android.view.MenuInflater
    public void inflate(@LayoutRes int r4, Menu r5) {
        if ((r5 instanceof androidx.core.internal.view.a) == true) goto L6;
        super.inflate(r4, r5);
        return;
    L6:
        XmlResourceParser r1 = null;
        r1 = this.c.getResources().getLayout(r4);     // Catch: Throwable -> L11 IOException -> L13 XmlPullParserException -> L16
        c(r1, Xml.asAttributeSet(r1), r5);     // Catch: Throwable -> L11 IOException -> L13 XmlPullParserException -> L16
        if (r1 == null) goto L24;
        r1.close();
        return;
    L24:
        return;
    L11:
        th = move-exception;
        if (r1 == null) goto L21;
        r1.close();
    L21:
        throw th;
    L16:
        e = move-exception;
        throw new InflateException("Error inflating menu XML", e);     // Catch: Throwable -> L11
    L13:
        e = move-exception;
        throw new InflateException("Error inflating menu XML", e);     // Catch: Throwable -> L11
    }
}
