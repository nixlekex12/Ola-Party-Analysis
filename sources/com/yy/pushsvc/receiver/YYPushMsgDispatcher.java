package com.yy.pushsvc.receiver;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.yy.pushsvc.IMsgArriveCallback;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.template.TemplateManager;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YYPushMsgDispatcher {
    private static volatile YYPushMsgDispatcher instance;
    private volatile IMsgArriveCallback callback;
    private final ArrayList<IChainIntercept> list;
    private final Object lock;
    private final BlockingQueue<PushCallbackBundle> mPendingQueue;

    class AddTagIntercept implements IChainIntercept {
        final /* synthetic */ YYPushMsgDispatcher this$0;

        AddTagIntercept(YYPushMsgDispatcher r1) {
            this.this$0 = r1;
        }

        @Override // com.yy.pushsvc.receiver.YYPushMsgDispatcher.IChainIntercept
        public boolean intercept(Intent r4, Context r5) {
        L8:
            th = move-exception;
            PushLog.inst().log("YYPushMsgDispatcher,AddTagIntercept:err= " + th);
            return false;
        L4:
            if (r4.hasExtra("setTagRes") == false) goto L14;
            PushLog.inst().log("YYPushMsgDispatcher.onReceive intent contains set TAG res.");     // Catch: Throwable -> L8
            this.this$0.onSetTagRes(r4.getIntExtra("setTagRes", -1), r5);     // Catch: Throwable -> L8
            return true;
        L14:
            return false;
        }
    }

    class BindAccountIntercept implements IChainIntercept {
        final /* synthetic */ YYPushMsgDispatcher this$0;

        BindAccountIntercept(YYPushMsgDispatcher r1) {
            this.this$0 = r1;
        }

        @Override // com.yy.pushsvc.receiver.YYPushMsgDispatcher.IChainIntercept
        public boolean intercept(Intent r4, Context r5) {
        L8:
            th = move-exception;
            PushLog.inst().log("YYPushMsgDispatcher,BindAccountIntercept:err= " + th);
            return false;
        L4:
            if (r4.hasExtra("RegPushAppRes") == false) goto L14;
            PushLog.inst().log("YYPushMsgDispatcher.onReceive intent contains reg push app res.");     // Catch: Throwable -> L8
            this.this$0.onAppBindRes(r4.getIntExtra("RegPushAppRes", -1), r4.getStringExtra("account"), r5);     // Catch: Throwable -> L8
            return true;
        L14:
            return false;
        }
    }

    class DelTagIntercept implements IChainIntercept {
        final /* synthetic */ YYPushMsgDispatcher this$0;

        DelTagIntercept(YYPushMsgDispatcher r1) {
            this.this$0 = r1;
        }

        @Override // com.yy.pushsvc.receiver.YYPushMsgDispatcher.IChainIntercept
        public boolean intercept(Intent r4, Context r5) {
        L8:
            th = move-exception;
            PushLog.inst().log("YYPushMsgDispatcher,DelTagIntercept:err= " + th);
            return false;
        L4:
            if (r4.hasExtra("delTagRes") == false) goto L14;
            PushLog.inst().log("YYPushMsgDispatcher.onReceive intent contains del TAG res.");     // Catch: Throwable -> L8
            this.this$0.onDelTagRes(r4.getIntExtra("delTagRes", -1), r5);     // Catch: Throwable -> L8
            return true;
        L14:
            return false;
        }
    }

    public interface IChainIntercept {
        boolean intercept(Intent r1, Context r2);
    }

    class NotificationArrivedIntercept implements IChainIntercept {
        final /* synthetic */ YYPushMsgDispatcher this$0;

        NotificationArrivedIntercept(YYPushMsgDispatcher r1) {
            this.this$0 = r1;
        }

        @Override // com.yy.pushsvc.receiver.YYPushMsgDispatcher.IChainIntercept
        public boolean intercept(Intent r10, Context r11) {
            if (r10 == null) goto L15;
            String r0 = r10.getStringExtra("PushBroadcastType");     // Catch: Throwable -> L9
            if (r0 != null) goto L6;
            return false;
        L6:
            if (r0.equals("NotificationArrived") == false) goto L17;
            long r4 = r10.getLongExtra("MsgID", 0);     // Catch: Throwable -> L9
            r10.getLongExtra("PushID", 0);     // Catch: Throwable -> L9
            byte[] r6 = r10.getByteArrayExtra("NotificationPayload");     // Catch: Throwable -> L9
            String r7 = r10.getStringExtra("ChannelType");     // Catch: Throwable -> L9
            PushLog.inst().log("YYPushMsgDispatcher.onReceive notification is arrived=" + r4);     // Catch: Throwable -> L9
            this.this$0.onNotificationArrived(r4, r6, r7, r11);     // Catch: Throwable -> L9
            return false;
        L17:
            return false;
        L9:
            th = move-exception;
            PushLog.inst().log("YYPushMsgDispatcher,NotificationArrivedIntercept:err= " + th);
            return false;
        L15:
            return false;
        }
    }

    class NotificationClickIntercept implements IChainIntercept {
        final /* synthetic */ YYPushMsgDispatcher this$0;

        NotificationClickIntercept(YYPushMsgDispatcher r1) {
            this.this$0 = r1;
        }

        @Override // com.yy.pushsvc.receiver.YYPushMsgDispatcher.IChainIntercept
        public boolean intercept(Intent r10, Context r11) {
            if (r10 == null) goto L16;
            String r0 = r10.getStringExtra("PushBroadcastType");     // Catch: Throwable -> L10
            if (r0 != null) goto L6;
            return false;
        L6:
            if (r0.equals("NotificationClicked") == false) goto L18;
            long r4 = r10.getLongExtra("MsgID", 0);     // Catch: Throwable -> L10
            r10.getLongExtra("PushID", 0);     // Catch: Throwable -> L10
            byte[] r6 = r10.getByteArrayExtra("NotificationPayload");     // Catch: Throwable -> L10
            String r7 = r10.getStringExtra("ChannelType");     // Catch: Throwable -> L10
            PushLog.inst().log("YYPushMsgDispatcher.onReceive notification is clicked=" + r4);     // Catch: Throwable -> L10
            this.this$0.onNotificationClicked(r4, r6, r7, r11);     // Catch: Throwable -> L10
            return true;
        L18:
            return false;
        L10:
            th = move-exception;
            PushLog.inst().log("YYPushMsgDispatcher,NotificationClickIntercept:err= " + th);
            return false;
        L16:
            return false;
        }
    }

    class TokenIntercept implements IChainIntercept {
        final /* synthetic */ YYPushMsgDispatcher this$0;

        TokenIntercept(YYPushMsgDispatcher r1) {
            this.this$0 = r1;
        }

        @Override // com.yy.pushsvc.receiver.YYPushMsgDispatcher.IChainIntercept
        public boolean intercept(Intent r7, final Context r8) {
        L15:
            th = move-exception;
            PushLog.inst().log("YYPushMsgDispatcher,TokenIntercept:err= " + th);
        L17:
            return false;
        L4:
            if (r7.hasExtra("token_key_v1") == false) goto L17;
            byte[] r0 = r7.getByteArrayExtra("token_key_v1");     // Catch: Throwable -> L15
            final String r2 = new String(r0);     // Catch: Throwable -> L15
            final String r9 = r7.getStringExtra("RealTokenType");     // Catch: Throwable -> L15
            if (r9 != null) goto L9;
            PushLog.inst().log("YYPushMsgDispatcher.onReceive invalid token or push type or token type");     // Catch: Throwable -> L15
            return false;
        L9:
            PushThreadPool.getPool().execute(new AnonymousClass1(this, r9, r8, r2));     // Catch: Throwable -> L15
            PushLog.inst().log("YYPushMsgDispatcher.onReceive intent contains token, token=" + r2 + ", tokentype = " + r9);     // Catch: Throwable -> L15
            YYPushMsgDispatcher r3 = this.this$0;     // Catch: Throwable -> L15
            if (r9.equals("yypush") == true) goto L12;
            boolean r4 = true;
        L13:
            r3.onTokenReceived(r9, r0, r4, r8);     // Catch: Throwable -> L15
            return true;
        L12:
            r4 = false;
            goto L13
        }
    }

    class TransferIntercept implements IChainIntercept {
        final /* synthetic */ YYPushMsgDispatcher this$0;

        TransferIntercept(YYPushMsgDispatcher r1) {
            this.this$0 = r1;
        }

        @Override // com.yy.pushsvc.receiver.YYPushMsgDispatcher.IChainIntercept
        public boolean intercept(Intent r17, Context r18) {
        L18:
            th = move-exception;
            PushLog.inst().log("YYPushMsgDispatcher,TransferIntercept:err= " + th);
            return false;
        L4:
            if (r17.hasExtra("payload") == false) goto L24;
            PushLog.inst().log("YYPushMsgDispatcher.onReceive intent contens payload.");     // Catch: Throwable -> L18
            if (r17.hasExtra("MsgID") == true) goto L8;
            return false;
        L8:
            if (r17.hasExtra("MsgType") == true) goto L10;
            return false;
        L10:
            if (r17.getStringExtra("MsgType").equals("yypush") == false) goto L13;
            return false;
        L13:
            if (r17.hasExtra("MsgData") == false) goto L15;
            PushLog.inst().log("YYPushMsgDispatcher.onReceive intent contains payload, call onPushMessageReceived contain MsgData");     // Catch: Throwable -> L18
            this.this$0.onPushMessageReceived(r17.getLongExtra("MsgID", 0), r17.getByteArrayExtra("payload"), r17.getStringExtra("ChannelType"), r18, (Map) r17.getSerializableExtra("MsgData"));     // Catch: Throwable -> L18
            return true;
        L15:
            this.this$0.onPushMessageReceived(r17.getLongExtra("MsgID", 0), r17.getByteArrayExtra("payload"), r17.getStringExtra("ChannelType"), r18, null);     // Catch: Throwable -> L18
            PushLog.inst().log("YYPushMsgDispatcher.onReceive intent contains payload, call onPushMessageReceived MsgData is null");     // Catch: Throwable -> L18
            return true;
        L24:
            return false;
        }
    }

    class UnBindAccountIntercept implements IChainIntercept {
        final /* synthetic */ YYPushMsgDispatcher this$0;

        UnBindAccountIntercept(YYPushMsgDispatcher r1) {
            this.this$0 = r1;
        }

        @Override // com.yy.pushsvc.receiver.YYPushMsgDispatcher.IChainIntercept
        public boolean intercept(Intent r4, Context r5) {
        L8:
            th = move-exception;
            PushLog.inst().log("YYPushMsgDispatcher,UnBindAccountIntercept:err= " + th);
            return false;
        L4:
            if (r4.hasExtra("UnregPushAppRes") == false) goto L14;
            PushLog.inst().log("YYPushMsgDispatcher.onReceive intent contains unreg push app res.");     // Catch: Throwable -> L8
            this.this$0.onAppUnbindRes(r4.getIntExtra("UnregPushAppRes", -1), r4.getStringExtra("account"), r5);     // Catch: Throwable -> L8
            return true;
        L14:
            return false;
        }
    }

    class UnreadIntercept implements IChainIntercept {
        final /* synthetic */ YYPushMsgDispatcher this$0;

        UnreadIntercept(YYPushMsgDispatcher r1) {
            this.this$0 = r1;
        }

        @Override // com.yy.pushsvc.receiver.YYPushMsgDispatcher.IChainIntercept
        public boolean intercept(Intent r7, Context r8) {
            if (r7 != null) goto L17;
            return false;
        L17:
            if (r7.hasExtra("unreadMsgJson") == false) goto L19;
            PushLog.inst().log("YYPushMsgDispatcher.onReceive intent contains unreadMsgJson");     // Catch: Throwable -> L16
            if (r7.hasExtra("ChannelType") == false) goto L13;
            JSONArray r2 = new JSONArray(r7.getStringExtra("unreadMsgJson"));     // Catch: Throwable -> L16
            JSONArray r0 = YYPushMsgDispatcher.access$000(this.this$0, r8, r2, r7.getStringExtra("ChannelType"), r7.getIntExtra("pushType", 1));     // Catch: Throwable -> L16
            if (r0 == null) goto L13;
            if (r0.length() <= 0) goto L13;
            this.this$0.onPushUnreadMsgReceived(r8, r7.getStringExtra("ChannelType"), r0);     // Catch: Throwable -> L16
        L13:
            return true;
        L19:
            return false;
        L20:
            return false;
        }
    }

    private YYPushMsgDispatcher() {
        this.list = new ArrayList();
        this.lock = new Object();
        this.mPendingQueue = new LinkedBlockingQueue();
        PushThreadPool.getPool().execute(new AnonymousClass1(this));
    }

    public static /* synthetic */ void a(YYPushMsgDispatcher r0, IChainIntercept r1) {
        r0.lambda$addFirst$0(r1);
    }

    static /* synthetic */ JSONArray access$000(YYPushMsgDispatcher r0, Context r1, JSONArray r2, String r3, int r4) {
        return r0.handleUnreadTemplateNotification(r1, r2, r3, r4);
    }

    static /* synthetic */ Object access$100(YYPushMsgDispatcher r0) {
        return r0.lock;
    }

    static /* synthetic */ ArrayList access$200(YYPushMsgDispatcher r0) {
        return r0.list;
    }

    public static /* synthetic */ void b(YYPushMsgDispatcher r0, Context r1) {
        r0.lambda$handlePending$1(r1);
    }

    public static YYPushMsgDispatcher getInstance() {
        if (instance != null) goto L15;
        monitor-enter(YYPushMsgDispatcher.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new YYPushMsgDispatcher();     // Catch: Throwable -> L11
    L9:
        monitor-exit(YYPushMsgDispatcher.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    private void handlePending(final Context r3) {
        PushThreadPool.getPool().executeQueue(new f(this, r3));
    }

    private JSONArray handleUnreadTemplateNotification(Context r15, JSONArray r16, String r17, int r18) {
        JSONArray r1 = new JSONArray();
        int r2 = 0;
    L12:
        if (r2 >= r16.length()) goto L10;
        JSONObject r3 = (JSONObject) r16.get(r2);     // Catch: Throwable -> L11
        long r12 = r3.getLong("msgid");     // Catch: Throwable -> L11
        String r4 = r3.getString("payload");     // Catch: Throwable -> L11
        if (TemplateManager.getInstance().templateNotificationIntercept(r15, r17, r4, r12, r18) == true) goto L8;
        r1.put(r16.get(r2));     // Catch: Throwable -> L11
    L9:
        r2 = r2 + 1;
        goto L12
    L8:
        onPushSDKNotificationArrived(r12, r4.getBytes(), r17, r18, r15);     // Catch: Throwable -> L11
    L10:
        return r1;
    }

    private boolean isProbe(byte[] r3) {
        if (r3 != null) goto L13;
    L11:
        return true;
    L13:
        String r1 = new String(r3);     // Catch: Exception -> L12
        if (TextUtils.isEmpty(r1) == true) goto L11;
        if ("{}".equals(r1) == true) goto L11;
        return false;
    }

    private /* synthetic */ void lambda$addFirst$0(IChainIntercept r5) {
        Object r0 = this.lock;
        monitor-enter(r0);
        this.list.add(0, r5);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        PushLog.inst().i("YYPushMsgDispatcher", "add intercept: " + r5.getClass().getSimpleName());
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$handlePending$1(Context r11) {
    L50:
        PushCallbackBundle r1 = this.mPendingQueue.poll();     // Catch: Exception -> L45
        if (r1 == null) goto L72;
        String r2 = r1.action;     // Catch: Exception -> L45
        PushLog.inst().i("YYPushMsgDispatcher", "handle pending action: " + r2);     // Catch: Exception -> L45
        if (r2 == null) goto L50;
        byte r3 = -1;
        switch(r2.hashCode()) {
            case -1739820139: goto L29;
            case -1500572364: goto L26;
            case -1365921524: goto L23;
            case -535758567: goto L20;
            case -154394626: goto L17;
            case -119790933: goto L14;
            case 1578116607: goto L11;
            default: goto L31;
        };     // Catch: Exception -> L45
    L31:
        switch(r3) {
            case 0: goto L43;
            case 1: goto L48;
            case 2: goto L37;
            case 3: goto L36;
            case 4: goto L35;
            case 5: goto L34;
            case 6: goto L33;
            default: goto L50;
        };     // Catch: Exception -> L45
    L48:
        onPushUnreadMsgReceived(r11, r1.channel, new JSONArray(new String(r1.msgBody, StandardCharsets.UTF_8)));     // Catch: JSONException -> L41 Exception -> L45
    L41:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L45
        goto L50
    L33:
        onPushSDKNotificationReShow(r1.msgId, r1.msgBody, r1.channel, r11);     // Catch: Exception -> L45
        goto L50
    L34:
        onPushSDKNotificationShow(r1.msgId, r1.msgBody, r1.channel, r1.notificationType, r11);     // Catch: Exception -> L45
        goto L50
    L35:
        onPushSDKNotificationArrived(r1.msgId, r1.msgBody, r1.channel, r1.notificationType, r11);     // Catch: Exception -> L45
        goto L50
    L36:
        onNotificationClicked(r1.msgId, r1.msgBody, r1.channel, r11);     // Catch: Exception -> L45
        goto L50
    L37:
        onNotificationArrived(r1.msgId, r1.msgBody, r1.channel, r11);     // Catch: Exception -> L45
        goto L50
    L43:
        onPushMessageReceived(r1.msgId, r1.msgBody, r1.channel, r11, r1.extra);     // Catch: Exception -> L45
        goto L50
    L11:
        if (r2.equals("sdk_notification_reshow") == false) goto L31;
        r3 = 6;
        goto L31
    L14:
        if (r2.equals("message_receive") == false) goto L31;
        r3 = 0;
        goto L31
    L17:
        if (r2.equals("sdk_notification_arrived") == false) goto L31;
        r3 = 4;
        goto L31
    L20:
        if (r2.equals("notification_arrived") == false) goto L31;
        r3 = 2;
        goto L31
    L23:
        if (r2.equals("sdk_notification_show") == false) goto L31;
        r3 = 5;
        goto L31
    L26:
        if (r2.equals("notification_click") == false) goto L31;
        r3 = 3;
        goto L31
    L29:
        if (r2.equals("unread_msg_receive") == false) goto L31;
        r3 = 1;
        goto L31
    L72:
        return;
    L45:
        e = move-exception;
        PushLog.inst().e("YYPushMsgDispatcher", "handle pending fail", e);
    }

    public void addFirst(final IChainIntercept r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        PushThreadPool.getPool().execute(new g(this, r3));
    }

    public final void dispatch(Context r6, Intent r7) {
        PushLog r0 = PushLog.inst();     // Catch: Exception -> L25
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L25
        r1.append("YYPushMsgDispatcher.onReceive received broadcast, intent action=");     // Catch: Exception -> L25
        if (r7 != null) goto L5;
        String r2 = "null";
    L6:
        r1.append(r2);     // Catch: Exception -> L25
        r0.log(r1.toString());     // Catch: Exception -> L25
        if (r7 != null) goto L9;
    L11:
        Object r3 = this.lock;     // Catch: Exception -> L25
        monitor-enter(r3);     // Catch: Exception -> L25
        ArrayList r4 = new ArrayList(this.list);     // Catch: Throwable -> L22
        monitor-exit(r3);     // Catch: Throwable -> L22
        int r5 = r4.size();     // Catch: Exception -> L25
        int r8 = 0;
    L16:
        if (r8 >= r5) goto L33;
        IChainIntercept r9 = (IChainIntercept) r4.get(r8);     // Catch: Exception -> L25
        if (r9.intercept(r7, r6) == true) goto L19;
        r8 = r8 + 1;
        goto L16
    L19:
        PushLog.inst().log("YYPushMsgDispatcher.dispatch intercept: " + r9.getClass().getName());     // Catch: Exception -> L25
        return;
    L33:
        return;
    L22:
        th = move-exception;
        throw th;     // Catch: Exception -> L25
    L9:
        if (r7.hasExtra("serviceProcPullMainProc") == false) goto L11;
        return;
    L5:
        r2 = r7.getAction();     // Catch: Exception -> L25
    L25:
        e = move-exception;
        PushLog.inst().log("YYPushMsgDispatcher.onReceive exception:" + e);
    }

    public void init(Context r1, IMsgArriveCallback r2) {
        this.callback = r2;
        if (r2 == null) goto L9;
        if (r1 != null) goto L7;
        r1 = YYPush.getInstance().getContext();
    L7:
        handlePending(r1);
        return;
    }

    public void onAppBindRes(int r2, String r3, Context r4) {
        if (this.callback == null) goto L6;
        this.callback.onAppBindRes(r2, r3, r4);
        return;
    }

    public void onAppUnbindRes(int r2, String r3, Context r4) {
        if (this.callback == null) goto L6;
        this.callback.onAppUnbindRes(r2, r3, r4);
        return;
    }

    public void onDelTagRes(int r2, Context r3) {
        if (this.callback == null) goto L6;
        this.callback.onDelTagRes(r2, r3);
        return;
    }

    public void onNotificationArrived(long r9, byte[] r11, String r12, Context r13) {
        if (this.callback == null) goto L5;
        PushReporter.getInstance().statLifecycleCallback(r13, r9, true);
        this.callback.onNotificationArrived(r9, r11, r12, r13);
        PushReporter.getInstance().statLifecycleShow(r13, r9, true);
        return;
    L5:
        PushCallbackBundle r0 = new PushCallbackBundle("notification_arrived", r9);
        r0.msgBody = r11;
        r0.channel = r12;
        if (this.mPendingQueue.offer(r0) == true) goto L10;
        PushReporter.getInstance().statLifecycleCallback(r13, r9, false);
        return;
    }

    public void onNotificationClicked(long r8, byte[] r10, String r11, Context r12) {
        if (this.callback == null) goto L5;
        this.callback.onNotificationClicked(r8, r10, r11, r12);
        return;
    L5:
        PushCallbackBundle r13 = new PushCallbackBundle("notification_click", r8);
        r13.msgBody = r10;
        r13.channel = r11;
        if (this.mPendingQueue.offer(r13) == true) goto L10;
        PushLog.inst().log("YYPushMsgDispatcher onNotificationClick fail, callback is null");
        return;
    }

    public void onPushMessageReceived(long r10, byte[] r12, String r13, Context r14, Map<String, String> r15) {
        if (isProbe(r12) == false) goto L7;
        PushReporter.getInstance().statLifecycleProbe(r14, r10);
        return;
    L7:
        if (this.callback == null) goto L9;
        PushReporter.getInstance().statLifecycleCallback(r14, r10, true);
        this.callback.onPushMessageReceived(r10, r12, r13, r14, r15);
        return;
    L9:
        PushCallbackBundle r0 = new PushCallbackBundle("message_receive", r10);
        r0.msgBody = r12;
        r0.extra = r15;
        r0.channel = r13;
        if (this.mPendingQueue.offer(r0) == true) goto L14;
        PushReporter.getInstance().statLifecycleCallback(r14, r10, false);
        return;
    }

    public void onPushSDKNotificationArrived(long r8, byte[] r10, String r11, int r12, Context r13) {
        if (this.callback == null) goto L5;
        PushReporter.getInstance().statLifecycleCallback(r13, r8, true);
        this.callback.onPushSDKNotificationArrived(r8, r10, r11, r13);
        return;
    L5:
        PushCallbackBundle r0 = new PushCallbackBundle("sdk_notification_arrived", r8);
        r0.msgBody = r10;
        r0.channel = r11;
        r0.notificationType = r12;
        if (this.mPendingQueue.offer(r0) == true) goto L10;
        PushReporter.getInstance().statLifecycleCallback(r13, r8, false);
        return;
    }

    public void onPushSDKNotificationReShow(long r8, byte[] r10, String r11, Context r12) {
        if (this.callback == null) goto L5;
        this.callback.onPushSDKNotificationReShow(r8, r10, r11, r12);
        return;
    L5:
        PushCallbackBundle r13 = new PushCallbackBundle("sdk_notification_reshow", r8);
        r13.msgBody = r10;
        r13.channel = r11;
        if (this.mPendingQueue.offer(r13) == true) goto L10;
        PushLog.inst().i("YYPushMsgDispatcher", "onPushSDKNotificationReShow fail, callback is null");
        return;
    }

    public void onPushSDKNotificationShow(long r10, byte[] r12, String r13, int r14, Context r15) {
        if (this.callback == null) goto L5;
        PushReporter.getInstance().statLifecycleShow(r15, r10, false);
        this.callback.onPushSDKNotificationShow(r10, r12, r13, r14, r15);
        return;
    L5:
        PushCallbackBundle r16 = new PushCallbackBundle("sdk_notification_show", r10);
        r16.msgBody = r12;
        r16.channel = r13;
        r16.notificationType = r14;
        if (this.mPendingQueue.offer(r16) == true) goto L10;
        PushLog.inst().i("YYPushMsgDispatcher", "onPushSDKNotificationShow fail, callback is null");
        return;
    }

    public void onPushUnreadMsgReceived(Context r5, String r6, JSONArray r7) {
        if (this.callback == null) goto L16;
        PushReporter.getInstance().statLifecycleCallback(r5, r7, true);
        this.callback.onPushUnreadMsgReceived(r5, r6, r7);
        return;
    L16:
        PushCallbackBundle r0 = new PushCallbackBundle("unread_msg_receive", 0);     // Catch: Exception -> L13
        if (r7 != null) goto L8;
        byte[] r1 = null;
    L9:
        r0.msgBody = r1;     // Catch: Exception -> L13
        r0.channel = r6;     // Catch: Exception -> L13
        if (this.mPendingQueue.offer(r0) == true) goto L19;
        PushReporter.getInstance().statLifecycleCallback(r5, r7, false);     // Catch: Exception -> L13
        return;
    L19:
        return;
    L8:
        r1 = r7.toString().getBytes(StandardCharsets.UTF_8);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        PushLog.inst().e("YYPushMsgDispatcher", "onPushUnreadMsgReceived fail", e);
    }

    public void onSetTagRes(int r2, Context r3) {
        if (this.callback == null) goto L6;
        this.callback.onSetTagRes(r2, r3);
        return;
    }

    public void onTokenReceived(String r2, byte[] r3, boolean r4, Context r5) {
        if (this.callback == null) goto L6;
        this.callback.onTokenReceived(r2, r3, r4, r5);
        return;
    }
}
