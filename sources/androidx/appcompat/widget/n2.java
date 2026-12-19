package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class n2 {
    private final Context a;
    private final View b;
    private final TextView c;
    private final WindowManager.LayoutParams d;
    private final Rect e;
    private final int[] f;
    private final int[] g;

    n2(@NonNull Context r5) {
        WindowManager.LayoutParams r0 = new WindowManager.LayoutParams();
        this.d = r0;
        this.e = new Rect();
        this.f = new int[2];
        this.g = new int[2];
        this.a = r5;
        View r1 = LayoutInflater.from(r5).inflate(R.layout.abc_tooltip, null);
        this.b = r1;
        this.c = (TextView) r1.findViewById(R.id.message);
        r0.setTitle(getClass().getSimpleName());
        r0.packageName = r5.getPackageName();
        r0.type = 1002;
        r0.width = -2;
        r0.height = -2;
        r0.format = -3;
        r0.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        r0.flags = 24;
    }

    private void a(View r9, int r10, int r11, boolean r12, WindowManager.LayoutParams r13) {
        r13.token = r9.getApplicationWindowToken();
        int r0 = this.a.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
        if (r9.getWidth() >= r0) goto L7;
        r10 = r9.getWidth() / 2;
    L7:
        if (r9.getHeight() < r0) goto L9;
        int r1 = this.a.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
        int r2 = r11 + r1;
        int r14 = r11 - r1;
    L10:
        r13.gravity = 49;
        Resources r3 = this.a.getResources();
        if (r12 == false) goto L13;
        int r4 = R.dimen.tooltip_y_offset_touch;
    L14:
        int r5 = r3.getDimensionPixelOffset(r4);
        View r6 = b(r9);
        if (r6 != null) goto L18;
        Log.e("TooltipPopup", "Cannot find app view");
        return;
    L18:
        r6.getWindowVisibleDisplayFrame(this.e);
        Rect r7 = this.e;
        if (r7.left < 0) goto L21;
    L27:
        r6.getLocationOnScreen(this.g);
        r9.getLocationOnScreen(this.f);
        int[] r15 = this.f;
        int r8 = r15[0];
        int[] r16 = this.g;
        int r17 = r8 - r16[0];
        r15[0] = r17;
        r15[1] = r15[1] - r16[1];
        r13.x = (r17 + r10) - (r6.getWidth() / 2);
        int r18 = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.b.measure(r18, r18);
        int r19 = this.b.getMeasuredHeight();
        int r110 = this.f[1];
        int r111 = ((r14 + r110) - r5) - r19;
        int r112 = (r110 + r2) + r5;
        if (r12 == false) goto L32;
        if (r111 >= 0) goto L34;
    L33:
        r13.y = r112;
        return;
    L34:
        r13.y = r111;
        return;
    L32:
        if ((r19 + r112) > this.e.height()) goto L34;
    L21:
        if (r7.top >= 0) goto L27;
        Resources r20 = this.a.getResources();
        int r21 = r20.getIdentifier("status_bar_height", "dimen", "android");
        if (r21 == 0) goto L25;
        int r22 = r20.getDimensionPixelSize(r21);
    L26:
        DisplayMetrics r23 = r20.getDisplayMetrics();
        this.e.set(0, r22, r23.widthPixels, r23.heightPixels);
        goto L27
    L25:
        r22 = 0;
        goto L26
    L13:
        r4 = R.dimen.tooltip_y_offset_non_touch;
        goto L14
    L9:
        r2 = r9.getHeight();
        r14 = 0;
        goto L10
    }

    private static View b(View r3) {
        View r0 = r3.getRootView();
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if ((r1 instanceof WindowManager.LayoutParams) == true) goto L5;
    L7:
        Context r4 = r3.getContext();
    L9:
        if ((r4 instanceof ContextWrapper) == false) goto L15;
        if ((r4 instanceof Activity) == true) goto L13;
        r4 = ((ContextWrapper) r4).getBaseContext();
        goto L9
    L13:
        return ((Activity) r4).getWindow().getDecorView();
    L15:
        return r0;
    L5:
        if (((WindowManager.LayoutParams) r1).type != 2) goto L7;
        return r0;
    }

    void c() {
        if (d() == true) goto L5;
        return;
    L5:
        ((WindowManager) this.a.getSystemService("window")).removeView(this.b);
    }

    boolean d() {
        if (this.b.getParent() == null) goto L5;
        return true;
    L5:
        return false;
    }

    void e(View r8, int r9, int r10, boolean r11, CharSequence r12) {
        if (d() == false) goto L5;
        c();
    L5:
        this.c.setText(r12);
        a(r8, r9, r10, r11, this.d);
        ((WindowManager) this.a.getSystemService("window")).addView(this.b, this.d);
    }
}
