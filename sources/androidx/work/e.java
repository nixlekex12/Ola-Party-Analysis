package androidx.work;

import android.app.Notification;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    private final int a;
    private final int b;
    private final Notification c;

    public e(int r1, @NonNull Notification r2, int r3) {
        this.a = r1;
        this.c = r2;
        this.b = r3;
    }

    public int a() {
        return this.b;
    }

    @NonNull
    public Notification b() {
        return this.c;
    }

    public int c() {
        return this.a;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L18:
        return false;
    L8:
        if (e.class != r4.getClass()) goto L18;
        e r5 = (e) r4;
        if (this.a == r5.a) goto L14;
        return false;
    L14:
        if (this.b == r5.b) goto L17;
        return false;
    L17:
        return this.c.equals(r5.c);
    }

    public int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.a + ", mForegroundServiceType=" + this.b + ", mNotification=" + this.c + '}';
    }
}
