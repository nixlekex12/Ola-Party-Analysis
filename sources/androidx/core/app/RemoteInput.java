package androidx.core.app;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteInput {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface EditChoicesBeforeSending {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Source {
    }

    @RequiresApi
    static class a {
        @DoNotInline
        static void a(Object r0, Intent r1, Bundle r2) {
            android.app.RemoteInput.addResultsToIntent((android.app.RemoteInput[]) r0, r1, r2);
        }

        public static android.app.RemoteInput b(RemoteInput r0) {
            throw null;
        }

        @DoNotInline
        static Bundle c(Intent r0) {
            return android.app.RemoteInput.getResultsFromIntent(r0);
        }
    }

    @RequiresApi
    static android.app.RemoteInput a(RemoteInput r0) {
        return a.b(r0);
    }

    @RequiresApi
    static android.app.RemoteInput[] b(RemoteInput[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        android.app.RemoteInput[] r1 = new android.app.RemoteInput[r4.length];
        int r2 = 0;
    L7:
        if (r2 >= r4.length) goto L9;
        RemoteInput r3 = r4[r2];
        r1[r2] = a(null);
        r2 = r2 + 1;
        goto L7
    L9:
        return r1;
    }
}
