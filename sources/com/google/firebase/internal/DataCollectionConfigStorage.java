package com.google.firebase.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.events.Event;
import com.google.firebase.events.Publisher;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public class DataCollectionConfigStorage {
    private boolean dataCollectionDefaultEnabled;
    private final Context deviceProtectedContext;
    private final Publisher publisher;
    private final SharedPreferences sharedPreferences;

    public DataCollectionConfigStorage(Context r3, String r4, Publisher r5) {
        Context r6 = directBootSafe(r3);
        this.deviceProtectedContext = r6;
        this.sharedPreferences = r6.getSharedPreferences("com.google.firebase.common.prefs:" + r4, 0);
        this.publisher = r5;
        this.dataCollectionDefaultEnabled = readAutoDataCollectionEnabled();
    }

    private static Context directBootSafe(Context r2) {
        if (Build.VERSION.SDK_INT >= 24) goto L6;
        return r2;
    L6:
        return ContextCompat.createDeviceProtectedStorageContext(r2);
    }

    private boolean readAutoDataCollectionEnabled() {
        if (this.sharedPreferences.contains("firebase_data_collection_default_enabled") == false) goto L7;
        return this.sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
    L7:
        return readManifestDataCollectionEnabled();
    }

    private boolean readManifestDataCollectionEnabled() {
        PackageManager r1 = this.deviceProtectedContext.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L15
        if (r1 == null) goto L13;
        ApplicationInfo r2 = r1.getApplicationInfo(this.deviceProtectedContext.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L15
        if (r2 == null) goto L18;
        Bundle r3 = r2.metaData;     // Catch: PackageManager.NameNotFoundException -> L15
        if (r3 != null) goto L10;
        return true;
    L10:
        if (r3.containsKey("firebase_data_collection_default_enabled") == false) goto L20;
        return r2.metaData.getBoolean("firebase_data_collection_default_enabled");
    L20:
        return true;
    L18:
        return true;
    L13:
        return true;
    L21:
        return true;
    }

    private synchronized void updateDataCollectionDefaultEnabled(boolean r5) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.dataCollectionDefaultEnabled == r5) goto L6;
        this.dataCollectionDefaultEnabled = r5;     // Catch: Throwable -> L8
        this.publisher.publish(new Event(DataCollectionDefaultChange.class, new DataCollectionDefaultChange(r5)));     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public synchronized boolean isEnabled() {
        monitor-enter(this);
        boolean r0 = this.dataCollectionDefaultEnabled;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void setEnabled(Boolean r3) {
        monitor-enter(this);
        if (r3 != null) goto L6;
        this.sharedPreferences.edit().remove("firebase_data_collection_default_enabled").apply();     // Catch: Throwable -> L10
        boolean r4 = readManifestDataCollectionEnabled();     // Catch: Throwable -> L10
    L5:
        updateDataCollectionDefaultEnabled(r4);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r4 = Boolean.TRUE.equals(r3);     // Catch: Throwable -> L10
        this.sharedPreferences.edit().putBoolean("firebase_data_collection_default_enabled", r4).apply();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }
}
