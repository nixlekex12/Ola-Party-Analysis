package com.google.android.gms.measurement;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzgi;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class AppMeasurementContentProvider extends ContentProvider {
    public AppMeasurementContentProvider() {
    }

    @Override // android.content.ContentProvider
    public void attachInfo(@NonNull Context r1, @NonNull ProviderInfo r2) {
        super.attachInfo(r1, r2);
        if ("com.google.android.gms.measurement.google_measurement_service".equals(r2.authority) == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.");
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri r1, @Nullable String r2, @NonNull String[] r3) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri r1) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri r1, @NonNull ContentValues r2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context r0 = getContext();
        Preconditions.checkNotNull(r0);
        zzgi.zzp(r0, null, null);
        return false;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri r1, @NonNull String[] r2, @Nullable String r3, @NonNull String[] r4, @Nullable String r5) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri r1, @Nullable ContentValues r2, @Nullable String r3, @NonNull String[] r4) {
        return 0;
    }
}
