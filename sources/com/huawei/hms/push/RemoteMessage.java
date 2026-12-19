package com.huawei.hms.push;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.utils.DateUtil;
import com.huawei.hms.push.utils.JsonUtil;
import com.huawei.hms.support.api.push.PushException;
import com.huawei.hms.support.log.HMSLog;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class RemoteMessage implements Parcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = null;
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int PRIORITY_UNKNOWN = 0;
    public static final String[] a = null;
    public static final int[] b = null;
    public static final long[] c = null;
    public static final HashMap<String, Object> d = null;
    public static final HashMap<String, Object> e = null;
    public static final HashMap<String, Object> f = null;
    public static final HashMap<String, Object> g = null;
    public static final HashMap<String, Object> h = null;
    public Bundle i;
    public Notification j;

    public static class Builder {
        public final Bundle a;
        public final Map<String, String> b;

        public Builder(String r3) {
            Bundle r0 = new Bundle();
            this.a = r0;
            this.b = new HashMap();
            r0.putString(RemoteMessageConst.TO, r3);
        }

        public Builder addData(String r2, String r3) {
            if (r2 == null) goto L6;
            this.b.put(r2, r3);
            return this;
        L6:
            throw new IllegalArgumentException("add data failed, key is null.");
        }

        public RemoteMessage build() {
            Bundle r7 = new Bundle();
            JSONObject r8 = new JSONObject();
            Iterator<Map.Entry<String, String>> r9 = this.b.entrySet().iterator();     // Catch: JSONException -> L21
        L5:
            if (r9.hasNext() == false) goto L23;
            Map.Entry<String, String> r10 = r9.next();     // Catch: JSONException -> L21
            r8.put(r10.getKey(), r10.getValue());     // Catch: JSONException -> L21
            goto L5
        L23:
            String r11 = r8.toString();     // Catch: JSONException -> L19
            JSONObject r12 = new JSONObject();     // Catch: JSONException -> L19
            r12.put(RemoteMessageConst.COLLAPSE_KEY, this.a.getString(RemoteMessageConst.COLLAPSE_KEY));     // Catch: JSONException -> L19
            r12.put(RemoteMessageConst.TTL, this.a.getInt(RemoteMessageConst.TTL));     // Catch: JSONException -> L19
            r12.put(RemoteMessageConst.SEND_MODE, this.a.getInt(RemoteMessageConst.SEND_MODE));     // Catch: JSONException -> L19
            r12.put(RemoteMessageConst.RECEIPT_MODE, this.a.getInt(RemoteMessageConst.RECEIPT_MODE));     // Catch: JSONException -> L19
            JSONObject r1 = new JSONObject();     // Catch: JSONException -> L19
            if (r8.length() != 0) goto L11;
        L12:
            r1.put(RemoteMessageConst.MSGID, this.a.getString(RemoteMessageConst.MSGID));     // Catch: JSONException -> L19
            r12.put(RemoteMessageConst.MessageBody.MSG_CONTENT, r1);     // Catch: JSONException -> L19
            r7.putByteArray(RemoteMessageConst.MSGBODY, r12.toString().getBytes(x.a));     // Catch: JSONException -> L19
            r7.putString(RemoteMessageConst.TO, this.a.getString(RemoteMessageConst.TO));
            r7.putString(RemoteMessageConst.MSGTYPE, this.a.getString(RemoteMessageConst.MSGTYPE));
            return new RemoteMessage(r7);
        L11:
            r1.put(RemoteMessageConst.DATA, r11);     // Catch: JSONException -> L19
        L19:
            HMSLog.w("RemoteMessage", "JSONException: parse message body failed.");
            throw new PushException(PushException.EXCEPTION_SEND_FAILED);
        L21:
            HMSLog.w("RemoteMessage", "JSONException: parse data to json failed.");
            throw new PushException(PushException.EXCEPTION_SEND_FAILED);
        }

        public Builder clearData() {
            this.b.clear();
            return this;
        }

        public Builder setCollapseKey(String r3) {
            this.a.putString(RemoteMessageConst.COLLAPSE_KEY, r3);
            return this;
        }

        public Builder setData(Map<String, String> r4) {
            this.b.clear();
            Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            Map.Entry<String, String> r0 = r5.next();
            this.b.put(r0.getKey(), r0.getValue());
            goto L4
        L6:
            return this;
        }

        public Builder setMessageId(String r3) {
            this.a.putString(RemoteMessageConst.MSGID, r3);
            return this;
        }

        public Builder setMessageType(String r3) {
            this.a.putString(RemoteMessageConst.MSGTYPE, r3);
            return this;
        }

        public Builder setReceiptMode(int r3) {
            if (r3 == 1) goto L8;
            if (r3 == 0) goto L8;
            throw new IllegalArgumentException("receipt mode can only be 0 or 1.");
        L8:
            this.a.putInt(RemoteMessageConst.RECEIPT_MODE, r3);
            return this;
        }

        public Builder setSendMode(int r3) {
            if (r3 != 0) goto L4;
        L8:
            this.a.putInt(RemoteMessageConst.SEND_MODE, r3);
            return this;
        L4:
            if (r3 == 1) goto L8;
            throw new IllegalArgumentException("send mode can only be 0 or 1.");
        }

        public Builder setTtl(int r3) {
            if (r3 < 1) goto L9;
            if (r3 > 1296000) goto L9;
            this.a.putInt(RemoteMessageConst.TTL, r3);
            return this;
        L9:
            throw new IllegalArgumentException("ttl must be greater than or equal to 1 and less than or equal to 1296000");
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MessagePriority {
    }

    public static class Notification implements Serializable {
        public final long[] A;
        public final String B;
        public final String a;
        public final String b;
        public final String[] c;
        public final String d;
        public final String e;
        public final String[] f;
        public final String g;
        public final String h;
        public final String i;
        public final String j;
        public final String k;
        public final String l;
        public final String m;
        public final Uri n;
        public final int o;
        public final String p;
        public final int q;
        public final int r;
        public final int s;
        public final int[] t;
        public final String u;
        public final int v;
        public final String w;
        public final int x;
        public final String y;
        public final String z;

        public Notification(Bundle r4) {
            this.a = r4.getString(RemoteMessageConst.Notification.NOTIFY_TITLE);
            this.d = r4.getString(RemoteMessageConst.Notification.CONTENT);
            this.b = r4.getString(RemoteMessageConst.Notification.TITLE_LOC_KEY);
            this.e = r4.getString(RemoteMessageConst.Notification.BODY_LOC_KEY);
            this.c = r4.getStringArray(RemoteMessageConst.Notification.TITLE_LOC_ARGS);
            this.f = r4.getStringArray(RemoteMessageConst.Notification.BODY_LOC_ARGS);
            this.g = r4.getString(RemoteMessageConst.Notification.ICON);
            this.j = r4.getString(RemoteMessageConst.Notification.COLOR);
            this.h = r4.getString(RemoteMessageConst.Notification.SOUND);
            this.i = r4.getString(RemoteMessageConst.Notification.TAG);
            this.m = r4.getString(RemoteMessageConst.Notification.CHANNEL_ID);
            this.k = r4.getString(RemoteMessageConst.Notification.CLICK_ACTION);
            this.l = r4.getString(RemoteMessageConst.Notification.INTENT_URI);
            this.o = r4.getInt(RemoteMessageConst.Notification.NOTIFY_ID);
            String r0 = r4.getString(RemoteMessageConst.Notification.URL);
            if (TextUtils.isEmpty(r0) == true) goto L5;
            Uri r1 = Uri.parse(r0);
        L6:
            this.n = r1;
            this.p = r4.getString(RemoteMessageConst.Notification.NOTIFY_ICON);
            this.q = r4.getInt(RemoteMessageConst.Notification.DEFAULT_LIGHT_SETTINGS);
            this.r = r4.getInt(RemoteMessageConst.Notification.DEFAULT_SOUND);
            this.s = r4.getInt(RemoteMessageConst.Notification.DEFAULT_VIBRATE_TIMINGS);
            this.t = r4.getIntArray(RemoteMessageConst.Notification.LIGHT_SETTINGS);
            this.u = r4.getString(RemoteMessageConst.Notification.WHEN);
            this.v = r4.getInt(RemoteMessageConst.Notification.LOCAL_ONLY);
            this.w = r4.getString(RemoteMessageConst.Notification.BADGE_SET_NUM, null);
            this.x = r4.getInt(RemoteMessageConst.Notification.AUTO_CANCEL);
            this.y = r4.getString(RemoteMessageConst.Notification.PRIORITY, null);
            this.z = r4.getString(RemoteMessageConst.Notification.TICKER);
            this.A = r4.getLongArray(RemoteMessageConst.Notification.VIBRATE_TIMINGS);
            this.B = r4.getString(RemoteMessageConst.Notification.VISIBILITY, null);
            return;
        L5:
            r1 = null;
            goto L6
        }

        public /* synthetic */ Notification(Bundle r1, b r2) {
            this(r1);
        }

        public final Integer a(String r3) {
            if (r3 != null) goto L8;
        L6:
            return null;
        L8:
            return Integer.valueOf(r3);
        L5:
            HMSLog.w("RemoteMessage", "NumberFormatException: get " + r3 + " failed.");
            goto L6
        }

        public Integer getBadgeNumber() {
            return a(this.w);
        }

        public String getBody() {
            return this.d;
        }

        public String[] getBodyLocalizationArgs() {
            String[] r0 = this.f;
            if (r0 != null) goto L6;
            return new String[0];
        L6:
            return (String[]) r0.clone();
        }

        public String getBodyLocalizationKey() {
            return this.e;
        }

        public String getChannelId() {
            return this.m;
        }

        public String getClickAction() {
            return this.k;
        }

        public String getColor() {
            return this.j;
        }

        public String getIcon() {
            return this.g;
        }

        public Uri getImageUrl() {
            String r0 = this.p;
            if (r0 != null) goto L6;
            return null;
        L6:
            return Uri.parse(r0);
        }

        public Integer getImportance() {
            return a(this.y);
        }

        public String getIntentUri() {
            return this.l;
        }

        public int[] getLightSettings() {
            int[] r0 = this.t;
            if (r0 != null) goto L6;
            return new int[0];
        L6:
            return (int[]) r0.clone();
        }

        public Uri getLink() {
            return this.n;
        }

        public int getNotifyId() {
            return this.o;
        }

        public String getSound() {
            return this.h;
        }

        public String getTag() {
            return this.i;
        }

        public String getTicker() {
            return this.z;
        }

        public String getTitle() {
            return this.a;
        }

        public String[] getTitleLocalizationArgs() {
            String[] r0 = this.c;
            if (r0 != null) goto L6;
            return new String[0];
        L6:
            return (String[]) r0.clone();
        }

        public String getTitleLocalizationKey() {
            return this.b;
        }

        public long[] getVibrateConfig() {
            long[] r0 = this.A;
            if (r0 != null) goto L6;
            return new long[0];
        L6:
            return (long[]) r0.clone();
        }

        public Integer getVisibility() {
            return a(this.B);
        }

        public Long getWhen() {
            if (TextUtils.isEmpty(this.u) == false) goto L11;
        L9:
            return null;
        L11:
        L13:
            return Long.valueOf(DateUtil.parseUtcToMillisecond(this.u));
        L6:
            String r1 = "StringIndexOutOfBoundsException: parse when failed.";
        L8:
            HMSLog.w("RemoteMessage", r1);
        L7:
            r1 = "ParseException: parse when failed.";
            goto L8
        }

        public boolean isAutoCancel() {
            if (this.x == 1) goto L7;
            return false;
        L7:
            return true;
        }

        public boolean isDefaultLight() {
            if (this.q == 1) goto L7;
            return false;
        L7:
            return true;
        }

        public boolean isDefaultSound() {
            if (this.r == 1) goto L7;
            return false;
        L7:
            return true;
        }

        public boolean isDefaultVibrate() {
            if (this.s == 1) goto L7;
            return false;
        L7:
            return true;
        }

        public boolean isLocalOnly() {
            if (this.v == 1) goto L7;
            return false;
        L7:
            return true;
        }
    }

    static {
        String[] r2 = new String[0];
        a = r2;
        int[] r3 = new int[0];
        b = r3;
        long[] r0 = new long[0];
        c = r0;
        HashMap<String, Object> r4 = new HashMap(8);
        d = r4;
        r4.put(RemoteMessageConst.FROM, "");
        r4.put(RemoteMessageConst.COLLAPSE_KEY, "");
        r4.put(RemoteMessageConst.SEND_TIME, "");
        r4.put(RemoteMessageConst.TTL, 86400);
        r4.put(RemoteMessageConst.URGENCY, 2);
        r4.put(RemoteMessageConst.ORI_URGENCY, 2);
        r4.put(RemoteMessageConst.SEND_MODE, 0);
        r4.put(RemoteMessageConst.RECEIPT_MODE, 0);
        HashMap<String, Object> r1 = new HashMap(8);
        e = r1;
        r1.put(RemoteMessageConst.Notification.TITLE_LOC_KEY, "");
        r1.put(RemoteMessageConst.Notification.BODY_LOC_KEY, "");
        r1.put(RemoteMessageConst.Notification.NOTIFY_ICON, "");
        r1.put(RemoteMessageConst.Notification.TITLE_LOC_ARGS, r2);
        r1.put(RemoteMessageConst.Notification.BODY_LOC_ARGS, r2);
        r1.put(RemoteMessageConst.Notification.TICKER, "");
        r1.put(RemoteMessageConst.Notification.NOTIFY_TITLE, "");
        r1.put(RemoteMessageConst.Notification.CONTENT, "");
        HashMap<String, Object> r5 = new HashMap(8);
        f = r5;
        r5.put(RemoteMessageConst.Notification.ICON, "");
        r5.put(RemoteMessageConst.Notification.COLOR, "");
        r5.put(RemoteMessageConst.Notification.SOUND, "");
        r5.put(RemoteMessageConst.Notification.DEFAULT_LIGHT_SETTINGS, 1);
        r5.put(RemoteMessageConst.Notification.LIGHT_SETTINGS, r3);
        r5.put(RemoteMessageConst.Notification.DEFAULT_SOUND, 1);
        r5.put(RemoteMessageConst.Notification.DEFAULT_VIBRATE_TIMINGS, 1);
        r5.put(RemoteMessageConst.Notification.VIBRATE_TIMINGS, r0);
        HashMap<String, Object> r6 = new HashMap(8);
        g = r6;
        r6.put(RemoteMessageConst.Notification.TAG, "");
        r6.put(RemoteMessageConst.Notification.WHEN, "");
        r6.put(RemoteMessageConst.Notification.LOCAL_ONLY, 1);
        r6.put(RemoteMessageConst.Notification.BADGE_SET_NUM, "");
        r6.put(RemoteMessageConst.Notification.PRIORITY, "");
        r6.put(RemoteMessageConst.Notification.AUTO_CANCEL, 1);
        r6.put(RemoteMessageConst.Notification.VISIBILITY, "");
        r6.put(RemoteMessageConst.Notification.CHANNEL_ID, "");
        HashMap<String, Object> r7 = new HashMap(3);
        h = r7;
        r7.put(RemoteMessageConst.Notification.CLICK_ACTION, "");
        r7.put(RemoteMessageConst.Notification.INTENT_URI, "");
        r7.put(RemoteMessageConst.Notification.URL, "");
        CREATOR = new b();
    }

    public RemoteMessage(Bundle r1) {
        this.i = a(r1);
    }

    public RemoteMessage(Parcel r2) {
        this.i = r2.readBundle();
        this.j = (Notification) r2.readSerializable();
    }

    public static JSONObject a(JSONObject r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return r1.optJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);
    }

    public static JSONObject b(Bundle r1) {
        return new JSONObject(w.a(r1.getByteArray(RemoteMessageConst.MSGBODY)));
    L5:
        HMSLog.w("RemoteMessage", "JSONException:parse message body failed.");
        return null;
    }

    public static JSONObject b(JSONObject r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return r1.optJSONObject(RemoteMessageConst.MessageBody.NOTIFY_DETAIL);
    }

    public static JSONObject c(JSONObject r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return r1.optJSONObject(RemoteMessageConst.MessageBody.PARAM);
    }

    public static JSONObject d(JSONObject r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return r1.optJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
    }

    public final Bundle a(Bundle r14) {
        Bundle r0 = new Bundle();
        JSONObject r2 = b(r14);
        JSONObject r3 = a(r2);
        String r5 = JsonUtil.getString(r3, RemoteMessageConst.DATA, null);
        r0.putString(RemoteMessageConst.ANALYTIC_INFO, JsonUtil.getString(r3, RemoteMessageConst.ANALYTIC_INFO, null));
        r0.putString(RemoteMessageConst.DEVICE_TOKEN, r14.getString(RemoteMessageConst.DEVICE_TOKEN));
        JSONObject r6 = d(r3);
        JSONObject r7 = b(r6);
        JSONObject r8 = c(r6);
        if (r14.getInt(RemoteMessageConst.INPUT_TYPE) == 1) goto L5;
    L8:
        String r10 = r14.getString(RemoteMessageConst.TO);
        String r15 = r14.getString(RemoteMessageConst.MSGTYPE);
        String r4 = JsonUtil.getString(r3, RemoteMessageConst.MSGID, null);
        r0.putString(RemoteMessageConst.TO, r10);
        r0.putString(RemoteMessageConst.DATA, r5);
        r0.putString(RemoteMessageConst.MSGID, r4);
        r0.putString(RemoteMessageConst.MSGTYPE, r15);
        JsonUtil.transferJsonObjectToBundle(r2, r0, d);
        r0.putBundle(RemoteMessageConst.NOTIFICATION, a(r2, r3, r6, r7, r8));
        return r0;
    L5:
        if (s.a(r3, r6, r5) == false) goto L8;
        r0.putString(RemoteMessageConst.DATA, w.a(r14.getByteArray(RemoteMessageConst.MSGBODY)));
        return r0;
    }

    public final Bundle a(JSONObject r3, JSONObject r4, JSONObject r5, JSONObject r6, JSONObject r7) {
        Bundle r0 = new Bundle();
        JsonUtil.transferJsonObjectToBundle(r5, r0, e);
        JsonUtil.transferJsonObjectToBundle(r6, r0, f);
        JsonUtil.transferJsonObjectToBundle(r3, r0, g);
        JsonUtil.transferJsonObjectToBundle(r7, r0, h);
        r0.putInt(RemoteMessageConst.Notification.NOTIFY_ID, JsonUtil.getInt(r4, RemoteMessageConst.Notification.NOTIFY_ID, 0));
        return r0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String getAnalyticInfo() {
        return this.i.getString(RemoteMessageConst.ANALYTIC_INFO);
    }

    public Map<String, String> getAnalyticInfoMap() {
        HashMap r0 = new HashMap();
        String r1 = this.i.getString(RemoteMessageConst.ANALYTIC_INFO);
        if (r1 != null) goto L5;
    L12:
        return r0;
    L5:
        if (r1.trim().isEmpty() == true) goto L12;
        JSONObject r2 = new JSONObject(r1);     // Catch: JSONException -> L11
        Iterator<String> r3 = r2.keys();     // Catch: JSONException -> L11
    L8:
        if (r3.hasNext() == false) goto L12;
        String r4 = String.valueOf(r3.next());     // Catch: JSONException -> L11
        r0.put(r4, String.valueOf(r2.get(r4)));     // Catch: JSONException -> L11
    L11:
        HMSLog.w("RemoteMessage", "JSONException: get analyticInfo from map failed.");
        goto L12
    }

    public String getCollapseKey() {
        return this.i.getString(RemoteMessageConst.COLLAPSE_KEY);
    }

    public String getData() {
        return this.i.getString(RemoteMessageConst.DATA);
    }

    public Map<String, String> getDataOfMap() {
        HashMap r0 = new HashMap();
        String r1 = this.i.getString(RemoteMessageConst.DATA);
        if (r1 != null) goto L5;
    L12:
        return r0;
    L5:
        if (r1.trim().isEmpty() == true) goto L12;
        JSONObject r2 = new JSONObject(r1);     // Catch: JSONException -> L11
        Iterator<String> r3 = r2.keys();     // Catch: JSONException -> L11
    L8:
        if (r3.hasNext() == false) goto L12;
        String r4 = String.valueOf(r3.next());     // Catch: JSONException -> L11
        r0.put(r4, String.valueOf(r2.get(r4)));     // Catch: JSONException -> L11
    L11:
        HMSLog.w("RemoteMessage", "JSONException: get data from map failed");
        goto L12
    }

    public String getFrom() {
        return this.i.getString(RemoteMessageConst.FROM);
    }

    public String getMessageId() {
        return this.i.getString(RemoteMessageConst.MSGID);
    }

    public String getMessageType() {
        return this.i.getString(RemoteMessageConst.MSGTYPE);
    }

    public Notification getNotification() {
        Bundle r0 = this.i.getBundle(RemoteMessageConst.NOTIFICATION);
        b r2 = null;
        if (this.j != null) goto L7;
        if (r0 == null) goto L7;
        this.j = new Notification(r0, r2);
    L7:
        if (this.j != null) goto L10;
        this.j = new Notification(new Bundle(), r2);
    L10:
        return this.j;
    }

    public int getOriginalUrgency() {
        int r0 = this.i.getInt(RemoteMessageConst.ORI_URGENCY);
        if (r0 != 1) goto L5;
        return r0;
    L5:
        if (r0 == 2) goto L9;
        return 0;
    L9:
        return r0;
    }

    public int getReceiptMode() {
        return this.i.getInt(RemoteMessageConst.RECEIPT_MODE);
    }

    public int getSendMode() {
        return this.i.getInt(RemoteMessageConst.SEND_MODE);
    }

    public long getSentTime() {
    L9:
        HMSLog.w("RemoteMessage", "NumberFormatException: get sendTime error.");
        return 0;
    L5:
        String r2 = this.i.getString(RemoteMessageConst.SEND_TIME);     // Catch: NumberFormatException -> L9
        if (TextUtils.isEmpty(r2) == true) goto L13;
        return Long.parseLong(r2);
    L13:
        return 0;
    }

    public String getTo() {
        return this.i.getString(RemoteMessageConst.TO);
    }

    public String getToken() {
        return this.i.getString(RemoteMessageConst.DEVICE_TOKEN);
    }

    public int getTtl() {
        return this.i.getInt(RemoteMessageConst.TTL);
    }

    public int getUrgency() {
        int r0 = this.i.getInt(RemoteMessageConst.URGENCY);
        if (r0 != 1) goto L5;
        return r0;
    L5:
        if (r0 == 2) goto L9;
        return 0;
    L9:
        return r0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r1, int r2) {
        r1.writeBundle(this.i);
        r1.writeSerializable(this.j);
    }
}
