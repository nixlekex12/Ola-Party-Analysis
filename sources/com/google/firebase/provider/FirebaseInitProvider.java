package com.google.firebase.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.StartupTime;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseInitProvider extends ContentProvider {

    @NonNull
    private static AtomicBoolean currentlyInitializing;

    @Nullable
    private static StartupTime startupTime;

    static {
        startupTime = StartupTime.now();
        currentlyInitializing = new AtomicBoolean(false);
    }

    public FirebaseInitProvider() {
    }

    private static void checkContentProviderAuthority(@NonNull ProviderInfo r1) {
        Preconditions.checkNotNull(r1, "FirebaseInitProvider ProviderInfo cannot be null.");
        if ("com.google.firebase.firebaseinitprovider".equals(r1.authority) == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.");
    }

    @Nullable
    public static StartupTime getStartupTime() {
        return startupTime;
    }

    public static boolean isCurrentlyInitializing() {
        return currentlyInitializing.get();
    }

    @Override // android.content.ContentProvider
    public void attachInfo(@NonNull Context r1, @NonNull ProviderInfo r2) {
        checkContentProviderAuthority(r2);
        super.attachInfo(r1, r2);
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri r1, @Nullable String r2, @Nullable String[] r3) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri r1) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri r1, @Nullable ContentValues r2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        currentlyInitializing.set(true);     // Catch: Throwable -> L12
        if (FirebaseApp.initializeApp(getContext()) != null) goto L8;
        String r1 = "FirebaseApp initialization unsuccessful";
    L7:
        Log.i("FirebaseInitProvider", r1);     // Catch: Throwable -> L12
        currentlyInitializing.set(false);
        return false;
    L8:
        r1 = "FirebaseApp initialization successful";
    L12:
        th = move-exception;
        currentlyInitializing.set(false);
        throw th;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri r1, @Nullable String[] r2, @Nullable String r3, @Nullable String[] r4, @Nullable String r5) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri r1, @Nullable ContentValues r2, @Nullable String r3, @Nullable String[] r4) {
        return 0;
    }
}
