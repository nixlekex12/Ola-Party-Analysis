package com.tencent.tcr.sdk.plugin.manager;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.i;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import com.tencent.tcr.sdk.hide.j;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    public final ConcurrentHashMap<String, Object> a;

    @Nullable
    public volatile String b;
    public volatile ScheduledFuture<?> c;
    public volatile RequestQueue d;
    public final byte[] e;
    public final byte[] f;

    @NonNull
    public volatile ArrayList<JSONObject> g;
    public volatile ArrayList<String> h;

    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ g b;

        public a(g r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r4 = System.currentTimeMillis();     // Catch: JSONException -> L5
            String r6 = (String) this.b.a.get("request_id");     // Catch: JSONException -> L5
            String r7 = (String) this.b.a.get("server_ip");     // Catch: JSONException -> L5
            String r8 = (String) this.b.a.get("user_id");     // Catch: JSONException -> L5
            String r9 = (String) this.b.a.get("device_id");     // Catch: JSONException -> L5
            JSONObject r10 = new JSONObject();     // Catch: JSONException -> L5
            r10.put("timestamp", r4);     // Catch: JSONException -> L5
            r10.put("request_id", r6);     // Catch: JSONException -> L5
            r10.put("server_ip", r7);     // Catch: JSONException -> L5
            r10.put("device_id", r9);     // Catch: JSONException -> L5
            r10.put("user_id", r8);     // Catch: JSONException -> L5
            r10.put(RemoteMessageConst.Notification.CONTENT, this.a);     // Catch: JSONException -> L5
            JSONArray r0 = new JSONArray();     // Catch: JSONException -> L5
            r0.put(r10);     // Catch: JSONException -> L5
            this.b.a(HwBuildEx.VersionCodes.CUR_DEVELOPMENT, r0, "https://metrics.cloud-gaming.myqcloud.com/report_log_bulk", null);     // Catch: JSONException -> L5
            return;
        L5:
            e = move-exception;
            com.tencent.component.utils.d.a("TcrReporter", "put " + this.a + " failed:" + e.getMessage());
        }
    }

    public class b implements i.b<String> {
        public b(g r1) {
        }

        @Override // com.android.volley.i.b
        public void onResponse(String r4) {
            String r5 = r4;
            int r1 = new JSONObject(r5).getInt("code");     // Catch: JSONException -> L5
        L6:
            if (r1 == 0) goto L11;
            com.tencent.component.utils.d.b("TcrReporter", "doReport() code error. response=" + r5);
            return;
        L11:
            return;
        L5:
            com.tencent.component.utils.d.l("TcrReporter", "doReport() json error. response=" + r5);
            r1 = 0;
            goto L6
        }
    }

    public class c implements i.a {
        public final /* synthetic */ int a;
        public final /* synthetic */ ArrayList b;
        public final /* synthetic */ g c;

        public c(g r1, int r2, ArrayList r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.android.volley.i.a
        public void onErrorResponse(VolleyError r3) {
            if (this.a != 10001) goto L12;
            com.tencent.component.utils.d.b("TcrReporter", "report data failure:" + r3 + " msg=" + r3.getMessage());
            byte[] r0 = this.c.e;
            monitor-enter(r0);
            this.c.g.addAll(this.b);     // Catch: Throwable -> L9
            monitor-exit(r0);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        L12:
            com.tencent.component.utils.d.k("TcrReporter", "report log failure:" + r3 + " msg=" + r3.getMessage());
        }
    }

    public class d extends com.tencent.tcr.sdk.plugin.network.a {
        public final /* synthetic */ String a;

        public d(g r7, RequestQueue r8, int r9, String r10, i.b r11, i.a r12, String r13) {
            this.a = r13;
            super(r8, r9, r10, r11, r12);
        }

        @Override // com.android.volley.Request
        public byte[] getBody() {
            return this.a.getBytes(com.tencent.tcr.sdk.plugin.utils.f.a);
        }
    }

    public static class e {
        public static final g a = null;

        static {
            a = new g();
        }
    }

    public g() {
        this.a = new ConcurrentHashMap();
        this.e = new byte[0];
        this.f = new byte[0];
        this.g = new ArrayList(100);
        this.h = new ArrayList();
    }

    public static void a(g r4) {
        byte[] r0 = r4.e;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r4.g.size() != 0) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L15
        ArrayList<JSONObject> r1 = r4.g;
        r4.g = new ArrayList(100);
        JSONArray r2 = new JSONArray();
        Iterator<JSONObject> r3 = r1.iterator();
    L11:
        if (r3.hasNext() == false) goto L13;
        r2.put(r3.next());
        goto L11
    L13:
        r4.a(10001, r2, "https://metrics.cloud-gaming.myqcloud.com/report_metric_bulk", r1);
    }

    public static void a(@NonNull JSONObject r2, @NonNull String r3, @Nullable Object r4) {
        r2.put(r3, r4);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.tencent.component.utils.d.b("TcrReporter", "putParams2Record key=" + r3 + " value=" + r4 + " e=" + e.getMessage());
    }

    public static void a(@NonNull JSONObject r2, @NonNull Map<String, Object> r3) {
        Iterator<Map.Entry<String, Object>> r4 = r3.entrySet().iterator();     // Catch: JSONException -> L7
    L4:
        if (r4.hasNext() == false) goto L14;
        Map.Entry<String, Object> r0 = r4.next();     // Catch: JSONException -> L7
        r2.put(r0.getKey(), r0.getValue());     // Catch: JSONException -> L7
        goto L4
    L14:
        return;
    L7:
        e = move-exception;
        com.tencent.component.utils.d.b("TcrReporter", "putParams2Record e=" + e.getMessage());
    }

    @WorkerThread
    public final void a(int r12, JSONArray r13, String r14, ArrayList<JSONObject> r15) {
        if (TextUtils.isEmpty(this.b) == false) goto L6;
        com.tencent.component.utils.d.l("TcrReporter", "doReport() mSignatureKey empty");
        return;
    L6:
        JSONObject r1 = new JSONObject();
        if (r12 != 10001) goto L10;
        String r3 = "cg_client_stat";
    L34:
        r1.put("metric", r3);     // Catch: JSONException -> L13
        r1.put("bulk", r13);     // Catch: JSONException -> L13
    L15:
        String r10 = r1.toString();
        StringBuilder r16 = new StringBuilder();
        r16.append("?sig=");
        Charset r2 = com.tencent.tcr.sdk.plugin.utils.f.a;
        byte[] r4 = r10.getBytes(r2);
        String r5 = this.b;
        int r6 = 0;
        if (r4.length < 128) goto L32;
        byte[] r7 = new byte[TJ.FLAG_FORCESSE3];
        System.arraycopy(r4, 0, r7, 0, TJ.FLAG_FORCESSE3);
        r4 = r7;
    L32:
        Mac r8 = Mac.getInstance("HmacSHA256");     // Catch: Exception -> L28
        r8.init(new SecretKeySpec(r5.getBytes(r2), "HmacSHA256"));     // Catch: Exception -> L28
        byte[] r0 = r8.doFinal(r4);     // Catch: Exception -> L28
        StringBuilder r9 = new StringBuilder();     // Catch: Exception -> L28
    L19:
        if (r0 == null) goto L26;
        if (r6 >= r0.length) goto L26;
        String r11 = Integer.toHexString(r0[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);     // Catch: Exception -> L28
        if (r11.length() != 1) goto L25;
        r9.append('0');     // Catch: Exception -> L28
    L25:
        r9.append(r11);     // Catch: Exception -> L28
        r6 = r6 + 1;     // Catch: Exception -> L28
    L26:
        String r17 = r9.toString().toLowerCase();     // Catch: Exception -> L28
    L30:
        r16.append(r17);
        this.d.a(new d(this, this.d, 1, r14 + r16.toString(), new b(this), new c(this, r12, r15), r10));
        return;
    L28:
        e = move-exception;
        com.tencent.component.utils.d.b("StringUtil", "generate sha256 failure:" + e);
        r17 = "";
    L13:
        e = move-exception;
        com.tencent.component.utils.d.b("TcrReporter", "doReport() e=" + e.getMessage());
        goto L15
    L10:
        r3 = "cg_client_log";
        goto L34
    }

    public void a(String r3) {
        if (this.h == null) goto L16;
        byte[] r0 = this.f;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L7:
        if (this.h == null) goto L11;
        this.h.add(r3);     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
    L16:
        j.b.execute(new a(this, r3));
    }

    public boolean a(@NonNull String r4, @NonNull Object r5) {
        JSONObject r0 = new JSONObject();
        a(r0, this.a);
        a(r0, "timestamp", Long.valueOf(System.currentTimeMillis()));
        a(r0, r4, r5);
        return a(r0);
    }

    public boolean a(Map<String, Object> r4) {
        if (r4.isEmpty() == false) goto L6;
        return false;
    L6:
        JSONObject r0 = new JSONObject();
        a(r0, this.a);
        a(r0, "timestamp", Long.valueOf(System.currentTimeMillis()));
        a(r0, r4);
        return a(r0);
    }

    public boolean a(JSONObject r5) {
        byte[] r0 = this.e;
        monitor-enter(r0);
        int r1 = this.g.size();     // Catch: Throwable -> L12
        if (r1 <= 100) goto L9;
        com.tencent.component.utils.d.b("TcrReporter", "addRecord() fail. size=" + r1);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return false;
    L9:
        boolean r6 = this.g.add(r5);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r6;
    L12:
        th = move-exception;
        throw th;
    }
}
