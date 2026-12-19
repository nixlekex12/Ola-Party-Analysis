package com.bytedance.sdk.component.yiw.vG;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.bNS;
import com.huawei.hms.android.HwBuildEx;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class sUS {
    private int IP;
    private boolean Jd;
    private HashMap<String, Integer> Ju;
    private int Mxy;
    private icD NB;
    private long Wyp;
    private HashMap<String, Integer> bNS;
    private Map<String, Integer> cR;
    private long icD;
    private HashMap<String, Integer> kj;
    private HashMap<String, Integer> mnm;
    Handler pvs;
    private int qh;
    private boolean sUS;
    private NB so;
    private boolean vA;
    private pvs vG;
    private Context yiw;
    private int zM;

    private sUS() {
        this.Wyp = 19700101000L;
        this.kj = new HashMap();
        this.Ju = new HashMap();
        this.IP = 0;
        this.bNS = new HashMap();
        this.mnm = new HashMap();
        this.vA = true;
        this.cR = new HashMap();
        final Looper r1 = Looper.getMainLooper();
        this.pvs = new AnonymousClass1(this, r1);
    }

    public sUS(int r3) {
        this.Wyp = 19700101000L;
        this.kj = new HashMap();
        this.Ju = new HashMap();
        this.IP = 0;
        this.bNS = new HashMap();
        this.mnm = new HashMap();
        this.vA = true;
        this.cR = new HashMap();
        final Looper r1 = Looper.getMainLooper();
        this.pvs = new AnonymousClass1(this, r1);
        this.zM = r3;
    }

    private boolean Jd(String r3) {
        Map<String, String> r0 = yiw();
        if (r0 != null) goto L5;
        return false;
    L5:
        String r4 = r0.get(r3);
        if (TextUtils.isEmpty(r4) == false) goto L8;
    L14:
        return false;
    L8:
        if (this.cR.get(r4) == null) goto L14;
        if (this.cR.get(r4).intValue() < 3) goto L14;
        return true;
    }

    private void Mxy() {
        SharedPreferences r0 = this.yiw.getSharedPreferences(pvs(), 0);
        this.Mxy = r0.getInt("tnc_probe_cmd", 0);
        this.Wyp = r0.getLong("tnc_probe_version", 19700101000L);
    }

    private void Wyp() {
        this.qh = 0;
        this.kj.clear();
        this.Ju.clear();
        this.IP = 0;
        this.bNS.clear();
        this.mnm.clear();
    }

    private void icD(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        Map<String, String> r0 = yiw();
        if (r0 != null) goto L8;
        return;
    L8:
        if (r0.containsValue(r4) == true) goto L11;
        return;
    L11:
        if (this.cR.get(r4) != null) goto L14;
        this.cR.put(r4, 1);
        return;
    L14:
        int r1 = this.cR.get(r4).intValue();
        this.cR.put(r4, Integer.valueOf(r1 + 1));
    }

    private void icD(boolean r10) {
        Jd r0 = sUS();
        if (r0 != null) goto L5;
        return;
    L5:
        long r1 = SystemClock.elapsedRealtime();
        if (r10 == false) goto L8;
    L10:
        this.icD = r1;
        so.pvs().pvs(this.zM, this.yiw).vG();
        return;
    L8:
        if ((this.icD + (((long) r0.qh) * 1000)) <= r1) goto L10;
    }

    private boolean icD(int r4) {
        if (r4 >= 100) goto L5;
    L16:
        return true;
    L5:
        if (r4 >= 1000) goto L16;
        Jd r1 = sUS();
        if (r1 != null) goto L10;
        return false;
    L10:
        if (TextUtils.isEmpty(r1.Ju) == false) goto L12;
        return false;
    L12:
        if (r1.Ju.contains(String.valueOf(r4)) == false) goto L18;
        return true;
    L18:
        return false;
    }

    private String pvs(Ju r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.icD() != null) goto L7;
        return "";
    L7:
        if (r3.icD().pvs() == null) goto L16;
        return InetAddress.getByName(r3.icD().pvs().getHost()).getHostAddress();
    L17:
        return "";
    L16:
        return "";
    }

    private void pvs(bNS r9, String r10) {
        if (r9 != null) goto L5;
        return;
    L5:
        if (this.vA == true) goto L7;
        return;
    L7:
        String r11 = r9.pvs("tnc-cmd", null);
        if (TextUtils.isEmpty(r11) == false) goto L10;
        return;
    L10:
        String[] r12 = r11.split("@");
        if (r12 != null) goto L13;
        return;
    L13:
        if (r12.length != 2) goto L41;
        long r0 = 0;
        int r3 = Integer.parseInt(r12[0]);     // Catch: Throwable -> L20
        long r4 = Long.parseLong(r12[1]);     // Catch: Throwable -> L19
    L23:
        if (r4 > this.Wyp) goto L25;
        return;
    L25:
        this.Mxy = r3;
        this.Wyp = r4;
        this.yiw.getSharedPreferences(pvs(), 0).edit().putInt("tnc_probe_cmd", r3).putLong("tnc_probe_version", r4).apply();
        if (this.Mxy != 10000) goto L40;
        Jd r13 = sUS();
        if (r13 != null) goto L30;
        return;
    L30:
        Random r2 = new Random(System.currentTimeMillis());
        int r14 = r13.kj;
        if (r14 <= 0) goto L33;
        r0 = ((long) r2.nextInt(r14)) * 1000;
    L33:
        pvs(true, r0);
        return;
    L40:
        return;
    L21:
        r4 = 0;
    L20:
        r3 = 0;
        goto L21
    }

    static /* synthetic */ void pvs(sUS r0, boolean r1) {
        r0.icD(r1);
    }

    private void pvs(boolean r4, long r5) {
        if (this.pvs.hasMessages(HwBuildEx.VersionCodes.CUR_DEVELOPMENT) == false) goto L5;
        return;
    L5:
        Message r0 = this.pvs.obtainMessage();
        r0.what = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        r0.arg1 = r4 ? 1 : 0;
        if (r5 <= 0) goto L9;
        this.pvs.sendMessageDelayed(r0, r5);
        return;
    L9:
        this.pvs.sendMessage(r0);
    }

    private boolean pvs(int r2) {
        if (r2 >= 200) goto L5;
        return false;
    L5:
        if (r2 >= 400) goto L10;
        return true;
    L10:
        return false;
    }

    private void vG(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (this.cR.containsKey(r3) == true) goto L8;
        return;
    L8:
        this.cR.put(r3, 0);
    }

    public icD Jd() {
        return this.NB;
    }

    public void NB() {
        this.cR.clear();
    }

    public pvs icD() {
        return this.vG;
    }

    public String pvs() {
        return "ttnet_tnc_config" + this.zM;
    }

    public String pvs(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return r6;
    L5:
        if (r6.contains("/network/get_network") == false) goto L7;
        return r6;
    L7:
        if (r6.contains("/get_domains/v4") == false) goto L9;
        return r6;
    L9:
        if (r6.contains("/ies/speed") == true) goto L52;
        String r0 = null;
        URL r1 = new URL(r6);     // Catch: Throwable -> L16
        String r2 = r1.getProtocol();     // Catch: Throwable -> L16
        r0 = r1.getHost();     // Catch: Throwable -> L15
    L18:
        if (TextUtils.isEmpty(r2) == false) goto L20;
        return r6;
    L20:
        if ("http".equals(r2) == true) goto L24;
        if ("https".equals(r2) == true) goto L24;
        return r6;
    L24:
        if (TextUtils.isEmpty(r0) == false) goto L27;
        return r6;
    L27:
        if (Jd(r0) == false) goto L29;
        return r6;
    L29:
        Map<String, String> r3 = yiw();
        if (r3 != null) goto L32;
        return r6;
    L32:
        if (r3.containsKey(r0) == false) goto L54;
        String r4 = r3.get(r0);
        if (TextUtils.isEmpty(r4) == false) goto L37;
        return r6;
    L37:
        String r5 = r2 + "://" + r0;
        String r7 = r2 + "://" + r4;
        if (r6.startsWith(r5) == true) goto L40;
        return r6;
    L40:
        return r6.replaceFirst(r5, r7);
    L54:
        return r6;
    L16:
        r2 = null;
        goto L18
    L52:
        return r6;
    }

    public synchronized void pvs(Context r3, boolean r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.sUS == true) goto L9;
        this.yiw = r3;     // Catch: Throwable -> L11
        this.vA = r4;     // Catch: Throwable -> L11
        this.so = new NB(r3, r4, this.zM);     // Catch: Throwable -> L11
        if (r4 == false) goto L8;
        Mxy();     // Catch: Throwable -> L11
    L8:
        this.vG = so.pvs().pvs(this.zM, this.yiw);     // Catch: Throwable -> L11
        this.sUS = true;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
    }

    public synchronized void pvs(Ju r6, bNS r7) {
        monitor-enter(this);
        if (r6 == null) goto L66;
        if (r7 == null) goto L66;
    L63:
        th = move-exception;
        throw th;
    L7:
        if (this.vA == true) goto L11;
        monitor-exit(this);
        return;
    L11:
        if (com.bytedance.sdk.component.yiw.Jd.NB.pvs(this.yiw) == true) goto L14;
        monitor-exit(this);
        return;
    L14:
        URL r0 = null;
        r0 = r6.icD().pvs();     // Catch: Exception -> L17 Throwable -> L63
    L18:
        if (r0 != null) goto L21;
        monitor-exit(this);
        return;
    L21:
        String r1 = r0.getProtocol();     // Catch: Throwable -> L63
        String r2 = r0.getHost();     // Catch: Throwable -> L63
        String r3 = r0.getPath();     // Catch: Throwable -> L63
        String r8 = pvs(r6);     // Catch: Throwable -> L63
        int r4 = r7.vG();     // Catch: Throwable -> L63
        if ("http".equals(r1) == true) goto L28;
        if ("https".equals(r1) == true) goto L28;
        monitor-exit(this);
        return;
    L28:
        if (TextUtils.isEmpty(r8) == false) goto L31;
        monitor-exit(this);
        return;
    L31:
        Jd r5 = sUS();     // Catch: Throwable -> L63
        if (r5 != null) goto L34;
    L36:
        if (r5 != null) goto L39;
        monitor-exit(this);
        return;
    L39:
        this.kj.size();     // Catch: Throwable -> L63
        this.Ju.size();     // Catch: Throwable -> L63
        this.bNS.size();     // Catch: Throwable -> L63
        this.mnm.size();     // Catch: Throwable -> L63
        if (r4 > 0) goto L42;
    L61:
        monitor-exit(this);
        return;
    L42:
        if (pvs(r4) == false) goto L52;
        if (this.qh <= 0) goto L46;
    L47:
        Wyp();     // Catch: Throwable -> L63
    L48:
        vG(r2);     // Catch: Throwable -> L63
        monitor-exit(this);
        return;
    L46:
        if (this.IP <= 0) goto L48;
    L52:
        if (icD(r4) == true) goto L61;
        this.IP++;     // Catch: Throwable -> L63
        this.bNS.put(r3, 0);     // Catch: Throwable -> L63
        this.mnm.put(r8, 0);     // Catch: Throwable -> L63
        if (this.IP >= r5.so) goto L56;
    L60:
        icD(r2);     // Catch: Throwable -> L63
        goto L61
    L56:
        if (this.bNS.size() < r5.Mxy) goto L60;
        if (this.mnm.size() < r5.Wyp) goto L60;
        pvs(false, 0);     // Catch: Throwable -> L63
        Wyp();     // Catch: Throwable -> L63
        goto L60
    L34:
        if (r5.icD == false) goto L36;
        pvs(r7, r2);     // Catch: Throwable -> L63
    L66:
        monitor-exit(this);
    }

    public synchronized void pvs(Ju r6, Exception r7) {
        monitor-enter(this);
        if (r6 != null) goto L50;
    L46:
        monitor-exit(this);
        return;
    L50:
    L43:
        th = move-exception;
        throw th;
    L5:
        if (r6.icD() == null) goto L46;
        if (r7 == null) goto L46;
        if (this.vA == true) goto L13;
        monitor-exit(this);
        return;
    L13:
        if (com.bytedance.sdk.component.yiw.Jd.NB.pvs(this.yiw) == true) goto L16;
        monitor-exit(this);
        return;
    L16:
        URL r8 = null;
        r8 = r6.icD().pvs();     // Catch: Exception -> L19 Throwable -> L43
    L20:
        if (r8 != null) goto L23;
        monitor-exit(this);
        return;
    L23:
        String r0 = r8.getProtocol();     // Catch: Throwable -> L43
        String r1 = r8.getHost();     // Catch: Throwable -> L43
        String r9 = r8.getPath();     // Catch: Throwable -> L43
        String r10 = pvs(r6);     // Catch: Throwable -> L43
        if ("http".equals(r0) == false) goto L26;
    L29:
        Jd r2 = sUS();     // Catch: Throwable -> L43
        if (r2 != null) goto L33;
        monitor-exit(this);
        return;
    L33:
        this.kj.size();     // Catch: Throwable -> L43
        this.Ju.size();     // Catch: Throwable -> L43
        this.bNS.size();     // Catch: Throwable -> L43
        this.mnm.size();     // Catch: Throwable -> L43
        this.qh++;     // Catch: Throwable -> L43
        this.kj.put(r9, 0);     // Catch: Throwable -> L43
        this.Ju.put(r10, 0);     // Catch: Throwable -> L43
        if (this.qh >= r2.NB) goto L36;
    L40:
        icD(r1);     // Catch: Throwable -> L43
        monitor-exit(this);
        return;
    L36:
        if (this.kj.size() < r2.sUS) goto L40;
        if (this.Ju.size() < r2.yiw) goto L40;
        pvs(false, 0);     // Catch: Throwable -> L43
        Wyp();     // Catch: Throwable -> L43
        goto L40
    L26:
        if ("https".equals(r0) == true) goto L29;
        monitor-exit(this);
    }

    public void pvs(icD r1) {
        this.NB = r1;
    }

    public void pvs(boolean r1) {
        this.Jd = r1;
    }

    public Jd sUS() {
        NB r0 = this.so;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.vG();
    }

    public NB so() {
        return this.so;
    }

    public boolean vG() {
        return this.Jd;
    }

    public Map<String, String> yiw() {
        Jd r0 = sUS();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.Jd;
    }
}
