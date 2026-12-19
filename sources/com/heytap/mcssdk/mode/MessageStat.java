package com.heytap.mcssdk.mode;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MessageStat {
    private String mAppPackage;
    private String mEventId;
    private long mEventTime;
    private String mGlobalId;
    private String mProperty;
    private String mTaskID;
    private int mType;

    public MessageStat() {
        this.mType = 4096;
        this.mEventTime = System.currentTimeMillis();
    }

    public MessageStat(int r8, String r9, String r10, String r11) {
        this(r8, r9, null, null, r10, r11);
    }

    public MessageStat(int r3, String r4, String r5, String r6, String r7, String r8) {
        this.mType = 4096;
        this.mEventTime = System.currentTimeMillis();
        setType(r3);
        setAppPackage(r4);
        setGlobalId(r5);
        setTaskID(r6);
        setEventId(r7);
        setProperty(r8);
    }

    public MessageStat(String r8, String r9) {
        this(4096, r8, null, null, r9, "");
    }

    public MessageStat(String r8, String r9, String r10) {
        this(4096, r8, null, null, r9, r10);
    }

    public static MessageStat parse(String r5) {
        MessageStat r1 = new MessageStat();
        JSONObject r2 = new JSONObject(r5);     // Catch: Exception -> L5
        r1.setType(r2.optInt("messageType", 0));     // Catch: Exception -> L5
        r1.setAppPackage(r2.optString("appPackage"));     // Catch: Exception -> L5
        r1.setEventId(r2.optString("eventID"));     // Catch: Exception -> L5
        r1.setGlobalId(r2.optString("globalID", ""));     // Catch: Exception -> L5
        r1.setTaskID(r2.optString("taskID", ""));     // Catch: Exception -> L5
        r1.setProperty(r2.optString("property", ""));     // Catch: Exception -> L5
        r1.setEventTime(r2.optLong("eventTime", System.currentTimeMillis()));     // Catch: Exception -> L5
        return r1;
    L5:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public String getAppPackage() {
        return this.mAppPackage;
    }

    public String getEventId() {
        return this.mEventId;
    }

    public long getEventTime() {
        return this.mEventTime;
    }

    public String getGlobalId() {
        return this.mGlobalId;
    }

    public String getProperty() {
        return this.mProperty;
    }

    public String getTaskID() {
        return this.mTaskID;
    }

    public int getType() {
        return this.mType;
    }

    public void setAppPackage(String r1) {
        this.mAppPackage = r1;
    }

    public void setEventId(String r1) {
        this.mEventId = r1;
    }

    public void setEventTime(long r1) {
        this.mEventTime = r1;
    }

    public void setGlobalId(String r1) {
        this.mGlobalId = r1;
    }

    public void setProperty(String r1) {
        this.mProperty = r1;
    }

    public void setTaskID(int r1) {
        this.mTaskID = String.valueOf(r1);
    }

    public void setTaskID(String r1) {
        this.mTaskID = r1;
    }

    public void setType(int r1) {
        this.mType = r1;
    }

    public String toJsonObject() {
        JSONObject r0 = new JSONObject();
        r0.putOpt("messageType", Integer.valueOf(this.mType));     // Catch: Exception -> L13
        r0.putOpt("eventID", this.mEventId);     // Catch: Exception -> L13
        r0.putOpt("appPackage", this.mAppPackage);     // Catch: Exception -> L13
        r0.putOpt("eventTime", Long.valueOf(this.mEventTime));     // Catch: Exception -> L13
        if (TextUtils.isEmpty(this.mGlobalId) == true) goto L7;
        r0.putOpt("globalID", this.mGlobalId);     // Catch: Exception -> L13
    L7:
        if (TextUtils.isEmpty(this.mTaskID) == true) goto L10;
        r0.putOpt("taskID", this.mTaskID);     // Catch: Exception -> L13
    L10:
        if (TextUtils.isEmpty(this.mProperty) == true) goto L16;
        r0.putOpt("property", this.mProperty);     // Catch: Exception -> L13
    L16:
        return r0.toString();
    L13:
        e = move-exception;
        e.printStackTrace();
        goto L16
    }
}
