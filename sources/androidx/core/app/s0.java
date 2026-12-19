package androidx.core.app;

import android.os.Bundle;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.drawable.IconCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class s0 {
    private static final Object a = null;
    private static final Object b = null;

    static {
        a = new Object();
        b = new Object();
    }

    static Bundle a(NotificationCompat.Action r4) {
        Bundle r0 = new Bundle();
        IconCompat r1 = r4.d();
        if (r1 == null) goto L5;
        int r2 = r1.m();
    L6:
        r0.putInt(RemoteMessageConst.Notification.ICON, r2);
        r0.putCharSequence("title", r4.h());
        r0.putParcelable("actionIntent", r4.a());
        if (r4.c() == null) goto L9;
        Bundle r3 = new Bundle(r4.c());
    L10:
        r3.putBoolean("android.support.allowGeneratedReplies", r4.b());
        r0.putBundle("extras", r3);
        r0.putParcelableArray("remoteInputs", c(r4.e()));
        r0.putBoolean("showsUserInterface", r4.g());
        r0.putInt("semanticAction", r4.f());
        return r0;
    L9:
        r3 = new Bundle();
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    private static Bundle b(RemoteInput r0) {
        new Bundle();
        throw null;
    }

    private static Bundle[] c(RemoteInput[] r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        Bundle[] r1 = new Bundle[r4.length];
        int r2 = 0;
    L7:
        if (r2 >= r4.length) goto L9;
        RemoteInput r3 = r4[r2];
        r1[r2] = b(null);
        r2 = r2 + 1;
        goto L7
    L9:
        return r1;
    }
}
