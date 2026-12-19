package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class nc extends com.yy.appbase.unifyconfig.config.a {
    private a a;

    private static class a {

        @SerializedName("uid_mask")
        public String a;

        @SerializedName("services")
        public List<b> b;
        public long c;

        private a() {
        }
    }

    private static class b {

        @SerializedName("case")
        private String a;

        @SerializedName("idc")
        private String b;

        @SerializedName("country_code")
        private String c;
        private long d;

        private b() {
            this.a = "";
            this.b = "";
            this.c = "";
        }

        static /* synthetic */ long a(b r2) {
            return r2.d;
        }

        static /* synthetic */ long b(b r0, long r1) {
            r0.d = r1;
            return r1;
        }

        static /* synthetic */ String c(b r0) {
            return r0.a;
        }

        static /* synthetic */ String d(b r0) {
            return r0.c;
        }
    }

    public nc() {
    }

    private String b() {
        return "{\"uid_mask\":\"0xFF00000000\",\"services\":[{\"case\":\"0x00000000\",\"idc\":\"863\",\"country_code\":\"id\"},{\"case\":\"0x100000000\",\"idc\":\"875\",\"country_code\":\"in\"},{\"case\":\"0x200000000\",\"idc\":\"894\",\"country_code\":\"ae\"},{\"case\":\"0x300000000\",\"idc\":\"972\",\"country_code\":\"us\"},{\"case\":\"0x400000000\",\"idc\":\"889\",\"country_code\":\"br\"},{\"case\":\"0x500000000\",\"idc\":\"892\",\"country_code\":\"ru\"},{\"case\":\"0x600000000\",\"idc\":\"881\",\"country_code\":\"sg\"}]}";
    }

    private long d(String r3, long r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return r4;
    L6:
        if (r3.startsWith("0x") == true) goto L20;
        return Long.parseLong(r3);
    L15:
        e = move-exception;
        com.yy.base.logger.m.e("UidBelongServiceConfig", e);
        return r4;
    L20:
        return Long.valueOf(r3.substring(2), 16).longValue();
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("UidBelongServiceConfig", e);
        return r4;
    }

    private synchronized void e() {
        monitor-enter(this);
        a r0 = this.a;     // Catch: Throwable -> L10
        r0.c = d(r0.a, -16777216);     // Catch: Throwable -> L10
        Iterator<b> r1 = this.a.b.iterator();     // Catch: Throwable -> L10
    L5:
        if (r1.hasNext() == false) goto L8;
        b r2 = r1.next();     // Catch: Throwable -> L10
        b.b(r2, d(b.c(r2), 0));     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized String a(long r1) {
        monitor-enter(this);
        b r2 = c(r1);     // Catch: Throwable -> L14
        if (r2 != null) goto L9;
        monitor-exit(this);
        return "";
    L9:
        if (b.d(r2) != null) goto L11;
        String r3 = "";
    L12:
        monitor-exit(this);
        return r3;
    L11:
        r3 = b.d(r2);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized b c(long r6) {
        monitor-enter(this);
        a r0 = this.a;     // Catch: Throwable -> L14
        long r7 = r6 & r0.c;     // Catch: Throwable -> L14
        Iterator<b> r1 = r0.b.iterator();     // Catch: Throwable -> L14
    L5:
        if (r1.hasNext() == false) goto L12;
        b r2 = r1.next();     // Catch: Throwable -> L14
        if (r7 != b.a(r2)) goto L5;
        monitor-exit(this);
        return r2;
    L12:
        monitor-exit(this);
        return null;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.UID_BELONG_SERVICE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r3) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("UidBelongServiceConfig", r3, new Object[0]);
    L5:
        this.a = (a) com.yy.base.utils.json.a.j(r3, a.class);
        e();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        String r0 = b();
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("UidBelongServiceConfig", "parseDefault config: %s", new Object[]{r0});
    L5:
        parseConfig(r0);
        return true;
    }
}
