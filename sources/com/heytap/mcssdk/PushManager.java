package com.heytap.mcssdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.google.android.gms.location.LocationRequest;
import com.heytap.mcssdk.callback.PushCallback;
import com.heytap.mcssdk.mode.AppMessage;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.MessageStat;
import com.heytap.mcssdk.mode.SptDataMessage;
import com.heytap.mcssdk.utils.LogUtil;
import com.heytap.mcssdk.utils.StatUtil;
import com.heytap.mcssdk.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class PushManager implements b {
    private static final int[] OLD_MCS_PACKAGE = null;
    private static final int[] OLD_MCS_RECEIVE_SDK_ACTION = null;
    private static int sCount;
    private static boolean sIsNewMcsPkg;
    private static String sMcsPkgName;
    private String mAppKey;
    private String mAppSecret;
    private Context mContext;
    private final Object mMcsServiceLock;
    private List<com.heytap.mcssdk.a.d> mParsers;
    private List<com.heytap.mcssdk.b.c> mProcessors;
    private PushCallback mPushCallback;
    private String mRegisterID;

    static {
        OLD_MCS_PACKAGE = new int[]{99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115};
        OLD_MCS_RECEIVE_SDK_ACTION = new int[]{99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115, 115, 100, 107, 46, 97, 99, 116, LocationRequest.PRIORITY_NO_POWER, 111, 110, 46, 82, 69, 67, 69, 73, 86, 69, 95, 83, 68, 75, 95, 77, 69, 83, 83, 65, 71, 69};
    }

    private PushManager() {
        this.mMcsServiceLock = new Object();
        this.mProcessors = new ArrayList();
        this.mParsers = new ArrayList();
        this.mRegisterID = null;
        monitor-enter(PushManager.class);
        int r1 = sCount;     // Catch: Throwable -> L12
        if (r1 > 0) goto L11;
        sCount = r1 + 1;     // Catch: Throwable -> L12
        monitor-exit(PushManager.class);     // Catch: Throwable -> L12
        addParser(new com.heytap.mcssdk.a.a());
        addParser(new com.heytap.mcssdk.a.e());
        addParser(new com.heytap.mcssdk.a.b());
        addProcessor(new com.heytap.mcssdk.b.a());
        addProcessor(new com.heytap.mcssdk.b.d());
        addProcessor(new com.heytap.mcssdk.b.b());
        return;
    L11:
        throw new RuntimeException("PushManager can't create again!");     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    /* synthetic */ PushManager(d r1) {
        this();
    }

    static /* synthetic */ Context access$100(PushManager r0) {
        return r0.mContext;
    }

    private synchronized void addParser(com.heytap.mcssdk.a.d r2) {
        monitor-enter(this);
        if (r2 != null) goto L11;
    L9:
        monitor-exit(this);
        return;
    L11:
        this.mParsers.add(r2);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized void addProcessor(com.heytap.mcssdk.b.c r2) {
        monitor-enter(this);
        if (r2 != null) goto L11;
    L9:
        monitor-exit(this);
        return;
    L11:
        this.mProcessors.add(r2);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    private void checkAll() {
        checkContext();
        checkRegisterID();
    }

    private void checkContext() {
        if (this.mContext == null) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("please call the register first!");
    }

    private void checkRegisterID() {
        if (this.mRegisterID == null) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("please call the register until get the registerID!");
    }

    public static PushManager getInstance() {
        return e.a();
    }

    private Intent getIntent(int r6, String r7, JSONObject r8) {
        Intent r1 = new Intent();
        r1.setAction(getReceiveSdkAction(this.mContext));
        r1.setPackage(getMcsPackageName(this.mContext));
        r1.putExtra("type", r6);
        JSONObject r9 = new JSONObject();
        Context r3 = this.mContext;     // Catch: Throwable -> L10 Exception -> L15
        r9.putOpt("versionName", Utils.getVersionName(r3, r3.getPackageName()));     // Catch: Throwable -> L10 Exception -> L15
        Context r4 = this.mContext;     // Catch: Throwable -> L10 Exception -> L15
        r9.putOpt("versionCode", Integer.valueOf(Utils.getVersionCode(r4, r4.getPackageName())));     // Catch: Throwable -> L10 Exception -> L15
        if (r8 == null) goto L13;
        Iterator<String> r2 = r8.keys();     // Catch: Throwable -> L10 Exception -> L15
    L7:
        if (r2.hasNext() == false) goto L13;
        String r5 = r2.next();     // Catch: Throwable -> L10 Exception -> L15
        r9.putOpt(r5, r8.get(r5));     // Catch: Throwable -> L10 Exception -> L15
    L10:
        th = move-exception;
        r1.putExtra("extra", r9.toString());
        throw th;
    L13:
        r1.putExtra("extra", r9.toString());
        r1.putExtra("params", r7);
        r1.putExtra("appPackage", this.mContext.getPackageName());
        r1.putExtra("appKey", this.mAppKey);
        r1.putExtra("appSecret", this.mAppSecret);
        r1.putExtra("registerID", this.mRegisterID);
        r1.putExtra("sdkVersion", getSDKVersion());
        return r1;
    }

    public static String getMcsPackageName(Context r1) {
        if (sMcsPkgName != null) goto L10;
        String r2 = getNewMcsPackageName(r1);
        if (r2 != null) goto L7;
        sMcsPkgName = Utils.getString(OLD_MCS_PACKAGE);
        boolean r3 = false;
    L8:
        sIsNewMcsPkg = r3;
        goto L10
    L7:
        sMcsPkgName = r2;
        r3 = true;
    L10:
        return sMcsPkgName;
    }

    private static String getNewMcsPackageName(Context r8) {
        Intent r0 = new Intent("com.mcs.action.RECEIVE_SDK_MESSAGE");
        List<ResolveInfo> r1 = r8.getPackageManager().queryIntentServices(r0, Segment.SIZE);
        if (Build.VERSION.SDK_INT < 24) goto L19;
        Iterator<ResolveInfo> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L30;
        String r3 = r2.next().serviceInfo.packageName;
        boolean r4 = false;
        if ((r8.getPackageManager().getApplicationInfo(r3, 0).flags & 1) != 1) goto L11;
        boolean r5 = true;
    L12:
        if (i.a(r8.getPackageManager(), r3, 0) != i.a(r8.getPackageManager(), "android", 0)) goto L15;
        r4 = true;
    L15:
        if (r5 == true) goto L17;
        if (r4 == false) goto L6;
    L17:
        return r3;
    L11:
        r5 = false;
        goto L12
    L30:
        return null;
    L19:
        return null;
    }

    public static String getReceiveSdkAction(Context r1) {
        if (sMcsPkgName != null) goto L6;
        getNewMcsPackageName(r1);
    L6:
        if (sIsNewMcsPkg == false) goto L10;
        return "com.mcs.action.RECEIVE_SDK_MESSAGE";
    L10:
        return Utils.getString(OLD_MCS_RECEIVE_SDK_ACTION);
    }

    public static String getSDKVersion() {
        return "2.0.2";
    }

    public static boolean isSupportPush(Context r3) {
        String r0 = getMcsPackageName(r3);
        if (Utils.isExistPackage(r3, r0) == true) goto L5;
        return false;
    L5:
        if (Utils.getVersionCode(r3, r0) >= 1012) goto L7;
        return false;
    L7:
        if (Utils.isSupportPush(r3, r0, "supportOpenPush") == false) goto L13;
        return true;
    L13:
        return false;
    }

    @Deprecated
    private static void onAppStart(Context r4) {
        statisticMessage(r4, new MessageStat(r4.getPackageName(), "app_start", null));
    }

    private void startMcsService(int r2, String r3, JSONObject r4) {
        Object r0 = this.mMcsServiceLock;
        monitor-enter(r0);
        Intent r5 = getIntent(r2, r3, r4);     // Catch: Throwable -> L7
        this.mContext.startService(r5);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void startMcsService(int r2, JSONObject r3) {
        startMcsService(r2, "", r3);
    }

    public static void statisticMessage(Context r3, AppMessage r4, String r5) {
        Intent r0 = new Intent();     // Catch: Exception -> L4
        r0.setAction(getReceiveSdkAction(r3));     // Catch: Exception -> L4
        r0.setPackage(getMcsPackageName(r3));     // Catch: Exception -> L4
        r0.putExtra("type", 12291);     // Catch: Exception -> L4
        r0.putExtra("taskID", r4.getTaskID());     // Catch: Exception -> L4
        r0.putExtra("appPackage", r4.getAppPackage());     // Catch: Exception -> L4
        r0.putExtra("messageID", String.valueOf(r4.getMessageID()));     // Catch: Exception -> L4
        r0.putExtra("globalID", String.valueOf(r4.getMessageID()));     // Catch: Exception -> L4
        r0.putExtra("messageType", r4.getType());     // Catch: Exception -> L4
        r0.putExtra("eventID", r5);     // Catch: Exception -> L4
        r3.startService(r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        LogUtil.e("statisticMessage--Exception" + e.getMessage());
    }

    public static void statisticMessage(Context r0, MessageStat r1) {
        StatUtil.statisticMessage(r0, r1);
    }

    public static void statisticMessage(Context r3, SptDataMessage r4, String r5) {
        Intent r0 = new Intent();     // Catch: Exception -> L4
        r0.setAction(getReceiveSdkAction(r3));     // Catch: Exception -> L4
        r0.setPackage(getMcsPackageName(r3));     // Catch: Exception -> L4
        r0.putExtra("type", 12291);     // Catch: Exception -> L4
        r0.putExtra("taskID", r4.getTaskID());     // Catch: Exception -> L4
        r0.putExtra("appPackage", r4.getAppPackage());     // Catch: Exception -> L4
        r0.putExtra("messageID", r4.getMessageID());     // Catch: Exception -> L4
        r0.putExtra("globalID", r4.getGlobalID());     // Catch: Exception -> L4
        r0.putExtra("messageType", r4.getType());     // Catch: Exception -> L4
        r0.putExtra("eventID", r5);     // Catch: Exception -> L4
        r3.startService(r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        LogUtil.e("statisticMessage--Exception" + e.getMessage());
    }

    public static void statisticMessage(Context r0, List<MessageStat> r1) {
        StatUtil.statisticMessage(r0, r1);
    }

    public void bindMcsService(int r4) {
        Intent r5 = getIntent(r4, "", null);
        this.mContext.bindService(r5, new d(this, r5), 1);
    }

    @Override // com.heytap.mcssdk.b
    public void clearNotificationType() {
        clearNotificationType(null);
    }

    @Override // com.heytap.mcssdk.c
    public void clearNotificationType(JSONObject r2) {
        checkAll();     // Catch: Exception -> L4
        startMcsService(12308, r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        LogUtil.e("mcssdk---", e);
    }

    @Override // com.heytap.mcssdk.b
    public void clearNotifications() {
        clearNotifications(null);
    }

    @Override // com.heytap.mcssdk.c
    public void clearNotifications(JSONObject r2) {
        checkContext();     // Catch: Exception -> L4
        startMcsService(12311, r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        LogUtil.e("mcssdk---", e);
    }

    @Override // com.heytap.mcssdk.b
    public void getAliases() {
        getAliases(null);
    }

    @Override // com.heytap.mcssdk.c
    public void getAliases(JSONObject r3) {
        checkAll();     // Catch: Exception -> L4
        startMcsService(12293, r3);     // Catch: Exception -> L4
        return;
    L5:
        if (getPushCallback() == null) goto L10;
        getPushCallback().onGetAliases(-2, null);
        return;
    }

    @Override // com.heytap.mcssdk.b
    public void getNotificationStatus() {
        getNotificationStatus(null);
    }

    @Override // com.heytap.mcssdk.c
    public void getNotificationStatus(JSONObject r3) {
        checkAll();     // Catch: Exception -> L4
        startMcsService(12309, r3);     // Catch: Exception -> L4
        return;
    L5:
        if (getPushCallback() == null) goto L10;
        getPushCallback().onGetNotificationStatus(-2, 0);
        return;
    }

    public List<com.heytap.mcssdk.a.d> getParsers() {
        return this.mParsers;
    }

    public List<com.heytap.mcssdk.b.c> getProcessors() {
        return this.mProcessors;
    }

    public PushCallback getPushCallback() {
        return this.mPushCallback;
    }

    public void getPushStatus() {
        checkAll();     // Catch: Exception -> L4
        startMcsService(12306, null);     // Catch: Exception -> L4
        return;
    L5:
        if (getPushCallback() == null) goto L10;
        getPushCallback().onGetPushStatus(-2, 0);
        return;
    }

    public int getPushVersionCode() {
        checkContext();
        Context r0 = this.mContext;
        return Utils.getVersionCode(r0, getMcsPackageName(r0));
    }

    public String getPushVersionName() {
        checkContext();
        Context r0 = this.mContext;
        return Utils.getVersionName(r0, getMcsPackageName(r0));
    }

    @Override // com.heytap.mcssdk.b
    public void getRegister() {
        getRegister(null);
    }

    @Override // com.heytap.mcssdk.c
    public void getRegister(JSONObject r3) {
        checkContext();     // Catch: Exception -> L4
        startMcsService(12289, r3);     // Catch: Exception -> L4
        return;
    L5:
        if (getPushCallback() == null) goto L10;
        getPushCallback().onRegister(-2, null);
        return;
    }

    @Override // com.heytap.mcssdk.b
    public String getRegisterID() {
        return this.mRegisterID;
    }

    @Override // com.heytap.mcssdk.b
    public void getTags() {
        getTags(null);
    }

    @Override // com.heytap.mcssdk.c
    public void getTags(JSONObject r3) {
        checkAll();     // Catch: Exception -> L4
        startMcsService(12296, r3);     // Catch: Exception -> L4
        return;
    L5:
        if (getPushCallback() == null) goto L10;
        getPushCallback().onGetTags(-2, null);
        return;
    }

    @Override // com.heytap.mcssdk.b
    public void getUserAccounts() {
        getUserAccounts(null);
    }

    @Override // com.heytap.mcssdk.c
    public void getUserAccounts(JSONObject r3) {
        checkAll();     // Catch: Exception -> L4
        startMcsService(12302, r3);     // Catch: Exception -> L4
        return;
    L5:
        if (getPushCallback() == null) goto L10;
        getPushCallback().onGetUserAccounts(-2, null);
        return;
    }

    @Override // com.heytap.mcssdk.b
    public void openNotificationSettings() {
        openNotificationSettings(null);
    }

    @Override // com.heytap.mcssdk.c
    public void openNotificationSettings(JSONObject r2) {
        checkAll();     // Catch: Exception -> L4
        startMcsService(12310, r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        LogUtil.e("mcssdk---", e);
    }

    @Override // com.heytap.mcssdk.b
    public void pausePush() {
        pausePush(null);
    }

    @Override // com.heytap.mcssdk.c
    public void pausePush(JSONObject r2) {
        checkAll();     // Catch: Exception -> L4
        startMcsService(12299, r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        LogUtil.e("mcssdk---", e);
    }

    @Override // com.heytap.mcssdk.b
    public void register(Context r7, String r8, String r9, PushCallback r10) {
        register(r7, r8, r9, null, r10);
    }

    @Override // com.heytap.mcssdk.c
    public void register(Context r5, String r6, String r7, JSONObject r8, PushCallback r9) {
        if (r5 == null) goto L12;
        statisticMessage(r5, new MessageStat(r5.getPackageName(), "push_register", null));     // Catch: Exception -> L10
        if (isSupportPush(r5) == false) goto L9;
        this.mAppKey = r6;     // Catch: Exception -> L10
        this.mAppSecret = r7;     // Catch: Exception -> L10
        this.mContext = r5.getApplicationContext();     // Catch: Exception -> L10
        this.mPushCallback = r9;     // Catch: Exception -> L10
        startMcsService(12289, r8);     // Catch: Exception -> L10
        return;
    L9:
        throw new IllegalArgumentException("the phone is not support push!");     // Catch: Exception -> L10
    L12:
        throw new IllegalArgumentException("context is null !");     // Catch: Exception -> L10
    L14:
        if (getPushCallback() == null) goto L18;
        getPushCallback().onRegister(-2, null);
        return;
    }

    @Override // com.heytap.mcssdk.b
    public void requestNotificationPermission() {
        checkContext();     // Catch: Exception -> L4
        bindMcsService(12313);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        LogUtil.e("mcssdk---", e);
    }

    @Override // com.heytap.mcssdk.b
    public void resumePush() {
        resumePush(null);
    }

    @Override // com.heytap.mcssdk.c
    public void resumePush(JSONObject r2) {
        checkAll();     // Catch: Exception -> L4
        startMcsService(12300, r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        LogUtil.e("mcssdk---", e);
    }

    @Override // com.heytap.mcssdk.b
    public void setAliases(List<String> r2) {
        setAliases(r2, null);
    }

    @Override // com.heytap.mcssdk.c
    public void setAliases(List<String> r2, JSONObject r3) {
        checkAll();     // Catch: Exception -> L9
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.size() == 0) goto L16;
        startMcsService(12292, CommandMessage.parseToString(r2), r3);     // Catch: Exception -> L9
        return;
    L16:
        return;
    L10:
        if (getPushCallback() == null) goto L17;
        getPushCallback().onSetAliases(-2, null);
        return;
    }

    public void setAppKeySecret(String r1, String r2) {
        this.mAppKey = r1;
        this.mAppSecret = r2;
    }

    @Override // com.heytap.mcssdk.b
    public void setNotificationType(int r2) {
        setNotificationType(r2, null);
    }

    @Override // com.heytap.mcssdk.c
    public void setNotificationType(int r2, JSONObject r3) {
        checkAll();     // Catch: Exception -> L4
        startMcsService(12307, String.valueOf(r2), r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        LogUtil.e("mcssdk---", e);
    }

    public void setPushCallback(PushCallback r1) {
        this.mPushCallback = r1;
    }

    @Override // com.heytap.mcssdk.b
    public void setPushTime(List<Integer> r8, int r9, int r10, int r11, int r12) {
        setPushTime(r8, r9, r10, r11, r12, null);
    }

    @Override // com.heytap.mcssdk.c
    public void setPushTime(List<Integer> r3, int r4, int r5, int r6, int r7, JSONObject r8) {
        checkAll();     // Catch: Exception -> L23
        if (r3 == null) goto L22;
        if (r3.size() <= 0) goto L22;
        if (r4 < 0) goto L22;
        if (r4 > 23) goto L22;
        if (r5 < 0) goto L22;
        if (r5 > 59) goto L22;
        if (r6 < r4) goto L22;
        if (r6 > 23) goto L22;
        if (r7 < r5) goto L22;
        if (r7 > 59) goto L22;
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L18 Exception -> L23
        r0.put("weekDays", CommandMessage.parseToString(r3));     // Catch: JSONException -> L18 Exception -> L23
        r0.put("startHour", r4);     // Catch: JSONException -> L18 Exception -> L23
        r0.put("startMin", r5);     // Catch: JSONException -> L18 Exception -> L23
        r0.put("endHour", r6);     // Catch: JSONException -> L18 Exception -> L23
        r0.put("endMin", r7);     // Catch: JSONException -> L18 Exception -> L23
        startMcsService(12298, r0.toString(), r8);     // Catch: JSONException -> L18 Exception -> L23
        return;
    L18:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L23
        return;
    L22:
        throw new IllegalArgumentException("params are not all right,please check params");     // Catch: Exception -> L23
    L23:
        e = move-exception;
        if (getPushCallback() == null) goto L31;
        getPushCallback().onSetPushTime(-2, e.getMessage());
        return;
    }

    @Override // com.heytap.mcssdk.b
    public void setRegisterID(String r1) {
        this.mRegisterID = r1;
    }

    @Override // com.heytap.mcssdk.b
    public void setTags(List<String> r2) {
        setTags(r2, null);
    }

    @Override // com.heytap.mcssdk.c
    public void setTags(List<String> r2, JSONObject r3) {
        checkAll();     // Catch: Exception -> L9
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.size() == 0) goto L16;
        startMcsService(12295, CommandMessage.parseToString(r2), r3);     // Catch: Exception -> L9
        return;
    L16:
        return;
    L10:
        if (getPushCallback() == null) goto L17;
        getPushCallback().onSetTags(-2, null);
        return;
    }

    @Override // com.heytap.mcssdk.b
    public void setUserAccount(String r2) {
        setUserAccount(r2, null);
    }

    @Override // com.heytap.mcssdk.c
    public void setUserAccount(String r2, JSONObject r3) {
        checkAll();     // Catch: Exception -> L4
        ArrayList r0 = new ArrayList();     // Catch: Exception -> L4
        r0.add(r2);     // Catch: Exception -> L4
        setUserAccounts(r0, r3);     // Catch: Exception -> L4
        return;
    L5:
        if (getPushCallback() == null) goto L10;
        getPushCallback().onSetUserAccounts(-2, null);
        return;
    }

    @Override // com.heytap.mcssdk.b
    public void setUserAccounts(List<String> r2) {
        setUserAccounts(r2, null);
    }

    @Override // com.heytap.mcssdk.c
    @Deprecated
    public void setUserAccounts(List<String> r2, JSONObject r3) {
        checkAll();     // Catch: Exception -> L9
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.size() == 0) goto L16;
        startMcsService(12301, CommandMessage.parseToString(r2), r3);     // Catch: Exception -> L9
        return;
    L16:
        return;
    L10:
        if (getPushCallback() == null) goto L17;
        getPushCallback().onSetUserAccounts(-2, null);
        return;
    }

    @Override // com.heytap.mcssdk.b
    public void unRegister() {
        unRegister(null);
    }

    public void unRegister(Context r1, String r2, String r3, JSONObject r4, PushCallback r5) {
        this.mAppKey = r2;
        this.mAppSecret = r3;
        this.mContext = r1.getApplicationContext();
        this.mPushCallback = r5;
        unRegister(r4);
    }

    @Override // com.heytap.mcssdk.c
    public void unRegister(JSONObject r2) {
        checkContext();     // Catch: Exception -> L4
        startMcsService(12290, r2);     // Catch: Exception -> L4
        return;
    L5:
        if (getPushCallback() == null) goto L10;
        getPushCallback().onUnRegister(-2);
        return;
    }

    @Override // com.heytap.mcssdk.b
    public void unsetAlias(String r2) {
        unsetAlias(r2, null);
    }

    @Override // com.heytap.mcssdk.c
    public void unsetAlias(String r2, JSONObject r3) {
        checkAll();     // Catch: Exception -> L4
        ArrayList r0 = new ArrayList();     // Catch: Exception -> L4
        r0.add(r2);     // Catch: Exception -> L4
        unsetAliases(r0, r3);     // Catch: Exception -> L4
        return;
    L5:
        if (getPushCallback() == null) goto L10;
        getPushCallback().onUnsetAliases(-2, null);
        return;
    }

    @Override // com.heytap.mcssdk.b
    public void unsetAliases(List<String> r2) {
        unsetAliases(r2, null);
    }

    @Override // com.heytap.mcssdk.c
    @Deprecated
    public void unsetAliases(List<String> r2, JSONObject r3) {
        checkAll();     // Catch: Exception -> L9
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.size() == 0) goto L16;
        startMcsService(12294, CommandMessage.parseToString(r2), r3);     // Catch: Exception -> L9
        return;
    L16:
        return;
    L10:
        if (getPushCallback() == null) goto L17;
        getPushCallback().onUnsetAliases(-2, null);
        return;
    }

    @Override // com.heytap.mcssdk.b
    public void unsetTags(List<String> r2) {
        unsetTags(r2, null);
    }

    @Override // com.heytap.mcssdk.c
    public void unsetTags(List<String> r2, JSONObject r3) {
        checkAll();     // Catch: Exception -> L9
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.size() == 0) goto L16;
        startMcsService(12297, CommandMessage.parseToString(r2), r3);     // Catch: Exception -> L9
        return;
    L16:
        return;
    L10:
        if (getPushCallback() == null) goto L17;
        getPushCallback().onUnsetTags(-2, null);
        return;
    }

    @Override // com.heytap.mcssdk.b
    public void unsetUserAccounts(List<String> r2) {
        unsetUserAccounts(r2, null);
    }

    @Override // com.heytap.mcssdk.c
    public void unsetUserAccounts(List<String> r2, JSONObject r3) {
        checkAll();     // Catch: Exception -> L9
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.size() == 0) goto L16;
        startMcsService(12303, CommandMessage.parseToString(r2), r3);     // Catch: Exception -> L9
        return;
    L16:
        return;
    L10:
        if (getPushCallback() == null) goto L17;
        getPushCallback().onUnsetUserAccounts(-2, null);
        return;
    }
}
