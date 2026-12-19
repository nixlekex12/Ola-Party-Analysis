package com.bytedance.sdk.component.NB.icD;

import android.util.Log;
import com.bytedance.sdk.component.NB.sUS;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class pvs implements com.bytedance.sdk.component.NB.Jd<Jd> {
    public pvs() {
    }

    private Map<String, String> pvs(HttpURLConnection r6) {
        HashMap r0 = new HashMap();
        Map<String, List<String>> r7 = r6.getHeaderFields();
        Iterator<String> r1 = r7.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        String r2 = r1.next();
        List<String> r3 = r7.get(r2);
        if (r3 == null) goto L4;
        if (r3.size() <= 0) goto L4;
        r0.put(r2, r3.get(0));
        goto L4
    L10:
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    public Jd<byte[]> icD(com.bytedance.sdk.component.NB.NB r10) {
        int r1 = 0;
        InputStream r2 = null;
        Map<String, String> r3 = null;
        r3 = null;
        HttpURLConnection r4 = (HttpURLConnection) new URL(r10.pvs()).openConnection();     // Catch: Throwable -> L29 IOException -> L31 MalformedURLException -> L35
        r4.setRequestMethod("GET");     // Catch: Throwable -> L29 IOException -> L31 MalformedURLException -> L35
        r4.setConnectTimeout(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: Throwable -> L29 IOException -> L31 MalformedURLException -> L35
        r4.setReadTimeout(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: Throwable -> L29 IOException -> L31 MalformedURLException -> L35
        r4.connect();     // Catch: Throwable -> L29 IOException -> L31 MalformedURLException -> L35
        InputStream r5 = r4.getInputStream();     // Catch: Throwable -> L29 IOException -> L31 MalformedURLException -> L35
    L52:
        byte[] r6 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L23 IOException -> L25 MalformedURLException -> L27
        ?? r7 = new ByteArrayOutputStream();     // Catch: Throwable -> L23 IOException -> L25 MalformedURLException -> L27
    L50:
        int r8 = r5.read(r6);     // Catch: IOException -> L19 MalformedURLException -> L21 Throwable -> L43
        if (r8 == (-1)) goto L9;
        r7.write(r6, 0, r8);     // Catch: IOException -> L19 MalformedURLException -> L21 Throwable -> L43
        goto L50
    L9:
        r1 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        byte[] r9 = r7.toByteArray();     // Catch: IOException -> L19 MalformedURLException -> L21 Throwable -> L43
    L17:
        e = e;
    L38:
        Log.w("InternalHttpClient", "MalformedURLException:" + e.getMessage());     // Catch: Throwable -> L43
        ?? r11 = r7;
    L39:
        String r12 = e.getMessage();     // Catch: Throwable -> L43
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r5);
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r11);
    L42:
        return new Jd(r1, r9, r12, r3);
    L15:
        e = e;
    L34:
        Log.w("InternalHttpClient", "IOException:" + e.getMessage());     // Catch: Throwable -> L43
        r11 = r7;
        goto L39
    L11:
        if (r10.icD() == false) goto L14;
        r3 = pvs(r4);     // Catch: IOException -> L15 MalformedURLException -> L17 Throwable -> L43
        goto L14
    L14:
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r5);
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r7);
        r12 = "success";
        goto L42
    L21:
        e = e;
        r9 = null;
    L19:
        e = e;
        r9 = null;
        goto L34
    L27:
        e = e;
        r9 = null;
    L37:
        r7 = r9;
    L25:
        e = e;
        r9 = null;
    L33:
        r7 = r9;
    L23:
        th = th;
    L44:
        r2 = r5;
    L45:
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r2);
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(0);
        throw th;
    L43:
        th = th;
    L35:
        e = e;
        r5 = null;
        r9 = null;
    L31:
        e = e;
        r5 = null;
        r9 = null;
    L29:
        th = th;
        goto L45
    }

    @Override // com.bytedance.sdk.component.NB.Jd
    public /* synthetic */ sUS pvs(com.bytedance.sdk.component.NB.NB r1) {
        return icD(r1);
    }
}
