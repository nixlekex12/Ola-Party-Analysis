package com.zing.zalo.zalosdk.core.servicemap;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.zing.zalo.zalosdk.Constant;
import com.zing.zalo.zalosdk.core.http.HttpClientFactory;
import com.zing.zalo.zalosdk.core.http.HttpClientRequest;
import com.zing.zalo.zalosdk.core.log.Log;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ServiceMapManager {
    public static final String[] SERVICE_MAP_URLS = null;
    private static ServiceMapManager instance;
    private long expireTime;
    private HttpClientFactory httpClientFactory;
    private ServiceMapStorage storage;
    private Map<String, String> urls;

    public static class DownloadServiceMapFilesAsyncTask extends AsyncTask<Integer, Void, JSONObject> {
        private final HttpClientFactory httpClientFactory;
        private ServiceMapListener listener;

        DownloadServiceMapFilesAsyncTask(HttpClientFactory r1, ServiceMapListener r2) {
            this.httpClientFactory = r1;
            this.listener = r2;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ JSONObject doInBackground(Integer[] r1) {
            return doInBackground2(r1);
        }

        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected JSONObject doInBackground2(Integer... r6) {
            String[] r7 = ServiceMapManager.SERVICE_MAP_URLS;
            int r0 = r7.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L9;
            String r2 = r7[r1];
            return new JSONObject(ServiceMapTools.decryptString(this.httpClientFactory.newRequest(HttpClientRequest.Type.GET, r2).getText()));
        L7:
            e = move-exception;
            Log.e("DownloadServiceMapFilesAsyncTask", e.getMessage());
            r1 = r1 + 1;
            goto L3
        L9:
            return null;
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(JSONObject r1) {
            onPostExecute2(r1);
        }

        /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
        protected void onPostExecute2(JSONObject r2) {
            this.listener.receiveJSONObject(r2);
        }
    }

    static {
        SERVICE_MAP_URLS = new String[]{"https://mp3.zing.vn/zdl/service_map_all.bin", "https://zaloapp.com/zdl/service_map_all.bin", "https://news.zing.vn/zdl/service_map_all.bin", "https://n.zing.vn/zdl/service_map_all.bin", "https://srv.mp3.zing.vn/zdl/service_map_all.bin"};
    }

    private ServiceMapManager() {
        this.expireTime = -1;
        this.httpClientFactory = new HttpClientFactory();
        this.urls = new HashMap();
        if (Constant.IS_DEV.booleanValue() == false) goto L5;
        Map<String, String> r0 = this.urls;
        String r6 = "https://dev-oauth.zaloapp.com";
    L6:
        r0.put("oauth_http_s", r6);
        this.urls.put("graph_http_s", "https://graph.zaloapp.com");
        this.urls.put("centralized_http_s", "https://ztevents.zaloapp.com");
        return;
    L5:
        r0 = this.urls;
        r6 = "https://oauth.zaloapp.com";
        goto L6
    }

    static /* synthetic */ void access$000(ServiceMapManager r0, String r1, String r2, String r3, Context r4) {
        r0.updateMapUrls(r1, r2, r3, r4);
    }

    public static synchronized void destroyInstance() {
        monitor-enter(ServiceMapManager.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (instance == null) goto L7;
        instance = null;     // Catch: Throwable -> L9
    L7:
        monitor-exit(ServiceMapManager.class);
    }

    public static synchronized ServiceMapManager getInstance() {
        monitor-enter(ServiceMapManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (instance != null) goto L7;
        instance = new ServiceMapManager();     // Catch: Throwable -> L10
    L7:
        ServiceMapManager r1 = instance;     // Catch: Throwable -> L10
        monitor-exit(ServiceMapManager.class);
        return r1;
    }

    private void updateMapUrls(String r3, String r4, String r5, Context r6) {
        ServiceMapStorage r7 = getStorage(r6);
        r7.setKeyUrlCentralized(r5);
        r7.setKeyUrlGraph(r4);
        r7.setKeyUrlOauth(r3);
        this.urls.put("oauth_http_s", r3);
        this.urls.put("graph_http_s", r4);
        this.urls.put("centralized_http_s", r5);
        long r8 = System.currentTimeMillis() + 86400000;
        this.expireTime = r8;
        r7.setExpireTime(r8);
    }

    private void updateMapUrlsFromPreference(Context r5) {
        ServiceMapStorage r6 = getStorage(r5);
        String r0 = r6.getKeyUrlOauth();
        String r1 = r6.getKeyUrlGraph();
        String r7 = r6.getKeyUrlCentralized();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r7) == true) goto L12;
        this.urls.put("oauth_http_s", r0);
        this.urls.put("graph_http_s", r1);
        this.urls.put("centralized_http_s", r7);
        return;
    }

    public ServiceMapStorage getStorage(Context r2) {
        if (this.storage != null) goto L6;
        this.storage = new ServiceMapStorage(r2);
    L6:
        return this.storage;
    }

    public boolean isExpiredTime(Context r8) {
        long r0 = System.currentTimeMillis();
        ServiceMapStorage r9 = getStorage(r8);
        if (this.expireTime != (-1)) goto L10;
        if (r9.getExpireTime() == 0) goto L7;
        long r2 = r9.getExpireTime();
    L8:
        this.expireTime = r2;
        goto L10
    L7:
        r2 = r0;
    L10:
        if (r0 < this.expireTime) goto L12;
        return true;
    L12:
        return false;
    }

    public void load(final Context r4) {
        updateMapUrlsFromPreference(r4);
        if (isExpiredTime(r4) == true) goto L5;
        return;
    L5:
        if (Constant.IS_DEV.booleanValue() == true) goto L9;
        new DownloadServiceMapFilesAsyncTask(this.httpClientFactory, new AnonymousClass1(this, r4)).execute(new Integer[0]);
        return;
    }

    public void setHttpClientFactory(HttpClientFactory r1) {
        this.httpClientFactory = r1;
    }

    public void setStorage(ServiceMapStorage r1) {
        this.storage = r1;
    }

    public String urlFor(String r3, String r4) {
        String r0 = this.urls.get(r3);
        if (r0 != null) goto L7;
        Log.v("Url for" + r3 + "not found");
        return r4;
    L7:
        if (r0.endsWith("/") == true) goto L13;
        if (r4.startsWith("/") == true) goto L13;
        return r0 + "/" + r4;
    L13:
        return r0 + r4;
    }
}
