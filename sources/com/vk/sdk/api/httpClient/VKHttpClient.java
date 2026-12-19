package com.vk.sdk.api.httpClient;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import com.inmobi.commons.core.configs.AdConfig;
import com.vk.sdk.api.VKParameters;
import com.vk.sdk.api.VKRequest;
import com.vk.sdk.api.model.VKAttachments;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.zip.GZIPInputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class VKHttpClient {
    private static final ExecutorService a = null;
    private static final ExecutorService b = null;

    static class a implements Runnable {
        final /* synthetic */ VKAbstractOperation a;

        a(VKAbstractOperation r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.g(VKHttpClient.a());
        }
    }

    static class b implements Runnable {
        final /* synthetic */ com.vk.sdk.api.httpClient.a a;

        b(com.vk.sdk.api.httpClient.a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.m().a();
        }
    }

    public static class c {
        public URL a;
        public int b;
        public List<Pair<String, String>> c;
        public com.vk.sdk.api.httpClient.e d;
        public Map<String, String> e;
        public boolean f;
        public HttpURLConnection g;

        public c(@Nullable String r2) {
            this.b = 20000;
            if (r2 == null) goto L9;
            this.a = new URL(r2);     // Catch: MalformedURLException -> L6
            return;
        L10:
            return;
        }

        public void a() {
            HttpURLConnection r0 = this.g;
            if (r0 == null) goto L5;
            r0.disconnect();
        L5:
            this.f = true;
        }

        HttpURLConnection b() throws IOException {
            HttpURLConnection r0 = (HttpURLConnection) this.a.openConnection();
            this.g = r0;
            r0.setReadTimeout(this.b);
            this.g.setConnectTimeout(this.b + AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
            this.g.setRequestMethod("POST");
            this.g.setUseCaches(false);
            this.g.setDoInput(true);
            this.g.setDoOutput(true);
            Context r1 = com.vk.sdk.e.a();     // Catch: Exception -> L9
            if (r1 == null) goto L10;
            PackageManager r3 = r1.getPackageManager();     // Catch: Exception -> L9
            if (r3 == null) goto L10;
            PackageInfo r4 = r3.getPackageInfo(r1.getPackageName(), 0);     // Catch: Exception -> L9
            this.g.setRequestProperty("User-Agent", String.format(Locale.US, "%s/%s (%s; Android %d; Scale/%.2f; VK SDK %s; %s)", new Object[]{com.vk.sdk.util.c.b(r1), r4.versionName, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT), Float.valueOf(r1.getResources().getDisplayMetrics().density), "1.6.9", r4.packageName}));     // Catch: Exception -> L9
        L10:
            this.g.setRequestProperty("Connection", "Keep-Alive");
            Map<String, String> r2 = this.e;
            if (r2 == null) goto L17;
            Iterator<Map.Entry<String, String>> r5 = r2.entrySet().iterator();
        L14:
            if (r5.hasNext() == false) goto L17;
            Map.Entry<String, String> r6 = r5.next();
            this.g.addRequestProperty(r6.getKey(), r6.getValue());
        L17:
            if (this.d == null) goto L19;
            this.g.addRequestProperty("Content-length", this.d.b() + "");
            Pair<String, String> r7 = this.d.c();
            this.g.addRequestProperty((String) r7.first, (String) r7.second);
        L19:
            OutputStream r8 = this.g.getOutputStream();
            e(r8);
            r8.close();
            this.g.connect();
            return this.g;
        }

        public String c() throws UnsupportedEncodingException {
            if (this.c != null) goto L6;
            return null;
        L6:
            ArrayList r0 = new ArrayList(this.c.size());
            Iterator<Pair<String, String>> r1 = this.c.iterator();
        L8:
            if (r1.hasNext() == false) goto L16;
            Pair<String, String> r2 = r1.next();
            Object r3 = r2.first;
            if (r3 == null) goto L8;
            if (r2.second == null) goto L8;
            r0.add(String.format("%s=%s", new Object[]{URLEncoder.encode((String) r3, "UTF-8"), URLEncoder.encode((String) r2.second, "UTF-8")}));
            goto L8
        L16:
            return TextUtils.join(ContainerUtils.FIELD_DELIMITER, r0);
        }

        void d(VKParameters r6) {
            ArrayList r0 = new ArrayList(r6.size());
            Iterator<Map.Entry<String, Object>> r7 = r6.entrySet().iterator();
        L4:
            if (r7.hasNext() == false) goto L17;
            Map.Entry<String, Object> r1 = r7.next();
            Object r2 = r1.getValue();
            if ((r2 instanceof VKAttachments) == false) goto L10;
            Pair r3 = new Pair(r1.getKey(), ((VKAttachments) r2).toAttachmentsString());
        L8:
            r0.add(r3);
            goto L4
        L10:
            if ((r2 instanceof Collection) == false) goto L12;
            r3 = new Pair(r1.getKey(), TextUtils.join(",", (Collection) r2));
            goto L8
        L12:
            String r4 = r1.getKey();
            if (r2 != null) goto L15;
            String r5 = null;
        L16:
            r3 = new Pair(r4, r5);
            goto L8
        L15:
            r5 = String.valueOf(r2);
            goto L16
        L17:
            this.c = r0;
        }

        void e(@NonNull OutputStream r5) throws IOException {
            com.vk.sdk.api.httpClient.e r0 = this.d;
            if (r0 == null) goto L5;
            r0.f(r5);
            return;
        L5:
            String r1 = c();
            if (r1 != null) goto L8;
            return;
        L8:
            if (r1.length() <= 0) goto L13;
            BufferedWriter r2 = new BufferedWriter(new OutputStreamWriter(r5, "UTF-8"));
            r2.write(r1);
            r2.flush();
            r2.close();
            return;
        }
    }

    public interface d {
        void b(long r1, long r3);
    }

    public static class e {
        public final int a;
        public final long b;
        public Map<String, String> c;
        public final byte[] d;

        public e(HttpURLConnection r8, d r9) throws IOException {
            this.a = r8.getResponseCode();
            this.b = r8.getContentLength();
            if (r8.getHeaderFields() == null) goto L8;
            this.c = new HashMap();
            Iterator<Map.Entry<String, List<String>>> r0 = r8.getHeaderFields().entrySet().iterator();
        L6:
            if (r0.hasNext() == false) goto L8;
            Map.Entry<String, List<String>> r1 = r0.next();
            this.c.put(r1.getKey(), TextUtils.join(",", r1.getValue()));
        L8:
            InputStream r10 = r8.getInputStream();
            Map<String, String> r2 = this.c;
            if (r2 == null) goto L15;
            String r3 = r2.get("Content-Encoding");
            if (r3 == null) goto L15;
            if (r3.equalsIgnoreCase("gzip") == false) goto L15;
            r10 = new GZIPInputStream(r10);
        L15:
            ByteArrayOutputStream r4 = new ByteArrayOutputStream();
            byte[] r5 = new byte[Segment.SHARE_MINIMUM];
            long r6 = 0;
            if (this.b > 0) goto L18;
            r9 = null;
        L18:
            int r7 = r10.read(r5);
            if (r7 == (-1)) goto L23;
            r4.write(r5, 0, r7);
            r6 = r6 + ((long) r7);
            if (r9 == null) goto L18;
            r9.b(r6, this.b);
            goto L18
        L23:
            r10.close();
            r4.flush();
            this.d = r4.toByteArray();
            r4.close();
        }
    }

    static {
        a = com.yy.base.taskexecutor.hook.a.d(3, "\u200bcom.vk.sdk.api.httpClient.VKHttpClient", "com.vk.sdk.api.httpClient.VKHttpClient#<clinit>");
        b = com.yy.base.taskexecutor.hook.a.h("\u200bcom.vk.sdk.api.httpClient.VKHttpClient", "com.vk.sdk.api.httpClient.VKHttpClient#<clinit>");
    }

    static /* synthetic */ ExecutorService a() {
        return b;
    }

    public static void b(com.vk.sdk.api.httpClient.a r2) {
        a.execute(new b(r2));
    }

    public static void c(VKAbstractOperation r2) {
        a.execute(new a(r2));
    }

    public static e d(c r3) throws IOException {
        e r0 = new e(r3.b(), null);
        if (r3.f == false) goto L5;
        return null;
    L5:
        return r0;
    }

    public static c e(@NonNull String r1, File... r2) {
        c r0 = new c(r1);
        r0.d = new com.vk.sdk.api.httpClient.e(r2);
        return r0;
    }

    private static Map<String, String> f() {
        return new AnonymousClass1();
    }

    public static c g(@NonNull VKRequest r5) {
        com.vk.sdk.a r0 = com.vk.sdk.a.b();
        Locale r2 = Locale.US;
        Object[] r3 = new Object[2];
        if (r5.q == true) goto L9;
        if (r0 != null) goto L6;
    L8:
        String r1 = "";
    L10:
        r3[0] = r1;
        r3[1] = r5.b;
        c r4 = new c(String.format(r2, "http%s://api.vk.com/method/%s", r3));
        r4.e = f();
        r4.d(r5.q());
        return r4;
    L6:
        if (r0.e == false) goto L8;
    L9:
        r1 = "s";
        goto L10
    }
}
