package com.yy.hiyo.videoprocess;

import android.graphics.RectF;
import android.text.TextUtils;
import com.ycloud.mediarecord.MediaBase;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import java.io.File;
import java.util.Locale;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MediaProcessor extends MediaBase {

    @NotNull
    private final j a;

    public MediaProcessor() {
        this.a = k.b(MediaProcessor$fileParentPath$2.INSTANCE);
    }

    public static /* synthetic */ void g(MediaProcessor r0, String r1, a r2, String r3) {
        i(r0, r1, r2, r3);
    }

    private static final void i(MediaProcessor r1, String r2, a r3, String r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$cmd");
        Intrinsics.checkNotNullParameter(r3, "$callback");
        Intrinsics.checkNotNullParameter(r4, "$path");
        if (r1.executeCmd(r2) == false) goto L5;
        r3.a(r4);
    L6:
        r1.release();
        return;
    L5:
        r3.b();
        goto L6
    }

    private final String j() {
        return (String) this.a.getValue();
    }

    public final void h(@NotNull String r6, @NotNull RectF r7, int r8, int r9, @Nullable final String r10, @NotNull final a r11) {
        Intrinsics.checkNotNullParameter(r6, "inputPath");
        Intrinsics.checkNotNullParameter(r7, "cropRect");
        Intrinsics.checkNotNullParameter(r11, "callback");
        final String r12 = String.format(Locale.US, "ffmpeg -i \"%s\" -vf \"crop=%d:%d:%d:%d,scale=w=%d:h=%d\" -y \"%s\"", new Object[]{r6, Integer.valueOf((int) r7.width()), Integer.valueOf((int) r7.height()), Integer.valueOf((int) r7.left), Integer.valueOf((int) r7.top), Integer.valueOf(r8), Integer.valueOf(r9), r10});
        Intrinsics.checkNotNullExpressionValue(r12, "format(\n            Loca…     outputPath\n        )");
        if (TextUtils.isEmpty(r10) == false) goto L5;
        r10 = j() + File.separator + System.currentTimeMillis() + '.' + w1.L(r6);
    L6:
        m.l("VideoProcessServiceImpl", "cropVideo:" + r12, new Object[0]);
        u.q(new c(this, r12, r11, r10));
        return;
    L5:
        Intrinsics.e(r10);
        goto L6
    }
}
