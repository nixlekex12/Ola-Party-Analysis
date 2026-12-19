package pl.droidsonroids.gif;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
class m extends n {
    m(c r1) {
        super(r1);
    }

    @Override // pl.droidsonroids.gif.n
    public void a() {
        c r0 = this.a;
        long r1 = r0.h.u(r0.g);
        if (r1 < 0) goto L16;
        this.a.c = SystemClock.uptimeMillis() + r1;
        if (this.a.isVisible() == false) goto L12;
        if (this.a.b == false) goto L12;
        c r4 = this.a;
        if (r4.m == true) goto L12;
        r4.a.remove(this);
        c r5 = this.a;
        r5.q = r5.a.schedule(this, r1, TimeUnit.MILLISECONDS);
    L12:
        if (this.a.i.isEmpty() == true) goto L18;
        if (this.a.d() != (this.a.h.l() - 1)) goto L18;
        c r2 = this.a;
        r2.n.sendEmptyMessageAtTime(r2.e(), this.a.c);
    L18:
        if (this.a.isVisible() == true) goto L20;
        return;
    L20:
        if (this.a.n.hasMessages(-1) == true) goto L24;
        this.a.n.sendEmptyMessageAtTime(-1, 0);
        return;
    L24:
        return;
    L16:
        c r3 = this.a;
        r3.c = Long.MIN_VALUE;
        r3.b = false;
        goto L18
    }
}
