package androidx.media;

import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class b {

    static class a {
        final String a;
        final Bundle b;
    }

    /* JADX INFO: renamed from: androidx.media.b$b, reason: collision with other inner class name */
    static class C0073b extends MediaBrowserService {
        final d a;

        C0073b(Context r1, d r2) {
            attachBaseContext(r1);
            this.a = r2;
        }

        @Override // android.service.media.MediaBrowserService
        public MediaBrowserService.BrowserRoot onGetRoot(String r4, int r5, Bundle r6) {
            MediaSessionCompat.a(r6);
            d r0 = this.a;
            if (r6 != null) goto L5;
            Bundle r2 = null;
        L6:
            a r7 = r0.b(r4, r5, r2);
            if (r7 != null) goto L10;
            return null;
        L10:
            return new MediaBrowserService.BrowserRoot(r7.a, r7.b);
        L5:
            r2 = new Bundle(r6);
            goto L6
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String r3, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> r4) {
            this.a.c(r3, new c(r4));
        }
    }

    static class c<T> {
        MediaBrowserService.Result a;

        c(MediaBrowserService.Result r1) {
            this.a = r1;
        }

        List<MediaBrowser.MediaItem> a(List<Parcel> r4) {
            if (r4 != null) goto L5;
            return null;
        L5:
            ArrayList r0 = new ArrayList();
            Iterator<Parcel> r5 = r4.iterator();
        L7:
            if (r5.hasNext() == false) goto L9;
            Parcel r1 = r5.next();
            r1.setDataPosition(0);
            r0.add(MediaBrowser.MediaItem.CREATOR.createFromParcel(r1));
            r1.recycle();
            goto L7
        L9:
            return r0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void b(T r3) {
            if ((r3 instanceof List) == false) goto L6;
            this.a.sendResult(a((List) r3));
            return;
        L6:
            if ((r3 instanceof Parcel) == false) goto L8;
            Parcel r4 = (Parcel) r3;
            r4.setDataPosition(0);
            this.a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(r4));
            r4.recycle();
            return;
        L8:
            this.a.sendResult(null);
        }
    }

    public interface d {
        a b(String r1, int r2, Bundle r3);

        void c(String r1, c<List<Parcel>> r2);
    }

    public static Object a(Context r1, d r2) {
        return new C0073b(r1, r2);
    }

    public static IBinder b(Object r0, Intent r1) {
        return ((MediaBrowserService) r0).onBind(r1);
    }

    public static void c(Object r0) {
        ((MediaBrowserService) r0).onCreate();
    }
}
