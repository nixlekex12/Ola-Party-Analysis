package tv.athena.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.RequiresPermission;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.l1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class NetworkUtils {
    private static BroadcastReceiver a;
    private static volatile NetworkInfo b;
    private static l1 c;
    public static final NetworkUtils d = null;

    static {
        NetworkUtils r0 = new NetworkUtils();
        d = r0;
        r0.g(g.b());
    }

    private NetworkUtils() {
    }

    public static final /* synthetic */ void a(NetworkUtils r0, Context r1) {
        r0.f(r1);
    }

    public static final /* synthetic */ void b(NetworkUtils r0, Context r1) {
        r0.h(r1);
    }

    @RequiresPermission
    private final NetworkInfo c(Context r3) {
        NetworkInfo r0 = b;
        if (r0 != null) goto L6;
    L4:
        NetworkInfo r4 = d(r3);
        b = r4;
        return r4;
    L6:
        if (r0.isAvailable() == false) goto L4;
        if (r0.isConnectedOrConnecting() == false) goto L4;
        return r0;
    }

    @RequiresPermission
    private final NetworkInfo d(Context r4) {
        if (r4 == null) goto L14;
        Object r5 = r4.getApplicationContext().getSystemService("connectivity");     // Catch: Throwable -> L9
        if (r5 == null) goto L8;
        return ((ConnectivityManager) r5).getActiveNetworkInfo();
    L8:
        throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        tv.athena.util.log.b.a("NetworkUtils", "error on getActiveNetworkInfo ", th, new Object[0]);
        return null;
    L14:
        return null;
    }

    @RequiresPermission
    private final void f(Context r9) {
        h(r9);
        l1 r0 = c;
        if (r0 == null) goto L6;
        l1.a.a(r0, null, 1, null);
    L6:
        if (e(r9) == false) goto L8;
        tv.athena.util.log.b.b("NetworkUtils", "Network connected changed, updated NetworkInfo", new Object[0]);
        return;
    L8:
        c = kotlinx.coroutines.g.d(d1.a, null, null, new NetworkUtils$onNetConnectChanged$1(r9, null), 3, null);
    }

    private final void g(Context r3) {
        if (a != null) goto L6;
        a = new NetworkUtils$registerNetWorkReceiver$1();
        IntentFilter r0 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        r3.registerReceiver(a, r0);
        return;
    }

    @RequiresPermission
    private final void h(Context r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        b = d(r1);
    }

    @RequiresPermission
    public final boolean e(@Nullable Context r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        NetworkInfo r8 = c(r7);
        if (r8 != null) goto L8;
    L15:
        if (r8 == null) goto L29;
        StringBuilder r1 = new StringBuilder();
        r1.append("network type = ");
        r1.append(r8.getType());
        r1.append(", ");
        if (r8.isAvailable() == false) goto L19;
        String r3 = "available";
    L20:
        r1.append(r3);
        r1.append(", ");
        String r4 = "";
        if (r8.isConnected() == false) goto L23;
        String r5 = "";
    L24:
        r1.append(r5);
        r1.append(" connected");
        r1.append(", ");
        if (r8.isConnectedOrConnecting() == true) goto L28;
        r4 = "not";
    L28:
        r1.append(r4);
        r1.append(" isConnectedOrConnecting");
        String r9 = r1.toString();
    L30:
        tv.athena.util.log.b.a("NetworkUtils", "isNetworkAvailable network info" + r9, null, new Object[0]);
        return false;
    L23:
        r5 = "not";
        goto L24
    L19:
        r3 = "inavailable";
        goto L20
    L29:
        r9 = "no active network";
        goto L30
    L8:
        if (r8.isConnected() == false) goto L10;
        return true;
    L10:
        if (r8.isAvailable() == false) goto L15;
        if (r8.isConnectedOrConnecting() == false) goto L15;
        return true;
    }
}
