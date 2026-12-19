package androidx.core.net;

import android.net.ConnectivityManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class ConnectivityManagerCompat {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface RestrictBackgroundStatus {
    }

    @RequiresApi
    static class a {
        @RequiresPermission
        @DoNotInline
        static boolean a(ConnectivityManager r0) {
            return r0.isActiveNetworkMetered();
        }
    }

    @RequiresPermission
    public static boolean a(@NonNull ConnectivityManager r0) {
        return a.a(r0);
    }
}
