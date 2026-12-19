package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class t extends s {
    private static Method i;

    t(Drawable r1) {
        super(r1);
        g();
    }

    t(u r1, Resources r2) {
        super(r1, r2);
        g();
    }

    private void g() {
        if (i != null) goto L11;
        i = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        Log.w("WrappedDrawableApi21", "Failed to retrieve Drawable#isProjected() method", e);
        return;
    }

    @Override // androidx.core.graphics.drawable.s
    protected boolean c() {
        if (Build.VERSION.SDK_INT != 21) goto L14;
        Drawable r0 = this.g;
        if ((r0 instanceof GradientDrawable) == false) goto L7;
    L12:
        return true;
    L7:
        if ((r0 instanceof DrawableContainer) == true) goto L12;
        if ((r0 instanceof InsetDrawable) == true) goto L12;
        if ((r0 instanceof RippleDrawable) == true) goto L12;
        return false;
    L14:
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Rect getDirtyBounds() {
        return this.g.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline r2) {
        this.g.getOutline(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Drawable r0 = this.g;
        if (r0 == null) goto L10;
        Method r2 = i;
        if (r2 == null) goto L10;
        return ((Boolean) r2.invoke(r0, new Object[0])).booleanValue();
    L8:
        e = move-exception;
        Log.w("WrappedDrawableApi21", "Error calling Drawable#isProjected() method", e);
    L10:
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float r2, float r3) {
        this.g.setHotspot(r2, r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int r2, int r3, int r4, int r5) {
        this.g.setHotspotBounds(r2, r3, r4, r5);
    }

    @Override // androidx.core.graphics.drawable.s, android.graphics.drawable.Drawable
    public boolean setState(@NonNull int[] r1) {
        if (super.setState(r1) == false) goto L6;
        invalidateSelf();
        return true;
    L6:
        return false;
    }

    @Override // androidx.core.graphics.drawable.s, android.graphics.drawable.Drawable
    public void setTint(int r2) {
        if (c() == false) goto L5;
        super.setTint(r2);
        return;
    L5:
        this.g.setTint(r2);
    }

    @Override // androidx.core.graphics.drawable.s, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList r2) {
        if (c() == false) goto L5;
        super.setTintList(r2);
        return;
    L5:
        this.g.setTintList(r2);
    }

    @Override // androidx.core.graphics.drawable.s, android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode r2) {
        if (c() == false) goto L5;
        super.setTintMode(r2);
        return;
    L5:
        this.g.setTintMode(r2);
    }
}
