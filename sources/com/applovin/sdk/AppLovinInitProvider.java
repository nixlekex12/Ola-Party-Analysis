package com.applovin.sdk;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.applovin.impl.d5;
import com.applovin.impl.sdk.k;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinInitProvider extends ContentProvider {
    public AppLovinInitProvider() {
    }

    @Override // android.content.ContentProvider
    public int delete(Uri r1, @Nullable String r2, @Nullable String[] r3) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(Uri r1) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(Uri r1, @Nullable ContentValues r2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        d5.a(getContext());
        k.a(getContext());
        k.b(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(Uri r1, @Nullable String[] r2, @Nullable String r3, @Nullable String[] r4, @Nullable String r5) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri r1, @Nullable ContentValues r2, @Nullable String r3, @Nullable String[] r4) {
        return 0;
    }
}
