package com.yy.pushsvc.repush;

import android.content.Context;
import android.content.Intent;
import com.yy.hiidostatis.defs.obj.Property;
import com.yy.pushsvc.receiver.ScreenChangeReceiver;
import com.yy.pushsvc.receiver.YYPushMsgDispatcher;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.util.NotificationUtil;
import com.yy.pushsvc.util.PushLog;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: loaded from: classes10.dex */
public class RepushManager implements ScreenChangeReceiver.OnScreenChangeListener {
    private static volatile RepushManager instance;
    private boolean isLock;
    private final Stack<RepushEntity> msgList;
    private long prevTime;

    private RepushManager() {
        this.msgList = new Stack();
    }

    public static RepushManager getInstance() {
        if (instance != null) goto L15;
        monitor-enter(RepushManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new RepushManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(RepushManager.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    private Long getStartTime() {
        Calendar r0 = Calendar.getInstance();
        r0.set(10, 0);     // Catch: Throwable -> L5
        r0.set(12, 0);     // Catch: Throwable -> L5
        r0.set(13, 0);     // Catch: Throwable -> L5
        r0.set(14, 0);     // Catch: Throwable -> L5
    L8:
        return Long.valueOf(r0.getTime().getTime());
    L5:
        th = move-exception;
        PushLog.inst().log("RepushManager,getStartTime.erro= " + th);
        goto L8
    }

    private void reportShow(Context r7, long r8, String r10, String r11, String r12) {
        YYPushMsgDispatcher.getInstance().onPushSDKNotificationReShow(r8, r10.getBytes(), r12, r7);
        Property r13 = new Property();
        r13.putString("msgid", String.valueOf(r8));
        r13.putString("pushid", String.valueOf(r11));
        PushReporter.getInstance().reportNotificationEventToHiido(r7, "REPORT_SEND_REPUSH", r12, r13);
    }

    public void addMsg(Intent r12) {
        PushLog.inst().log("RepushManager,addMsg()");     // Catch: Throwable -> L13
        if (this.isLock == false) goto L23;
        RepushEntity r0 = new RepushEntity(System.currentTimeMillis(), new String(r12.getByteArrayExtra("payload")), r12.getLongExtra("PushID", 0), r12.getLongExtra("MsgID", 0), r12);     // Catch: Throwable -> L13
        boolean r13 = false;
        Iterator<RepushEntity> r1 = this.msgList.iterator();     // Catch: Throwable -> L13
    L6:
        if (r1.hasNext() == false) goto L10;
        if (r1.next().msgId != r0.msgId) goto L6;
        r13 = true;
        goto L6
    L10:
        if (r13 == true) goto L24;
        this.msgList.add(r0);     // Catch: Throwable -> L13
        PushLog.inst().log("RepushManager,addMsg,success,msgId = " + r0.msgId);     // Catch: Throwable -> L13
        return;
    L24:
        return;
    L23:
        return;
    L13:
        th = move-exception;
        PushLog.inst().log("RepushManager,addMsg.erro= " + th);
    }

    public void init(Context r4) {
        this.prevTime = getStartTime().longValue();     // Catch: Throwable -> L8
        if (ScreenChangeReceiver.getInstance().isUnLock() == true) goto L5;
        boolean r5 = true;
    L6:
        this.isLock = r5;     // Catch: Throwable -> L8
        ScreenChangeReceiver.getInstance().registerListener(this);     // Catch: Throwable -> L8
        PushLog.inst().log("RepushManager:init,prevTime=" + this.prevTime + ",isLock=" + this.isLock);     // Catch: Throwable -> L8
        return;
    L5:
        r5 = false;
    L8:
        th = move-exception;
        PushLog.inst().log("RepushManager,init.erro= " + th);
    }

    @Override // com.yy.pushsvc.receiver.ScreenChangeReceiver.OnScreenChangeListener
    public void onScreenOff(Context r1) {
        this.isLock = true;
    }

    @Override // com.yy.pushsvc.receiver.ScreenChangeReceiver.OnScreenChangeListener
    public void onScreenOn(Context r1) {
    }

    @Override // com.yy.pushsvc.receiver.ScreenChangeReceiver.OnScreenChangeListener
    public void onUnlockScreen(Context r12) {
        this.isLock = false;     // Catch: Throwable -> L12
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L12
        PushLog.inst().log("RepushManager,minuteTime = " + (((r0 - this.prevTime) / 1000) / 60));     // Catch: Throwable -> L12
        if ((r0 - this.prevTime) > 3600000) goto L6;
        return;
    L6:
        if (this.msgList.size() <= 0) goto L10;
        RepushEntity r2 = this.msgList.pop();     // Catch: Throwable -> L12
        if (r2 == null) goto L10;
        NotificationUtil.cancelNotification(r12, NotificationUtil.createNotificationId(r2.msgId));     // Catch: Throwable -> L12
        reportShow(r12, r2.msgId, r2.payload, r2.pushId + "", "fcm");     // Catch: Throwable -> L12
        YYPushMsgDispatcher.getInstance().dispatch(r12, r2.intent);     // Catch: Throwable -> L12
        this.prevTime = r0;     // Catch: Throwable -> L12
    L10:
        removeAll();     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        PushLog.inst().log("RepushManager,onUnlockScreen.erro= " + th);
    }

    public void removeAll() {
        PushLog.inst().log("RepushManager,removeAll");     // Catch: Throwable -> L4
        this.msgList.clear();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        PushLog.inst().log("RepushManager,removeMsg.erro= " + th);
    }

    public void removeMsg(long r6) {
        PushLog.inst().log("RepushManager,removeMsg,msgId=" + r6);     // Catch: Throwable -> L9
        Iterator<RepushEntity> r0 = this.msgList.iterator();     // Catch: Throwable -> L9
    L4:
        if (r0.hasNext() == false) goto L17;
        RepushEntity r1 = r0.next();     // Catch: Throwable -> L9
        if (r1.msgId != r6) goto L4;
        this.msgList.remove(r1);     // Catch: Throwable -> L9
        return;
    L17:
        return;
    L9:
        th = move-exception;
        PushLog.inst().log("RepushManager,removeMsg.erro= " + th);
    }
}
