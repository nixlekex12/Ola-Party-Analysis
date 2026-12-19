package com.apm.insight.k;

import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    private static ConcurrentLinkedQueue<c> a;

    /* JADX INFO: renamed from: com.apm.insight.k.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[CrashType.values().length];
            a = r0;
            r0[CrashType.JAVA.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[CrashType.LAUNCH.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[CrashType.NATIVE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static class a {
        private JSONObject a;
        private JSONObject b;
        private CrashType c;

        a(JSONObject r2, CrashType r3) {
            this.c = r3;
            if (r3 != CrashType.LAUNCH) goto L5;
            this.a = ((JSONArray) r2.opt(RemoteMessageConst.DATA)).optJSONObject(0);
        L6:
            this.b = r2.optJSONObject("header");
            return;
        L5:
            this.a = r2;
            goto L6
        }

        @Nullable
        public String a() {
            return this.a.optString("crash_thread_name", null);
        }

        public long b() {
            return this.a.optInt("app_start_time", -1);
        }

        @Nullable
        public String c() {
            int r0 = AnonymousClass1.a[this.c.ordinal()];
            if (r0 == 1) goto L14;
            if (r0 == 2) goto L12;
            if (r0 == 3) goto L10;
            return null;
        L10:
            return this.a.optString(RemoteMessageConst.DATA, null);
        L12:
            return this.a.optString("stack", null);
        L14:
            return this.a.optString(RemoteMessageConst.DATA, null);
        }
    }

    static {
        a = new ConcurrentLinkedQueue();
    }

    public c() {
    }

    static void a(CrashType r1, JSONObject r2) {
        ConcurrentLinkedQueue<c> r0 = a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L21;
        a r3 = new a(r2, r1);
    L9:
        if (a.isEmpty() == true) goto L13;
        c r4 = a.poll();
        if (r4 == null) goto L9;
        r4.a(r1, r3);
        goto L9
    L13:
        a = null;
        return;
    }

    public abstract void a(CrashType r1, a r2);
}
