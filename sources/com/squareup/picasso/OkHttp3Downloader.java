package com.squareup.picasso;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public final class OkHttp3Downloader implements Downloader {
    private final okhttp3.Cache cache;

    @VisibleForTesting
    final Call.Factory client;
    private boolean sharedClient;

    public OkHttp3Downloader(Context r1) {
        this(Utils.createDefaultCacheDir(r1));
    }

    public OkHttp3Downloader(Context r1, long r2) {
        this(Utils.createDefaultCacheDir(r1), r2);
    }

    public OkHttp3Downloader(File r3) {
        this(r3, Utils.calculateDiskCacheSize(r3));
    }

    public OkHttp3Downloader(File r3, long r4) {
        this(new OkHttpClient.Builder().cache(new okhttp3.Cache(r3, r4)).build());
        this.sharedClient = false;
    }

    public OkHttp3Downloader(Call.Factory r2) {
        this.sharedClient = true;
        this.client = r2;
    }

    public OkHttp3Downloader(OkHttpClient r2) {
        this.sharedClient = true;
        this.client = r2;
        this.cache = r2.cache();
    }

    @Override // com.squareup.picasso.Downloader
    @NonNull
    public Response load(@NonNull okhttp3.Request r2) throws IOException {
        return this.client.newCall(r2).execute();
    }

    @Override // com.squareup.picasso.Downloader
    public void shutdown() {
        if (this.sharedClient == true) goto L11;
        okhttp3.Cache r0 = this.cache;
        if (r0 == null) goto L12;
        r0.close();     // Catch: IOException -> L8
        return;
    L13:
        return;
    L12:
        return;
    }
}
