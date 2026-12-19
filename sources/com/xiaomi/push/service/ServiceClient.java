package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.push.cl;
import com.xiaomi.push.cu;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.NameValuePair;

/* JADX INFO: loaded from: classes4.dex */
public class ServiceClient {
    private static long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ServiceClient f619a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f620a;
    private static String b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f621a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Messenger f622a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<Message> f623a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f624a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Messenger f625b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f626b;

    static {
        b = cu.a(5) + "-";
        a = 0;
    }

    private ServiceClient(Context r2) {
        this.f623a = new ArrayList();
        this.f626b = false;
        this.f621a = r2.getApplicationContext();
        if (m593a() == false) goto L6;
        com.xiaomi.channel.commonutils.logger.b.c("use miui push service");
        this.f624a = true;
        return;
    }

    private Intent a() {
        if (isMiuiPushServiceEnabled() == false) goto L5;
        Intent r0 = new Intent();
        r0.setPackage("com.xiaomi.xmsf");
        r0.setClassName("com.xiaomi.xmsf", m589a());
        String r1 = this.f621a.getPackageName();
        r0.putExtra(bd.C, r1);
        m591a();
        return r0;
    L5:
        Intent r2 = new Intent(this.f621a, XMPushService.class);
        String r3 = this.f621a.getPackageName();
        r2.putExtra(bd.C, r3);
        b();
        return r2;
    }

    private Message a(Intent r3) {
        Message r0 = Message.obtain();
        r0.what = 17;
        r0.obj = r3;
        return r0;
    }

    static /* synthetic */ Messenger a(ServiceClient r0) {
        return r0.f625b;
    }

    static /* synthetic */ Messenger a(ServiceClient r0, Messenger r1) {
        r0.f625b = r1;
        return r1;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m589a() {
        if (this.f621a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode < 106) goto L6;
        return "com.xiaomi.push.service.XMPushService";
    L6:
        return "com.xiaomi.xmsf.push.service.XMPushService";
    L11:
        return "com.xiaomi.xmsf.push.service.XMPushService";
    }

    private String a(Map<String, String> r6) {
        StringBuilder r0 = new StringBuilder();
        Iterator<Map.Entry<String, String>> r1 = r6.entrySet().iterator();
        int r2 = 1;
    L4:
        if (r1.hasNext() == false) goto L10;
        Map.Entry<String, String> r3 = r1.next();
        r0.append(r3.getKey());
        r0.append(":");
        r0.append(r3.getValue());
        if (r2 >= r6.size()) goto L8;
        r0.append(",");
    L8:
        r2 = r2 + 1;
        goto L4
    L10:
        return r0.toString();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ List m590a(ServiceClient r0) {
        return r0.f623a;
    }

    private Map<String, String> a(List<NameValuePair> r4) {
        HashMap r0 = new HashMap();
        if (r4 != null) goto L5;
    L13:
        return r0;
    L5:
        if (r4.size() <= 0) goto L13;
        Iterator<NameValuePair> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        NameValuePair r1 = r5.next();
        if (r1 == null) goto L8;
        r0.put(r1.getName(), r1.getValue());
        goto L8
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m591a() {
        this.f621a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f621a, XMPushService.class), 2, 1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private synchronized void m592a(Intent r4) {
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L4:
        if (this.f626b == false) goto L12;
        Message r5 = a(r4);     // Catch: Throwable -> L21
        if (this.f623a.size() < 50) goto L8;
        this.f623a.remove(0);     // Catch: Throwable -> L21
    L8:
        this.f623a.add(r5);     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L12:
        if (this.f625b != null) goto L14;
        this.f621a.bindService(r4, new bm(this), 1);     // Catch: Throwable -> L21
        this.f626b = true;     // Catch: Throwable -> L21
        this.f623a.clear();     // Catch: Throwable -> L21
        Message r6 = a(r4);     // Catch: Throwable -> L21
        this.f623a.add(r6);     // Catch: Throwable -> L21
    L19:
        monitor-exit(this);
        return;
    L14:
        Message r7 = a(r4);     // Catch: Throwable -> L21
        this.f625b.send(r7);     // Catch: RemoteException -> L17 Throwable -> L21
    L18:
        this.f625b = null;     // Catch: Throwable -> L21
        this.f626b = false;     // Catch: Throwable -> L21
        goto L19
    }

    private void a(Intent r2, String r3, String r4, String r5, String r6, String r7, boolean r8, Map<String, String> r9, Map<String, String> r10) {
        r2.putExtra(bd.r, r3);
        r2.putExtra(bd.u, r4);
        r2.putExtra(bd.w, r5);
        r2.putExtra(bd.y, r7);
        r2.putExtra(bd.x, r6);
        r2.putExtra(bd.z, r8);
        r2.putExtra(bd.G, f620a);
        r2.putExtra(bd.K, this.f622a);
        if (r9 != null) goto L5;
    L9:
        if (r10 != null) goto L11;
        return;
    L11:
        if (r10.size() <= 0) goto L17;
        String r11 = a(r10);
        if (TextUtils.isEmpty(r11) == true) goto L18;
        r2.putExtra(bd.B, r11);
        return;
    L18:
        return;
    L17:
        return;
    L5:
        if (r9.size() <= 0) goto L9;
        String r12 = a(r9);
        if (TextUtils.isEmpty(r12) == true) goto L9;
        r2.putExtra(bd.A, r12);
        goto L9
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m593a() {
        if (com.xiaomi.push.j.e == false) goto L16;
        return false;
    L16:
        PackageInfo r0 = this.f621a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);     // Catch: Exception -> L15
        if (r0 != null) goto L9;
        return false;
    L9:
        if (r0.versionCode >= 104) goto L13;
        return false;
    L13:
        return true;
    L15:
        return false;
    }

    static /* synthetic */ boolean a(ServiceClient r0, boolean r1) {
        r0.f626b = r1;
        return r1;
    }

    private void b() {
        this.f621a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f621a, XMPushService.class), 1, 1);
    }

    public static ServiceClient getInstance(Context r1) {
        if (f619a != null) goto L6;
        f619a = new ServiceClient(r1);
    L6:
        return f619a;
    }

    public static String getSession() {
        return f620a;
    }

    public static void setSession(String r0) {
        f620a = r0;
    }

    public boolean batchSendMessage(com.xiaomi.push.ci[] r11, boolean r12) {
        if (com.xiaomi.push.y.m704a(this.f621a) == true) goto L5;
        return false;
    L5:
        Intent r0 = a();
        int r2 = r11.length;
        Bundle[] r3 = new Bundle[r2];
        int r4 = 0;
    L7:
        if (r4 >= r11.length) goto L12;
        String r5 = com.xiaomi.push.bb.a();
        if (TextUtils.isEmpty(r5) == true) goto L11;
        com.xiaomi.push.cg r6 = new com.xiaomi.push.cg("pf", null, null, null);
        com.xiaomi.push.cg r7 = new com.xiaomi.push.cg("sent", null, null, null);
        r7.m425a(r5);
        r6.a(r7);
        r11[r4].a(r6);
    L11:
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + r11[r4].mo427a());
        r3[r4] = r11[r4].a();
        r4 = r4 + 1;
        goto L7
    L12:
        if (r2 <= 0) goto L15;
        r0.setAction(bd.g);
        r0.putExtra(bd.G, f620a);
        r0.putExtra("ext_packets", r3);
        r0.putExtra("ext_encrypt", r12);
        return startServiceSafely(r0);
    L15:
        return false;
    }

