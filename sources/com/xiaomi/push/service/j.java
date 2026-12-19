package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.cl;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class j {
    private v a;

    public j() {
        this.a = new v();
    }

    public static String a(az.b r2) {
        if ("9".equals(r2.g) == true) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append(r2.f709a);
        String r3 = ".permission.MIPUSH_RECEIVE";
    L5:
        r0.append(r3);
        return r0.toString();
    L7:
        r0 = new StringBuilder();
        r0.append(r2.f709a);
        r3 = ".permission.MIMC_RECEIVE";
        goto L5
    }

    private static void a(Context r2, Intent r3, az.b r4) {
        if ("com.xiaomi.xmsf".equals(r2.getPackageName()) == false) goto L5;
        r2.sendBroadcast(r3);
        return;
    L5:
        r2.sendBroadcast(r3, a(r4));
    }

    az.b a(com.xiaomi.push.bi r5) {
        Collection<az.b> r0 = az.a().m652a(Integer.toString(r5.a()));
        if (r0.isEmpty() == false) goto L5;
        return null;
    L5:
        Iterator<az.b> r1 = r0.iterator();
        if (r0.size() == 1) goto L8;
        String r6 = r5.g();
    L11:
        if (r1.hasNext() == false) goto L15;
        az.b r2 = r1.next();
        if (TextUtils.equals(r6, r2.f712b) == false) goto L11;
        return r2;
    L15:
        return null;
    L8:
        return r1.next();
    }

    az.b a(com.xiaomi.push.cj r6) {
        Collection<az.b> r0 = az.a().m652a(r6.k());
        if (r0.isEmpty() == false) goto L5;
        return null;
    L5:
        Iterator<az.b> r1 = r0.iterator();
        if (r0.size() == 1) goto L8;
        String r2 = r6.m();
        String r7 = r6.l();
    L11:
        if (r1.hasNext() == false) goto L17;
        az.b r3 = r1.next();
        if (TextUtils.equals(r2, r3.f712b) == true) goto L16;
        if (TextUtils.equals(r7, r3.f712b) == false) goto L11;
    L16:
        return r3;
    L17:
        return null;
    L8:
        return r1.next();
    }

    @SuppressLint({"WrongConstant"})
    public void a(Context r3) {
        Intent r0 = new Intent();
        r0.setAction("com.xiaomi.push.service_started");
        if (com.xiaomi.channel.commonutils.android.f.m182b() == false) goto L5;
        r0.addFlags(16777216);
    L5:
        com.xiaomi.channel.commonutils.logger.b.m189a("[Bcst] send ***.push.service_started broadcast to inform push service has started.");
        r3.sendBroadcast(r0);
    }

    @SuppressLint({"DefaultLocale"})
    public void a(Context r5, az.b r6, int r7) {
        if ("5".equalsIgnoreCase(r6.g) == true) goto L18;
        Intent r0 = new Intent();
        r0.setAction("com.xiaomi.push.channel_closed");
        r0.setPackage(r6.f709a);
        r0.putExtra(bd.u, r6.g);
        r0.putExtra("ext_reason", r7);
        r0.putExtra(bd.r, r6.f712b);
        r0.putExtra(bd.G, r6.i);
        if (r6.f703a != null) goto L8;
    L13:
        com.xiaomi.channel.commonutils.logger.b.m189a(String.format("[Bcst] notify channel closed. %s,%s,%d", new Object[]{r6.g, r6.f709a, Integer.valueOf(r7)}));
        a(r5, r0, r6);
        return;
    L8:
        if ("9".equals(r6.g) == false) goto L13;
        r6.f703a.send(Message.obtain(null, 17, r0));     // Catch: RemoteException -> L12
        return;
    L12:
        r6.f703a = null;
        StringBuilder r8 = new StringBuilder();
        r8.append("peer may died: ");
        String r9 = r6.f712b;
        r8.append(r9.substring(r9.lastIndexOf(64)));
        com.xiaomi.channel.commonutils.logger.b.m189a(r8.toString());
        return;
    }

    public void a(Context r4, az.b r5, String r6, String r7) {
        if (r5 != null) goto L6;
        com.xiaomi.channel.commonutils.logger.b.d("error while notify kick by server!");
        return;
    L6:
        if ("5".equalsIgnoreCase(r5.g) == false) goto L8;
        com.xiaomi.channel.commonutils.logger.b.d("mipush kicked by server");
        return;
    L8:
        Intent r0 = new Intent();
        r0.setAction("com.xiaomi.push.kicked");
        r0.setPackage(r5.f709a);
        r0.putExtra("ext_kick_type", r6);
        r0.putExtra("ext_kick_reason", r7);
        r0.putExtra("ext_chid", r5.g);
        r0.putExtra(bd.r, r5.f712b);
        r0.putExtra(bd.G, r5.i);
        com.xiaomi.channel.commonutils.logger.b.m189a(String.format("[Bcst] notify packet(blob) arrival. %s,%s,%s", new Object[]{r5.g, r5.f709a, r7}));
        a(r4, r0, r5);
    }

    @SuppressLint({"DefaultLocale"})
    public void a(Context r8, az.b r9, boolean r10, int r11, String r12) {
        if ("5".equalsIgnoreCase(r9.g) == false) goto L5;
        this.a.a(r8, r9, r10, r11, r12);
        return;
    L5:
        Intent r0 = new Intent();
        r0.setAction("com.xiaomi.push.channel_opened");
        r0.setPackage(r9.f709a);
        r0.putExtra("ext_succeeded", r10);
        if (r10 == true) goto L9;
        r0.putExtra("ext_reason", r11);
    L9:
        if (TextUtils.isEmpty(r12) == true) goto L11;
        r0.putExtra("ext_reason_msg", r12);
    L11:
        r0.putExtra("ext_chid", r9.g);
        r0.putExtra(bd.r, r9.f712b);
        r0.putExtra(bd.G, r9.i);
        com.xiaomi.channel.commonutils.logger.b.m189a(String.format("[Bcst] notify channel open result. %s,%s,%b,%d", new Object[]{r9.g, r9.f709a, Boolean.valueOf(r10), Integer.valueOf(r11)}));
        a(r8, r0, r9);
    }

    public void a(XMPushService r7, String r8, com.xiaomi.push.bi r9) {
        az.b r0 = a(r9);
        if (r0 != null) goto L7;
        com.xiaomi.channel.commonutils.logger.b.d("error while notify channel closed! channel " + r8 + " not registered");
        return;
    L7:
        if ("5".equalsIgnoreCase(r8) == false) goto L9;
        this.a.a(r7, r9, r0);
        return;
    L9:
        String r1 = r0.f709a;
        Intent r2 = new Intent();
        r2.setAction("com.xiaomi.push.new_msg");
        r2.setPackage(r1);
        r2.putExtra("ext_rcv_timestamp", SystemClock.elapsedRealtime());
        r2.putExtra("ext_chid", r8);
        r2.putExtra("ext_raw_packet", r9.m376a(r0.h));
        r2.putExtra(bd.G, r0.i);
        r2.putExtra(bd.y, r0.h);
        if (r0.f703a == null) goto L16;
        r0.f703a.send(Message.obtain(null, 17, r2));     // Catch: RemoteException -> L14
        com.xiaomi.channel.commonutils.logger.b.m189a("message was sent by messenger for chid=" + r8);     // Catch: RemoteException -> L14
        return;
    L14:
        r0.f703a = null;
        StringBuilder r10 = new StringBuilder();
        r10.append("peer may died: ");
        String r3 = r0.f712b;
        r10.append(r3.substring(r3.lastIndexOf(64)));
        com.xiaomi.channel.commonutils.logger.b.m189a(r10.toString());
    L16:
        if ("com.xiaomi.xmsf".equals(r1) == true) goto L22;
        com.xiaomi.channel.commonutils.logger.b.m189a(String.format("[Bcst] notify packet(blob) arrival. %s,%s,%s", new Object[]{r0.g, r0.f709a, r9.e()}));
        a(r7, r2, r0);
        return;
    }

    public void a(XMPushService r5, String r6, com.xiaomi.push.cj r7) {
        az.b r0 = a(r7);
        if (r0 != null) goto L8;
        String r8 = "error while notify channel closed! channel " + r6 + " not registered";
    L5:
        com.xiaomi.channel.commonutils.logger.b.d(r8);
        return;
    L8:
        if ("5".equalsIgnoreCase(r6) == false) goto L10;
        this.a.a(r5, r7, r0);
        return;
    L10:
        String r1 = r0.f709a;
        if ((r7 instanceof com.xiaomi.push.ci) == false) goto L14;
        String r2 = "com.xiaomi.push.new_msg";
    L19:
        Intent r3 = new Intent();
        r3.setAction(r2);
        r3.setPackage(r1);
        r3.putExtra("ext_chid", r6);
        r3.putExtra("ext_packet", r7.a());
        r3.putExtra(bd.G, r0.i);
        r3.putExtra(bd.y, r0.h);
        com.xiaomi.channel.commonutils.logger.b.m189a(String.format("[Bcst] notify packet arrival. %s,%s,%s", new Object[]{r0.g, r0.f709a, r7.j()}));
        a(r5, r3, r0);
        return;
    L14:
        if ((r7 instanceof com.xiaomi.push.ch) == false) goto L17;
        r2 = "com.xiaomi.push.new_iq";
        goto L19
    L17:
        if ((r7 instanceof cl) == false) goto L21;
        r2 = "com.xiaomi.push.new_pres";
        goto L19
    L21:
        r8 = "unknown packet type, drop it";
        goto L5
    }
}
