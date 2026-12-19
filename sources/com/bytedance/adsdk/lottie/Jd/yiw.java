package com.bytedance.adsdk.lottie.Jd;

import android.util.Pair;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class yiw {
    private final NB pvs;

    public yiw(NB r1) {
        this.pvs = r1;
    }

    private File icD(String r5) throws FileNotFoundException {
        File r0 = new File(pvs(), pvs(r5, vG.pvs, false));
        if (r0.exists() == false) goto L5;
        return r0;
    L5:
        File r1 = new File(pvs(), pvs(r5, vG.icD, false));
        if (r1.exists() == false) goto L8;
        return r1;
    L8:
        return null;
    }

    private File pvs() {
        File r0 = this.pvs.pvs();
        if (r0.isFile() == false) goto L6;
        r0.delete();
    L6:
        if (r0.exists() == true) goto L8;
        r0.mkdirs();
    L8:
        return r0;
    }

    private static String pvs(String r3, vG r4, boolean r5) {
        StringBuilder r0 = new StringBuilder("lottie_cache_");
        r0.append(r3.replaceAll("\\W+", ""));
        if (r5 == false) goto L5;
        String r6 = r4.pvs();
    L6:
        r0.append(r6);
        return r0.toString();
    L5:
        r6 = r4.vG;
        goto L6
    }

    @WorkerThread
    Pair<vG, InputStream> pvs(String r4) {
        File r5 = icD(r4);     // Catch: FileNotFoundException -> L13
        if (r5 != null) goto L6;
        return null;
    L6:
        FileInputStream r1 = new FileInputStream(r5);     // Catch: FileNotFoundException -> L13
        if (r5.getAbsolutePath().endsWith(".zip") == false) goto L10;
        vG r0 = vG.icD;
    L11:
        r5.getAbsolutePath();
        return new Pair(r0, r1);
    L10:
        r0 = vG.pvs;
    L13:
        return null;
    }

    File pvs(String r4, InputStream r5, vG r6) throws IOException {
        String r7 = pvs(r4, r6, true);
        File r8 = new File(pvs(), r7);
        FileOutputStream r9 = new FileOutputStream(r8);     // Catch: Throwable -> L16
        byte[] r0 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L13
    L6:
        int r1 = r5.read(r0);     // Catch: Throwable -> L13
        if (r1 == (-1)) goto L9;
        r9.write(r0, 0, r1);     // Catch: Throwable -> L13
        goto L6
    L9:
        r9.flush();     // Catch: Throwable -> L13
        r9.close();     // Catch: Throwable -> L16
        r5.close();
        return r8;
    L13:
        th = move-exception;
        r9.close();     // Catch: Throwable -> L16
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        r5.close();
        throw th;
    }

    void pvs(String r3, vG r4) {
        String r5 = pvs(r3, r4, true);
        File r6 = new File(pvs(), r5);
        File r0 = new File(r6.getAbsolutePath().replace(".temp", ""));
        boolean r7 = r6.renameTo(r0);
        r0.toString();
        if (r7 == true) goto L6;
        r6.getAbsolutePath();
        r0.getAbsolutePath();
        return;
    }
}
