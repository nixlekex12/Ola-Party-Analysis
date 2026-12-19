package androidx.core.content;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: androidx.core.content.a$a, reason: collision with other inner class name */
    @RequiresApi
    static class C0038a {
        @DoNotInline
        static Cursor a(ContentResolver r0, Uri r1, String[] r2, String r3, String[] r4, String r5, CancellationSignal r6) {
            return r0.query(r1, r2, r3, r4, r5, r6);
        }
    }

    @Nullable
    public static Cursor a(@NonNull ContentResolver r7, @NonNull Uri r8, @Nullable String[] r9, @Nullable String r10, @Nullable String[] r11, @Nullable String r12, @Nullable androidx.core.os.a r13) {
        if (r13 != null) goto L14;
        Object r14 = null;
    L7:
        return C0038a.a(r7, r8, r9, r10, r11, r12, (CancellationSignal) r14);
    L4:
        e = move-exception;
        if ((e instanceof OperationCanceledException) == true) goto L12;
        throw e;
    L12:
        throw new androidx.core.os.OperationCanceledException();
    L14:
        r14 = r13.b();     // Catch: Exception -> L4
        goto L7
    }
}
