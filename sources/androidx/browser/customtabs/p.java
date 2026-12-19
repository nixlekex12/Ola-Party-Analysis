package androidx.browser.customtabs;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
final class p implements o {
    private final android.support.customtabs.c a;

    private p(@NonNull android.support.customtabs.c r1) {
        this.a = r1;
    }

    @NonNull
    static p a(@NonNull IBinder r1) {
        return new p(android.support.customtabs.c.a.Z(r1));
    }

    @Override // androidx.browser.customtabs.o
    public void onGreatestScrollPercentageIncreased(@IntRange int r2, @NonNull Bundle r3) {
        this.a.onGreatestScrollPercentageIncreased(r2, r3);     // Catch: RemoteException -> L4
        return;
    L4:
        Log.e("EngagementSigsCallbkRmt", "RemoteException during IEngagementSignalsCallback transaction");
    }

    @Override // androidx.browser.customtabs.o
    public void onSessionEnded(boolean r2, @NonNull Bundle r3) {
        this.a.onSessionEnded(r2, r3);     // Catch: RemoteException -> L4
        return;
    L4:
        Log.e("EngagementSigsCallbkRmt", "RemoteException during IEngagementSignalsCallback transaction");
    }

    @Override // androidx.browser.customtabs.o
    public void onVerticalScrollEvent(boolean r2, @NonNull Bundle r3) {
        this.a.onVerticalScrollEvent(r2, r3);     // Catch: RemoteException -> L4
        return;
    L4:
        Log.e("EngagementSigsCallbkRmt", "RemoteException during IEngagementSignalsCallback transaction");
    }
}
