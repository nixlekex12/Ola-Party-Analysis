package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.core.view.ViewCompat;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class k {
    private final Context a;
    private final f b;
    private final boolean c;
    private final int d;
    private final int e;
    private View f;
    private int g;
    private boolean h;
    private l.a i;
    private j j;
    private PopupWindow.OnDismissListener k;
    private final PopupWindow.OnDismissListener l;

    class a implements PopupWindow.OnDismissListener {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.a.e();
        }
    }

    public k(@NonNull Context r8, @NonNull f r9, @NonNull View r10, boolean r11, @AttrRes int r12) {
        this(r8, r9, r10, r11, r12, 0);
    }

    public k(@NonNull Context r2, @NonNull f r3, @NonNull View r4, boolean r5, @AttrRes int r6, @StyleRes int r7) {
        this.g = 8388611;
        this.l = new a(this);
        this.a = r2;
        this.b = r3;
        this.f = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
    }

    @NonNull
    private j a() {
        Display r0 = ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay();
        Point r1 = new Point();
        r0.getRealSize(r1);
        if (Math.min(r1.x, r1.y) < this.a.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        j r3 = new CascadingMenuPopup(this.a, this.f, this.d, this.e, this.c);
    L9:
        r3.b(this.b);
        r3.k(this.l);
        r3.f(this.f);
        r3.setCallback(this.i);
        r3.h(this.h);
        r3.i(this.g);
        return r3;
    L8:
        r3 = new p(this.a, this.b, this.f, this.d, this.e, this.c);
        goto L9
    L5:
        r2 = false;
        goto L6
    }

    private void l(int r4, int r5, boolean r6, boolean r7) {
        j r0 = c();
        r0.l(r7);
        if (r6 == true) goto L5;
    L8:
        r0.show();
        return;
    L5:
        if ((androidx.core.view.r.b(this.g, ViewCompat.G(this.f)) & 7) != 5) goto L7;
        r4 = r4 - this.f.getWidth();
    L7:
        r0.j(r4);
        r0.m(r5);
        int r8 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
        r0.g(new Rect(r4 - r8, r5 - r8, r4 + r8, r5 + r8));
        goto L8
    }

    public void b() {
        if (d() == false) goto L6;
        this.j.dismiss();
        return;
    }

    @NonNull
    @RestrictTo
    public j c() {
        if (this.j != null) goto L6;
        this.j = a();
    L6:
        return this.j;
    }

    public boolean d() {
        j r0 = this.j;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isShowing() == false) goto L7;
        return true;
    }

    protected void e() {
        this.j = null;
        PopupWindow.OnDismissListener r0 = this.k;
        if (r0 == null) goto L6;
        r0.onDismiss();
        return;
    }

    public void f(@NonNull View r1) {
        this.f = r1;
    }

    public void g(boolean r2) {
        this.h = r2;
        j r0 = this.j;
        if (r0 == null) goto L6;
        r0.h(r2);
        return;
    }

    public void h(int r1) {
        this.g = r1;
    }

    public void i(@Nullable PopupWindow.OnDismissListener r1) {
        this.k = r1;
    }

    public void j(@Nullable l.a r2) {
        this.i = r2;
        j r0 = this.j;
        if (r0 == null) goto L6;
        r0.setCallback(r2);
        return;
    }

    public void k() {
        if (m() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
    }

    public boolean m() {
        if (d() == false) goto L6;
        return true;
    L6:
        if (this.f != null) goto L8;
        return false;
    L8:
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int r3, int r4) {
        if (d() == false) goto L6;
        return true;
    L6:
        if (this.f != null) goto L9;
        return false;
    L9:
        l(r3, r4, true, true);
        return true;
    }
}