    public void checkAlive() {
        Intent r0 = a();
        r0.setAction("com.xiaomi.push.check_alive");
        startServiceSafely(r0);
    }

    public boolean closeChannel() {
        Intent r0 = a();
        r0.setAction(bd.i);
        return startServiceSafely(r0);
    }

    public boolean closeChannel(String r3) {
        Intent r0 = a();
        r0.setAction(bd.i);
        r0.putExtra(bd.u, r3);
        return startServiceSafely(r0);
    }

    public boolean closeChannel(String r3, String r4) {
        Intent r0 = a();
        r0.setAction(bd.i);
        r0.putExtra(bd.u, r3);
        r0.putExtra(bd.r, r4);
        return startServiceSafely(r0);
    }

    @Deprecated
    public boolean forceReconnection(String r11, String r12, String r13, String r14, String r15, boolean r16, List<NameValuePair> r17, List<NameValuePair> r18) {
        return forceReconnection(r11, r12, r13, r14, r15, r16, a(r17), a(r18));
    }

    public boolean forceReconnection(String r12, String r13, String r14, String r15, String r16, boolean r17, Map<String, String> r18, Map<String, String> r19) {
        Intent r10 = a();
        r10.setAction(bd.j);
        a(r10, r12, r13, r14, r15, r16, r17, r18, r19);
        return startServiceSafely(r10);
    }

    public boolean isMiuiPushServiceEnabled() {
        return this.f624a;
    }

    public int openChannel(String r12, String r13, String r14, String r15, String r16, Map<String, String> r17, Map<String, String> r18, boolean r19) {
        Intent r10 = a();
        r10.setAction(bd.d);
        a(r10, r12, r13, r14, r15, r16, r19, r17, r18);
        startServiceSafely(r10);
        return 0;
    }

    @Deprecated
    public int openChannel(String r11, String r12, String r13, String r14, String r15, boolean r16, List<NameValuePair> r17, List<NameValuePair> r18) {
        return openChannel(r11, r12, r13, r14, r15, a(r17), a(r18), r16);
    }

    @Deprecated
    public void resetConnection(String r11, String r12, String r13, String r14, String r15, boolean r16, List<NameValuePair> r17, List<NameValuePair> r18) {
        resetConnection(r11, r12, r13, r14, r15, r16, a(r17), a(r18));
    }

    public void resetConnection(String r12, String r13, String r14, String r15, String r16, boolean r17, Map<String, String> r18, Map<String, String> r19) {
        Intent r10 = a();
        r10.setAction(bd.k);
        a(r10, r12, r13, r14, r15, r16, r17, r18, r19);
        startServiceSafely(r10);
    }

