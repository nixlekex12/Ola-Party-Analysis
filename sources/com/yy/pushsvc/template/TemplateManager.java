package com.yy.pushsvc.template;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.media.RingtoneManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.browser.trusted.c;
import androidx.core.app.NotificationCompat;
import androidx.core.app.u0;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.pushsvc.IAcquireAppState;
import com.yy.pushsvc.NotificationCounter;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.grouping.GroupingEntity;
import com.yy.pushsvc.grouping.GroupingManager;
import com.yy.pushsvc.receiver.YYPushMsgDispatcher;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.template.jumps.NotificationCancleReceiver;
import com.yy.pushsvc.undisturb.UndisturbManager;
import com.yy.pushsvc.util.NotificationUtil;
import com.yy.pushsvc.util.PendingIntentUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class TemplateManager {
    private static volatile TemplateManager instance;
    private TemplateConfig config;
    private Context context;
    private Handler mainHandler;

    private TemplateManager() {
        this.config = new TemplateConfig();
        this.mainHandler = new Handler(Looper.getMainLooper());
        YYPushMsgDispatcher.getInstance().addFirst(new TemplateIntercept());
    }

    static /* synthetic */ void access$000(TemplateManager r0, Context r1, String r2, JSONObject r3, String r4, int r5, boolean r6, long r7, int r9, String r10) {
        r0.sendBroadCast(r1, r2, r3, r4, r5, r6, r7, r9, r10);
    }

    static /* synthetic */ Handler access$100(TemplateManager r0) {
        return r0.mainHandler;
    }

    static /* synthetic */ void access$200(TemplateManager r0, Context r1, JSONObject r2, int r3, long r4, int r6, String r7) {
        r0.sendDefaultBroadCast(r1, r2, r3, r4, r6, r7);
    }

    private PendingIntent getCancleIntent(Context r3, long r4) {
        Intent r0 = new Intent(r3, NotificationCancleReceiver.class);
        r0.putExtra(RemoteMessageConst.MSGID, r4);
        return PendingIntentUtil.getBroadcast(r3, NotificationUtil.createNotificationId(r4), r0, 134217728);
    }

    public static TemplateManager getInstance() {
        if (instance != null) goto L15;
        monitor-enter(TemplateManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new TemplateManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(TemplateManager.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    private boolean getOnGoing(JSONObject r5) {
        boolean r0 = false;
        int r6 = r5.optJSONObject("pushsdk").optInt("clear", 1);     // Catch: Throwable -> L13
        IAcquireAppState r1 = YYPush.getInstance().getAcquireAppState();     // Catch: Throwable -> L13
        if (r1 == null) goto L11;
        if (r1.isOpenApp() == true) goto L11;
        if (r6 != 2) goto L11;
        r0 = true;
    L11:
        if (r6 != 3) goto L18;
        return true;
    L18:
        return r0;
    L13:
        th = move-exception;
        PushLog.inst().log("TemplateManager,noGoing , erro = " + th);
        return false;
    }

    private boolean getSuspend(JSONObject r6) {
        boolean r0 = true;
    L17:
        th = move-exception;
        PushLog.inst().log("TemplateManager,suspend , erro = " + th);
    L19:
        return r0;
    L4:
        if (YYPush.getInstance().isSuspendStrategyEnable() == false) goto L15;
        boolean r2 = false;
        int r7 = r6.optJSONObject("pushsdk").optInt("show_type", 0);     // Catch: Throwable -> L17
        IAcquireAppState r1 = YYPush.getInstance().getAcquireAppState();     // Catch: Throwable -> L17
        if (r1 == null) goto L14;
        boolean r3 = r1.isTodayClick();     // Catch: Throwable -> L17
        if (r7 != 1) goto L13;
        if (r3 == false) goto L13;
        if (YYPush.getInstance().getIsForeground() == false) goto L13;
        r2 = r3;
        r0 = false;
    L13:
        r2 = r3;
    L14:
        PushLog.inst().log("TemplateManager,suspend = " + r0 + ",showType=" + r7 + ",isTodayClick=" + r2 + ",isForeground = " + YYPush.getInstance().getIsForeground());     // Catch: Throwable -> L17
    L15:
        PushLog.inst().log("TemplateManager,isSuspendStrategyEnable = " + YYPush.getInstance().isSuspendStrategyEnable());     // Catch: Throwable -> L17
        goto L19
    }

    private boolean getTopMask(JSONObject r5) {
        if (r5.optJSONObject("pushsdk").optInt("top", 0) != 1) goto L12;
        return true;
    L12:
        return false;
    L7:
        th = move-exception;
        PushLog.inst().log("TemplateManager,top , erro = " + th);
        return false;
    }

    private void reportTemplate(long r8, String r10, String r11, String r12, Context r13) {
        YYPushMsgDispatcher.getInstance().onPushSDKNotificationShow(r8, r10.getBytes(), r12, 1, r13);     // Catch: Throwable -> L4
        JSONObject r9 = new JSONObject();     // Catch: Throwable -> L4
        r9.put("pushid", r11);     // Catch: Throwable -> L4
        r9.put("channeltype", r12);     // Catch: Throwable -> L4
        PushReporter.getInstance().reportEvent(r13, "send_template_notification", r9.toString());     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        PushLog.inst().log("TemplateManager,reportTemplate" + th);
    }

    private void sendBroadCast(Context r26, String r27, JSONObject r28, String r29, int r30, boolean r31, long r32, int r34, String r35) {
        if (UndisturbManager.isUndisturb(r28) == false) goto L5;
        return;
    L5:
        int r2 = Build.VERSION.SDK_INT;
        if (Build.BRAND.equalsIgnoreCase("oppo") == true) goto L8;
    L11:
        YYPushCustomViewUtil r3 = new YYPushCustomViewUtil();
        if (r28 != null) goto L56;
        return;
    L56:
        r28.put("push_style", "efox");     // Catch: Throwable -> L53
        String r4 = r28.optString("title");     // Catch: Throwable -> L53
        String r5 = r28.optString("desc");     // Catch: Throwable -> L53
        boolean r6 = getTopMask(r28);     // Catch: Throwable -> L53
        boolean r15 = getOnGoing(r28);     // Catch: Throwable -> L53
        boolean r20 = getSuspend(r28);     // Catch: Throwable -> L53
        if (r6 == false) goto L17;
        int r10 = 2;
    L18:
        if (r20 == true) goto L20;
        int r12 = 0;
    L21:
        PushLog.inst().log("TemplateManager,isTopMark =" + r6 + ",noGoing = " + r15);     // Catch: Throwable -> L53
        int r7 = r12;
        r3.init(r28.optString("pushId"), r32, r35, r28, r26, false, r27, this.config.getImgFailCallback());     // Catch: Throwable -> L53
        ViewEntity r16 = r3.parsePushCustomContent();     // Catch: Throwable -> L53
        if (r16 != null) goto L25;
        sendDefaultBroadCast(r26, r28, r30, r32, r34, r35);     // Catch: Throwable -> L53
        return;
    L25:
        ViewEntity r14 = null;
        if (r31 == false) goto L29;
        r3.init(r28.optString("pushId"), r32, r35, r28, r26, true, r29, this.config.getImgFailCallback());     // Catch: Throwable -> L53
        r14 = r3.parsePushCustomContent();     // Catch: Throwable -> L53
    L29:
        NotificationCompat.d r11 = new NotificationCompat.d(r26, 0);     // Catch: Throwable -> L53
        r11.N(1);     // Catch: Throwable -> L53
        if (r14 == null) goto L34;
        r11.s(r14.mRemoteView);     // Catch: Throwable -> L53
        if (this.config.isLargeImgPriority() == false) goto L34;
        r11.u(r14.mRemoteView);     // Catch: Throwable -> L53
    L34:
        r11.l(true);     // Catch: Throwable -> L53
        r11.t(r16.mRemoteView).O(System.currentTimeMillis()).F(r7).E(r15).v(7).l(true).r(r4).q(r5).A(BitmapFactory.decodeResource(r26.getResources(), this.config.getLargeIconResourceId())).I(this.config.getSmallIconResourceId()).w(getCancleIntent(r26, r32));     // Catch: Throwable -> L53
        r11.J(RingtoneManager.getDefaultUri(2));     // Catch: Throwable -> L53
        String r8 = "channelIdHigh";
        if (r2 < 26) goto L42;
        NotificationManager r9 = (NotificationManager) r26.getSystemService(RemoteMessageConst.NOTIFICATION);     // Catch: Throwable -> L53
        String r13 = "channelNameHigh";
        int r17 = 4;
        if (r6 == false) goto L39;
        r8 = "channelIdMax";
        r13 = "channelNameMax";
        r17 = 5;
    L39:
        if (r20 == true) goto L41;
        r8 = "channelIdNormal";
        r13 = "channelNameNormal";
        r17 = 3;
    L41:
        c.a(r9, new NotificationChannel(r8, r13, r17));     // Catch: Throwable -> L53
        r11.n(r8);     // Catch: Throwable -> L53
    L42:
        GroupingEntity r18 = GroupingManager.getGroupEntity(r28);     // Catch: Throwable -> L53
        sendSummary(r26, r18, r8);     // Catch: Throwable -> L53
        setBuilderSummary(r18, r11, r30);     // Catch: Throwable -> L53
        r3.handlePushImages(r11.b(), r30);     // Catch: Throwable -> L53
        String r19 = r28.toString();     // Catch: Throwable -> L53
        if (r28.has("pushId") == false) goto L45;
        String r1 = r28.getString("pushId");     // Catch: Throwable -> L53
    L46:
        reportTemplate(r32, r19, r1, r35, r26);     // Catch: Throwable -> L53
        if (r18 != null) goto L49;
    L51:
        PushLog.inst().log("TemplateManagersendBroadCast//payload=" + r28.toString());     // Catch: Throwable -> L53
        return;
    L49:
        if (r18.isOperation == false) goto L51;
        NotificationCounter.getInstance().addNotificationCache(this.context, r30, r18.maxCount);     // Catch: Throwable -> L53
        goto L51
    L45:
        r1 = "";
        goto L46
    L20:
        r12 = r10;
        goto L21
    L17:
        r10 = 1;
    L53:
        th = move-exception;
        PushLog.inst().log("TemplateManager//sendBroadCast//erro=" + th);
        return;
    L8:
        if (r2 > 22) goto L11;
        sendDefaultBroadCast(r26, r28, r30, r32, r34, r35);
    }

    private void sendDefaultBroadCast(Context r18, JSONObject r19, int r20, long r21, int r23, String r24) {
    L35:
        th = move-exception;
        PushLog.inst().log("TemplateManager//sendDefaultBroadCast//erro= " + th);
        return;
    L4:
        if (UndisturbManager.isUndisturb(r19) == false) goto L6;
        return;
    L6:
        String r11 = r19.optString("title", "Hi ~");     // Catch: Throwable -> L35
        String r12 = r19.optString("desc", "You got one message");     // Catch: Throwable -> L35
        r19.put("push_style", "efox");     // Catch: Throwable -> L35
        boolean r13 = getTopMask(r19);     // Catch: Throwable -> L35
        boolean r14 = getOnGoing(r19);     // Catch: Throwable -> L35
        boolean r15 = getSuspend(r19);     // Catch: Throwable -> L35
        if (r13 == false) goto L9;
        int r2 = 2;
    L10:
        if (r15 == true) goto L12;
        int r6 = 0;
    L13:
        PushLog.inst().log("TemplateManager,isTopMark =" + r13 + ",noGoing = " + r14);     // Catch: Throwable -> L35
        NotificationCompat.d r4 = new NotificationCompat.d(r18, null);     // Catch: Throwable -> L35
        int r5 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L35
        r4.N(1);     // Catch: Throwable -> L35
        int r16 = r6;
        Intent r1 = getClassIntent(r19, r20, r21, r24);     // Catch: Throwable -> L35
        if (r1 != null) goto L16;
        return;
    L16:
        PendingIntent r3 = PendingIntentUtil.getActivity(r18, r20, r1, 134217728);     // Catch: Throwable -> L35
        r4.p(r3).O(System.currentTimeMillis()).F(r16).E(r14).r(r11).q(r12).v(7).A(BitmapFactory.decodeResource(r18.getResources(), this.config.getLargeIconResourceId())).I(this.config.getSmallIconResourceId()).w(getCancleIntent(r18, r21));     // Catch: Throwable -> L35
        u0 r7 = u0.d(r18);     // Catch: Throwable -> L35
        String r8 = "channelIdHigh";
        if (r5 < 26) goto L24;
        NotificationManager r9 = (NotificationManager) r18.getSystemService(RemoteMessageConst.NOTIFICATION);     // Catch: Throwable -> L35
        String r10 = "channelNameHigh";
        int r17 = 4;
        if (r13 == false) goto L21;
        r8 = "channelIdMax";
        r10 = "channelNameMax";
        r17 = 5;
    L21:
        if (r15 == true) goto L23;
        r8 = "channelIdNormal";
        r10 = "channelNameNormal";
        r17 = 3;
    L23:
        c.a(r9, new NotificationChannel(r8, r10, r17));     // Catch: Throwable -> L35
        r4.n(r8);     // Catch: Throwable -> L35
    L24:
        GroupingEntity r22 = GroupingManager.getGroupEntity(r19);     // Catch: Throwable -> L35
        sendSummary(r18, r22, r8);     // Catch: Throwable -> L35
        setBuilderSummary(r22, r4, r20);     // Catch: Throwable -> L35
        r7.f(r20, r4.b());     // Catch: Throwable -> L35
        String r25 = r19.toString();     // Catch: Throwable -> L35
        if (r19.has("pushId") == false) goto L27;
        String r26 = r19.getString("pushId");     // Catch: Throwable -> L35
    L28:
        reportTemplate(r21, r25, r26, r24, r18);     // Catch: Throwable -> L35
        if (r22 != null) goto L31;
    L33:
        PushLog.inst().log("TemplateManagersendDefaultBroadCast//payload=" + r19.toString());     // Catch: Throwable -> L35
        return;
    L31:
        if (r22.isOperation == false) goto L33;
        NotificationCounter.getInstance().addNotificationCache(this.context, r20, r22.maxCount);     // Catch: Throwable -> L35
        goto L33
    L27:
        r26 = "";
        goto L28
    L12:
        r6 = r2;
        goto L13
    L9:
        r2 = 1;
        goto L10
    }

    private void sendSummary(Context r4, GroupingEntity r5, String r6) {
        if (r5 == null) goto L17;
    L12:
        th = move-exception;
        PushLog.inst().log("TemplateManager,sendSummary:erro=" + th);
        return;
    L4:
        if (r5.isOperation == false) goto L6;
        return;
    L6:
        if (GroupingManager.hasGroupNotfication(r5.groupName) == true) goto L19;
        NotificationCompat.d r0 = new NotificationCompat.d(r4, null);     // Catch: Throwable -> L12
        r0.I(this.config.getSmallIconResourceId()).m("event").z(true).y(r5.groupName);     // Catch: Throwable -> L12
        if (Build.VERSION.SDK_INT < 26) goto L10;
        r0.n(r6);     // Catch: Throwable -> L12
    L10:
        u0.d(r4).f(r5.groupName.hashCode(), r0.b());     // Catch: Throwable -> L12
        return;
    L19:
        return;
    }

    private void setBuilderSummary(GroupingEntity r2, NotificationCompat.d r3, int r4) {
        if (r2 == null) goto L14;
    L9:
        th = move-exception;
        PushLog.inst().log("TemplateManager,setBuilderSummary:erro=" + th);
        return;
    L4:
        if (r2.isOperation == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r2.groupName) == true) goto L16;
        r3.z(false);     // Catch: Throwable -> L9
        r3.y(r2.groupName);     // Catch: Throwable -> L9
        GroupingManager.savePush(r2.groupName, r4 + "");     // Catch: Throwable -> L9
        return;
    L16:
        return;
    }

    public Intent getClassIntent(JSONObject r9, int r10, long r11, String r13) {
        JSONObject r0 = r9.optJSONObject("yycustompushdata");     // Catch: Throwable -> L12
        String r1 = "";
        if (r0 == null) goto L10;
        JSONObject r2 = r0.optJSONObject("skiplinkmap");     // Catch: Throwable -> L12
        if (r2 == null) goto L10;
        Iterator<String> r3 = r2.keys();     // Catch: Throwable -> L12
    L8:
        if (r3.hasNext() == false) goto L10;
        r1 = r2.getString(r3.next());     // Catch: Throwable -> L12
    L10:
        return ClickIntentUtil.createIntent(this.context, r9.toString(), r1, r9.optString("pushId"), r10, r11, r13);
    L12:
        th = move-exception;
        PushLog.inst().log("TemplateManager- getClassIntent: " + Log.getStackTraceString(th));
        return null;
    }

    public TemplateConfig getConfig() {
        return this.config;
    }

    public TemplateManager init(Context r3) {
        this.context = r3;
        if (TextUtils.isEmpty(this.config.getEfoxAppid()) == false) goto L5;
        String r0 = AppPushInfo.getPushEfoxAppId(r3);
        this.config.setEfoxAppid(r0);
    L5:
        PushNotModleUtil.getInstance(r3).initContext(r3).asyncInitModleJson();
        return this;
    }

    public void setConfig(TemplateConfig r1) {
        this.config = r1;
    }

    public boolean templateNotificationIntercept(Context r12, Intent r13) {
        byte[] r0 = r13.getByteArrayExtra("payload");
        long r8 = r13.getLongExtra("MsgID", 0);
        int r10 = r13.getIntExtra("pushType", 0);
        if (r13.hasExtra("ChannelType") == false) goto L5;
        String r14 = r13.getStringExtra("ChannelType");
    L6:
        String r6 = r14;
        String r7 = new String(r0, "UTF-8");     // Catch: Exception -> L9
    L12:
        return templateNotificationIntercept(r12, r6, r7, r8, r10);
    L9:
        e = move-exception;
        e.printStackTrace();
        r7 = null;
        goto L12
    L5:
        r14 = FirebaseMessaging.INSTANCE_ID_SCOPE;
        goto L6
    }

    public boolean templateNotificationIntercept(final Context r17, final String r18, String r19, final long r20, final int r22) {
        boolean r5 = this.config.isEnble();
        if (r5 == true) goto L6;
        return false;
    L6:
        if (this.config.getShowTemplateListener() == null) goto L8;
        r5 = this.config.getShowTemplateListener().canShowTemplate(r19);
    L8:
        if (r5 == true) goto L46;
        return false;
    L46:
        final int r8 = NotificationUtil.createNotificationId(r20);     // Catch: Exception -> L41
        PushLog.inst().log("TemplateManager.templateNotificationIntercept, payloadStr=" + r19);     // Catch: Exception -> L41
        if (TextUtils.isEmpty(r19) == true) goto L43;
        final JSONObject r7 = new JSONObject(r19);     // Catch: Exception -> L41
        if (r7.has("yycustompushtype") == false) goto L43;
        final int r4 = r7.getInt("yycustompushtype");     // Catch: Exception -> L41
        if (r7.has("yycustompushlargetype") == true) goto L17;
    L23:
        boolean r1 = false;
        final int r6 = 0;
    L25:
        if (r1 == false) goto L35;
        if (r4 <= 0) goto L34;
        final PushNotModleUtil r9 = PushNotModleUtil.getInstance(r17).initContext(r17);     // Catch: Exception -> L41
        String r10 = r9.getFromData(r4 + "");     // Catch: Exception -> L41
        String r11 = r9.getFromData(r6 + "");     // Catch: Exception -> L41
        PushLog.inst().log("TemplateManager.modleJson:" + r10 + "/largeModleJson=" + r11);     // Catch: Exception -> L41
        if (TextUtils.isEmpty(r10) == false) goto L30;
    L33:
        PushThreadPool.getPool().execute(new AnonymousClass1(this, r9, r4, r6, r17, r7, r8, r20, r22, r18));     // Catch: Exception -> L41
    L40:
        boolean r14 = true;
    L44:
        PushLog.inst().log("TemplateManager.onReceive intent contains payload templateNotification isIntercept :" + r14);
        return r14;
    L30:
        if (TextUtils.isEmpty(r11) == true) goto L33;
        sendBroadCast(r17, r10, r7, r11, r8, true, r20, r22, r18);     // Catch: Exception -> L41
    L34:
        sendDefaultBroadCast(r17, r7, r8, r20, r22, r18);     // Catch: Exception -> L41
        goto L40
    L35:
        if (r4 <= 0) goto L34;
        final PushNotModleUtil r12 = PushNotModleUtil.getInstance(r17).initContext(r17);     // Catch: Exception -> L41
        String r3 = r12.getFromData(r4 + "");     // Catch: Exception -> L41
        PushLog.inst().log("TemplateManager.modleJson:" + r3);     // Catch: Exception -> L41
        if (TextUtils.isEmpty(r3) == false) goto L39;
        PushThreadPool.getPool().execute(new AnonymousClass2(this, r12, r4, r17, r7, r8, r20, r22, r18));     // Catch: Exception -> L41
        goto L40
    L39:
        sendBroadCast(r17, r3, r7, null, r8, false, r20, r22, r18);     // Catch: Exception -> L41
        goto L40
    L17:
        if (r7.has("yycustompushlargedata") == false) goto L23;
        int r2 = r7.getInt("yycustompushlargetype");     // Catch: Exception -> L41
        JSONObject r13 = r7.getJSONObject("yycustompushlargedata");     // Catch: Exception -> L41
        if (r2 <= 0) goto L22;
        if (r13 == null) goto L22;
        r6 = r2;
        r1 = true;
    L22:
        r6 = r2;
        r1 = false;
    L43:
        r14 = false;
    L41:
        e = move-exception;
        e.printStackTrace();
        PushLog.inst().log("TemplateManager.templateNotificationIntercept() exception:" + e);
        goto L43
    }
}
