package tv.athena.klog.hide.util;

import java.io.File;
import java.util.Comparator;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class d implements Comparator<File> {
    private final Pattern a;

    public d() {
        this.a = Pattern.compile("(19|20)\\d{2}_[0-1][0-9]_[0-9]{2}_[0-9]{2}_[0-9]{2}");
    }

    public int a(@Nullable File r6, @Nullable File r7) {
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r7 != null) goto L11;
    L14:
        boolean r3 = true;
    L15:
        if (r2 == false) goto L18;
        if (r3 == false) goto L18;
        boolean r4 = true;
    L19:
        if (r4 == false) goto L21;
        return 0;
    L21:
        if (r2 == false) goto L23;
        return 1;
    L23:
        if (r3 == false) goto L26;
        return -1;
    L26:
        Long r0 = null;
        if (r7 == null) goto L29;
        Long r8 = Long.valueOf(r7.lastModified());
    L30:
        if (r8 != null) goto L32;
        Intrinsics.r();
    L32:
        long r1 = r8.longValue();
        if (r6 == null) goto L35;
        r0 = Long.valueOf(r6.lastModified());
    L35:
        if (r0 != null) goto L38;
        Intrinsics.r();
    L38:
        return (r1 > r0.longValue() ? 1 : (r1 == r0.longValue() ? 0 : -1));
    L29:
        r8 = null;
    L18:
        r4 = false;
        goto L19
    L11:
        if (r7.exists() == false) goto L14;
        r3 = false;
        goto L15
    L5:
        if (r6.exists() == false) goto L8;
        r2 = false;
        goto L9
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(File r1, File r2) {
        return a(r1, r2);
    }
}
