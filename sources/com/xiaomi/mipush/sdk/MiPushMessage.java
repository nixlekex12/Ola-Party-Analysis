package com.xiaomi.mipush.sdk;

import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MiPushMessage implements PushMessageHandler.a {
    private static final long serialVersionUID = 1;
    private String alias;
    private boolean arrived;
    private String category;
    private String content;
    private String description;
    private HashMap<String, String> extra;
    private boolean isNotified;
    private String messageId;
    private int messageType;
    private int notifyId;
    private int notifyType;
    private int passThrough;
    private String title;
    private String topic;
    private String userAccount;

    public MiPushMessage() {
        this.extra = new HashMap();
    }

    public static MiPushMessage fromBundle(Bundle r2) {
        MiPushMessage r0 = new MiPushMessage();
        r0.messageId = r2.getString("messageId");
        r0.messageType = r2.getInt("messageType");
        r0.passThrough = r2.getInt("passThrough");
        r0.alias = r2.getString("alias");
        r0.userAccount = r2.getString("user_account");
        r0.topic = r2.getString("topic");
        r0.content = r2.getString(RemoteMessageConst.Notification.CONTENT);
        r0.description = r2.getString("description");
        r0.title = r2.getString("title");
        r0.isNotified = r2.getBoolean("isNotified");
        r0.notifyId = r2.getInt(RemoteMessageConst.Notification.NOTIFY_ID);
        r0.notifyType = r2.getInt("notifyType");
        r0.category = r2.getString("category");
        r0.extra = (HashMap) r2.getSerializable("extra");
        return r0;
    }

    public String getAlias() {
        return this.alias;
    }

    public String getCategory() {
        return this.category;
    }

    public String getContent() {
        return this.content;
    }

    public String getDescription() {
        return this.description;
    }

    public Map<String, String> getExtra() {
        return this.extra;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public int getMessageType() {
        return this.messageType;
    }

    public int getNotifyId() {
        return this.notifyId;
    }

    public int getNotifyType() {
        return this.notifyType;
    }

    public int getPassThrough() {
        return this.passThrough;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTopic() {
        return this.topic;
    }

    public String getUserAccount() {
        return this.userAccount;
    }

    public boolean isArrivedMessage() {
        return this.arrived;
    }

    public boolean isNotified() {
        return this.isNotified;
    }

    public void setAlias(String r1) {
        this.alias = r1;
    }

    public void setArrivedMessage(boolean r1) {
        this.arrived = r1;
    }

    public void setCategory(String r1) {
        this.category = r1;
    }

    public void setContent(String r1) {
        this.content = r1;
    }

    public void setDescription(String r1) {
        this.description = r1;
    }

    public void setExtra(Map<String, String> r2) {
        this.extra.clear();
        if (r2 == null) goto L6;
        this.extra.putAll(r2);
        return;
    }

    public void setMessageId(String r1) {
        this.messageId = r1;
    }

    public void setMessageType(int r1) {
        this.messageType = r1;
    }

    public void setNotified(boolean r1) {
        this.isNotified = r1;
    }

    public void setNotifyId(int r1) {
        this.notifyId = r1;
    }

    public void setNotifyType(int r1) {
        this.notifyType = r1;
    }

    public void setPassThrough(int r1) {
        this.passThrough = r1;
    }

    public void setTitle(String r1) {
        this.title = r1;
    }

    public void setTopic(String r1) {
        this.topic = r1;
    }

    public void setUserAccount(String r1) {
        this.userAccount = r1;
    }

    public Bundle toBundle() {
        Bundle r0 = new Bundle();
        r0.putString("messageId", this.messageId);
        r0.putInt("passThrough", this.passThrough);
        r0.putInt("messageType", this.messageType);
        if (TextUtils.isEmpty(this.alias) == true) goto L6;
        r0.putString("alias", this.alias);
    L6:
        if (TextUtils.isEmpty(this.userAccount) == true) goto L9;
        r0.putString("user_account", this.userAccount);
    L9:
        if (TextUtils.isEmpty(this.topic) == true) goto L11;
        r0.putString("topic", this.topic);
    L11:
        r0.putString(RemoteMessageConst.Notification.CONTENT, this.content);
        if (TextUtils.isEmpty(this.description) == true) goto L15;
        r0.putString("description", this.description);
    L15:
        if (TextUtils.isEmpty(this.title) == true) goto L17;
        r0.putString("title", this.title);
    L17:
        r0.putBoolean("isNotified", this.isNotified);
        r0.putInt(RemoteMessageConst.Notification.NOTIFY_ID, this.notifyId);
        r0.putInt("notifyType", this.notifyType);
        if (TextUtils.isEmpty(this.category) == true) goto L20;
        r0.putString("category", this.category);
    L20:
        HashMap<String, String> r1 = this.extra;
        if (r1 == null) goto L23;
        r0.putSerializable("extra", r1);
    L23:
        return r0;
    }

    public String toString() {
        return "messageId={" + this.messageId + "},passThrough={" + this.passThrough + "},alias={" + this.alias + "},topic={" + this.topic + "},userAccount={" + this.userAccount + "},content={" + this.content + "},description={" + this.description + "},title={" + this.title + "},isNotified={" + this.isNotified + "},notifyId={" + this.notifyId + "},notifyType={" + this.notifyType + "}, category={" + this.category + "}, extra={" + this.extra + "}";
    }
}
