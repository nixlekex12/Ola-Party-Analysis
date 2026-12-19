package com.google.firebase.messaging;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "RemoteMessageCreator")
@SafeParcelable.Reserved({1})
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    Bundle bundle;
    private Map<String, String> data;
    private Notification notification;

    /* JADX INFO: renamed from: com.google.firebase.messaging.RemoteMessage$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private final Bundle bundle;
        private final Map<String, String> data;

        public Builder(@NonNull String r4) {
            Bundle r0 = new Bundle();
            this.bundle = r0;
            this.data = new androidx.collection.a();
            if (TextUtils.isEmpty(r4) == true) goto L7;
            r0.putString("google.to", r4);
            return;
        L7:
            throw new IllegalArgumentException("Invalid to: " + r4);
        }

        @NonNull
        public Builder addData(@NonNull String r2, @Nullable String r3) {
            this.data.put(r2, r3);
            return this;
        }

        @NonNull
        public RemoteMessage build() {
            Bundle r0 = new Bundle();
            Iterator<Map.Entry<String, String>> r1 = this.data.entrySet().iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            Map.Entry<String, String> r2 = r1.next();
            r0.putString(r2.getKey(), r2.getValue());
            goto L4
        L6:
            r0.putAll(this.bundle);
            this.bundle.remove(RemoteMessageConst.FROM);
            return new RemoteMessage(r0);
        }

        @NonNull
        public Builder clearData() {
            this.data.clear();
            return this;
        }

        @Nullable
        public String getCollapseKey() {
            return this.bundle.getString(RemoteMessageConst.MSGTYPE);
        }

        @NonNull
        public Map<String, String> getData() {
            return this.data;
        }

        @NonNull
        public String getMessageId() {
            return this.bundle.getString("google.message_id", "");
        }

        @Nullable
        public String getMessageType() {
            return this.bundle.getString(RemoteMessageConst.MSGTYPE);
        }

        @IntRange
        public int getTtl() {
            return Integer.parseInt(this.bundle.getString(RemoteMessageConst.MSGTYPE, "0"));
        }

        @NonNull
        public Builder setCollapseKey(@Nullable String r3) {
            this.bundle.putString("collapse_key", r3);
            return this;
        }

        @NonNull
        public Builder setData(@NonNull Map<String, String> r2) {
            this.data.clear();
            this.data.putAll(r2);
            return this;
        }

        @NonNull
        public Builder setMessageId(@NonNull String r3) {
            this.bundle.putString("google.message_id", r3);
            return this;
        }

        @NonNull
        public Builder setMessageType(@Nullable String r3) {
            this.bundle.putString(RemoteMessageConst.MSGTYPE, r3);
            return this;
        }

        @NonNull
        @ShowFirstParty
        public Builder setRawData(byte[] r3) {
            this.bundle.putByteArray("rawData", r3);
            return this;
        }

        @NonNull
        public Builder setTtl(@IntRange int r3) {
            this.bundle.putString("google.ttl", String.valueOf(r3));
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MessagePriority {
    }

    public static class Notification {
        private final String body;
        private final String[] bodyLocArgs;
        private final String bodyLocKey;
        private final String channelId;
        private final String clickAction;
        private final String color;
        private final boolean defaultLightSettings;
        private final boolean defaultSound;
        private final boolean defaultVibrateTimings;
        private final Long eventTime;
        private final String icon;
        private final String imageUrl;
        private final int[] lightSettings;
        private final Uri link;
        private final boolean localOnly;
        private final Integer notificationCount;
        private final Integer notificationPriority;
        private final String sound;
        private final boolean sticky;
        private final String tag;
        private final String ticker;
        private final String title;
        private final String[] titleLocArgs;
        private final String titleLocKey;
        private final long[] vibrateTimings;
        private final Integer visibility;

        private Notification(NotificationParams r3) {
            this.title = r3.getString("gcm.n.title");
            this.titleLocKey = r3.getLocalizationResourceForKey("gcm.n.title");
            this.titleLocArgs = getLocalizationArgs(r3, "gcm.n.title");
            this.body = r3.getString("gcm.n.body");
            this.bodyLocKey = r3.getLocalizationResourceForKey("gcm.n.body");
            this.bodyLocArgs = getLocalizationArgs(r3, "gcm.n.body");
            this.icon = r3.getString("gcm.n.icon");
            this.sound = r3.getSoundResourceName();
            this.tag = r3.getString("gcm.n.tag");
            this.color = r3.getString("gcm.n.color");
            this.clickAction = r3.getString("gcm.n.click_action");
            this.channelId = r3.getString("gcm.n.android_channel_id");
            this.link = r3.getLink();
            this.imageUrl = r3.getString("gcm.n.image");
            this.ticker = r3.getString("gcm.n.ticker");
            this.notificationPriority = r3.getInteger("gcm.n.notification_priority");
            this.visibility = r3.getInteger("gcm.n.visibility");
            this.notificationCount = r3.getInteger("gcm.n.notification_count");
            this.sticky = r3.getBoolean("gcm.n.sticky");
            this.localOnly = r3.getBoolean("gcm.n.local_only");
            this.defaultSound = r3.getBoolean("gcm.n.default_sound");
            this.defaultVibrateTimings = r3.getBoolean("gcm.n.default_vibrate_timings");
            this.defaultLightSettings = r3.getBoolean("gcm.n.default_light_settings");
            this.eventTime = r3.getLong("gcm.n.event_time");
            this.lightSettings = r3.getLightSettings();
            this.vibrateTimings = r3.getVibrateTimings();
        }

        /* synthetic */ Notification(NotificationParams r1, AnonymousClass1 r2) {
            this(r1);
        }

        private static String[] getLocalizationArgs(NotificationParams r2, String r3) {
            Object[] r4 = r2.getLocalizationArgsForKey(r3);
            if (r4 != null) goto L6;
            return null;
        L6:
            String[] r5 = new String[r4.length];
            int r0 = 0;
        L8:
            if (r0 >= r4.length) goto L10;
            r5[r0] = String.valueOf(r4[r0]);
            r0 = r0 + 1;
            goto L8
        L10:
            return r5;
        }

        @Nullable
        public String getBody() {
            return this.body;
        }

        @Nullable
        public String[] getBodyLocalizationArgs() {
            return this.bodyLocArgs;
        }

        @Nullable
        public String getBodyLocalizationKey() {
            return this.bodyLocKey;
        }

        @Nullable
        public String getChannelId() {
            return this.channelId;
        }

        @Nullable
        public String getClickAction() {
            return this.clickAction;
        }

        @Nullable
        public String getColor() {
            return this.color;
        }

        public boolean getDefaultLightSettings() {
            return this.defaultLightSettings;
        }

        public boolean getDefaultSound() {
            return this.defaultSound;
        }

        public boolean getDefaultVibrateSettings() {
            return this.defaultVibrateTimings;
        }

        @Nullable
        public Long getEventTime() {
            return this.eventTime;
        }

        @Nullable
        public String getIcon() {
            return this.icon;
        }

        @Nullable
        public Uri getImageUrl() {
            String r0 = this.imageUrl;
            if (r0 != null) goto L7;
            return null;
        L7:
            return Uri.parse(r0);
        }

        @Nullable
        public int[] getLightSettings() {
            return this.lightSettings;
        }

        @Nullable
        public Uri getLink() {
            return this.link;
        }

        public boolean getLocalOnly() {
            return this.localOnly;
        }

        @Nullable
        public Integer getNotificationCount() {
            return this.notificationCount;
        }

        @Nullable
        public Integer getNotificationPriority() {
            return this.notificationPriority;
        }

        @Nullable
        public String getSound() {
            return this.sound;
        }

        public boolean getSticky() {
            return this.sticky;
        }

        @Nullable
        public String getTag() {
            return this.tag;
        }

        @Nullable
        public String getTicker() {
            return this.ticker;
        }

        @Nullable
        public String getTitle() {
            return this.title;
        }

        @Nullable
        public String[] getTitleLocalizationArgs() {
            return this.titleLocArgs;
        }

        @Nullable
        public String getTitleLocalizationKey() {
            return this.titleLocKey;
        }

        @Nullable
        public long[] getVibrateTimings() {
            return this.vibrateTimings;
        }

        @Nullable
        public Integer getVisibility() {
            return this.visibility;
        }
    }

    static {
        CREATOR = new RemoteMessageCreator();
    }

    @SafeParcelable.Constructor
    public RemoteMessage(@SafeParcelable.Param(id = 2) Bundle r1) {
        this.bundle = r1;
    }

    private int getMessagePriority(String r2) {
        if ("high".equals(r2) == false) goto L7;
        return 1;
    L7:
        if ("normal".equals(r2) == false) goto L10;
        return 2;
    L10:
        return 0;
    }

    @Nullable
    public String getCollapseKey() {
        return this.bundle.getString("collapse_key");
    }

    @NonNull
    public Map<String, String> getData() {
        if (this.data != null) goto L6;
        this.data = Constants.MessagePayloadKeys.extractDeveloperDefinedPayload(this.bundle);
    L6:
        return this.data;
    }

    @Nullable
    public String getFrom() {
        return this.bundle.getString(RemoteMessageConst.FROM);
    }

    @Nullable
    public String getMessageId() {
        String r0 = this.bundle.getString("google.message_id");
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this.bundle.getString("message_id");
    }

    @Nullable
    public String getMessageType() {
        return this.bundle.getString(RemoteMessageConst.MSGTYPE);
    }

    @Nullable
    public Notification getNotification() {
        if (this.notification != null) goto L8;
        if (NotificationParams.isNotification(this.bundle) == false) goto L8;
        this.notification = new Notification(new NotificationParams(this.bundle), null);
    L8:
        return this.notification;
    }

    public int getOriginalPriority() {
        String r0 = this.bundle.getString("google.original_priority");
        if (r0 != null) goto L6;
        r0 = this.bundle.getString("google.priority");
    L6:
        return getMessagePriority(r0);
    }

    public int getPriority() {
        String r0 = this.bundle.getString("google.delivered_priority");
        if (r0 != null) goto L10;
        if ("1".equals(this.bundle.getString("google.priority_reduced")) == false) goto L8;
        return 2;
    L8:
        r0 = this.bundle.getString("google.priority");
    L10:
        return getMessagePriority(r0);
    }

    @Nullable
    @ShowFirstParty
    public byte[] getRawData() {
        return this.bundle.getByteArray("rawData");
    }

    @Nullable
    public String getSenderId() {
        return this.bundle.getString("google.c.sender.id");
    }

    public long getSentTime() {
        Object r0 = this.bundle.get("google.sent_time");
        if ((r0 instanceof Long) == false) goto L7;
        return ((Long) r0).longValue();
    L7:
        if ((r0 instanceof String) == false) goto L15;
        return Long.parseLong((String) r0);
    L10:
        Log.w("FirebaseMessaging", "Invalid sent time: " + r0);
        return 0;
    L15:
        return 0;
    }

    @Nullable
    public String getTo() {
        return this.bundle.getString("google.to");
    }

    public int getTtl() {
        Object r0 = this.bundle.get("google.ttl");
        if ((r0 instanceof Integer) == false) goto L7;
        return ((Integer) r0).intValue();
    L7:
        if ((r0 instanceof String) == false) goto L15;
        return Integer.parseInt((String) r0);
    L10:
        Log.w("FirebaseMessaging", "Invalid TTL: " + r0);
        return 0;
    L15:
        return 0;
    }

    void populateSendMessageIntent(Intent r2) {
        r2.putExtras(this.bundle);
    }

    @KeepForSdk
    public Intent toIntent() {
        Intent r0 = new Intent();
        r0.putExtras(this.bundle);
        return r0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r1, int r2) {
        RemoteMessageCreator.writeToParcel(this, r1, r2);
    }
}
