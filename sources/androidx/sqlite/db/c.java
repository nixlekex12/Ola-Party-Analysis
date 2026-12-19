package androidx.sqlite.db;

import android.app.ActivityManager;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public final class c {
    @NonNull
    @RestrictTo
    public static Uri a(@NonNull Cursor r0) {
        return r0.getNotificationUri();
    }

    @RestrictTo
    public static boolean b(@NonNull ActivityManager r0) {
        return r0.isLowRamDevice();
    }
}