    public boolean sendIQ(com.xiaomi.push.ch r5) {
        if (com.xiaomi.push.y.m704a(this.f621a) == true) goto L5;
        return false;
    L5:
        Intent r0 = a();
        Bundle r2 = r5.a();
        if (r2 == null) goto L9;
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + r5.mo427a());
        r0.setAction(bd.f);
        r0.putExtra(bd.G, f620a);
        r0.putExtra("ext_packet", r2);
        return startServiceSafely(r0);
    L9:
        return false;
    }

    public boolean sendMessage(com.xiaomi.push.ci r8, boolean r9) {
        if (com.xiaomi.push.y.m704a(this.f621a) == true) goto L5;
        return false;
    L5:
        Intent r0 = a();
        String r2 = com.xiaomi.push.bb.a();
        if (TextUtils.isEmpty(r2) == true) goto L8;
        com.xiaomi.push.cg r3 = new com.xiaomi.push.cg("pf", null, null, null);
        com.xiaomi.push.cg r4 = new com.xiaomi.push.cg("sent", null, null, null);
        r4.m425a(r2);
        r3.a(r4);
        r8.a(r3);
    L8:
        Bundle r5 = r8.a();
        if (r5 == null) goto L12;
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + r8.mo427a());
        r0.setAction(bd.e);
        r0.putExtra(bd.G, f620a);
        r0.putExtra("ext_packet", r5);
        r0.putExtra("ext_encrypt", r9);
        return startServiceSafely(r0);
    L12:
        return false;
    }

    public boolean sendMessage(byte[] r6, String r7, String r8) {
        if (com.xiaomi.push.y.m704a(this.f621a) == false) goto L20;
        if (r6 == null) goto L20;
        if (TextUtils.isEmpty(r7) == true) goto L20;
        if (TextUtils.isEmpty(r8) == true) goto L20;
        Intent r0 = a();
        r0.setAction(bd.e);
        r0.putExtra(bd.G, f620a);
        r0.putExtra("ext_raw_packet", r6);
        int r9 = r7.indexOf("@");
        String r3 = null;
        if (r9 == (-1)) goto L13;
        String r1 = r7.substring(0, r9);
    L14:
        int r4 = r7.lastIndexOf("/");
        if (r4 == (-1)) goto L17;
        r3 = r7.substring(r9 + 1, r4);
        String r10 = r7.substring(r4 + 1);
    L18:
        r0.putExtra(bd.r, r1);
        r0.putExtra(bd.s, r3);
        r0.putExtra(bd.t, r10);
        StringBuilder r11 = new StringBuilder();
        r11.append(b);
        long r2 = a;
        a = 1 + r2;
        r11.append(r2);
        String r12 = r11.toString();
        r0.putExtra("ext_pkt_id", r12);
        r0.putExtra("ext_chid", r8);
        com.xiaomi.channel.commonutils.logger.b.e("SEND: chid=" + r8 + ", packetId=" + r12);
        return startServiceSafely(r0);
    L17:
        r10 = null;
        goto L18
    L13:
        r1 = null;
    L20:
        com.xiaomi.channel.commonutils.logger.b.m189a("Failed to send message: message|userId|chid may be empty, or the network is unavailable.");
        return false;
    }

    public boolean sendPresence(cl r5) {
        if (com.xiaomi.push.y.m704a(this.f621a) == true) goto L5;
        return false;
    L5:
        Intent r0 = a();
        Bundle r2 = r5.a();
        if (r2 == null) goto L9;
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + r5.mo427a());
        r0.setAction(bd.h);
        r0.putExtra(bd.G, f620a);
        r0.putExtra("ext_packet", r2);
        return startServiceSafely(r0);
    L9:
        return false;
    }

    public void setMessenger(Messenger r1) {
        this.f622a = r1;
    }

    public boolean startServiceSafely(Intent r3) {
    L10:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return false;
    L3:
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L5;
    L7:
        this.f621a.startService(r3);     // Catch: Exception -> L10
        return true;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L7;
        m592a(r3);     // Catch: Exception -> L10
        return true;
    }

    @Deprecated
    public void updateChannelInfo(String r1, List<NameValuePair> r2, List<NameValuePair> r3) {
        updateChannelInfo(r1, a(r2), a(r3));
    }

    public void updateChannelInfo(String r3, Map<String, String> r4, Map<String, String> r5) {
        Intent r0 = a();
        r0.setAction(bd.l);
        if (r4 == null) goto L7;
        String r6 = a(r4);
        if (TextUtils.isEmpty(r6) == true) goto L7;
        r0.putExtra(bd.A, r6);
    L7:
        if (r5 == null) goto L11;
        String r7 = a(r5);
        if (TextUtils.isEmpty(r7) == true) goto L11;
        r0.putExtra(bd.B, r7);
    L11:
        r0.putExtra(bd.u, r3);
        startServiceSafely(r0);
    }
}
