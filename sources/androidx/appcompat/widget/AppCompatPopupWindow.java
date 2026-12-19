package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;

/* JADX INFO: loaded from: classes.dex */
class AppCompatPopupWindow extends PopupWindow {
    private static final boolean b = false;
    private boolean a;

    static {
        b = false;
    }

    public AppCompatPopupWindow(@NonNull Context r2, @Nullable AttributeSet r3, @AttrRes int r4) {
        super(r2, r3, r4);
        a(r2, r3, r4, 0);
    }

    public AppCompatPopupWindow(@NonNull Context r1, @Nullable AttributeSet r2, @AttrRes int r3, @StyleRes int r4) {
        super(r1, r2, r3, r4);
        a(r1, r2, r3, r4);
    }

    private void a(Context r2, AttributeSet r3, int r4, int r5) {
        h2 r6 = h2.v(r2, r3, new int[]{R.attr.popupBackground, R.attr.popupAnimationStyle, com.live.party.R.attr.overlapAnchor}, r4, r5);
        if (r6.s(2) == false) goto L5;
        b(r6.a(2, false));
    L5:
        setBackgroundDrawable(r6.g(0));
        r6.w();
    }

    private void b(boolean r2) {
        if (b == false) goto L5;
        this.a = r2;
        return;
    L5:
        androidx.core.widget.n.a(this, r2);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View r2, int r3, int r4) {
        if (b == true) goto L5;
    L7:
        super.showAsDropDown(r2, r3, r4);
        return;
    L5:
        if (this.a == false) goto L7;
        r4 = r4 - r2.getHeight();
        goto L7
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View r2, int r3, int r4, int r5) {
        if (b == true) goto L5;
    L7:
        super.showAsDropDown(r2, r3, r4, r5);
        return;
    L5:
        if (this.a == false) goto L7;
        r4 = r4 - r2.getHeight();
        goto L7
    }

    @Override // android.widget.PopupWindow
    public void update(View r7, int r8, int r9, int r10, int r11) {
        if (b == true) goto L5;
    L7:
        super.update(r7, r8, r9, r10, r11);
        return;
    L5:
        if (this.a == false) goto L7;
        r9 = r9 - r7.getHeight();
        goto L7
    }
}
