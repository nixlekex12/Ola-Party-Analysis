package androidx.core.app;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    @RequiresApi
    static class a {
        @DoNotInline
        static IBinder a(Bundle r0, String r1) {
            return r0.getBinder(r1);
        }

        @DoNotInline
        static void b(Bundle r0, String r1, IBinder r2) {
            r0.putBinder(r1, r2);
        }
    }

    @Nullable
    public static IBinder a(@NonNull Bundle r0, @Nullable String r1) {
        return a.a(r0, r1);
    }

    public static void b(@NonNull Bundle r0, @Nullable String r1, @Nullable IBinder r2) {
        a.b(r0, r1, r2);
    }
}
