package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface pvs {
    int pvs(@NonNull Uri r1, @Nullable ContentValues r2, @Nullable String r3, @Nullable String[] r4);

    int pvs(@NonNull Uri r1, @Nullable String r2, @Nullable String[] r3);

    Cursor pvs(@NonNull Uri r1, @Nullable String[] r2, @Nullable String r3, @Nullable String[] r4, @Nullable String r5);

    Uri pvs(@NonNull Uri r1, @Nullable ContentValues r2);

    @NonNull
    String pvs();

    String pvs(@NonNull Uri r1);
}
