package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import android.text.TextUtils;
import com.xiaomi.push.bg;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class PushMessageHandler extends BaseService {
    private static List<MiPushClient.ICallbackResult> a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ThreadPoolExecutor f32a;
    private static List<MiPushClient.MiPushClientCallback> b;

    interface a extends Serializable {
    }

    static {
        a = new ArrayList();
        b = new ArrayList();
        f32a = new com.yy.base.taskexecutor.hook.g(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue(), "\u200bcom.xiaomi.mipush.sdk.PushMessageHandler", "com.xiaomi.mipush.sdk.PushMessageHandler#<clinit>");
    }

    public PushMessageHandler() {
    }

    protected static void a() {
        List<MiPushClient.MiPushClientCallback> r0 = b;
        monitor-enter(r0);
        b.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void a(long r3, String r5, String r6) {
        List<MiPushClient.MiPushClientCallback> r0 = b;
        monitor-enter(r0);
        Iterator<MiPushClient.MiPushClientCallback> r1 = b.iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().onInitializeResult(r3, r5, r6);     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public static void a(Context r3) {
        Intent r0 = new Intent();
        r0.setComponent(new ComponentName(r3, PushMessageHandler.class));
        r3.startService(r0);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a(e.getMessage());
    }

    public static void a(Context r2, Intent r3) {
        com.xiaomi.channel.commonutils.logger.b.c("addjob PushMessageHandler " + r3);
        if (r3 == null) goto L6;
        c(r2, r3);
        a(r2);
        return;
    }

    private static void a(Context r1, Intent r2, ResolveInfo r3, boolean r4) {
        MessageHandleService.a r0 = new MessageHandleService.a(r2, (PushMessageReceiver) com.xiaomi.channel.commonutils.android.j.a(r1, r3.activityInfo.name).newInstance());     // Catch: Throwable -> L8
        if (r4 == false) goto L5;
        MessageHandleService.a(r1.getApplicationContext(), r0);     // Catch: Throwable -> L8
    L6:
        MessageHandleService.a(r1, new Intent(r1.getApplicationContext(), MessageHandleService.class));     // Catch: Throwable -> L8
        return;
    L5:
        MessageHandleService.addJob(r1.getApplicationContext(), r0);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(th);
    }

    protected static void a(Context r5, MiPushCommandMessage r6) {
        List<MiPushClient.ICallbackResult> r7 = a;
        monitor-enter(r7);
        Iterator<MiPushClient.ICallbackResult> r0 = a.iterator();     // Catch: Throwable -> L19
    L6:
        if (r0.hasNext() == false) goto L17;
        MiPushClient.ICallbackResult r1 = r0.next();     // Catch: Throwable -> L19
        if ((r1 instanceof MiPushClient.UPSRegisterCallBack) == false) goto L6;
        MiPushClient.TokenResult r2 = new MiPushClient.TokenResult();     // Catch: Throwable -> L19
        if (r6 != null) goto L12;
    L16:
        r1.onResult(r2);     // Catch: Throwable -> L19
        goto L6
    L12:
        if (r6.getCommandArguments() == null) goto L16;
        if (r6.getCommandArguments().size() <= 0) goto L16;
        r2.setResultCode(r6.getResultCode());     // Catch: Throwable -> L19
        r2.setToken(r6.getCommandArguments().get(0));     // Catch: Throwable -> L19
        goto L16
    L17:
        monitor-exit(r7);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    }

    public static void a(Context r6, MiPushMessage r7) {
        List<MiPushClient.MiPushClientCallback> r8 = b;
        monitor-enter(r8);
        Iterator<MiPushClient.MiPushClientCallback> r0 = b.iterator();     // Catch: Throwable -> L12
    L6:
        if (r0.hasNext() == false) goto L10;
        MiPushClient.MiPushClientCallback r1 = r0.next();     // Catch: Throwable -> L12
        if (a(r7.getCategory(), r1.getCategory()) == false) goto L6;
        r1.onReceiveMessage(r7.getContent(), r7.getAlias(), r7.getTopic(), r7.isNotified());     // Catch: Throwable -> L12
        r1.onReceiveMessage(r7);     // Catch: Throwable -> L12
        goto L6
    L10:
        monitor-exit(r8);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public static void a(Context r10, a r11) {
        if ((r11 instanceof MiPushMessage) == false) goto L6;
        a(r10, (MiPushMessage) r11);
        return;
    L6:
        if ((r11 instanceof MiPushCommandMessage) == false) goto L41;
        MiPushCommandMessage r12 = (MiPushCommandMessage) r11;
        String r2 = r12.getCommand();
        String r3 = null;
        if (bg.a.f190a.equals(r2) == false) goto L16;
        List<String> r13 = r12.getCommandArguments();
        if (r13 != null) goto L12;
    L14:
        a(r12.getResultCode(), r12.getReason(), r3);
        return;
    L12:
        if (r13.isEmpty() == true) goto L14;
        r3 = r13.get(0);
        goto L14
    L16:
        if (bg.c.f190a.equals(r2) == false) goto L18;
    L38:
        a(r10, r12.getCategory(), r2, r12.getResultCode(), r12.getReason(), r12.getCommandArguments());
        return;
    L18:
        if (bg.d.f190a.equals(r2) == true) goto L38;
        if (bg.i.f190a.equals(r2) == true) goto L38;
        if (bg.g.f190a.equals(r2) == false) goto L31;
        List<String> r0 = r12.getCommandArguments();
        if (r0 != null) goto L27;
    L29:
        String r5 = r12.getCategory();
        long r6 = r12.getResultCode();
        String r8 = r12.getReason();
        a(r10, r5, r6, r8, r3);
        return;
    L27:
        if (r0.isEmpty() == true) goto L29;
        r3 = r0.get(0);
        goto L29
    L31:
        if (bg.h.f190a.equals(r2) == false) goto L44;
        List<String> r1 = r12.getCommandArguments();
        if (r1 != null) goto L35;
    L37:
        String r7 = r12.getCategory();
        long r9 = r12.getResultCode();
        String r14 = r12.getReason();
        b(r10, r7, r9, r14, r3);
        return;
    L35:
        if (r1.isEmpty() == true) goto L37;
        r3 = r1.get(0);
        goto L37
    L44:
        return;
    }

    protected static void a(Context r3, String r4, long r5, String r7, String r8) {
        List<MiPushClient.MiPushClientCallback> r6 = b;
        monitor-enter(r6);
        Iterator<MiPushClient.MiPushClientCallback> r0 = b.iterator();     // Catch: Throwable -> L12
    L6:
        if (r0.hasNext() == false) goto L10;
        MiPushClient.MiPushClientCallback r1 = r0.next();     // Catch: Throwable -> L12
        if (a(r4, r1.getCategory()) == false) goto L6;
        r1.onSubscribeResult(r5, r7, r8);     // Catch: Throwable -> L12
        goto L6
    L10:
        monitor-exit(r6);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    protected static void a(Context r8, String r9, String r10, long r11, String r13, List<String> r14) {
        List<MiPushClient.MiPushClientCallback> r12 = b;
        monitor-enter(r12);
        Iterator<MiPushClient.MiPushClientCallback> r0 = b.iterator();     // Catch: Throwable -> L12
    L6:
        if (r0.hasNext() == false) goto L10;
        MiPushClient.MiPushClientCallback r2 = r0.next();     // Catch: Throwable -> L12
        if (a(r9, r2.getCategory()) == false) goto L6;
        r2.onCommandResult(r10, r11, r13, r14);     // Catch: Throwable -> L12
        goto L6
    L10:
        monitor-exit(r12);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    protected static void a(MiPushClient.ICallbackResult r2) {
        List<MiPushClient.ICallbackResult> r0 = a;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (a.contains(r2) == true) goto L7;
        a.add(r2);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    protected static void a(MiPushClient.MiPushClientCallback r2) {
        List<MiPushClient.MiPushClientCallback> r0 = b;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (b.contains(r2) == true) goto L7;
        b.add(r2);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    protected static boolean a(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        if (TextUtils.isEmpty(r2) == false) goto L7;
    L8:
        return true;
    L7:
        if (TextUtils.equals(r1, r2) == true) goto L8;
        return false;
    }

    protected static void b() {
        List<MiPushClient.ICallbackResult> r0 = a;
        monitor-enter(r0);
        a.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void b(Context r2) {
        Intent r0 = new Intent();     // Catch: Exception -> L4
        r0.setPackage(r2.getPackageName());     // Catch: Exception -> L4
        r0.setAction("action_clicked_activity_finish");     // Catch: Exception -> L4
        r2.sendBroadcast(r0, b.a(r2));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("callback sync error" + e);
    }

    protected static void b(Context r6, Intent r7) {
        boolean r0 = false;
        r0 = r7.getBooleanExtra("is_clicked_activity_call", false);     // Catch: Throwable -> L5
    L55:
    L46:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(th);     // Catch: Throwable -> L51
        if (r0 == false) goto L71;
    L49:
        b(r6);
        return;
    L71:
        return;
    L51:
        th = move-exception;
        if (r0 == false) goto L54;
        b(r6);
    L54:
        throw th;
    L8:
        if ("com.xiaomi.mipush.SEND_TINYDATA".equals(r7.getAction()) == false) goto L11;
    L44:
        if (r0 == true) goto L49;
        return;
    L11:
        if (1 != PushMessageHelper.getPushMode(r6)) goto L22;
        if (m193b() == false) goto L18;
        com.xiaomi.channel.commonutils.logger.b.d("receive a message before application calling initialize");     // Catch: Throwable -> L46
        if (r0 == false) goto L69;
        b(r6);
        return;
    L69:
        return;
    L18:
        a r8 = ae.a(r6).a(r7);     // Catch: Throwable -> L46
        if (r8 == null) goto L44;
        a(r6, r8);     // Catch: Throwable -> L46
        goto L44
    L22:
        if ("com.xiaomi.mipush.sdk.SYNC_LOG".equals(r7.getAction()) == true) goto L44;
        Intent r1 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");     // Catch: Throwable -> L46
        r1.setPackage(r6.getPackageName());     // Catch: Throwable -> L46
        r1.putExtras(r7);     // Catch: Throwable -> L46
        List<ResolveInfo> r9 = r6.getPackageManager().queryBroadcastReceivers(r1, 32);     // Catch: Exception -> L42 Throwable -> L46
        ResolveInfo r2 = null;
        if (r9 == null) goto L38;
        Iterator<ResolveInfo> r10 = r9.iterator();     // Catch: Exception -> L42 Throwable -> L46
    L30:
        if (r10.hasNext() == false) goto L38;
        ResolveInfo r3 = r10.next();     // Catch: Exception -> L42 Throwable -> L46
        ActivityInfo r4 = r3.activityInfo;     // Catch: Exception -> L42 Throwable -> L46
        if (r4 == null) goto L30;
        if (r4.packageName.equals(r6.getPackageName()) == false) goto L30;
        if (PushMessageReceiver.class.isAssignableFrom(com.xiaomi.channel.commonutils.android.j.a(r6, r3.activityInfo.name)) == false) goto L30;
        r2 = r3;
    L38:
        if (r2 == null) goto L40;
        a(r6, r1, r2, r0);     // Catch: Exception -> L42 Throwable -> L46
        goto L44
    L40:
        com.xiaomi.channel.commonutils.logger.b.d("cannot find the receiver to handler this message, check your manifest");     // Catch: Exception -> L42 Throwable -> L46
    L42:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L46
    L5:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("intent unparcel error:" + th);
        goto L55
    }

    protected static void b(Context r3, String r4, long r5, String r7, String r8) {
        List<MiPushClient.MiPushClientCallback> r6 = b;
        monitor-enter(r6);
        Iterator<MiPushClient.MiPushClientCallback> r0 = b.iterator();     // Catch: Throwable -> L12
    L6:
        if (r0.hasNext() == false) goto L10;
        MiPushClient.MiPushClientCallback r1 = r0.next();     // Catch: Throwable -> L12
        if (a(r4, r1.getCategory()) == false) goto L6;
        r1.onUnsubscribeResult(r5, r7, r8);     // Catch: Throwable -> L12
        goto L6
    L10:
        monitor-exit(r6);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m193b() {
        return b.isEmpty();
    }

    private static void c(Context r2, Intent r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (f32a.isShutdown() == true) goto L8;
        f32a.execute(new ad(r2, r3));
        return;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected boolean mo194a() {
        ThreadPoolExecutor r0 = f32a;
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (r0.getQueue() == null) goto L9;
        if (f32a.getQueue().size() <= 0) goto L9;
        return true;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public IBinder onBind(Intent r1) {
        return null;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public void onStart(Intent r1, int r2) {
        super.onStart(r1, r2);
        c(getApplicationContext(), r1);
    }
}
