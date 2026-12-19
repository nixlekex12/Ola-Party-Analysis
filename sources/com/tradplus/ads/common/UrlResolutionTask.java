package com.tradplus.ads.common;

import android.net.Uri;
import android.os.AsyncTask;
import com.tradplus.ads.common.util.AsyncTasks;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class UrlResolutionTask extends AsyncTask<String, Void, String> {
    private final UrlResolutionListener mListener;

    interface UrlResolutionListener {
        void onFailure(String r1, Throwable r2);

        void onSuccess(String r1);
    }

    UrlResolutionTask(UrlResolutionListener r1) {
        this.mListener = r1;
    }

    private String getRedirectLocation(String r3) {
        HttpURLConnection r1 = null;
        HttpURLConnection r0 = (HttpURLConnection) new URL(r3).openConnection();     // Catch: Throwable -> L10
        r0.setInstanceFollowRedirects(false);     // Catch: Throwable -> L8
        String r4 = resolveRedirectLocation(r3, r0);     // Catch: Throwable -> L8
        r0.disconnect();
        return r4;
    L8:
        th = th;
        r1 = r0;
    L11:
        if (r1 == null) goto L13;
        r1.disconnect();
    L13:
        throw th;
    L10:
        th = th;
        goto L11
    }

    public static void getResolvedUrl(String r3, UrlResolutionListener r4) {
        AsyncTasks.safeExecuteOnExecutor(new UrlResolutionTask(r4), new String[]{r3});     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        r4.onFailure("Failed to resolve url", e);
    }

    static String resolveRedirectLocation(String r2, HttpURLConnection r3) {
        URI r0 = new URI(r2);
        int r4 = r3.getResponseCode();
        String r5 = r3.getHeaderField("Location");
        if (r4 >= 300) goto L5;
    L10:
        return null;
    L5:
        if (r4 >= 400) goto L10;
        return r0.resolve(r5).toString();
    L9:
        throw new URISyntaxException(r5, "Unable to parse invalid URL");
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ String doInBackground(String[] r1) {
        return doInBackground2(r1);
    }

    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    protected String doInBackground2(String... r6) {
        if (r6 != null) goto L5;
    L18:
        return null;
    L5:
        if (r6.length == 0) goto L18;
        int r1 = 0;
        String r7 = r6[0];     // Catch: Throwable -> L19
        String r2 = null;
    L9:
        if (r7 == null) goto L17;
        if (r1 >= 10) goto L17;
        if (UrlAction.OPEN_IN_APP_BROWSER.shouldTryHandlingUrl(Uri.parse(r7)) == false) goto L14;
        r1 = r1 + 1;
        r2 = r7;
        r7 = getRedirectLocation(r7);     // Catch: Throwable -> L19
        goto L9
    L14:
        return r7;
    L17:
        return r2;
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        this.mListener.onFailure("Task for resolving url was cancelled", null);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(String r1) {
        onPostExecute2(r1);
    }

    /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
    protected void onPostExecute2(String r2) {
        super.onPostExecute(r2);
        if (isCancelled() == true) goto L7;
        if (r2 == null) goto L7;
        this.mListener.onSuccess(r2);
        return;
    L7:
        onCancelled();
    }
}
