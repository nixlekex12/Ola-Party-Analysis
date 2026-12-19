package org.chromium.support_lib_boundary;

import android.content.ContentProvider;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes11.dex */
public interface DropDataContentProviderBoundaryInterface {
    Uri cache(byte[] r1, String r2, String r3);

    Bundle call(@NonNull String r1, @Nullable String r2, @Nullable Bundle r3);

    String[] getStreamTypes(@NonNull Uri r1, @NonNull String r2);

    String getType(@NonNull Uri r1);

    boolean onCreate();

    void onDragEnd(boolean r1);

    ParcelFileDescriptor openFile(@NonNull ContentProvider r1, @NonNull Uri r2) throws FileNotFoundException;

    Cursor query(@NonNull Uri r1, @Nullable String[] r2, @Nullable String r3, @Nullable String[] r4, @Nullable String r5);

    void setClearCachedDataIntervalMs(int r1);
}
