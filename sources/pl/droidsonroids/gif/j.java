package pl.droidsonroids.gif;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
class j extends Handler {
    private final WeakReference<c> a;

    j(c r2) {
        super(Looper.getMainLooper());
        this.a = new WeakReference(r2);
    }

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message r4) {
        c r0 = this.a.get();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r4.what != (-1)) goto L8;
        r0.invalidateSelf();
        return;
    L8:
        Iterator<a> r1 = r0.i.iterator();
    L10:
        if (r1.hasNext() == false) goto L14;
        r1.next().a(r4.what);
        goto L10
    }
}
