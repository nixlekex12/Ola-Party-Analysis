package tv.athena.live.ntp;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes12.dex */
class b {
    private a a;

    b() {
    }

    private boolean b() {
        if (this.a != null) goto L6;
        tv.athena.live.utils.a.g("DiskCacheClient", "Cannot use disk caching strategy for TrueTime. CacheInterface unavailable");
        return true;
    L6:
        return false;
    }

    void a(d r13) {
        if (b() == false) goto L5;
        return;
    L5:
        long r0 = r13.f();
        long r2 = r13.d();
        long r4 = System.currentTimeMillis();
        long r7 = r0 - r2;
        tv.athena.live.utils.a.a("DiskCacheClient", String.format("Caching true time info to disk sntp [%s] device [%s] boot [%s] currentTime[%s] cachedSntpServer[%s]", new Object[]{Long.valueOf(r0), Long.valueOf(r2), Long.valueOf(r7), Long.valueOf(r4), r13.e()}));
        this.a.b("tv.athena.live.ntp.cached_boot_time", r7);
        this.a.b("tv.athena.live.ntp.cached_device_uptime", r2);
        this.a.b("tv.athena.live.ntp.cached_sntp_time", r0);
        this.a.b("tv.athena.live.ntp.cached_device_currentTime", r4);
        this.a.putString("tv.athena.live.ntp.cached_sntp_server", r13.e());
    }

    void c(a r1) {
        this.a = r1;
    }

    long d() {
        if (b() == false) goto L6;
        return 0;
    L6:
        return this.a.a("tv.athena.live.ntp.cached_device_currentTime", 0);
    }

    long e() {
        if (b() == false) goto L6;
        return 0;
    L6:
        return this.a.a("tv.athena.live.ntp.cached_device_uptime", 0);
    }

    String f() {
        if (b() == false) goto L6;
        return "";
    L6:
        return this.a.getString("tv.athena.live.ntp.cached_sntp_server", "");
    }

    long g() {
        if (b() == false) goto L6;
        return 0;
    L6:
        return this.a.a("tv.athena.live.ntp.cached_sntp_time", 0);
    }

    boolean h() {
        boolean r1 = false;
        if (b() == false) goto L6;
        return false;
    L6:
        if (this.a.a("tv.athena.live.ntp.cached_boot_time", 0) != 0) goto L9;
        return false;
    L9:
        if (SystemClock.elapsedRealtime() >= e()) goto L11;
        r1 = true;
    L11:
        tv.athena.live.utils.a.f("DiskCacheClient", "---- boot time changed " + r1);
        return true ^ r1;
    }
}
