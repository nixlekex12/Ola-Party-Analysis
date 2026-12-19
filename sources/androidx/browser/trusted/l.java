package androidx.browser.trusted;

import android.app.Notification;
import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    static class a {
        public final Parcelable[] a;

        a(Parcelable[] r1) {
            this.a = r1;
        }

        public Bundle a() {
            Bundle r0 = new Bundle();
            r0.putParcelableArray("android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS", this.a);
            return r0;
        }
    }

    static class b {
        public final String a;
        public final int b;

        b(String r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public static b a(Bundle r3) {
            l.a(r3, "android.support.customtabs.trusted.PLATFORM_TAG");
            l.a(r3, "android.support.customtabs.trusted.PLATFORM_ID");
            return new b(r3.getString("android.support.customtabs.trusted.PLATFORM_TAG"), r3.getInt("android.support.customtabs.trusted.PLATFORM_ID"));
        }
    }

    static class c {
        public final String a;

        c(String r1) {
            this.a = r1;
        }

        public static c a(Bundle r2) {
            l.a(r2, "android.support.customtabs.trusted.CHANNEL_NAME");
            return new c(r2.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
        }
    }

    static class d {
        public final String a;
        public final int b;
        public final Notification c;
        public final String d;

        d(String r1, int r2, Notification r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static d a(Bundle r5) {
            l.a(r5, "android.support.customtabs.trusted.PLATFORM_TAG");
            l.a(r5, "android.support.customtabs.trusted.PLATFORM_ID");
            l.a(r5, "android.support.customtabs.trusted.NOTIFICATION");
            l.a(r5, "android.support.customtabs.trusted.CHANNEL_NAME");
            return new d(r5.getString("android.support.customtabs.trusted.PLATFORM_TAG"), r5.getInt("android.support.customtabs.trusted.PLATFORM_ID"), (Notification) r5.getParcelable("android.support.customtabs.trusted.NOTIFICATION"), r5.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
        }
    }

    static class e {
        public final boolean a;

        e(boolean r1) {
            this.a = r1;
        }

        public Bundle a() {
            Bundle r0 = new Bundle();
            r0.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", this.a);
            return r0;
        }
    }

    static void a(Bundle r2, String r3) {
        if (r2.containsKey(r3) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Bundle must contain " + r3);
    }
}
