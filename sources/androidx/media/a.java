package androidx.media;

import android.os.Bundle;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class a {
    public static boolean a(Bundle r6, Bundle r7) {
        if (r6 != r7) goto L6;
        return true;
    L6:
        if (r6 == null) goto L8;
        if (r7 != null) goto L23;
        if (r6.getInt("android.media.browse.extra.PAGE", -1) == (-1)) goto L18;
    L20:
        return false;
    L18:
        if (r6.getInt("android.media.browse.extra.PAGE_SIZE", -1) != (-1)) goto L20;
        return true;
    L23:
        if (r6.getInt("android.media.browse.extra.PAGE", -1) == r7.getInt("android.media.browse.extra.PAGE", -1)) goto L25;
    L27:
        return false;
    L25:
        if (r6.getInt("android.media.browse.extra.PAGE_SIZE", -1) != r7.getInt("android.media.browse.extra.PAGE_SIZE", -1)) goto L27;
        return true;
    L8:
        if (r7.getInt("android.media.browse.extra.PAGE", -1) == (-1)) goto L10;
    L12:
        return false;
    L10:
        if (r7.getInt("android.media.browse.extra.PAGE_SIZE", -1) != (-1)) goto L12;
        return true;
    }
}
