package tv.athena.util;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class h {
    public static final h a = null;

    static {
        a = new h();
    }

    private h() {
    }

    private final File b(Context r5) {
        File r0 = r5.getExternalCacheDir();
        if (r0 != null) goto L5;
    L8:
        File r1 = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), RemoteMessageConst.DATA), r5.getPackageName()), "cache");
        if (r1.exists() == true) goto L13;
        if (r1.mkdirs() == true) goto L13;
        return null;
    L13:
        if (r1.canWrite() == false) goto L17;
        return r1;
    L17:
        return null;
    L5:
        if (r0.canWrite() == false) goto L8;
        return r5.getExternalCacheDir();
    }

    private final boolean c(Context r2) {
        if (r2.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public final File a(@NotNull Context r4) {
        Intrinsics.g(r4, "context");
        if (Build.VERSION.SDK_INT <= 28) goto L7;
        File r0 = r4.getExternalCacheDir();
        if (r0 == null) goto L7;
        return r0;
    L7:
        File r1 = r4.getCacheDir();
        Intrinsics.d(r1, "context.cacheDir");
        if (Intrinsics.c("mounted", Environment.getExternalStorageState()) == true) goto L10;
        return r1;
    L10:
        if (c(r4) == false) goto L16;
        File r5 = b(r4);
        if (r5 != null) goto L14;
        return r1;
    L14:
        return r5;
    L16:
        return r1;
    }
}
