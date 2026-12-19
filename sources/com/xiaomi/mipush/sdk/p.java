package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.xiaomi.push.service.bd;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class p {

    public static class a extends RuntimeException {
        public a(String r1) {
            super(r1);
        }
    }

    public static class b {
        public String a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f68a;
        public String b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public boolean f69b;

        public b(String r1, boolean r2, boolean r3, String r4) {
            this.a = r1;
            this.f68a = r2;
            this.f69b = r3;
            this.b = r4;
        }
    }

    private static ActivityInfo a(PackageManager r2, Intent r3, Class<?> r4) {
        Iterator<ResolveInfo> r5 = r2.queryBroadcastReceivers(r3, 16384).iterator();
    L4:
        if (r5.hasNext() == false) goto L10;
        ActivityInfo r6 = r5.next().activityInfo;
        if (r6 == null) goto L4;
        if (r4.getCanonicalName().equals(r6.name) == false) goto L4;
        return r6;
    L10:
        return null;
    }

    public static void a(Context r3) {
        com.yy.base.taskexecutor.hook.f.h(new com.yy.base.taskexecutor.hook.f(new q(r3), "\u200bcom.xiaomi.mipush.sdk.p", "com.xiaomi.mipush.sdk.p#a"), "\u200bcom.xiaomi.mipush.sdk.p").start();
    }

    static /* synthetic */ void a(Context r0, PackageInfo r1) {
        d(r0, r1);
    }

    private static void a(Context r3, String r4, String r5) {
        PackageManager r0 = r3.getPackageManager();
        String r6 = r3.getPackageName();
        Intent r1 = new Intent(r4);
        r1.setPackage(r6);
        Iterator<ResolveInfo> r7 = r0.queryBroadcastReceivers(r1, 16384).iterator();
        boolean r2 = false;
    L4:
        if (r7.hasNext() == false) goto L14;
        ActivityInfo r8 = r7.next().activityInfo;
        if (r8 != null) goto L8;
    L12:
        r2 = false;
    L13:
        if (r2 == false) goto L4;
    L8:
        if (TextUtils.isEmpty(r8.name) == true) goto L12;
        if (r8.name.equals(r5) == false) goto L12;
        r2 = true;
    L14:
        if (r2 == false) goto L17;
        return;
    L17:
        throw new a(String.format("<receiver android:name=\"%1$s\" .../> is missing or disabled in AndroidManifest.", new Object[]{r5}));
    }

    private static void a(ActivityInfo r5, Boolean[] r6) {
        if (r6[0].booleanValue() != r5.enabled) goto L10;
        if (r6[1].booleanValue() != r5.exported) goto L8;
        return;
    L8:
        throw new a(String.format("<receiver android:name=\"%1$s\" .../> in AndroidManifest had the wrong exported attribute, which should be android:exported=%2$b.", new Object[]{r5.name, r6[1]}));
    L10:
        throw new a(String.format("<receiver android:name=\"%1$s\" .../> in AndroidManifest had the wrong enabled attribute, which should be android:enabled=%2$b.", new Object[]{r5.name, r6[0]}));
    }

    private static boolean a(PackageInfo r4, String[] r5) {
        ServiceInfo[] r6 = r4.services;
        int r0 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (a(r5, r6[r2].name) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private static boolean a(String[] r4, String r5) {
        if (r4 == null) goto L13;
        if (r5 == null) goto L13;
        int r1 = r4.length;
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L13;
        if (TextUtils.equals(r4[r2], r5) == true) goto L10;
        r2 = r2 + 1;
        goto L7
    L10:
        return true;
    L13:
        return false;
    }

    static /* synthetic */ void b(Context r0) {
        c(r0);
    }

    static /* synthetic */ void b(Context r0, PackageInfo r1) {
        c(r0, r1);
    }

    private static void c(Context r8) {
        PackageManager r1 = r8.getPackageManager();
        String r2 = r8.getPackageName();
        Intent r3 = new Intent(bd.q);
        r3.setPackage(r2);
        ActivityInfo r4 = a(r1, r3, com.xiaomi.channel.commonutils.android.j.a(r8, "com.xiaomi.push.service.receivers.PingReceiver"));     // Catch: ClassNotFoundException -> L12
        if (MiPushClient.shouldUseMIUIPush(r8) == true) goto L9;
        if (r4 == null) goto L8;
        a(r4, new Boolean[]{Boolean.TRUE, Boolean.FALSE});     // Catch: ClassNotFoundException -> L12
    L14:
        Intent r0 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        r0.setPackage(r2);
        Iterator<ResolveInfo> r5 = r1.queryBroadcastReceivers(r0, 16384).iterator();
        boolean r6 = false;
    L16:
        if (r5.hasNext() == false) goto L30;
        ActivityInfo r7 = r5.next().activityInfo;
        if (r7 == null) goto L28;
    L26:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        goto L16
    L20:
        if (TextUtils.isEmpty(r7.name) == true) goto L28;
        if (PushMessageReceiver.class.isAssignableFrom(com.xiaomi.channel.commonutils.android.j.a(r8, r7.name)) == false) goto L28;
        if (r7.enabled == false) goto L28;
        r6 = true;
    L29:
        if (r6 == false) goto L16;
    L28:
        r6 = false;
    L30:
        if (r6 == false) goto L39;
        if (MiPushClient.getOpenHmsPush(r8) == false) goto L35;
        a(r8, "com.huawei.android.push.intent.RECEIVE", "com.xiaomi.assemble.control.HmsPushReceiver");
        a(r8, "com.huawei.intent.action.PUSH", "com.huawei.hms.support.api.push.PushEventReceiver");
    L35:
        if (MiPushClient.getOpenVIVOPush(r8) == false) goto L52;
        a(r8, "com.vivo.pushclient.action.RECEIVE", "com.xiaomi.assemble.control.FTOSPushMessageReceiver");
        return;
    L52:
        return;
    L39:
        throw new a("Receiver: none of the subclasses of PushMessageReceiver is enabled or defined.");
    L8:
        throw new a(String.format("<receiver android:name=\"%1$s\" .../> is missing or disabled in AndroidManifest.", new Object[]{"com.xiaomi.push.service.receivers.PingReceiver"}));     // Catch: ClassNotFoundException -> L12
    L9:
        if (r4 == null) goto L14;
        a(r4, new Boolean[]{Boolean.TRUE, Boolean.FALSE});     // Catch: ClassNotFoundException -> L12
    L12:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        goto L14
    }

    private static void c(Context r7, PackageInfo r8) {
        HashSet r0 = new HashSet();
        String r9 = r7.getPackageName() + ".permission.MIPUSH_RECEIVE";
        r0.addAll(Arrays.asList(new String[]{"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", r9, "android.permission.ACCESS_WIFI_STATE", "android.permission.VIBRATE"}));
        PermissionInfo[] r1 = r8.permissions;
        if (r1 == null) goto L10;
        int r2 = r1.length;
        int r5 = 0;
    L5:
        if (r5 >= r2) goto L10;
        if (r9.equals(r1[r5].name) == true) goto L8;
        r5 = r5 + 1;
        goto L5
    L8:
        boolean r3 = true;
    L11:
        if (r3 == false) goto L30;
        String[] r10 = r8.requestedPermissions;
        if (r10 == null) goto L25;
        int r11 = r10.length;
        int r4 = 0;
    L15:
        if (r4 >= r11) goto L25;
        String r6 = r10[r4];
        if (TextUtils.isEmpty(r6) == true) goto L23;
        if (r0.contains(r6) == false) goto L23;
        r0.remove(r6);
        if (r0.isEmpty() == true) goto L25;
    L23:
        r4 = r4 + 1;
    L25:
        if (r0.isEmpty() == false) goto L28;
        return;
    L28:
        throw new a(String.format("<uses-permission android:name=\"%1$s\"/> is missing in AndroidManifest.", new Object[]{r0.iterator().next()}));
    L30:
        throw new a(String.format("<permission android:name=\"%1$s\" .../> is undefined in AndroidManifest.", new Object[]{r9}));
    L10:
        r3 = false;
        goto L11
    }

    private static void d(Context r13, PackageInfo r14) {
        HashMap r0 = new HashMap();
        HashMap r1 = new HashMap();
        r1.put(PushMessageHandler.class.getCanonicalName(), new b(PushMessageHandler.class.getCanonicalName(), true, true, ""));
        r1.put(MessageHandleService.class.getCanonicalName(), new b(MessageHandleService.class.getCanonicalName(), true, false, ""));
        if (MiPushClient.shouldUseMIUIPush(r13) == true) goto L5;
    L6:
        r1.put("com.xiaomi.push.service.XMJobService", new b("com.xiaomi.push.service.XMJobService", true, false, "android.permission.BIND_JOB_SERVICE"));
        r1.put("com.xiaomi.push.service.XMPushService", new b("com.xiaomi.push.service.XMPushService", true, false, ""));
    L8:
        if (MiPushClient.getOpenFCMPush(r13) == false) goto L11;
        r1.put("com.xiaomi.assemble.control.MiFireBaseInstanceIdService", new b("com.xiaomi.assemble.control.MiFireBaseInstanceIdService", true, false, ""));
        r1.put("com.xiaomi.assemble.control.MiFirebaseMessagingService", new b("com.xiaomi.assemble.control.MiFirebaseMessagingService", true, false, ""));
    L11:
        if (MiPushClient.getOpenOPPOPush(r13) == false) goto L13;
        r1.put("com.xiaomi.assemble.control.COSPushMessageService", new b("com.xiaomi.assemble.control.COSPushMessageService", true, true, "com.coloros.mcs.permission.SEND_MCS_MESSAGE"));
    L13:
        ServiceInfo[] r15 = r14.services;
        if (r15 == null) goto L41;
        int r2 = r15.length;
        int r6 = 0;
    L16:
        if (r6 >= r2) goto L41;
        ServiceInfo r8 = r15[r6];
        if (TextUtils.isEmpty(r8.name) == true) goto L39;
        if (r1.containsKey(r8.name) == false) goto L39;
        b r9 = (b) r1.remove(r8.name);
        boolean r10 = r9.f68a;
        boolean r11 = r9.f69b;
        String r12 = r9.b;
        if (r10 != r8.enabled) goto L38;
        if (r11 != r8.exported) goto L36;
        if (TextUtils.isEmpty(r12) == false) goto L28;
    L32:
        r0.put(r8.name, r8.processName);
        if (r1.isEmpty() == false) goto L39;
    L28:
        if (TextUtils.equals(r12, r8.permission) == true) goto L32;
        throw new a(String.format("<service android:name=\"%1$s\" .../> in AndroidManifest had the wrong permission attribute, which should be android:permission=\"%2$s\".", new Object[]{r8.name, r12}));
    L36:
        throw new a(String.format("<service android:name=\"%1$s\" .../> in AndroidManifest had the wrong exported attribute, which should be android:exported=%2$b.", new Object[]{r8.name, Boolean.valueOf(r11)}));
    L38:
        throw new a(String.format("<service android:name=\"%1$s\" .../> in AndroidManifest had the wrong enabled attribute, which should be android:enabled=%2$b.", new Object[]{r8.name, Boolean.valueOf(r10)}));
    L39:
        r6 = r6 + 1;
    L41:
        if (r1.isEmpty() == false) goto L57;
        if (TextUtils.equals((CharSequence) r0.get(PushMessageHandler.class.getCanonicalName()), (CharSequence) r0.get(MessageHandleService.class.getCanonicalName())) == false) goto L55;
        if (r0.containsKey("com.xiaomi.push.service.XMJobService") == true) goto L47;
        return;
    L47:
        if (r0.containsKey("com.xiaomi.push.service.XMPushService") == true) goto L49;
        return;
    L49:
        if (TextUtils.equals((CharSequence) r0.get("com.xiaomi.push.service.XMJobService"), (CharSequence) r0.get("com.xiaomi.push.service.XMPushService")) == false) goto L52;
        return;
    L52:
        throw new a(String.format("\"%1$s\" and \"%2$s\" must be running in the same process.", new Object[]{"com.xiaomi.push.service.XMJobService", "com.xiaomi.push.service.XMPushService"}));
    L55:
        throw new a(String.format("\"%1$s\" and \"%2$s\" must be running in the same process.", new Object[]{PushMessageHandler.class.getCanonicalName(), MessageHandleService.class.getCanonicalName()}));
    L57:
        throw new a(String.format("<service android:name=\"%1$s\" .../> is missing or disabled in AndroidManifest.", new Object[]{r1.keySet().iterator().next()}));
    L5:
        if (a(r14, new String[]{"com.xiaomi.push.service.XMJobService", "com.xiaomi.push.service.XMPushService"}) == false) goto L8;
        goto L6
    }
}
