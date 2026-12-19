package androidx.core.app;

import android.app.PendingIntent;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class RemoteActionCompatParcelizer {
    public RemoteActionCompatParcelizer() {
    }

    public static RemoteActionCompat read(VersionedParcel r3) {
        RemoteActionCompat r0 = new RemoteActionCompat();
        r0.a = (IconCompat) r3.v(r0.a, 1);
        r0.b = r3.l(r0.b, 2);
        r0.c = r3.l(r0.c, 3);
        r0.d = (PendingIntent) r3.r(r0.d, 4);
        r0.e = r3.h(r0.e, 5);
        r0.f = r3.h(r0.f, 6);
        return r0;
    }

    public static void write(RemoteActionCompat r2, VersionedParcel r3) {
        r3.x(false, false);
        r3.M(r2.a, 1);
        r3.D(r2.b, 2);
        r3.D(r2.c, 3);
        r3.H(r2.d, 4);
        r3.z(r2.e, 5);
        r3.z(r2.f, 6);
    }
}
