package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class a {

    /* JADX INFO: renamed from: android.support.v4.media.a$a, reason: collision with other inner class name */
    interface InterfaceC0011a {
        void a();

        void b();

        void onConnected();
    }

    static class b<T extends InterfaceC0011a> extends MediaBrowser.ConnectionCallback {
        protected final T a;

        public b(T r1) {
            this.a = r1;
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public void onConnected() {
            this.a.onConnected();
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public void onConnectionFailed() {
            this.a.b();
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public void onConnectionSuspended() {
            this.a.a();
        }
    }

    static class c {
        public static Object a(Object r0) {
            return ((MediaBrowser.MediaItem) r0).getDescription();
        }

        public static int b(Object r0) {
            return ((MediaBrowser.MediaItem) r0).getFlags();
        }
    }

    interface d {
        void a(@NonNull String r1, List<?> r2);

        void onError(@NonNull String r1);
    }

    static class e<T extends d> extends MediaBrowser.SubscriptionCallback {
        protected final T a;

        public e(T r1) {
            this.a = r1;
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onChildrenLoaded(@NonNull String r2, List<MediaBrowser.MediaItem> r3) {
            this.a.a(r2, r3);
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onError(@NonNull String r2) {
            this.a.onError(r2);
        }
    }

    public static void a(Object r0) {
        ((MediaBrowser) r0).connect();
    }

    public static Object b(Context r1, ComponentName r2, Object r3, Bundle r4) {
        return new MediaBrowser(r1, r2, (MediaBrowser.ConnectionCallback) r3, r4);
    }

    public static Object c(InterfaceC0011a r1) {
        return new b(r1);
    }

    public static Object d(d r1) {
        return new e(r1);
    }

    public static void e(Object r0) {
        ((MediaBrowser) r0).disconnect();
    }

    public static Bundle f(Object r0) {
        return ((MediaBrowser) r0).getExtras();
    }

    public static Object g(Object r0) {
        return ((MediaBrowser) r0).getSessionToken();
    }
}
