package org.chromium.base.compat;

import android.annotation.TargetApi;
import android.net.Uri;
import android.os.storage.StorageManager;
import java.io.File;
import org.chromium.base.annotations.VerifiesOnR;

/* JADX INFO: loaded from: classes10.dex */
@VerifiesOnR
@TargetApi(30)
public final class r {
    public static File a(StorageManager r0, Uri r1) {
        return q.a(p.a(r0, r1));
    }
}
