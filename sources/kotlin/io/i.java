package kotlin.io;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class i extends FilesKt__FileReadWriteKt {
    public i() {
    }

    @NotNull
    public static final f o(@NotNull File r1, @NotNull FileWalkDirection r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
        return new f(r1, r2);
    }

    public static /* synthetic */ f p(File r0, FileWalkDirection r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = FileWalkDirection.TOP_DOWN;
    L6:
        return o(r0, r1);
    }

    @NotNull
    public static final f q(@NotNull File r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return o(r1, FileWalkDirection.BOTTOM_UP);
    }

    @NotNull
    public static final f r(@NotNull File r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return o(r1, FileWalkDirection.TOP_DOWN);
    }
}
