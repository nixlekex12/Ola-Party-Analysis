package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class w1 extends ListPopupWindow implements s1 {
    private static Method L;
    private s1 K;

    @RestrictTo
    public static class a extends m1 {
        final int p;
        final int q;
        private s1 r;
        private MenuItem s;

        public a(Context r3, boolean r4) {
            super(r3, r4);
            if (1 != r3.getResources().getConfiguration().getLayoutDirection()) goto L5;
            this.p = 21;
            this.q = 22;
            return;
        L5:
            this.p = 22;
            this.q = 21;
        }

        @Override // androidx.appcompat.widget.m1
        public /* bridge */ /* synthetic */ int d(int r1, int r2, int r3, int r4, int r5) {
            return super.d(r1, r2, r3, r4, r5);
        }

        @Override // androidx.appcompat.widget.m1
        public /* bridge */ /* synthetic */ boolean e(MotionEvent r1, int r2) {
            return super.e(r1, r2);
        }

        @Override // androidx.appcompat.widget.m1, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.m1, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.m1, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.m1, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.m1, android.view.View
        public boolean onHoverEvent(MotionEvent r6) {
            if (this.r == null) goto L26;
            ListAdapter r0 = getAdapter();
            if ((r0 instanceof HeaderViewListAdapter) == false) goto L7;
            HeaderViewListAdapter r1 = (HeaderViewListAdapter) r0;
            int r2 = r1.getHeadersCount();
            r0 = r1.getWrappedAdapter();
        L8:
            androidx.appcompat.view.menu.e r3 = (androidx.appcompat.view.menu.e) r0;
            androidx.appcompat.view.menu.h r4 = null;
            if (r6.getAction() == 10) goto L17;
            int r5 = pointToPosition((int) r6.getX(), (int) r6.getY());
            if (r5 == (-1)) goto L17;
            int r7 = r5 - r2;
            if (r7 < 0) goto L17;
            if (r7 >= r3.getCount()) goto L17;
            r4 = r3.c(r7);
        L17:
            MenuItem r8 = this.s;
            if (r8 == r4) goto L26;
            androidx.appcompat.view.menu.f r9 = r3.b();
            if (r8 == null) goto L22;
            this.r.h(r9, r8);
        L22:
            this.s = r4;
            if (r4 == null) goto L26;
            this.r.b(r9, r4);
            goto L26
        L7:
            r2 = 0;
        L26:
            return super.onHoverEvent(r6);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int r5, KeyEvent r6) {
            ListMenuItemView r0 = (ListMenuItemView) getSelectedView();
            if (r0 != null) goto L5;
        L12:
            if (r0 == null) goto L21;
            if (r5 != this.q) goto L21;
            setSelection(-1);
            ListAdapter r7 = getAdapter();
            if ((r7 instanceof HeaderViewListAdapter) == false) goto L18;
            r7 = ((HeaderViewListAdapter) r7).getWrappedAdapter();
        L18:
            ((androidx.appcompat.view.menu.e) r7).b().close(false);
            return true;
        L21:
            return super.onKeyDown(r5, r6);
        L5:
            if (r5 != this.p) goto L12;
            if (r0.isEnabled() == true) goto L9;
        L11:
            return true;
        L9:
            if (r0.getItemData().hasSubMenu() == false) goto L11;
            performItemClick(r0, getSelectedItemPosition(), getSelectedItemId());
            goto L11
        }

        @Override // androidx.appcompat.widget.m1, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent r1) {
            return super.onTouchEvent(r1);
        }

        public void setHoverListener(s1 r1) {
            this.r = r1;
        }

        @Override // androidx.appcompat.widget.m1, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable r1) {
            super.setSelector(r1);
        }
    }

    static {
    L6:
        Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        return;
    L3:
        if (Build.VERSION.SDK_INT > 28) goto L10;
        L = PopupWindow.class.getDeclaredMethod("setTouchModal", new Class[]{Boolean.TYPE});     // Catch: NoSuchMethodException -> L6
        return;
    }

    public w1(@NonNull Context r1, @Nullable AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
    }

    public void Q(Object r3) {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        v1.a(this.G, (Transition) r3);
        return;
    }

    public void R(Object r3) {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        u1.a(this.G, (Transition) r3);
        return;
    }

    public void S(s1 r1) {
        this.K = r1;
    }

    public void T(boolean r5) {
        if (Build.VERSION.SDK_INT > 28) goto L9;
        Method r0 = L;
        if (r0 == null) goto L13;
        r0.invoke(this.G, new Object[]{Boolean.valueOf(r5)});     // Catch: Exception -> L8
        return;
    L8:
        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
        return;
    L13:
        return;
    L9:
        t1.a(this.G, r5);
    }

    @Override // androidx.appcompat.widget.s1
    public void b(@NonNull androidx.appcompat.view.menu.f r2, @NonNull MenuItem r3) {
        s1 r0 = this.K;
        if (r0 == null) goto L6;
        r0.b(r2, r3);
        return;
    }

    @Override // androidx.appcompat.widget.s1
    public void h(@NonNull androidx.appcompat.view.menu.f r2, @NonNull MenuItem r3) {
        s1 r0 = this.K;
        if (r0 == null) goto L6;
        r0.h(r2, r3);
        return;
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    @NonNull
    m1 q(Context r2, boolean r3) {
        a r0 = new a(r2, r3);
        r0.setHoverListener(this);
        return r0;
    }
}
