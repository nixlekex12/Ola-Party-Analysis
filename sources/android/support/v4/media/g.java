package android.support.v4.media;

import android.media.MediaMetadata;
import android.os.Parcel;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class g {
    public static Object a(Parcel r1) {
        return MediaMetadata.CREATOR.createFromParcel(r1);
    }

    public static void b(Object r0, Parcel r1, int r2) {
        ((MediaMetadata) r0).writeToParcel(r1, r2);
    }
}
