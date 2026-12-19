package android.support.v4.media;

import android.media.MediaDescription;
import android.net.Uri;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class f {

    static class a {
        public static void a(Object r0, Uri r1) {
            e.a((MediaDescription.Builder) r0, r1);
        }
    }

    public static Uri a(Object r0) {
        return d.a((MediaDescription) r0);
    }
}
