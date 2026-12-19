package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class MockView extends View {
    private Paint a;
    private Paint b;
    private Paint c;
    private boolean d;
    private boolean f;
    protected String g;
    private Rect h;
    private int i;
    private int j;
    private int k;
    private int l;

    public MockView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.f = true;
        this.g = null;
        this.h = new Rect();
        this.i = Color.argb(255, 0, 0, 0);
        this.j = Color.argb(255, CrashConfig.DEFAULT_MAX_NO_OF_LINES, CrashConfig.DEFAULT_MAX_NO_OF_LINES, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        this.k = Color.argb(255, 50, 50, 50);
        this.l = 4;
        a(r3, r4);
    }

    public MockView(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.a = new Paint();
        this.b = new Paint();
        this.c = new Paint();
        this.d = true;
        this.f = true;
        this.g = null;
        this.h = new Rect();
        this.i = Color.argb(255, 0, 0, 0);
        this.j = Color.argb(255, CrashConfig.DEFAULT_MAX_NO_OF_LINES, CrashConfig.DEFAULT_MAX_NO_OF_LINES, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        this.k = Color.argb(255, 50, 50, 50);
        this.l = 4;
        a(r2, r3);
    }

    private void a(Context r6, AttributeSet r7) {
        if (r7 == null) goto L26;
        TypedArray r8 = r6.obtainStyledAttributes(r7, new int[]{R.attr.mock_diagonalsColor, R.attr.mock_label, R.attr.mock_labelBackgroundColor, R.attr.mock_labelColor, R.attr.mock_showDiagonals, R.attr.mock_showLabel});
        int r1 = r8.getIndexCount();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L24;
        int r3 = r8.getIndex(r2);
        if (r3 != 1) goto L10;
        this.g = r8.getString(r3);
    L23:
        r2 = r2 + 1;
        goto L5
    L10:
        if (r3 != 4) goto L12;
        this.d = r8.getBoolean(r3, this.d);
        goto L23
    L12:
        if (r3 != 0) goto L15;
        this.i = r8.getColor(r3, this.i);
        goto L23
    L15:
        if (r3 != 2) goto L18;
        this.k = r8.getColor(r3, this.k);
        goto L23
    L18:
        if (r3 != 3) goto L21;
        this.j = r8.getColor(r3, this.j);
        goto L23
    L21:
        if (r3 != 5) goto L23;
        this.f = r8.getBoolean(r3, this.f);
        goto L23
    L24:
        r8.recycle();
    L26:
        if (this.g == null) goto L31;
    L28:
        this.a.setColor(this.i);
        this.a.setAntiAlias(true);
        this.b.setColor(this.j);
        this.b.setAntiAlias(true);
        this.c.setColor(this.k);
        this.l = Math.round(this.l * (getResources().getDisplayMetrics().xdpi / 160.0f));
        return;
    L31:
        this.g = r6.getResources().getResourceEntryName(getId());     // Catch: Exception -> L30
        goto L28
    }

    @Override // android.view.View
    public void onDraw(Canvas r14) {
        super.onDraw(r14);
        int r0 = getWidth();
        int r1 = getHeight();
        if (this.d == false) goto L5;
        r0 = r0 - 1;
        r1 = r1 - 1;
        float r11 = r0;
        float r12 = r1;
        r14.drawLine(0.0f, 0.0f, r11, r12, this.a);
        r14.drawLine(0.0f, r12, r11, 0.0f, this.a);
        r14.drawLine(0.0f, 0.0f, r11, 0.0f, this.a);
        r14.drawLine(r11, 0.0f, r11, r12, this.a);
        r14.drawLine(r11, r12, 0.0f, r12, this.a);
        r14.drawLine(0.0f, r12, 0.0f, 0.0f, this.a);
    L5:
        String r2 = this.g;
        if (r2 != null) goto L8;
        return;
    L8:
        if (this.f == false) goto L12;
        this.b.getTextBounds(r2, 0, r2.length(), this.h);
        float r3 = (r0 - this.h.width()) / 2.0f;
        float r4 = ((r1 - this.h.height()) / 2.0f) + this.h.height();
        this.h.offset((int) r3, (int) r4);
        Rect r5 = this.h;
        int r6 = r5.left;
        int r7 = this.l;
        r5.set(r6 - r7, r5.top - r7, r5.right + r7, r5.bottom + r7);
        r14.drawRect(this.h, this.c);
        r14.drawText(this.g, r3, r4, this.b);
        return;
    }
}
