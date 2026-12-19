package androidx.sqlite.db;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public final class d {
    @NonNull
    @RestrictTo
    public static File a(@NonNull Context r0) {
        return r0.getNoBackupFilesDir();
    }
}
