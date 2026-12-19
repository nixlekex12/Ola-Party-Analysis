package com.google.android.gms.ads;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzek;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdkWithMembers
public class MobileAdsInitProvider extends ContentProvider {
    private final zzek zza;

    public MobileAdsInitProvider() {
        this.zza = new zzek();
    }

    @Override // android.content.ContentProvider
    public void attachInfo(@NonNull Context r2, @NonNull ProviderInfo r3) {
        this.zza.attachInfo(r2, r3);
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri r1, @NonNull String r2, @NonNull String[] r3) {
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
        return false;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri r1, @NonNull String[] r2, @NonNull String r3, @NonNull String[] r4, @NonNull String r5) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri r1, @NonNull ContentValues r2, @NonNull String r3, @NonNull String[] r4) {
        return 0;
    }
}
