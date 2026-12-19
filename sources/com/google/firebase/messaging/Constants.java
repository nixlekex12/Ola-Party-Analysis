package com.google.firebase.messaging;

import android.os.Bundle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class Constants {
    public static final long WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS = 0;

    public static final class AnalyticsKeys {
        private AnalyticsKeys() {
        }
    }

    public static final class FirelogAnalytics {
        private FirelogAnalytics() {
        }
    }

    public static final class MessageNotificationKeys {
        private MessageNotificationKeys() {
        }
    }

    public static final class MessagePayloadKeys {
        private MessagePayloadKeys() {
        }

        public static androidx.collection.a<String, String> extractDeveloperDefinedPayload(Bundle r5) {
            androidx.collection.a<String, String> r0 = new androidx.collection.a();
            Iterator<String> r1 = r5.keySet().iterator();
        L4:
            if (r1.hasNext() == false) goto L18;
            String r2 = r1.next();
            Object r3 = r5.get(r2);
            if ((r3 instanceof String) == false) goto L4;
            String r4 = (String) r3;
            if (r2.startsWith("google.") == true) goto L4;
            if (r2.startsWith("gcm.") == true) goto L4;
            if (r2.equals(RemoteMessageConst.FROM) == true) goto L4;
            if (r2.equals(RemoteMessageConst.MSGTYPE) == true) goto L4;
            if (r2.equals("collapse_key") == true) goto L4;
            r0.put(r2, r4);
            goto L4
        L18:
            return r0;
        }
    }

    public static final class MessageTypes {
        private MessageTypes() {
        }
    }

    public static final class ScionAnalytics {

        public @interface MessageType {
        }

        private ScionAnalytics() {
        }
    }

    static {
        WAKE_LOCK_ACQUIRE_TIMEOUT_MILLIS = TimeUnit.MINUTES.toMillis(3);
    }

    private Constants() {
    }
}
