package androidx.webkit;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.internal.e0;
import java.io.FileNotFoundException;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public final class DropDataContentProvider extends ContentProvider {
    DropDataContentProviderBoundaryInterface a;

    public DropDataContentProvider() {
    }

    private DropDataContentProviderBoundaryInterface a() {
        if (this.a != null) goto L6;
        DropDataContentProviderBoundaryInterface r0 = e0.c().getDropDataProvider();
        this.a = r0;
        r0.onCreate();
    L6:
        return this.a;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Bundle call(@NonNull String r2, @Nullable String r3, @Nullable Bundle r4) {
        return a().call(r2, r3, r4);
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri r1, @Nullable String r2, @Nullable String[] r3) {
        throw new UnsupportedOperationException("delete method is not supported.");
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri r2) {
        return a().getType(r2);
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri r1, @Nullable ContentValues r2) {
        throw new UnsupportedOperationException("Insert method is not supported.");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public ParcelFileDescriptor openFile(@NonNull Uri r1, @NonNull String r2) throws FileNotFoundException {
        return a().openFile(this, r1);
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri r7, @Nullable String[] r8, @Nullable String r9, @Nullable String[] r10, @Nullable String r11) {
        return a().query(r7, r8, r9, r10, r11);
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri r1, @Nullable ContentValues r2, @Nullable String r3, @Nullable String[] r4) {
        throw new UnsupportedOperationException("update method is not supported.");
    }
}
