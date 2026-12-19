package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class c {

    static class a extends androidx.media.b.C0073b {
        a(Context r1, b r2) {
            super(r1, r2);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadItem(String r3, MediaBrowserService.Result<MediaBrowser.MediaItem> r4) {
            ((b) this.a).d(r3, new androidx.media.b.c(r4));
        }
    }

    public interface b extends androidx.media.b.d {
        void d(String r1, androidx.media.b.c<Parcel> r2);
    }

    public static Object a(Context r1, b r2) {
        return new a(r1, r2);
    }
}
