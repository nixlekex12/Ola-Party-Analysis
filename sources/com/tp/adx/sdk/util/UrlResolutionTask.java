package com.tp.adx.sdk.util;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class UrlResolutionTask extends AsyncTask<String, Void, String> {
    public final a a;

    public interface a {
    }

    public UrlResolutionTask(a r1) {
        this.a = r1;
    }

    public static void getResolvedUrl(String r3, a r4) {
        AsyncTasks.safeExecuteOnExecutor(new UrlResolutionTask(r4), new String[]{r3});     // Catch: Exception -> L5
        return;
    L5:
        UrlHandler.c r5 = (UrlHandler.c) r4;
        UrlHandler.a(r5.e, false);
        r5.e.a(r5.d, null, "Failed to resolve url");
    }

    public final String a(String r6) {
        HttpURLConnection r1 = null;
        String r2 = null;
        r2 = null;
        HttpURLConnection r0 = (HttpURLConnection) new URL(r6).openConnection();     // Catch: Throwable -> L18
        r0.setInstanceFollowRedirects(false);     // Catch: Throwable -> L16
        URI r3 = new URI(r6);     // Catch: Throwable -> L16
        int r7 = r0.getResponseCode();     // Catch: Throwable -> L16
        String r4 = r0.getHeaderField("Location");     // Catch: Throwable -> L16
        if (r7 >= 300) goto L9;
    L14:
        r0.disconnect();
        return r2;
    L9:
        if (r7 >= 400) goto L14;
        r2 = r3.resolve(r4).toString();     // Catch: IllegalArgumentException -> L12 Throwable -> L16
    L13:
        throw new URISyntaxException(r4, "Unable to parse invalid URL");     // Catch: Throwable -> L16
    L16:
        th = th;
        r1 = r0;
    L19:
        if (r1 == null) goto L21;
        r1.disconnect();
    L21:
        throw th;
    L18:
        th = th;
        goto L19
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ String doInBackground(String[] r1) {
        return doInBackground2(r1);
    }

    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public String doInBackground2(String... r6) {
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
        r7 = a(r7);     // Catch: Throwable -> L19
        goto L9
    L14:
        return r7;
    L17:
        return r2;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
        UrlHandler.c r0 = (UrlHandler.c) this.a;
        UrlHandler.a(r0.e, false);
        r0.e.a(r0.d, null, "Task for resolving url was cancelled");
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(String r1) {
        onPostExecute2(r1);
    }

    /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
    public void onPostExecute2(String r5) {
        super.onPostExecute(r5);
        if (isCancelled() == true) goto L7;
        if (r5 == null) goto L7;
        UrlHandler.c r0 = (UrlHandler.c) this.a;
        UrlHandler.a(r0.e, false);
        r0.e.handleResolvedUrl(r0.a, r5, r0.b, r0.c);
        return;
    L7:
        onCancelled();
    }
}
