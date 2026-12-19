package android.support.v4.media.session;

import android.media.MediaDescription;
import android.media.session.MediaSession;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class d {

    static class a {
        public static Object a(Object r1, long r2) {
            return new MediaSession.QueueItem((MediaDescription) r1, r2);
        }

        public static Object b(Object r0) {
            return ((MediaSession.QueueItem) r0).getDescription();
        }

        public static long c(Object r2) {
            return ((MediaSession.QueueItem) r2).getQueueId();
        }
    }

    public static Object a(Object r1) {
        if ((r1 instanceof MediaSession.Token) == false) goto L6;
        return r1;
    L6:
        throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
    }
}
