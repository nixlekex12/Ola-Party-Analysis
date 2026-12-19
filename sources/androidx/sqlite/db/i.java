package androidx.sqlite.db;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public final class i {
    @NonNull
    @RestrictTo
    public static List<Uri> a(@NonNull Cursor r0) {
        return h.a(r0);
    }

    @RestrictTo
    public static void b(@NonNull Cursor r0, @NonNull ContentResolver r1, @NonNull List<Uri> r2) {
        g.a(r0, r1, r2);
    }
}
