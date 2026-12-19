package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class d {
    static Field a;

    static class a extends androidx.media.c.a {
        a(Context r1, c r2) {
            super(r1, r2);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String r3, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> r4, Bundle r5) {
            MediaSessionCompat.a(r5);
            ((c) this.a).a(r3, new b(r4), r5);
        }
    }

    static class b {
        MediaBrowserService.Result a;

        b(MediaBrowserService.Result r1) {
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

        public void b(List<Parcel> r3, int r4) {
            d.a.setInt(this.a, r4);     // Catch: IllegalAccessException -> L4
        L6:
            this.a.sendResult(a(r3));
            return;
        L4:
            e = move-exception;
            Log.w("MBSCompatApi26", e);
            goto L6
        }
    }

    public interface c extends androidx.media.c.b {
        void a(String r1, b r2, Bundle r3);
    }

    static {
        Field r0 = MediaBrowserService.Result.class.getDeclaredField("mFlags");     // Catch: NoSuchFieldException -> L4
        a = r0;     // Catch: NoSuchFieldException -> L4
        r0.setAccessible(true);     // Catch: NoSuchFieldException -> L4
        return;
    L4:
        e = move-exception;
        Log.w("MBSCompatApi26", e);
    }

    public static Object a(Context r1, c r2) {
        return new a(r1, r2);
    }
}
