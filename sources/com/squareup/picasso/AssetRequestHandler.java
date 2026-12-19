package com.squareup.picasso;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.IOException;
import okio.Okio;

/* JADX INFO: loaded from: classes4.dex */
class AssetRequestHandler extends RequestHandler {
    private static final int ASSET_PREFIX_LENGTH = 22;
    private AssetManager assetManager;
    private final Context context;
    private final Object lock;

    static {
    }

    AssetRequestHandler(Context r2) {
        this.lock = new Object();
        this.context = r2;
    }

    static String getFilePath(Request r1) {
        return r1.uri.toString().substring(ASSET_PREFIX_LENGTH);
    }

    @Override // com.squareup.picasso.RequestHandler
    public boolean canHandleRequest(Request r3) {
        Uri r4 = r3.uri;
        if ("file".equals(r4.getScheme()) == true) goto L5;
        return false;
    L5:
        if (r4.getPathSegments().isEmpty() == false) goto L7;
        return false;
    L7:
        if ("android_asset".equals(r4.getPathSegments().get(0)) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.squareup.picasso.RequestHandler
    public RequestHandler.Result load(Request r2, int r3) throws IOException {
        if (this.assetManager != null) goto L15;
        Object r4 = this.lock;
        monitor-enter(r4);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.assetManager != null) goto L9;
        this.assetManager = this.context.getAssets();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L11
    L15:
        return new RequestHandler.Result(Okio.source(this.assetManager.open(getFilePath(r2))), Picasso.LoadedFrom.DISK);
    }
}
