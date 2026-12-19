package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.push.bg;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class MessageHandleService extends BaseService {
    private static ConcurrentLinkedQueue<a> a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ExecutorService f29a;

    public static class a {
        private Intent a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private PushMessageReceiver f30a;

        public a(Intent r1, PushMessageReceiver r2) {
            this.f30a = r2;
            this.a = r1;
        }

        public Intent a() {
            return this.a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public PushMessageReceiver m192a() {
            return this.f30a;
        }
    }

    static {
        a = new ConcurrentLinkedQueue();
        f29a = new com.yy.base.taskexecutor.hook.g(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue(), "\u200bcom.xiaomi.mipush.sdk.MessageHandleService", "com.xiaomi.mipush.sdk.MessageHandleService#<clinit>");
    }

    public MessageHandleService() {
    }

    static /* synthetic */ void a(Context r0) {
        c(r0);
    }

    protected static void a(Context r0, Intent r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        b(r0);
    }

    static void a(Context r9, a r10) {
        if (r10 != null) goto L47;
        return;
    L47:
        PushMessageReceiver r0 = r10.m192a();     // Catch: RuntimeException -> L44
        Intent r11 = r10.a();     // Catch: RuntimeException -> L44
        int r1 = r11.getIntExtra(RemoteMessageConst.MSGTYPE, 1);     // Catch: RuntimeException -> L44
        if (r1 != 1) goto L8;
        PushMessageHandler.a r2 = ae.a(r9).a(r11);     // Catch: RuntimeException -> L44
        r11.getIntExtra("eventMessageType", -1);     // Catch: RuntimeException -> L44
        if (r2 != null) goto L25;
        return;
    L25:
        if ((r2 instanceof MiPushMessage) == false) goto L37;
        MiPushMessage r3 = (MiPushMessage) r2;     // Catch: RuntimeException -> L44
        if (r3.isArrivedMessage() == true) goto L30;
        r0.onReceiveMessage(r9, r3);     // Catch: RuntimeException -> L44
    L30:
        if (r3.getPassThrough() != 1) goto L33;
        com.xiaomi.channel.commonutils.logger.b.e("begin execute onReceivePassThroughMessage from " + r3.getMessageId());     // Catch: RuntimeException -> L44
        r0.onReceivePassThroughMessage(r9, r3);     // Catch: RuntimeException -> L44
        return;
    L33:
        if (r3.isNotified() == false) goto L35;
        com.xiaomi.channel.commonutils.logger.b.e("begin execute onNotificationMessageClicked from\u3000" + r3.getMessageId());     // Catch: RuntimeException -> L44
        r0.onNotificationMessageClicked(r9, r3);     // Catch: RuntimeException -> L44
        return;
    L35:
        com.xiaomi.channel.commonutils.logger.b.e("begin execute onNotificationMessageArrived from " + r3.getMessageId());     // Catch: RuntimeException -> L44
        r0.onNotificationMessageArrived(r9, r3);     // Catch: RuntimeException -> L44
        return;
    L37:
        if ((r2 instanceof MiPushCommandMessage) == false) goto L58;
        MiPushCommandMessage r4 = (MiPushCommandMessage) r2;     // Catch: RuntimeException -> L44
        com.xiaomi.channel.commonutils.logger.b.e("begin execute onCommandResult, command=" + r4.getCommand() + ", resultCode=" + r4.getResultCode() + ", reason=" + r4.getReason());     // Catch: RuntimeException -> L44
        r0.onCommandResult(r9, r4);     // Catch: RuntimeException -> L44
        if (TextUtils.equals(r4.getCommand(), bg.a.f190a) == false) goto L59;
        r0.onReceiveRegisterResult(r9, r4);     // Catch: RuntimeException -> L44
        PushMessageHandler.a(r9, r4);     // Catch: RuntimeException -> L44
        if (r4.getResultCode() != 0) goto L60;
    L21:
        g.b(r9);     // Catch: RuntimeException -> L44
        return;
    L60:
        return;
    L59:
        return;
    L58:
        return;
    L8:
        if (r1 != 3) goto L10;
        MiPushCommandMessage r12 = (MiPushCommandMessage) r11.getSerializableExtra("key_command");     // Catch: RuntimeException -> L44
        com.xiaomi.channel.commonutils.logger.b.e("(Local) begin execute onCommandResult, command=" + r12.getCommand() + ", resultCode=" + r12.getResultCode() + ", reason=" + r12.getReason());     // Catch: RuntimeException -> L44
        r0.onCommandResult(r9, r12);     // Catch: RuntimeException -> L44
        if (TextUtils.equals(r12.getCommand(), bg.a.f190a) == false) goto L51;
        r0.onReceiveRegisterResult(r9, r12);     // Catch: RuntimeException -> L44
        PushMessageHandler.a(r9, r12);     // Catch: RuntimeException -> L44
        if (r12.getResultCode() == 0) goto L21;
        return;
    L51:
        return;
    L10:
        if (r1 == 5) goto L13;
        return;
    L13:
        if ("error_lack_of_permission".equals(r11.getStringExtra("error_type")) == false) goto L48;
        String[] r13 = r11.getStringArrayExtra("error_message");     // Catch: RuntimeException -> L44
        if (r13 == null) goto L49;
        com.xiaomi.channel.commonutils.logger.b.e("begin execute onRequirePermissions, lack of necessary permissions");     // Catch: RuntimeException -> L44
        r0.onRequirePermissions(r9, r13);     // Catch: RuntimeException -> L44
        return;
    L49:
        return;
    L48:
        return;
    L44:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
    }

    public static void addJob(Context r1, a r2) {
        if (r2 == null) goto L5;
        a.add(r2);
        b(r1);
        startService(r1);
        return;
    }

    private static void b(Context r2) {
        if (f29a.isShutdown() == true) goto L6;
        f29a.execute(new t(r2));
        return;
    }

    private static void c(Context r1) {
        a(r1, a.poll());     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
    }

    public static void startService(Context r3) {
        Intent r0 = new Intent();
        r0.setComponent(new ComponentName(r3, MessageHandleService.class));
        com.xiaomi.push.o.a(r3).a(new s(r3, r0));
    }

    @Override // com.xiaomi.mipush.sdk.BaseService
    /* JADX INFO: renamed from: a */
    protected boolean mo194a() {
        ConcurrentLinkedQueue<a> r0 = a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.size() <= 0) goto L7;
        return true;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public IBinder onBind(Intent r1) {
        return null;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public void onStart(Intent r1, int r2) {
        super.onStart(r1, r2);
    }
}
