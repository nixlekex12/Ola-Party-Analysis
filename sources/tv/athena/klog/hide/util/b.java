package tv.athena.klog.hide.util;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import tv.athena.klog.api.KLog;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b {
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final void b(File r7, ZipOutputStream r8, String r9) throws Exception {
        int r1 = 0;
        if (r7.isFile() == false) goto L9;
        r8.putNextEntry(new ZipEntry(r9));
        BufferedInputStream r10 = new BufferedInputStream(new FileInputStream(r7));
        byte[] r0 = new byte[Segment.SHARE_MINIMUM];
    L5:
        int r2 = r10.read(r0, 0, Segment.SHARE_MINIMUM);
        if (r2 == (-1)) goto L8;
        r8.write(r0, 0, r2);
        goto L5
    L8:
        r10.close();
    L21:
        r8.closeEntry();
        return;
    L9:
        File[] r11 = r7.listFiles();
        if (r11 != null) goto L12;
    L20:
        r8.putNextEntry(new ZipEntry(r9 + File.separator));
        goto L21
    L12:
        if (r11.length != 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == true) goto L20;
        int r4 = r11.length;
    L18:
        if (r1 >= r4) goto L25;
        File r5 = r11[r1];
        b r6 = a;
        Intrinsics.d(r5, "it");
        r6.b(r5, r8, r9 + File.separator + r5.getName());
        r1 = r1 + 1;
        goto L18
    L25:
        return;
    L14:
        r3 = false;
        goto L15
    }

    private final void c(ZipOutputStream r3, File r4, String r5) {
        File r0 = new File(r5);
        if (r3 != null) goto L16;
        r3 = new ZipOutputStream(new FileOutputStream(r0));
    L16:
        String r6 = r4.getName();     // Catch: Throwable -> L8 Exception -> L10
        Intrinsics.d(r6, "srcFile.name");     // Catch: Throwable -> L8 Exception -> L10
        b(r4, r3, r6);     // Catch: Throwable -> L8 Exception -> L10
    L7:
        r3.flush();
        r3.close();
        return;
    L8:
        th = move-exception;
        r3.flush();
        r3.close();
        throw th;
    L10:
        e = move-exception;
        KLog.e("LogCompress", "compressFile", e, new Object[0]);     // Catch: Throwable -> L8
        goto L7
    }

    private final void d(File r2, File r3) {
        if (r2.exists() == true) goto L5;
        return;
    L5:
        if (r3.exists() == false) goto L7;
        r3.delete();
    L7:
        r2.renameTo(r3);
    }

    public final void a(@NotNull File r13) {
        Intrinsics.g(r13, "srcFile");
        String r0 = r13.getName();
        String r7 = r13.getParent();
        StringBuilder r8 = new StringBuilder();
        r8.append(r7);
        String r9 = File.separator;
        r8.append(r9);
        Intrinsics.d(r0, "name");
        int r1 = h.h0(r0, ".txt", 0, false, 6, null);
        if (r0 == null) goto L7;
        String r2 = r0.substring(0, r1);
        Intrinsics.d(r2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        r8.append(r2);
        r8.append(".tmp");
        String r3 = r8.toString();
        c(null, r13, r3);
        File r14 = new File(r3);
        StringBuilder r10 = new StringBuilder();
        r10.append(r7);
        r10.append(r9);
        String r4 = r0.substring(0, h.h0(r0, ".txt", 0, false, 6, null));
        Intrinsics.d(r4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        r10.append(r4);
        r10.append(".zip");
        d(r14, new File(r10.toString()));
        return;
    L7:
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }
}
