package com.squareup.picasso;

import android.net.NetworkInfo;
import java.io.IOException;
import okhttp3.CacheControl;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes4.dex */
class NetworkRequestHandler extends RequestHandler {

    /* JADX INFO: renamed from: downloader, reason: collision with root package name */
    private final Downloader f852downloader;
    private final Stats stats;

    static class ContentLengthException extends IOException {
        ContentLengthException(String r1) {
            super(r1);
        }
    }

    static final class ResponseException extends IOException {
        final int code;
        final int networkPolicy;

        ResponseException(int r3, int r4) {
            super("HTTP " + r3);
            this.code = r3;
            this.networkPolicy = r4;
        }
    }

    NetworkRequestHandler(Downloader r1, Stats r2) {
        this.f852downloader = r1;
        this.stats = r2;
    }

    private static okhttp3.Request createRequest(Request r2, int r3) {
        if (r3 != 0) goto L4;
        CacheControl r4 = null;
    L14:
        okhttp3.Request.Builder r5 = new okhttp3.Request.Builder().url(r2.uri.toString());
        if (r4 == null) goto L18;
        r5.cacheControl(r4);
    L18:
        return r5.build();
    L4:
        if (NetworkPolicy.isOfflineOnly(r3) == false) goto L6;
        r4 = CacheControl.FORCE_CACHE;
        goto L14
    L6:
        CacheControl.Builder r0 = new CacheControl.Builder();
        if (NetworkPolicy.shouldReadFromDiskCache(r3) == true) goto L10;
        r0.noCache();
    L10:
        if (NetworkPolicy.shouldWriteToDiskCache(r3) == true) goto L12;
        r0.noStore();
    L12:
        r4 = r0.build();
        goto L14
    }

    @Override // com.squareup.picasso.RequestHandler
    public boolean canHandleRequest(Request r2) {
        String r3 = r2.uri.getScheme();
        if ("http".equals(r3) == false) goto L5;
    L8:
        return true;
    L5:
        if ("https".equals(r3) == true) goto L8;
        return false;
    }

    @Override // com.squareup.picasso.RequestHandler
    int getRetryCount() {
        return 2;
    }

    @Override // com.squareup.picasso.RequestHandler
    public RequestHandler.Result load(Request r6, int r7) throws IOException {
        okhttp3.Request r8 = createRequest(r6, r7);
        Response r9 = this.f852downloader.load(r8);
        ResponseBody r0 = r9.body();
        if (r9.isSuccessful() == true) goto L5;
        r0.close();
        throw new ResponseException(r9.code(), r6.networkPolicy);
    L5:
        if (r9.cacheResponse() != null) goto L7;
        Picasso.LoadedFrom r10 = Picasso.LoadedFrom.NETWORK;
    L9:
        if (r10 != Picasso.LoadedFrom.DISK) goto L16;
        if (r0.contentLength() != 0) goto L16;
        r0.close();
        throw new ContentLengthException("Received response with 0 content-length header.");
    L16:
        if (r10 != Picasso.LoadedFrom.NETWORK) goto L21;
        if (r0.contentLength() <= 0) goto L21;
        this.stats.dispatchDownloadFinished(r0.contentLength());
    L21:
        return new RequestHandler.Result(r0.source(), r10);
    L7:
        r10 = Picasso.LoadedFrom.DISK;
        goto L9
    }

    @Override // com.squareup.picasso.RequestHandler
    boolean shouldRetry(boolean r1, NetworkInfo r2) {
        if (r2 != null) goto L4;
    L7:
        return true;
    L4:
        if (r2.isConnected() == true) goto L7;
        return false;
    }

    @Override // com.squareup.picasso.RequestHandler
    boolean supportsReplay() {
        return true;
    }
}
