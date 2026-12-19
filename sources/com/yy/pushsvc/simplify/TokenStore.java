package com.yy.pushsvc.simplify;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.u0;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiidostatis.defs.obj.Property;
import com.yy.hiidostatis.inner.util.hdid.f;
import com.yy.pushsvc.receiver.YYPushMsgDispatcher;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.report.YYPushReportStatisticsHttp;
import com.yy.pushsvc.report.YYTokenBindHttp;
import com.yy.pushsvc.report.YYTokenUnBindHttp;
import com.yy.pushsvc.util.AppPackageUtil;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.StringUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public class TokenStore {
    private static final TokenStore mInstance = null;
    private volatile PushDBHelper.PushAccountInfo mBindInfo;
    private volatile PushDBHelper mDbHelper;
    private volatile String mFcmToken;
    private volatile byte[] mMacAddr;
    private volatile String mThirdPartyToken;
    private ConcurrentHashMap<String, String> mTokens;
    private volatile String mYYToken;

    static {
        mInstance = new TokenStore();
    }

    private TokenStore() {
        this.mBindInfo = new PushDBHelper.PushAccountInfo();
        this.mTokens = new ConcurrentHashMap();
        this.mYYToken = "";
        this.mThirdPartyToken = "";
        this.mFcmToken = "";
    }

    static /* synthetic */ PushDBHelper access$000(TokenStore r0) {
        return r0.mDbHelper;
    }

    static /* synthetic */ PushDBHelper access$002(TokenStore r0, PushDBHelper r1) {
        r0.mDbHelper = r1;
        return r1;
    }

    private int convertChannelType(String r6) {
        r6.hashCode();
        switch(r6.hashCode()) {
            case -1675632421: goto L22;
            case -715641286: goto L18;
            case 69424: goto L14;
            case 2432928: goto L10;
            case 2141820391: goto L6;
            default: goto L4;
        };
    L4:
        byte r7 = -1;
    L25:
        switch(r7) {
            case 0: goto L33;
            case 1: goto L32;
            case 2: goto L30;
            case 3: goto L28;
            case 4: goto L27;
            default: goto L26;
        };
    L26:
        return -1;
    L27:
        return 2;
    L28:
        return 32;
    L30:
        return TJ.FLAG_FORCESSE3;
    L32:
        return 0;
    L33:
        return 1;
    L6:
        if (r6.equals("HUAWEI") == false) goto L4;
        r7 = 4;
        goto L25
    L10:
        if (r6.equals("OPPO") == false) goto L4;
        r7 = 3;
        goto L25
    L14:
        if (r6.equals(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L4;
        r7 = 2;
        goto L25
    L18:
        if (r6.equals("yypush") == false) goto L4;
        r7 = 1;
        goto L25
    L22:
        if (r6.equals("Xiaomi") == false) goto L4;
        r7 = 0;
        goto L25
    }

    public static TokenStore getInstance() {
        return mInstance;
    }

    private long getLongFromJsonObject(JSONObject r3, String r4) {
        return r3.optLong(r4, 0);
    }

    private Map<String, String> getMapFromJsonObject(JSONObject r2, String r3) {
        if (r2.has(r3) == false) goto L12;
        return (Map) r2.get(r3);
    L6:
        e = move-exception;
        e.printStackTrace();
        return null;
    L12:
        return null;
    }

    private String getStringFromJsonObject(JSONObject r2, String r3) {
        return r2.optString(r3, "");
    }

    private void reportFetchOutlineUnreadMsgToHiido(Context r3, String r4, String r5) {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L6
        r0.put("pushid", r4);     // Catch: Throwable -> L6
        r0.put("msgid", r5);     // Catch: Throwable -> L6
        r0.put("msgfrom", "quic");     // Catch: Throwable -> L6
        PushReporter.getInstance().reportEvent(r3, "fetchOutlineMsgReceive", r0.toString());     // Catch: Throwable -> L6
        if (u0.d(r3.getApplicationContext()).a() == false) goto L11;
        PushReporter.getInstance().reportEvent(r3, "fetchOutlineMsgShow", r0.toString());     // Catch: Throwable -> L6
        return;
    L11:
        return;
    L6:
        th = move-exception;
        PushLog.inst().e("TokenStore", "report fetch outline unread message fail", th);
    }

    private void reportUnreadMsg(Context r18, String r19, String r20, long r21, long r23, String r25) {
        String r15 = r19;
        String r13 = r20;
        PushLog.inst().log("TokenStore.reportUnreadMsg from json msgid=" + r21 + ", channeltype = " + r15 + ", payload = " + r25 + ", pushid = " + r23 + ", from=" + r13);     // Catch: Exception -> L21
        saveRecvMsg(new PushDBHelper.PushRecvMsg(r21, String.valueOf(getBindAccount()), r19, this.mTokens.get(r15)));     // Catch: Exception -> L21
        if ("quic".equals(r13) == false) goto L6;
        reportFetchOutlineUnreadMsgToHiido(r18, String.valueOf(r23), String.valueOf(r21));     // Catch: Exception -> L21
    L8:
        if (convertChannelType(r15) != (-1)) goto L10;
        r13 = r13;
        r15 = r15;
    L19:
        Property r3 = new Property();     // Catch: Exception -> L21
        r3.putString("msgid", String.valueOf(r21));     // Catch: Exception -> L21
        r3.putString("pushid", String.valueOf(r23));     // Catch: Exception -> L21
        r3.putString("unread", String.valueOf(true));     // Catch: Exception -> L21
        r3.putString("msgfrom", r13);     // Catch: Exception -> L21
        r3.putString("NotificationPermission", String.valueOf(u0.d(r18.getApplicationContext()).a()));     // Catch: Exception -> L21
        PushReporter.getInstance().reportNotificationEventToHiido(r18, "PushMessageArrived", r15, r3);     // Catch: Exception -> L21
        return;
    L10:
        if (convertChannelType(r15) == 128) goto L12;
        String r1 = getSysToken();     // Catch: Exception -> L21
    L13:
        JSONObject r2 = new JSONObject();     // Catch: Exception -> L21
        r2.put("type", convertChannelType(r15));     // Catch: Exception -> L21
        r2.put("msgID", r21);     // Catch: Exception -> L21
        r2.put("pushID", r23);     // Catch: Exception -> L21
        r2.put("stat", 2);     // Catch: Exception -> L21
        r2.put("thirdToken", r1);     // Catch: Exception -> L21
        JSONArray r4 = new JSONArray();     // Catch: Exception -> L21
        r4.put(r2);     // Catch: Exception -> L21
        if (this.mDbHelper == null) goto L16;
        this.mDbHelper.recordReportStatistics(r19, r21, r23, 2, r1);     // Catch: Exception -> L21
    L17:
        YYPushReportStatisticsHttp.getInstance().doReportStatisticsByHttp(r18.getApplicationContext(), r4);     // Catch: Exception -> L21
        goto L19
    L16:
        this.mDbHelper = PushDBHelper.getInstance(r18);     // Catch: Exception -> L21
        this.mDbHelper.recordReportStatistics(r19, r21, r23, 2, r1);     // Catch: Exception -> L21
        goto L17
    L12:
        r1 = getFcmToken();     // Catch: Exception -> L21
        goto L13
    L6:
        reportEvent(r18, "AppMsgReceived", r19, String.valueOf(r23), String.valueOf(r21), true);     // Catch: Exception -> L21
    L21:
        e = move-exception;
        Log.e("TokenStore", "reportUnreadMsg: " + e);
    }

    public void addToken(Context r4, String r5, String r6) {
        PushLog.inst().log("TokenStore.addToken, type = " + r5 + ",token = " + r6);
        this.mTokens.put(r5, r6);
        if (r5.equals("yypush") == false) goto L6;
        this.mYYToken = r6;
    L19:
        if (YYTokenBindHttp.getinstance().getBindFailedAccount().equals("") == true) goto L22;
        YYTokenBindHttp.getinstance().bindAccount(r4, YYTokenBindHttp.getinstance().getBindFailedAccount());
    L22:
        if (YYTokenUnBindHttp.getinstance().getUnBindFailedAccount().equals("") == true) goto L25;
        YYTokenUnBindHttp.getinstance().unBindAccount(r4, YYTokenUnBindHttp.getinstance().getUnBindFailedAccount());
        return;
    L25:
        return;
    L6:
        if (this.mDbHelper == null) goto L19;
        if (r5.equals("Xiaomi") == false) goto L10;
    L17:
        this.mDbHelper.addOrUpdateStrKey2StrVal("DBKeyThirdPartyToken", r6);
        this.mThirdPartyToken = r6;
        goto L19
    L10:
        if (r5.equals("HUAWEI") == true) goto L17;
        if (r5.equals("OPPO") == true) goto L17;
        if (r5.equals(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L19;
        this.mDbHelper.addOrUpdateStrKey2StrVal("DBKeyFcmToken", r6);
        this.mFcmToken = r6;
        goto L19
    }

    public void dispatchBindRes(Context r4, int r5, String r6, int r7) {
        PushLog.inst().log("TokenStore.dispatchBindRes, appId/account/rescode = " + r5 + "/" + r6 + "/" + r7);
        Intent r0 = new Intent(AppPushInfo.getPushReceiverAction(r4));
        r0.setPackage(r4.getApplicationContext().getPackageName());
        r0.putExtra("RegPushAppRes", r7);
        r0.putExtra("account", r6);
        YYPushMsgDispatcher.getInstance().dispatch(r4, r0);
    }

    public void dispatchDelTagRes(Context r4, int r5, int r6) {
        PushLog.inst().log("TokenStore.dispatchDelTagRes, appID/rescode = " + r5 + "/" + r6);
        Intent r0 = new Intent(AppPushInfo.getPushReceiverAction(r4));
        r0.setPackage(r4.getApplicationContext().getPackageName());
        r0.putExtra("delTagRes", r6);
        YYPushMsgDispatcher.getInstance().dispatch(r4, r0);
    }

    public boolean dispatchMsg(Context r3, String r4, String r5) {
        return dispatchMsg(r3, r4, new JSONObject(r5));
    L4:
        e = move-exception;
        PushLog.inst().log("TokenStore.dispatcher msg (" + r5 + ") error: " + StringUtil.exception2String(e));
        return false;
    }

    public boolean dispatchMsg(Context r25, String r26, JSONObject r27) {
    L42:
        e = e;
        boolean r3 = false;
    L44:
        PushLog.inst().log("TokenStore.dispatcher msg (" + r27.toString() + ") error: " + StringUtil.exception2String(e));
        return r3;
    L4:
        if (TextUtils.equals(r26, "OPPO") == true) goto L6;
    L9:
        long r6 = getLongFromJsonObject(r27, "msgid");     // Catch: Exception -> L42
        long r4 = getLongFromJsonObject(r27, "pushid");     // Catch: Exception -> L42
        PushReporter.getInstance().statLifecycleReceive(r25, r6, r26, true);     // Catch: Exception -> L42
        reportEvent(r25, "AppMsgReceivedAll", r26, String.valueOf(r4), String.valueOf(r6), false);     // Catch: Exception -> L42
        if (isDuplicateMsg(r6) == false) goto L14;
        PushLog.inst().log("TokenStore.dispactherMsg from json msgid=" + r6 + ", db has same msgid and fiter the pushmsg.");     // Catch: Exception -> L42
        return false;
    L14:
        saveRecvMsg(new PushDBHelper.PushRecvMsg(r6, String.valueOf(getBindAccount()), r26, this.mTokens.get(r26)));     // Catch: Exception -> L42
        String r14 = getStringFromJsonObject(r27, "payload");     // Catch: Exception -> L42
        PushLog.inst().log("TokenStore.dispactherMsg from json msgid=" + r6 + ", channeltype = " + r26 + ", payload = " + r14 + ", pushid = " + r4);     // Catch: Exception -> L42
        reportEvent(r25, "AppMsgReceived", r26, String.valueOf(r4), String.valueOf(r6), false);     // Catch: Exception -> L42
        Property r2 = new Property();     // Catch: Exception -> L42
        r2.putString("msgid", String.valueOf(r6));     // Catch: Exception -> L42
        r2.putString("pushid", String.valueOf(r4));     // Catch: Exception -> L42
        r2.putString("unread", String.valueOf(false));     // Catch: Exception -> L42
        r2.putString("NotificationPermission", String.valueOf(u0.d(r25.getApplicationContext()).a()));     // Catch: Exception -> L42
        PushReporter.getInstance().reportNotificationEventToHiido(r25, "PushMessageArrived", r26, r2);     // Catch: Exception -> L42
        Intent r5 = new Intent(AppPushInfo.getPushReceiverAction(r25));     // Catch: Exception -> L42
        if (r26.equals(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L25;
        Map<String, String> r1 = getMapFromJsonObject(r27, "MsgData");     // Catch: Exception -> L42
        HashMap r7 = new HashMap();     // Catch: Exception -> L42
        if (r1 == null) goto L23;
        Iterator<Map.Entry<String, String>> r8 = r1.entrySet().iterator();     // Catch: Exception -> L42
    L20:
        if (r8.hasNext() == false) goto L23;
        Map.Entry<String, String> r9 = r8.next();     // Catch: Exception -> L42
        r7.put(r9.getKey(), r9.getValue());     // Catch: Exception -> L42
    L23:
        if (r7.size() <= 0) goto L25;
        PushLog.inst().log("TokenStore.dispacthMsg put msgdata to intent, msgdata:" + r7.toString());     // Catch: Exception -> L42
        r5.putExtra("MsgData", r7);     // Catch: Exception -> L42
    L25:
        r5.putExtra("ChannelType", r26);     // Catch: Exception -> L42
        r5.putExtra("payload", r14.getBytes());     // Catch: Exception -> L42
        r5.putExtra("MsgID", r6);     // Catch: Exception -> L42
        r5.putExtra("MsgType", r26);     // Catch: Exception -> L42
        r3 = false;
        r5.putExtra("pushType", 0);     // Catch: Exception -> L40
        r5.setPackage(r25.getApplicationContext().getPackageName());     // Catch: Exception -> L40
        YYPushMsgDispatcher.getInstance().dispatch(r25, r5);     // Catch: Exception -> L40
        if (convertChannelType(r26) != (-1)) goto L30;
        return true;
    L30:
        if (convertChannelType(r26) == 128) goto L32;
        String r10 = getSysToken();     // Catch: Exception -> L40
    L33:
        JSONObject r11 = new JSONObject();     // Catch: Exception -> L40
        r11.put("type", convertChannelType(r26));     // Catch: Exception -> L40
        r11.put("msgID", r6);     // Catch: Exception -> L40
        r11.put("pushID", r4);     // Catch: Exception -> L40
        r11.put("stat", 2);     // Catch: Exception -> L40
        r11.put("thirdToken", r10);     // Catch: Exception -> L40
        JSONArray r12 = new JSONArray();     // Catch: Exception -> L40
        r12.put(r11);     // Catch: Exception -> L40
        if (this.mDbHelper == null) goto L36;
        this.mDbHelper.recordReportStatistics(r26, r6, r4, 2, r10);     // Catch: Exception -> L40
    L37:
        YYPushReportStatisticsHttp.getInstance().doReportStatisticsByHttp(r25.getApplicationContext(), r12);     // Catch: Exception -> L40
        return true;
    L36:
        this.mDbHelper = PushDBHelper.getInstance(r25);     // Catch: Exception -> L40
        this.mDbHelper.recordReportStatistics(r26, r6, r4, 2, r10);     // Catch: Exception -> L40
        goto L37
    L32:
        r10 = getFcmToken();     // Catch: Exception -> L40
    L40:
        e = e;
        goto L44
    L6:
        if (AppPushInfo.isOppoPassthroughEnable() == true) goto L9;
        PushLog.inst().e("TokenStore", "dispatch oppo message ignore", null);     // Catch: Exception -> L42
        return false;
    }

    public void dispatchNotification(Context r22, String r23, String r24, JSONObject r25) {
        String r11 = "msgid";
        long r6 = getLongFromJsonObject(r25, "msgid");     // Catch: Exception -> L24
        String r10 = getStringFromJsonObject(r25, "payload");     // Catch: Exception -> L24
        long r3 = getLongFromJsonObject(r25, "pushid");     // Catch: Exception -> L24
        PushReporter.getInstance().statLifecycleReceive(r22, r6, r24, false);     // Catch: Exception -> L24
        if (this.mTokens.containsKey(r24) == false) goto L6;
        saveRecvMsg(new PushDBHelper.PushRecvMsg(r6, String.valueOf(getBindAccount()), r24, this.mTokens.get(r24)));     // Catch: Exception -> L24
    L6:
        PushLog.inst().log("TokenStore.dispatcherNotification from json msgid=" + r6 + " broadcast type = " + r23 + ", msgtype = " + r24);     // Catch: Exception -> L24
        String r19 = "pushid";
        reportEvent(r22, r23, r24, String.valueOf(r3), String.valueOf(r6), false);     // Catch: Exception -> L24
        Intent r2 = new Intent(AppPushInfo.getPushReceiverAction(r22));     // Catch: Exception -> L24
        r2.putExtra("PushBroadcastType", r23);     // Catch: Exception -> L24
        r2.putExtra("NotificationPayload", r10.getBytes());     // Catch: Exception -> L24
        r2.putExtra("MsgID", r6);     // Catch: Exception -> L24
        r2.putExtra("ChannelType", r24);     // Catch: Exception -> L24
        r2.putExtra("PushID", r3);     // Catch: Exception -> L24
        r2.setPackage(r22.getApplicationContext().getPackageName());     // Catch: Exception -> L24
        YYPushMsgDispatcher.getInstance().dispatch(r22, r2);     // Catch: Exception -> L24
        if (r23.equals("NotificationArrived") == false) goto L9;
        int r1 = 2;
        String r4 = "PushNotificationArrived";
    L11:
        if (convertChannelType(r24) != (-1)) goto L13;
        r11 = "msgid";
        long r17 = r6;
        r19 = r19;
    L22:
        Property r5 = new Property();     // Catch: Exception -> L24
        r5.putString(r11, String.valueOf(r17));     // Catch: Exception -> L24
        r5.putString(r19, String.valueOf(r3));     // Catch: Exception -> L24
        r5.putString("unread", String.valueOf(false));     // Catch: Exception -> L24
        r5.putString("NotificationPermission", String.valueOf(u0.d(r22.getApplicationContext()).a()));     // Catch: Exception -> L24
        PushReporter.getInstance().reportNotificationEventToHiido(r22, r4, r24, r5);     // Catch: Exception -> L24
        return;
    L13:
        if (convertChannelType(r24) == 128) goto L15;
        String r7 = getSysToken();     // Catch: Exception -> L24
    L16:
        JSONObject r8 = new JSONObject();     // Catch: Exception -> L24
        r8.put("type", convertChannelType(r24));     // Catch: Exception -> L24
        r8.put("msgID", r6);     // Catch: Exception -> L24
        r8.put("pushID", r3);     // Catch: Exception -> L24
        r8.put("stat", r1);     // Catch: Exception -> L24
        r8.put("thirdToken", r7);     // Catch: Exception -> L24
        JSONArray r9 = new JSONArray();     // Catch: Exception -> L24
        r9.put(r8);     // Catch: Exception -> L24
        if (this.mDbHelper == null) goto L19;
        r17 = r6;
        this.mDbHelper.recordReportStatistics(r24, r6, r3, r1, r7);     // Catch: Exception -> L24
    L20:
        YYPushReportStatisticsHttp.getInstance().doReportStatisticsByHttp(r22.getApplicationContext(), r9);     // Catch: Exception -> L24
        goto L22
    L19:
        r17 = r6;
        this.mDbHelper = PushDBHelper.getInstance(r22);     // Catch: Exception -> L24
        this.mDbHelper.recordReportStatistics(r24, r17, r3, r1, r7);     // Catch: Exception -> L24
        goto L20
    L15:
        r7 = getFcmToken();     // Catch: Exception -> L24
        goto L16
    L9:
        r1 = 4;
        r4 = "PushNotificationClicked";
    L24:
        e = move-exception;
        PushLog.inst().log("TokenStore.dispatchNotification msg (" + r25.toString() + ") error: " + StringUtil.exception2String(e));
    }

    public void dispatchSetTagRes(Context r4, int r5, int r6) {
        PushLog.inst().log("TokenStore.dispatchSetTagRes, appID/rescode = " + r5 + "/" + r6);
        Intent r0 = new Intent(AppPushInfo.getPushReceiverAction(r4));
        r0.setPackage(r4.getApplicationContext().getPackageName());
        r0.putExtra("setTagRes", r6);
        YYPushMsgDispatcher.getInstance().dispatch(r4, r0);
    }

    public void dispatchToken(Context r4, String r5, String r6) {
        PushLog.inst().log("TokenStore.dispatcherToken, token from: " + r5 + ",value:" + r6);
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return;
    L5:
        Intent r1 = new Intent(AppPushInfo.getPushReceiverAction(r4));
        r1.setPackage(r4.getApplicationContext().getPackageName());
        r1.putExtra("token_key_v1", r6.getBytes());
        r1.putExtra("RealTokenType", r5);
        YYPushMsgDispatcher.getInstance().dispatch(r4, r1);
    }

    public void dispatchUnBindRes(Context r4, int r5, String r6, int r7) {
        PushLog.inst().log("TokenStore.dispatchUnBindRes, appId/account/rescode = " + r5 + "/" + r6 + "/" + r7);
        Intent r0 = new Intent(AppPushInfo.getPushReceiverAction(r4));
        r0.setPackage(r4.getApplicationContext().getPackageName());
        r0.putExtra("UnregPushAppRes", r7);
        r0.putExtra("account", r6);
        YYPushMsgDispatcher.getInstance().dispatch(r4, r0);
    }

    public void dispatchUnreadMsg(Context r21, String r22, String r23, JSONArray r24) {
        JSONArray r13 = new JSONArray();     // Catch: Exception -> L28
        PushLog.inst().log("TokenStore.dispatchUnreadMsg unreadMsg size:" + r24.length());     // Catch: Exception -> L28
        int r14 = 0;
    L5:
        if (r14 >= r24.length()) goto L22;
        JSONObject r8 = new JSONObject(r24.getString(r14));     // Catch: Exception -> L26
        if (r8.has("msgid") == false) goto L11;
        String r1 = "msgid";
    L12:
        long r6 = getLongFromJsonObject(r8, r1);     // Catch: Exception -> L26
        if (r8.has("pushid") == false) goto L15;
        String r2 = "pushid";
    L16:
        long r4 = getLongFromJsonObject(r8, r2);     // Catch: Exception -> L26
        PushReporter.getInstance().statLifecycleReceive(r21, r6, r22, true);     // Catch: Exception -> L26
        reportEvent(r21, "AppOutlineMsgReceivedAll", r22, String.valueOf(r4), String.valueOf(r6), true);     // Catch: Exception -> L26
        if (isDuplicateMsg(r6) == false) goto L19;
        PushLog.inst().log("TokenStore.reportUnreadMsg from json msgid=" + r6 + ", db has same msgid and fiter the pushmsg.");     // Catch: Exception -> L26
    L20:
        r14 = r14 + 1;     // Catch: Exception -> L26
        goto L5
    L19:
        String r9 = getStringFromJsonObject(r8, "payload");     // Catch: Exception -> L26
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L26
        r3.put("msgid", r6);     // Catch: Exception -> L26
        r3.put("payload", r9);     // Catch: Exception -> L26
        r3.put("pushid", r4);     // Catch: Exception -> L26
        r13.put(r3);     // Catch: Exception -> L26
        reportUnreadMsg(r21, r22, r23, r6, r4, r9);     // Catch: Exception -> L26
        goto L20
    L15:
        r2 = "pushId";
        goto L16
    L11:
        r1 = RemoteMessageConst.MSGID;
    L26:
        e = e;
    L30:
        PushLog.inst().log("TokenStore.dispacthUnreadMsg msg (" + r24.toString() + ") error: " + StringUtil.exception2String(e));
        return;
    L22:
        if (r13.length() <= 0) goto L24;
        Intent r5 = new Intent(AppPushInfo.getPushReceiverAction(r21));     // Catch: Exception -> L26
        r5.putExtra("ChannelType", r22);     // Catch: Exception -> L26
        r5.putExtra("unreadMsgJson", r13.toString());     // Catch: Exception -> L26
        r5.setPackage(r21.getApplicationContext().getPackageName());     // Catch: Exception -> L26
        r5.putExtra("pushType", 1);     // Catch: Exception -> L26
        YYPushMsgDispatcher.getInstance().dispatch(r21, r5);     // Catch: Exception -> L26
        return;
    L24:
        PushLog.inst().log("TokenStore.dispatchUnreadMsg has no unreadMsg");     // Catch: Exception -> L26
        return;
    L28:
        e = e;
        goto L30
    }

    public long getBindAccount() {
        if (this.mBindInfo.mAccount.equals("") == false) goto L6;
        return 0;
    L6:
        return Long.parseLong(this.mBindInfo.mAccount);
    L11:
        return 0;
    }

    public String getFcmToken() {
    L9:
        e = move-exception;
        PushLog.inst().log("TokenStore.getFcmToken, exception : " + e.toString());
        return "";
    L4:
        if (this.mTokens.containsKey(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L6;
        String r0 = this.mTokens.get(FirebaseMessaging.INSTANCE_ID_SCOPE);     // Catch: Exception -> L9
    L7:
        PushLog.inst().log("TokenStore.getFcmToken: " + r0);
        return r0;
    L6:
        r0 = this.mFcmToken;     // Catch: Exception -> L9
        goto L7
    }

    public boolean getJiGuangPushSwitch() {
        if (this.mDbHelper != null) goto L5;
        PushLog r0 = PushLog.inst();
        String r2 = "TokenStore.getJiGuangPushSwitch mDbHelper is null";
    L9:
        r0.log(r2);
        return true;
    L5:
        if (this.mDbHelper.hasStrKey("DBKeyJiGuangPushSwitch") == true) goto L7;
        r0 = PushLog.inst();
        r2 = "TokenStore.getJiGuangPushSwitch db has no JiGuangSwitch";
        goto L9
    L7:
        if (this.mDbHelper.getStrVal("DBKeyJiGuangPushSwitch").equals("true") == false) goto L11;
        r0 = PushLog.inst();
        r2 = "TokenStore.getJiGuangPushSwitch JiGuangSwitch is on";
        goto L9
    L11:
        PushLog.inst().log("TokenStore.getJiGuangPushSwitch JiGuangSwitch is off");
        return false;
    }

    public String getMacAddr() {
        if (this.mMacAddr == null) goto L7;
        return new String(this.mMacAddr);
    L7:
        return "";
    }

    public String getSysToken() {
    L16:
        e = move-exception;
        PushLog.inst().log("TokenStore.getSysToken:  exception" + e.toString());
        return "";
    L4:
        if (this.mTokens.containsKey("Xiaomi") == false) goto L8;
        String r0 = this.mTokens.get("Xiaomi");     // Catch: Exception -> L16
    L6:
        String r1 = r0;     // Catch: Exception -> L16
    L14:
        PushLog.inst().log("TokenStore.getSysToken:  " + r1);
        return r1;
    L8:
        if (this.mTokens.containsKey("HUAWEI") == false) goto L11;
        r0 = this.mTokens.get("HUAWEI");     // Catch: Exception -> L16
        goto L6
    L11:
        if (this.mTokens.containsKey("OPPO") == false) goto L13;
        r0 = this.mTokens.get("OPPO");     // Catch: Exception -> L16
        goto L6
    L13:
        r1 = this.mThirdPartyToken;     // Catch: Exception -> L16
        goto L14
    }

    public String getTokenID() {
        return this.mYYToken;
    L4:
        return "";
    }

    public int getTokenMask() {
        if (this.mTokens.containsKey("Xiaomi") == true) goto L47;
        if (TextUtils.isEmpty(this.mThirdPartyToken) == true) goto L10;
        if (Build.MANUFACTURER.equalsIgnoreCase("Xiaomi") == true) goto L47;
    L10:
        if (this.mTokens.containsKey("HUAWEI") == true) goto L40;
        if (TextUtils.isEmpty(this.mThirdPartyToken) == true) goto L19;
        String r0 = Build.MANUFACTURER;
        if (r0.equalsIgnoreCase("HUAWEI") == true) goto L40;
        if (r0.equalsIgnoreCase("honor") == true) goto L40;
    L19:
        if (this.mTokens.containsKey("OPPO") == true) goto L33;
        if (TextUtils.isEmpty(this.mThirdPartyToken) == true) goto L26;
        if (Build.BRAND.equals("OPPO") == true) goto L33;
    L26:
        if (this.mTokens.containsKey(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L28;
    L31:
        return TJ.FLAG_FORCESSE3;
    L28:
        if (TextUtils.isEmpty(this.mFcmToken) == false) goto L31;
        return 0;
    L33:
        if (this.mTokens.containsKey(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L35;
    L38:
        return 160;
    L35:
        if (TextUtils.isEmpty(this.mFcmToken) == false) goto L38;
        return 32;
    L40:
        if (this.mTokens.containsKey(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L42;
    L45:
        return 130;
    L42:
        if (TextUtils.isEmpty(this.mFcmToken) == false) goto L45;
        return 2;
    L47:
        if (this.mTokens.containsKey(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L49;
    L52:
        return 129;
    L49:
        if (TextUtils.isEmpty(this.mFcmToken) == false) goto L52;
        return 1;
    }

    public Map<String, String> getTokens() {
        return this.mTokens;
    }

    public synchronized JSONArray getUnReportedStasticsFromDb(Context r3) {
        monitor-enter(this);
        PushLog.inst().log("TokenStore.getUnReportedStasticsFromDb");     // Catch: Throwable -> L15
        if (this.mDbHelper == null) goto L10;
        JSONArray r4 = this.mDbHelper.getUnReportedStatistics();     // Catch: Throwable -> L15
        int r0 = r4.length();     // Catch: Throwable -> L15
        monitor-exit(this);
        if (r0 == 0) goto L9;
        return r4;
    L9:
        return null;
    L10:
        this.mDbHelper = PushDBHelper.getInstance(r3);     // Catch: Throwable -> L15
        JSONArray r5 = this.mDbHelper.getUnReportedStatistics();     // Catch: Throwable -> L15
        int r1 = r5.length();     // Catch: Throwable -> L15
        monitor-exit(this);
        if (r1 == 0) goto L14;
        return r5;
    L14:
        return null;
    L15:
        th = move-exception;
        throw th;
    }

    public void init(Context r2) {
        AppPushInfo.preload(r2);
        this.mDbHelper = PushDBHelper.getInstance(r2);
        PushDBHelper.PushDeviceInfo r0 = this.mDbHelper.getPushDeviceInfo();
        if (r0 == null) goto L5;
        this.mYYToken = r0.mToken;
        this.mMacAddr = r0.mMac;
    L7:
        if (this.mDbHelper.hasStrKey("DBKeyThirdPartyToken") == false) goto L10;
        this.mThirdPartyToken = this.mDbHelper.getStrVal("DBKeyThirdPartyToken");
    L10:
        if (this.mDbHelper.hasStrKey("DBKeyFcmToken") == false) goto L13;
        this.mFcmToken = this.mDbHelper.getStrVal("DBKeyFcmToken");
        return;
    L13:
        return;
    L5:
        this.mMacAddr = AppPackageUtil.getMac(r2).getBytes();
        goto L7
    }

    public boolean isDuplicateMsg(long r2) {
        if (this.mDbHelper != null) goto L5;
        return false;
    L5:
        return this.mDbHelper.isDuplicateMsg(r2);
    }

    public void removeBindInfo() {
        if (this.mDbHelper == null) goto L6;
        this.mBindInfo.mAccount = "";
        return;
    }

    public void removeDeviceinfo() {
        if (this.mDbHelper == null) goto L6;
        this.mDbHelper.removePushDeviceInfo();
        return;
    }

    public void removeReportedStatistics(Context r3, long r4, int r6) {
        if (this.mDbHelper != null) goto L6;
        this.mDbHelper = PushDBHelper.getInstance(r3);
    L6:
        this.mDbHelper.clearReportStatistics(r4, r6);
    }

    public void reportEvent(Context r17, String r18, String r19, String r20, String r21, boolean r22) {
        PushLog.inst().log("TokenStore.reportEvent channelType:" + r19 + ", notifyType:" + r18 + ", pushId:" + r20 + ", msgId:" + r21);
        JSONObject r5 = new JSONObject();
        r5.put("pushid", r20);     // Catch: Throwable -> L111
        r5.put("msgid", r21);     // Catch: Throwable -> L111
        r5.put("channeltype", r19);     // Catch: Throwable -> L111
        byte r6 = 0;
        switch(r18.hashCode()) {
            case -1911788000: goto L19;
            case -1266010336: goto L16;
            case -1140352868: goto L13;
            case 290582465: goto L10;
            case 1559882978: goto L7;
            default: goto L21;
        };     // Catch: Throwable -> L111
    L21:
        byte r1 = -1;
    L22:
        if (r1 == 0) goto L108;
        if (r1 != 1) goto L25;
        PushReporter r2 = PushReporter.getInstance();     // Catch: Throwable -> L111
        String r3 = "receiver_all_outline_push";
        String r4 = r5.toString();     // Catch: Throwable -> L111
    L62:
        r2.reportEvent(r17, r3, r4);     // Catch: Throwable -> L111
        return;
    L25:
        if (r1 == 2) goto L79;
        if (r1 == 3) goto L74;
        if (r1 == 4) goto L31;
        return;
    L31:
        switch(r19.hashCode()) {
            case -1675632421: goto L43;
            case 69424: goto L40;
            case 2432928: goto L37;
            case 2141820391: goto L34;
            default: goto L45;
        };     // Catch: Throwable -> L111
    L45:
        r6 = -1;
    L46:
        if (r6 == 0) goto L69;
        if (r6 == 1) goto L66;
        if (r6 == 2) goto L63;
        if (r6 != 3) goto L115;
        PushReporter r7 = PushReporter.getInstance();     // Catch: Throwable -> L111
        if (r22 == false) goto L54;
        String r8 = "receiver_fcm_unread_push";
    L55:
        r7.reportEvent(r17, r8, r5.toString());     // Catch: Throwable -> L111
        if (u0.d(r17.getApplicationContext()).a() == false) goto L116;
        r2 = PushReporter.getInstance();     // Catch: Throwable -> L111
        if (r22 == false) goto L60;
        r3 = "show_fcm_unread_push";
    L61:
        r4 = r5.toString();     // Catch: Throwable -> L111
        goto L62
    L60:
        r3 = "show_fcm_push";
        goto L61
    L116:
        return;
    L54:
        r8 = "receiver_fcm_push";
        goto L55
    L115:
        return;
    L63:
        PushReporter.getInstance().reportEvent(r17, "receiver_oppo_push", r5.toString());     // Catch: Throwable -> L111
        if (u0.d(r17.getApplicationContext()).a() == false) goto L118;
        r2 = PushReporter.getInstance();     // Catch: Throwable -> L111
        r3 = "show_oppo_push";
        r4 = r5.toString();     // Catch: Throwable -> L111
        goto L62
    L118:
        return;
    L66:
        PushReporter.getInstance().reportEvent(r17, "receiver_huawei_push", r5.toString());     // Catch: Throwable -> L111
        if (u0.d(r17.getApplicationContext()).a() == false) goto L119;
        r2 = PushReporter.getInstance();     // Catch: Throwable -> L111
        r3 = "show_huawei_push";
        r4 = r5.toString();     // Catch: Throwable -> L111
        goto L62
    L119:
        return;
    L69:
        PushReporter.getInstance().reportEvent(r17, "receiver_xiaomi_push", r5.toString());     // Catch: Throwable -> L111
        if (u0.d(r17.getApplicationContext()).a() == false) goto L120;
        PushReporter r9 = PushReporter.getInstance();     // Catch: Throwable -> L111
        String r10 = r5.toString();     // Catch: Throwable -> L111
    L72:
        r9.reportEvent(r17, "show_xiaomi_push", r10);     // Catch: Throwable -> L111
        return;
    L120:
        return;
    L34:
        if (r19.equals("HUAWEI") == false) goto L45;
        r6 = 1;
        goto L46
    L37:
        if (r19.equals("OPPO") == false) goto L45;
        r6 = 2;
        goto L46
    L40:
        if (r19.equals(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L45;
        r6 = 3;
        goto L46
    L43:
        if (r19.equals("Xiaomi") == false) goto L45;
    L74:
        if (r19.equals("Xiaomi") == false) goto L122;
        PushReporter.getInstance().reportEvent(r17, "receiver_xiaomi_push", r5.toString());     // Catch: Throwable -> L111
        if (u0.d(r17.getApplicationContext()).a() == false) goto L123;
        r9 = PushReporter.getInstance();     // Catch: Throwable -> L111
        r10 = r5.toString();     // Catch: Throwable -> L111
        goto L72
    L123:
        return;
    L122:
        return;
    L79:
        switch(r19.hashCode()) {
            case -1675632421: goto L91;
            case 69424: goto L88;
            case 2432928: goto L85;
            case 2141820391: goto L82;
            default: goto L93;
        };     // Catch: Throwable -> L111
    L93:
        r6 = -1;
    L94:
        if (r6 == 0) goto L106;
        if (r6 == 1) goto L105;
        if (r6 == 2) goto L104;
        if (r6 != 3) goto L124;
        r2 = PushReporter.getInstance();     // Catch: Throwable -> L111
        if (r22 == false) goto L102;
        r3 = "click_fcm_unread_push";
    L103:
        r4 = r5.toString();     // Catch: Throwable -> L111
        goto L62
    L102:
        r3 = "click_fcm_push";
        goto L103
    L124:
        return;
    L104:
        r2 = PushReporter.getInstance();     // Catch: Throwable -> L111
        r3 = "click_oppo_push";
        r4 = r5.toString();     // Catch: Throwable -> L111
        goto L62
    L105:
        r2 = PushReporter.getInstance();     // Catch: Throwable -> L111
        r3 = "click_huawei_push";
        r4 = r5.toString();     // Catch: Throwable -> L111
        goto L62
    L106:
        r2 = PushReporter.getInstance();     // Catch: Throwable -> L111
        r3 = "click_xiaomi_push";
        r4 = r5.toString();     // Catch: Throwable -> L111
        goto L62
    L82:
        if (r19.equals("HUAWEI") == false) goto L93;
        r6 = 1;
        goto L94
    L85:
        if (r19.equals("OPPO") == false) goto L93;
        r6 = 2;
        goto L94
    L88:
        if (r19.equals(FirebaseMessaging.INSTANCE_ID_SCOPE) == false) goto L93;
        r6 = 3;
        goto L94
    L91:
        if (r19.equals("Xiaomi") == false) goto L93;
    L108:
        if (r22 == true) goto L125;
        r2 = PushReporter.getInstance();     // Catch: Throwable -> L111
        r3 = "receiver_all_push";
        r4 = r5.toString();     // Catch: Throwable -> L111
        goto L62
    L125:
        return;
    L7:
        if (r18.equals("NotificationArrived") == false) goto L21;
        r1 = 3;
        goto L22
    L10:
        if (r18.equals("AppMsgReceived") == false) goto L21;
        r1 = 4;
        goto L22
    L13:
        if (r18.equals("NotificationClicked") == false) goto L21;
        r1 = 2;
        goto L22
    L16:
        if (r18.equals("AppOutlineMsgReceivedAll") == false) goto L21;
        r1 = 1;
        goto L22
    L19:
        if (r18.equals("AppMsgReceivedAll") == false) goto L21;
        r1 = 0;
    L111:
        th = move-exception;
        PushLog.inst().log("reportEvent failed:" + Log.getStackTraceString(th));
    }

    public void saveBindInfo(PushDBHelper.PushAccountInfo r2) {
        if (this.mDbHelper == null) goto L6;
        this.mBindInfo = r2;
        return;
    }

    public void saveJiGuangPushSwitchToDb(final Context r3, final String r4) {
        PushThreadPool.getPool().execute(new AnonymousClass1(this, r4, r3));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        PushLog.inst().log("TokenStore.saveJiGuangPushSwitchToDb exception:" + e);
    }

    public void saveRecvMsg(PushDBHelper.PushRecvMsg r3) {
        if (this.mDbHelper != null) goto L5;
        return;
    L5:
        if (isDuplicateMsg(r3.msgId) == true) goto L9;
        this.mDbHelper.saveRecvMsg(r3);
        return;
    }

    public void saveYYTokenToDb(Context r4, String r5) {
        if (this.mDbHelper != null) goto L13;
    L11:
        this.mYYToken = r5;
        return;
    L13:
        PushLog.inst().log("TokenStore.saveYYTokenToDb token:" + r5);     // Catch: Exception -> L9
        PushDBHelper.PushDeviceInfo r0 = new PushDBHelper.PushDeviceInfo();     // Catch: Exception -> L9
        r0.mToken = r5;     // Catch: Exception -> L9
        String r6 = f.d(r4);     // Catch: Exception -> L9
        if (StringUtil.isNullOrEmpty(r6) == true) goto L7;
        r0.mDeviceID = r6.getBytes();     // Catch: Exception -> L9
    L7:
        r0.mMac = getInstance().getMacAddr().getBytes();     // Catch: Exception -> L9
        this.mDbHelper.savePushDeviceInfo(r0);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        Log.e("TokenStore", "saveYYTokenToDb exception:" + e);
        goto L11
    }

    public synchronized void uploadFcmReportStatistics(Context r18, String r19, long r20, long r22, int r24, boolean r25) {
        monitor-enter(this);
        PushLog.inst().log("TokenStore.uploadFcmReportStatistics channelType:" + r19 + ", msgID:" + r20 + ", pushId:" + r22 + ", state :" + r24 + ", unreadFlag " + r25);     // Catch: Throwable -> L19
        JSONObject r7 = new JSONObject();     // Catch: Exception -> L15 Throwable -> L19
        String r13 = getFcmToken();     // Catch: Exception -> L15 Throwable -> L19
        r7.put("type", convertChannelType(r19));     // Catch: Exception -> L15 Throwable -> L19
        r7.put("msgID", r20);     // Catch: Exception -> L15 Throwable -> L19
        r7.put("pushID", r22);     // Catch: Exception -> L15 Throwable -> L19
        r7.put("stat", r24);     // Catch: Exception -> L15 Throwable -> L19
        r7.put("thirdToken", r13);     // Catch: Exception -> L15 Throwable -> L19
        JSONArray r14 = new JSONArray();     // Catch: Exception -> L15 Throwable -> L19
        r14.put(r7);     // Catch: Exception -> L15 Throwable -> L19
        if (this.mDbHelper == null) goto L8;
        JSONArray r2 = r14;
        this.mDbHelper.recordReportStatistics(r19, r20, r22, r24, r13);     // Catch: Exception -> L15 Throwable -> L19
    L11:
        if (r18 == null) goto L13;
        YYPushReportStatisticsHttp.getInstance().doReportStatisticsByHttp(r18.getApplicationContext(), r2);     // Catch: Exception -> L15 Throwable -> L19
    L13:
        Property r3 = new Property();     // Catch: Exception -> L15 Throwable -> L19
        r3.putString("msgid", String.valueOf(r20));     // Catch: Exception -> L15 Throwable -> L19
        r3.putString("pushid", String.valueOf(r22));     // Catch: Exception -> L15 Throwable -> L19
        r3.putString("unread", String.valueOf(r25));     // Catch: Exception -> L15 Throwable -> L19
        PushReporter.getInstance().reportNotificationEventToHiido(r18, "PushNotificationClicked", r19, r3);     // Catch: Exception -> L15 Throwable -> L19
        reportEvent(r18, "NotificationClicked", FirebaseMessaging.INSTANCE_ID_SCOPE, String.valueOf(r22), String.valueOf(r20), r25);     // Catch: Exception -> L15 Throwable -> L19
    L17:
        monitor-exit(this);
        return;
    L8:
        r2 = r14;
        if (r18 == null) goto L11;
        this.mDbHelper = PushDBHelper.getInstance(r18);     // Catch: Exception -> L15 Throwable -> L19
        this.mDbHelper.recordReportStatistics(r19, r20, r22, r24, r13);     // Catch: Exception -> L15 Throwable -> L19
    L15:
        e = move-exception;
        PushLog.inst().log("TokenStore.uploadFcmReportStatistics exception:" + e);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }
}
