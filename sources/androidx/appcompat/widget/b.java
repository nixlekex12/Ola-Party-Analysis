package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
class b extends Drawable {
    final ActionBarContainer a;

    public b(ActionBarContainer r1) {
        this.a = r1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r3) {
        ActionBarContainer r0 = this.a;
        if (r0.i == false) goto L7;
        Drawable r1 = r0.h;
        if (r1 == null) goto L16;
        r1.draw(r3);
        return;
    L16:
        return;
    L7:
        Drawable r2 = r0.f;
        if (r2 == null) goto L10;
        r2.draw(r3);
    L10:
        ActionBarContainer r4 = this.a;
        Drawable r5 = r4.g;
        if (r5 != null) goto L13;
        return;
    L13:
        if (r4.j == false) goto L19;
        r5.draw(r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi
    public void getOutline(@NonNull Outline r3) {
        ActionBarContainer r0 = this.a;
        if (r0.i == false) goto L7;
        Drawable r1 = r0.h;
        if (r1 == null) goto L11;
    L9:
        r1.getOutline(r3);
        return;
    L11:
        return;
    L7:
        r1 = r0.f;
        if (r1 != null) goto L9;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r1) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r1) {
    }
}
