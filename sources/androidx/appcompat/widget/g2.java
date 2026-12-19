package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class g2 extends y1 {
    private final WeakReference<Context> b;

    public g2(@NonNull Context r1, @NonNull Resources r2) {
        super(r2);
        this.b = new WeakReference(r1);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int r4) throws Resources.NotFoundException {
        Drawable r0 = a(r4);
        Context r1 = this.b.get();
        if (r0 == null) goto L6;
        if (r1 == null) goto L6;
        x1.h().x(r1, r4, r0);
    L6:
        return r0;
    }
}
