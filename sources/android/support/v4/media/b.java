package android.support.v4.media;

import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class b {

    interface a extends android.support.v4.media.a.d {
        void b(@NonNull String r1, @NonNull Bundle r2);

        void c(@NonNull String r1, List<?> r2, @NonNull Bundle r3);
    }

    /* JADX INFO: renamed from: android.support.v4.media.b$b, reason: collision with other inner class name */
    static class C0012b<T extends a> extends android.support.v4.media.a.e<T> {
        C0012b(T r1) {
            super(r1);
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onChildrenLoaded(@NonNull String r2, List<MediaBrowser.MediaItem> r3, @NonNull Bundle r4) {
            MediaSessionCompat.a(r4);
            ((a) this.a).c(r2, r3, r4);
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onError(@NonNull String r2, @NonNull Bundle r3) {
            MediaSessionCompat.a(r3);
            ((a) this.a).b(r2, r3);
        }
    }

    static Object a(a r1) {
        return new C0012b(r1);
    }
}
