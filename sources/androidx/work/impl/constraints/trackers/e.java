package androidx.work.impl.constraints.trackers;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e {
    public static /* bridge */ /* synthetic */ Network a(ConnectivityManager r0) {
        return r0.getActiveNetwork();
    }
}
