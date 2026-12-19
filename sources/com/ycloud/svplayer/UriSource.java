package com.ycloud.svplayer;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class UriSource implements MediaSource {
    protected Map<String, String> mAudioHeaders;
    protected Uri mAudioUri;
    protected Context mContext;
    protected Map<String, String> mHeaders;
    protected Uri mUri;

    public UriSource(Context r1, Uri r2) {
        this.mContext = r1.getApplicationContext();
        this.mUri = r2;
    }

    public UriSource(Context r1, Uri r2, Uri r3) {
        this.mContext = r1.getApplicationContext();
        this.mUri = r2;
        this.mAudioUri = r3;
    }

    public UriSource(Context r1, Uri r2, Map<String, String> r3) {
        this.mContext = r1.getApplicationContext();
        this.mUri = r2;
        this.mHeaders = r3;
    }

    public UriSource(Context r1, Uri r2, Map<String, String> r3, Uri r4, Map<String, String> r5) {
        this.mContext = r1.getApplicationContext();
        this.mUri = r2;
        this.mHeaders = r3;
        this.mAudioUri = r4;
        this.mAudioHeaders = r5;
    }

    @Override // com.ycloud.svplayer.MediaSource
    public MediaExtractor getAudioExtractor() throws IOException {
        MediaExtractor r0 = new MediaExtractor(3);
        r0.setDataSource(this.mContext, this.mUri, this.mHeaders);
        return r0;
    }

    public Map<String, String> getAudioHeaders() {
        return this.mAudioHeaders;
    }

    public Uri getAudioUri() {
        return this.mAudioUri;
    }

    public Context getContext() {
        return this.mContext;
    }

    public Map<String, String> getHeaders() {
        return this.mHeaders;
    }

    public Uri getUri() {
        return this.mUri;
    }

    @Override // com.ycloud.svplayer.MediaSource
    public MediaExtractor getVideoExtractor() throws IOException {
        MediaExtractor r0 = new MediaExtractor(3);
        r0.setDataSource(this.mContext, this.mUri, this.mHeaders);
        return r0;
    }
}
