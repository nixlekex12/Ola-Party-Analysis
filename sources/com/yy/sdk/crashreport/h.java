package com.yy.sdk.crashreport;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.sdk.crashreport.anr.ANRInfo;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.URLConnection;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class h {
    private static String a = "https://crash-reporting.duowan.com/crash/reporting";
    private static String b = "https://crash-reporting.duowan.com/anr/reporting";
    private static String c = "https://crash-reporting.duowan.com/feedback/reporting";

    @Nullable
    private static String d = "";
    public static long e = 52428800;
    private static Executor f;
    private static Executor g;
    private static Handler h;
    private static volatile boolean i;
    private static Context j;
    private static OkHttpClient k;
    private static Runnable l;
    private static Runnable m;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.q();
            h.a().postDelayed(this, 900000);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.b();
        }
    }

    class c implements Application.ActivityLifecycleCallbacks {
        c() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r1, Bundle r2) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity r1) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity r1) {
        }
    }

    class d implements ComponentCallbacks2 {
        d() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration r1) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int r1) {
        }
    }

    class e implements InterfaceC2694h {
        e() {
        }

        @Override // com.yy.sdk.crashreport.h.InterfaceC2694h
        public void a(String r1, boolean r2, int r3, String r4) {
            com.yy.sdk.crashreport.f.a("CrashReport", "dau, success: " + r2 + ", code: " + r3);
        }
    }

    class f implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ Map d;
        final /* synthetic */ InterfaceC2694h f;

        f(List r1, String r2, String r3, Map r4, InterfaceC2694h r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0 */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v14 */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v16 */
        /* JADX WARN: Type inference failed for: r10v2, types: [java.nio.channels.Channel] */
        /* JADX WARN: Type inference failed for: r10v3, types: [java.nio.channels.Channel] */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r10v8 */
        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = new ArrayList();     // Catch: Throwable -> L136 Exception -> L139
            List r9 = this.a;     // Catch: Throwable -> L136 Exception -> L139
            if (r9 != null) goto L213;
        L22:
            com.yy.sdk.crashreport.f.d("CrashUploader", "uploadReport#fileListToUpload=" + r0 + ",zipFilePath=" + this.b);     // Catch: Throwable -> L136 Exception -> L139
            if (r0.size() <= 0) goto L124;
            ZipOutputStream r10 = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(this.b)));     // Catch: Throwable -> L16 Exception -> L19
            WritableByteChannel r11 = Channels.newChannel(r10);     // Catch: Throwable -> L120 Exception -> L122
            Iterator r12 = r0.iterator();     // Catch: Throwable -> L116 Exception -> L118
            int r13 = 0;
        L28:
            if (r12.hasNext() == false) goto L114;
            String r1 = (String) r12.next();     // Catch: Throwable -> L116 Exception -> L118
            com.yy.sdk.crashreport.f.d("CrashUploader", "uploadReport file = " + r1);     // Catch: Throwable -> L81 Exception -> L84
            FileInputStream r14 = new FileInputStream(r1);     // Catch: Throwable -> L81 Exception -> L84
            FileChannel r19 = r14.getChannel();     // Catch: Throwable -> L77 Exception -> L79
        L209:
            File r15 = new File(r1);     // Catch: Throwable -> L72 Exception -> L75
            if (r1 == null) goto L42;
            if (r1.endsWith("dmp") == false) goto L42;
        L56:
            r13 = (int) (r13 + r15.length());     // Catch: Throwable -> L72 Exception -> L75
            r10.putNextEntry(new ZipEntry(r15.getName()));     // Catch: Throwable -> L72 Exception -> L75
            FileInputStream r20 = r14;
            r19.transferTo(0, r15.length(), r11);     // Catch: Throwable -> L68 Exception -> L70
            r20.close();     // Catch: Exception -> L61 Throwable -> L116
        L185:
            r19.close();     // Catch: Exception -> L66 Throwable -> L116
        L66:
            e = e;
        L53:
            com.yy.sdk.crashreport.f.c("CrashUploader", "fileChannel close error", e);     // Catch: Throwable -> L116 Exception -> L118
        L61:
            e = move-exception;
            com.yy.sdk.crashreport.f.c("CrashUploader", "fileInputStream close error", e);     // Catch: Throwable -> L116 Exception -> L118
            goto L185
        L70:
            e = e;
            r14 = r20;
        L87:
            com.yy.sdk.crashreport.f.c("CrashUploader", "add to zip entry error", e);     // Catch: Throwable -> L99
            if (r14 != null) goto L199;
        L94:
            if (r19 == null) goto L28;
            r19.close();     // Catch: Exception -> L97 Throwable -> L116
        L97:
            e = e;
            goto L53
        L199:
            r14.close();     // Catch: Exception -> L91 Throwable -> L116
        L91:
            e = move-exception;
            com.yy.sdk.crashreport.f.c("CrashUploader", "fileInputStream close error", e);     // Catch: Throwable -> L116 Exception -> L118
        L68:
            th = th;
        L74:
            Throwable r7 = th;
            FileInputStream r8 = r20;
            FileChannel r110 = r19;
        L101:
            if (r8 != null) goto L175;
        L107:
            if (r110 == null) goto L234;
            r110.close();     // Catch: Exception -> L110 Throwable -> L116
            throw r7;     // Catch: Throwable -> L116 Exception -> L118
        L110:
            e = move-exception;
            com.yy.sdk.crashreport.f.c("CrashUploader", "fileChannel close error", e);     // Catch: Throwable -> L116 Exception -> L118
            throw r7;     // Catch: Throwable -> L116 Exception -> L118
        L234:
            throw r7;     // Catch: Throwable -> L116 Exception -> L118
        L175:
            r8.close();     // Catch: Exception -> L104 Throwable -> L116
        L104:
            e = move-exception;
            com.yy.sdk.crashreport.f.c("CrashUploader", "fileInputStream close error", e);     // Catch: Throwable -> L116 Exception -> L118
            goto L107
        L99:
            th = move-exception;
            r7 = th;
            r8 = r14;
            r110 = r19;
        L37:
            e = e;
        L42:
            if ((r13 + r15.length()) <= h.e) goto L56;
            r14.close();     // Catch: Exception -> L45 Throwable -> L116
        L48:
            if (r19 == null) goto L28;
            r19.close();     // Catch: Exception -> L51 Throwable -> L116
        L51:
            e = e;
        L45:
            e = move-exception;
            com.yy.sdk.crashreport.f.c("CrashUploader", "fileInputStream close error", e);     // Catch: Throwable -> L116 Exception -> L118
            goto L48
        L75:
            e = e;
        L72:
            th = th;
            r20 = r14;
        L79:
            e = e;
        L86:
            r19 = null;
        L77:
            th = move-exception;
            r7 = th;
            r8 = r14;
        L83:
            r110 = null;
            goto L101
        L84:
            e = e;
            r14 = null;
        L81:
            th = move-exception;
            r7 = th;
            r8 = null;
            goto L83
        L114:
            r10.flush();     // Catch: Throwable -> L116 Exception -> L118
            r10.finish();     // Catch: Throwable -> L116 Exception -> L118
            r10.close();     // Catch: Throwable -> L116 Exception -> L118
            com.yy.sdk.crashreport.f.d("CrashUploader", "post file size = " + r13);     // Catch: Throwable -> L116 Exception -> L118
            h.n(h.c(), this.c, this.d, this.b, this.f);     // Catch: Throwable -> L116 Exception -> L118
            com.yy.sdk.crashreport.f.d("CrashUploader", "post end file size = " + r13);     // Catch: Throwable -> L116 Exception -> L118
            WritableByteChannel r16 = r11;
        L127:
            if (r16 == null) goto L236;
            r16.close();     // Catch: Exception -> L130
            return;
        L130:
            e = move-exception;
            Exception r2 = e;
            StringBuilder r3 = new StringBuilder();
        L155:
            r3.append("writableByteChannel close ERROR:");
            r3.append(r2.getMessage());
            com.yy.sdk.crashreport.f.g("CrashUploader", r3.toString());
            return;
        L236:
            return;
        L118:
            e = e;
            ZipOutputStream r17 = r10;
            ?? r18 = r11;
        L189:
            com.yy.sdk.crashreport.f.h("CrashUploader", "uploadReport ERROR:", e);     // Catch: Throwable -> L157
            InterfaceC2694h r4 = this.f;     // Catch: Throwable -> L157
            if (r4 == null) goto L145;
            r4.a(this.c, false, 201, e.getMessage());     // Catch: Throwable -> L157
        L145:
            if (r17 != null) goto L193;
        L150:
            if (r18 == 0) goto L237;
            r18.close();     // Catch: Exception -> L153
            return;
        L153:
            e = move-exception;
            r2 = e;
            r3 = new StringBuilder();
            goto L155
        L237:
            return;
        L193:
            r17.finish();     // Catch: Exception -> L148
            r17.close();     // Catch: Exception -> L148
        L148:
            e = move-exception;
            com.yy.sdk.crashreport.f.g("CrashUploader", "outZip close ERROR:" + e.getMessage());
        L157:
            th = move-exception;
            Throwable r5 = th;
            ?? r111 = r18;
        L159:
            if (r17 != null) goto L191;
        L164:
            if (r111 == 0) goto L240;
            r111.close();     // Catch: Exception -> L167
            throw r5;
        L167:
            e = move-exception;
            com.yy.sdk.crashreport.f.g("CrashUploader", "writableByteChannel close ERROR:" + e.getMessage());
            throw r5;
        L240:
            throw r5;
        L191:
            r17.finish();     // Catch: Exception -> L162
            r17.close();     // Catch: Exception -> L162
        L162:
            e = move-exception;
            com.yy.sdk.crashreport.f.g("CrashUploader", "outZip close ERROR:" + e.getMessage());
        L116:
            th = move-exception;
            r5 = th;
            r17 = r10;
            r111 = r11;
            goto L159
        L122:
            e = e;
            r17 = r10;
        L21:
            r18 = 0;
        L120:
            th = move-exception;
            r5 = th;
            r17 = r10;
        L18:
            r111 = 0;
            goto L159
        L19:
            e = e;
            r17 = null;
        L16:
            th = move-exception;
            r5 = th;
            r17 = null;
            goto L18
        L124:
            com.yy.sdk.crashreport.f.d("CrashUploader", "post file null");     // Catch: Throwable -> L136 Exception -> L139
            com.yy.sdk.crashreport.d.m();     // Catch: Throwable -> L136 Exception -> L139
            r17 = null;
            r16 = null;
            r17 = null;
            h.n(h.c(), this.c, this.d, null, this.f);     // Catch: Throwable -> L132 Exception -> L134
            com.yy.sdk.crashreport.f.d("CrashUploader", "post file null end");     // Catch: Throwable -> L132 Exception -> L134
        L134:
            e = e;
        L141:
            r18 = r17;
        L132:
            th = th;
        L138:
            r5 = th;
            r111 = r17;
            goto L159
        L213:
            if (r9.size() <= 0) goto L22;
            Iterator r21 = this.a.iterator();     // Catch: Throwable -> L16 Exception -> L19
        L9:
            if (r21.hasNext() == false) goto L22;
            String r112 = (String) r21.next();     // Catch: Throwable -> L16 Exception -> L19
            if (r112 == null) goto L9;
            if (r112.length() <= 0) goto L9;
            r0.add(r112);     // Catch: Throwable -> L16 Exception -> L19
        L139:
            e = e;
            r17 = null;
        L136:
            th = th;
            r17 = null;
            goto L138
        }
    }

    class g implements Runnable {
        final /* synthetic */ Map a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ InterfaceC2694h d;

        g(Map r1, String r2, String r3, InterfaceC2694h r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setName(com.yy.base.taskexecutor.hook.f.f("fallThread", "\u200bcom.yy.sdk.crashreport.ReportUploader$7"));     // Catch: Throwable -> L20
            MultipartBody.Builder r1 = new MultipartBody.Builder().setType(MultipartBody.FORM);     // Catch: Throwable -> L20
            Iterator r2 = this.a.entrySet().iterator();     // Catch: Throwable -> L20
        L6:
            if (r2.hasNext() == false) goto L8;
            Map.Entry r3 = (Map.Entry) r2.next();     // Catch: Throwable -> L20
            r1.addPart(Headers.of(new String[]{"Content-Disposition", "form-data; name=\"" + ((String) r3.getKey()) + "\""}), RequestBody.create(null, (String) r3.getValue()));     // Catch: Throwable -> L20
            goto L6
        L8:
            String r4 = this.b;     // Catch: Throwable -> L20
            if (r4 != null) goto L11;
        L13:
            Request r5 = new Request.Builder().url(this.c).post(r1.build()).build();     // Catch: Throwable -> L20
            if (h.d() != null) goto L16;
            OkHttpClient.Builder r6 = new OkHttpClient.Builder();     // Catch: Throwable -> L20
            TimeUnit r7 = TimeUnit.SECONDS;     // Catch: Throwable -> L20
            r6.connectTimeout(3000, r7);     // Catch: Throwable -> L20
            r6.writeTimeout(5000, r7);     // Catch: Throwable -> L20
            r6.readTimeout(3000, r7);     // Catch: Throwable -> L20
            h.e(r6.build());     // Catch: Throwable -> L20
        L16:
            Response r8 = h.d().newCall(r5).execute();     // Catch: Throwable -> L20
            com.yy.sdk.crashreport.f.d("CrashUploader", "post end,response = " + r8.toString());     // Catch: Throwable -> L20
            String r9 = r8.body().string();     // Catch: Throwable -> L20
            int r10 = r8.code();     // Catch: Throwable -> L20
            InterfaceC2694h r11 = this.d;     // Catch: Throwable -> L20
            if (r11 == null) goto L28;
            r11.a(this.c, true, r10, r9);     // Catch: Throwable -> L20
            h.f(this.c, true, null);     // Catch: Throwable -> L20
            return;
        L28:
            return;
        L11:
            if (r4.length() <= 0) goto L13;
            File r12 = new File(this.b);     // Catch: Throwable -> L20
            r1.addPart(Headers.of(new String[]{"Content-Disposition", "form-data; name=\"files\"; filename=\"" + r12.getName() + "\""}), RequestBody.create(MediaType.parse(URLConnection.getFileNameMap().getContentTypeFor(this.b)), r12));     // Catch: Throwable -> L20
        L20:
            th = move-exception;
            InterfaceC2694h r13 = this.d;
            if (r13 == null) goto L29;
            r13.a(this.c, false, -3, th.getMessage());
            h.f(this.c, false, th.getMessage());
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.sdk.crashreport.h$h, reason: collision with other inner class name */
    public interface InterfaceC2694h {
        void a(String r1, boolean r2, int r3, String r4);
    }

    static {
        l = new a();
        m = new b();
    }

    private static boolean A(String r8, Map<String, String> r9, List<String> r10, String r11, InterfaceC2694h r12) {
        g.execute(new f(r10, r11, r8, r9, r12));
        return true;
    }

    private static boolean B(ReportInfo r3, String r4, InterfaceC2694h r5) {
        return A(r4, h(r3.nyyData), r3.fileList, i.t() + File.separator + r3.crashId + ".zip", r5);
    }

    private static boolean C(ReportInfo r2, String r3, InterfaceC2694h r4, String r5) {
        return A(r3, i(r2.nyyData, r5), r2.fileList, i.t() + File.separator + r2.crashId + ".zip", r4);
    }

    static /* synthetic */ Handler a() {
        return h;
    }

    static /* synthetic */ void b() {
        v();
    }

    static /* synthetic */ Executor c() {
        return f;
    }

    static /* synthetic */ OkHttpClient d() {
        return k;
    }

    static /* synthetic */ OkHttpClient e(OkHttpClient r0) {
        k = r0;
        return r0;
    }

    static /* synthetic */ void f(String r0, boolean r1, String r2) {
        r(r0, r1, r2);
    }

    public static String g(String r1, String r2, String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L8;
        return r1;
    L8:
        JSONObject r0 = new JSONObject(r1);     // Catch: Exception -> L7
        r0.put(r2, r3);     // Catch: Exception -> L7
        return r0.toString();
    L10:
        return r1;
    }

    public static Map<String, String> h(String r3) {
        HashMap r0 = new HashMap();
        r0.put("appId", i.d());
        r0.put("sign", "");
        r0.put(RemoteMessageConst.DATA, com.yy.sdk.crashreport.util.a.b(r3));
        com.yy.sdk.crashreport.f.d("CrashUploader", "APP_ID_KEY: " + i.d());
        return r0;
    }

    public static Map<String, String> i(String r3, String r4) {
        HashMap r0 = new HashMap();
        r0.put("appId", r4);
        r0.put("sign", "");
        r0.put(RemoteMessageConst.DATA, com.yy.sdk.crashreport.util.a.b(r3));
        com.yy.sdk.crashreport.f.d("CrashUploader", "APP_ID_KEY: " + r4);
        return r0;
    }

    public static String j(String r2) {
        return i.t() + File.separator + r2 + ".zip";
    }

    public static String k(String r2, String r3) {
        return i.t() + File.separator + r2 + "_" + r3 + ".zip";
    }

    public static void l(Context r4) {
        if (f == null) goto L5;
        return;
    L5:
        j = r4;
        f = com.yy.base.taskexecutor.hook.a.h("\u200bcom.yy.sdk.crashreport.ReportUploader", "com.yy.sdk.crashreport.ReportUploader#init");
        g = com.yy.base.taskexecutor.hook.a.h("\u200bcom.yy.sdk.crashreport.ReportUploader", "com.yy.sdk.crashreport.ReportUploader#init");
        i = false;
        com.yy.base.taskexecutor.hook.b r2 = new com.yy.base.taskexecutor.hook.b("REUP", "\u200bcom.yy.sdk.crashreport.ReportUploader", "com.yy.sdk.crashreport.ReportUploader#init");
        com.yy.base.taskexecutor.hook.f.h(r2, "\u200bcom.yy.sdk.crashreport.ReportUploader").start();
        h = new Handler(r2.getLooper());
        if ((r4 instanceof Application) == false) goto L8;
        m((Application) r4);
    L8:
        q();
    }

    @TargetApi(14)
    private static void m(Application r1) {
        r1.registerActivityLifecycleCallbacks(new c());
        r1.registerComponentCallbacks(new d());
    }

    public static boolean n(Executor r2, String r3, Map<String, String> r4, String r5, InterfaceC2694h r6) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.length() <= 0) goto L10;
        com.yy.sdk.crashreport.f.d("CrashUploader", "post start file name is " + r5);
        r2.execute(new g(r4, r5, r3, r6));
        return true;
    L10:
        return false;
    }

    public static boolean o(ANRInfo r3, InterfaceC2694h r4) {
        Map<String, String> r5 = h(r3.nyyData);
        com.yy.sdk.crashreport.d.b();
        return n(g, b, r5, null, r4);
    }

    public static boolean p(CrashInfo r2, String r3, InterfaceC2694h r4) {
        Map<String, String> r5 = h(g(r2.nyyData, "stage", "1"));
        if (r3 != null) goto L5;
    L7:
        if (r4 != null) goto L9;
        com.yy.sdk.crashreport.d.f();
    L11:
        return n(g, a, r5, null, r4);
    L9:
        com.yy.sdk.crashreport.d.e();
        goto L11
    L5:
        if (r3.length() <= 0) goto L7;
        r5.put("errorInfo", r3);
        goto L7
    }

    public static void q() {
        String r0 = d;
        if (TextUtils.isEmpty(r0) == false) goto L6;
        com.yy.sdk.crashreport.f.d("CrashUploader", "dauUrl is empty, ignore report");
        return;
    L6:
        Map<String, String> r1 = h(i.s());
        n(g, r0, r1, null, new e());
    }

    private static void r(String r1, boolean r2, String r3) {
        if (b.equals(r1) == false) goto L6;
        com.yy.sdk.crashreport.d.c(r2, r3);
        return;
    L6:
        if (TextUtils.equals(d, r1) == false) goto L9;
        return;
    L9:
        if (a.equals(r1) == false) goto L12;
        com.yy.sdk.crashreport.d.g(r2, r3);
        return;
    L12:
        if (c.equals(r1) == false) goto L14;
        com.yy.sdk.crashreport.d.l(r2, r3);
        return;
    L14:
        com.yy.sdk.crashreport.d.r(r1, r2, r3);
    }

    public static void s(String r0) {
        b = r0;
    }

    public static void t(String r0) {
        a = r0;
    }

    public static void u(String r0) {
        c = r0;
    }

    private static void v() {
        h.removeCallbacks(l);
        i = false;
    }

    public static boolean w(ANRInfo r1, InterfaceC2694h r2) {
        return B(r1, b, r2);
    }

    public static boolean x(ANRInfo r1, InterfaceC2694h r2, String r3) {
        if (r3.isEmpty() == true) goto L7;
        return C(r1, b, r2, r3);
    L7:
        return B(r1, b, r2);
    }

    public static boolean y(CrashInfo r1, InterfaceC2694h r2, String r3) {
        if (r3.isEmpty() == true) goto L7;
        return C(r1, a, r2, r3);
    L7:
        return B(r1, a, r2);
    }

    public static boolean z(CrashInfo r2, String r3, List<String> r4, InterfaceC2694h r5) {
        Map<String, String> r0 = h(g(r2.nyyData, "stage", r3));
        com.yy.sdk.crashreport.d.d(r3);
        String r6 = k(r2.crashId, r3);
        return A(a, r0, r4, r6, r5);
    }
}
