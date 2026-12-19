package com.yy.hiidostatis.track;

import android.content.Context;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.api.h;
import com.yy.hiidostatis.inner.e;
import com.yy.hiidostatis.inner.util.hdid.f;
import com.yy.hiidostatis.inner.util.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final enum DataTrack extends Enum<DataTrack> {
    private static final /* synthetic */ DataTrack[] $VALUES = null;
    public static final DataTrack instance = null;
    private Context mContext;
    private d mDataTrackListener;
    private volatile boolean mIsEnable;
    private volatile boolean mIsTrack;
    private com.yy.hiidostatis.defs.d mStatisAPI;
    private h mStatisOption;
    private volatile long mUid;
    private long reportTime;

    class a implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ DataTrack b;

        a(DataTrack r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            DataTrack.access$000(this.b, this.a);
        }
    }

    class b implements com.yy.hiidostatis.inner.util.log.a.h {
        final /* synthetic */ DataTrack a;

        b(DataTrack r1) {
            this.a = r1;
        }

        @Override // com.yy.hiidostatis.inner.util.log.a.h
        public void a(String r11, String r12, String r13, String r14, Integer r15, String r16, String r17, String r18) {
            DataTrack.access$100(this.a, r11, r12, r13, r14, r15, r16, r17, r18);
        }
    }

    class c implements Runnable {
        final /* synthetic */ DataTrack a;

        c(DataTrack r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            DataTrack.access$200(this.a);
        }
    }

    public interface d {
        JSONObject a(String r1, long r2, String r4);
    }

    static {
        DataTrack r0 = new DataTrack("instance", 0);
        instance = r0;
        $VALUES = new DataTrack[]{r0};
    }

    private DataTrack(String r1, int r2) {
        super(r1, r2);
        this.mUid = -1;
    }

    static /* synthetic */ void access$000(DataTrack r0, boolean r1) {
        r0.trigger(r1);
    }

    static /* synthetic */ void access$100(DataTrack r0, String r1, String r2, String r3, String r4, Integer r5, String r6, String r7, String r8) {
        r0.reportFail(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    static /* synthetic */ void access$200(DataTrack r0) {
        r0.reportTotal();
    }

    private boolean isReport() {
        if (this.mIsEnable == true) goto L5;
    L7:
        return false;
    L5:
        if (this.mIsTrack == false) goto L7;
        return true;
    }

    private synchronized void reportFail(String r2, String r3, String r4, String r5, Integer r6, String r7, String r8, String r9) {
        monitor-enter(this);
        if (isReport() == true) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.mStatisOption.b().equals(r2) == true) goto L11;
        monitor-exit(this);
        return;
    L11:
        sendLogFail(r2, r3, r4, r5, r6, r7, r8, r9);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
    }

    private synchronized void reportTotal() {
        monitor-enter(this);
        String r0 = this.mStatisOption.b();     // Catch: Throwable -> L6
        int r1 = ((com.yy.hiidostatis.inner.implementation.h) e.e(this.mContext, com.yy.hiidostatis.pref.a.l(r0)).a()).e(this.mContext);     // Catch: Throwable -> L6
        int[] r2 = com.yy.hiidostatis.inner.util.log.a.s(this.mContext, r0);     // Catch: Throwable -> L6
        sendLogTotal(Integer.valueOf(r1), Integer.valueOf(r2[0]), Integer.valueOf(r2[1]), Integer.valueOf(r2[2]), Integer.valueOf(r2[3]), Integer.valueOf(r2[4]));     // Catch: Throwable -> L6
    L4:
        monitor-exit(this);
    }

    private void reportTotalForce() {
        if (isReport() == true) goto L5;
        return;
    L5:
        l.d().a(new c(this));
    }

    private void reportTotalInterval() {
        if (this.reportTime != 0) goto L5;
    L6:
        this.reportTime = System.currentTimeMillis();
        reportTotalForce();
        return;
    L5:
        if ((System.currentTimeMillis() - this.reportTime) >= 600000) goto L6;
    }

    private void sendLogFail(String r2, String r3, String r4, String r5, Integer r6, String r7, String r8, String r9) {
        StatisContent r0 = new StatisContent();     // Catch: Throwable -> L4
        r0.h("fguid", r3);     // Catch: Throwable -> L4
        r0.h("smk", r4);     // Catch: Throwable -> L4
        r0.h("fact", r5);     // Catch: Throwable -> L4
        r0.f("retry", r6.intValue());     // Catch: Throwable -> L4
        r0.h("host", r7);     // Catch: Throwable -> L4
        r0.h("fcode", r8);     // Catch: Throwable -> L4
        r0.h("fmsg", r9);     // Catch: Throwable -> L4
        r0.g("uid", HiidoSDK.o().m().a());     // Catch: Throwable -> L4
        this.mStatisAPI.v("zhlogfail", r0, true, false, false);     // Catch: Throwable -> L4
        return;
    }

    private void sendLogTotal(Integer r3, Integer r4, Integer r5, Integer r6, Integer r7, Integer r8) {
        StatisContent r0 = new StatisContent();     // Catch: Throwable -> L7
        if (r3 == null) goto L5;
        r0.f("buf", r3.intValue());     // Catch: Throwable -> L7
    L5:
        r0.f("cur", r4.intValue());     // Catch: Throwable -> L7
        r0.f("fait", r5.intValue());     // Catch: Throwable -> L7
        r0.f("suc", r6.intValue());     // Catch: Throwable -> L7
        r0.f("del", r7.intValue());     // Catch: Throwable -> L7
        r0.f("retry", r8.intValue());     // Catch: Throwable -> L7
        r0.g("uid", HiidoSDK.o().m().a());     // Catch: Throwable -> L7
        this.mStatisAPI.v("zhlogtotal", r0, true, false, false);     // Catch: Throwable -> L7
        return;
    }

    private synchronized void trigger(boolean r8) {
        monitor-enter(this);
        long r0 = HiidoSDK.o().m().a();     // Catch: Throwable -> L31
        if (this.mUid == (-1)) goto L35;
        if (this.mUid != r0) goto L35;
    L19:
        if (this.mIsTrack == true) goto L24;
        com.yy.hiidostatis.inner.util.log.a.v(null);     // Catch: Throwable -> L31
        this.mStatisAPI = null;     // Catch: Throwable -> L31
        monitor-exit(this);
        return;
    L24:
        if (this.mStatisAPI != null) goto L26;
        com.yy.hiidostatis.inner.util.log.a.v(new b(this));     // Catch: Throwable -> L31
        this.mStatisAPI = HiidoSDK.o().e();     // Catch: Throwable -> L31
        h r1 = new h();     // Catch: Throwable -> L31
        r1.f("TZ-" + this.mStatisOption.b());     // Catch: Throwable -> L31
        r1.e(this.mStatisOption.a());     // Catch: Throwable -> L31
        r1.g(this.mStatisOption.c());     // Catch: Throwable -> L31
        r1.h(this.mStatisOption.d());     // Catch: Throwable -> L31
        this.mStatisAPI.n(this.mContext, r1);     // Catch: Throwable -> L31
    L26:
        if (r8 == false) goto L28;
        reportTotalForce();     // Catch: Throwable -> L31
    L29:
        monitor-exit(this);
        return;
    L28:
        reportTotalInterval();     // Catch: Throwable -> L31
    L35:
        JSONObject r4 = this.mDataTrackListener.a(this.mStatisOption.b(), r0, f.d(this.mContext));     // Catch: Throwable -> L14
        com.yy.hiidostatis.inner.util.log.c.a("json = %s", new Object[]{r4});     // Catch: Throwable -> L14
        if (r4 == null) goto L16;
        if (1 != r4.getJSONObject("tzConfig").getInt("open")) goto L16;
        boolean r5 = true;
    L17:
        this.mIsTrack = r5;     // Catch: Throwable -> L31
        this.mUid = r0;     // Catch: Throwable -> L31
        com.yy.hiidostatis.inner.util.log.c.a("mUid = %d", new Object[]{Long.valueOf(this.mUid)});     // Catch: Throwable -> L31
        com.yy.hiidostatis.inner.util.log.c.a("mIsTrack = %b", new Object[]{Boolean.valueOf(this.mIsTrack)});     // Catch: Throwable -> L31
        goto L19
    L16:
        r5 = false;
    L14:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "parse getConfig json exception = %s", new Object[]{th});     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        throw th;
    }

    public static DataTrack valueOf(String r1) {
        return (DataTrack) Enum.valueOf(DataTrack.class, r1);
    }

    public static DataTrack[] values() {
        return (DataTrack[]) $VALUES.clone();
    }

    public void init(Context r3, h r4, d r5) {
        this.mDataTrackListener = r5;
        this.mContext = r3;
        this.mStatisOption = r4;
        String r6 = com.yy.hiidostatis.inner.util.a.s(r3, "HIIDO_DATATRACK_ENABLE");
        com.yy.hiidostatis.inner.util.log.c.a("mIsEnable = %s", new Object[]{r6});
        this.mIsEnable = Boolean.parseBoolean(r6);
        com.yy.hiidostatis.inner.util.log.c.a("mIsEnable = %b", new Object[]{Boolean.valueOf(this.mIsEnable)});
    }

    public void triggerTrack(boolean r3) {
        if (this.mIsEnable == true) goto L5;
        return;
    L5:
        l.d().a(new a(this, r3));
    }
}
