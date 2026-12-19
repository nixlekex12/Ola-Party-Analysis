package com.yy.hiyo.videorecord;

import com.yy.base.utils.r;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class v {

    @NotNull
    public static final v a = null;

    static {
        a = new v();
    }

    private v() {
    }

    public final boolean a(@Nullable String r5) {
        if (r.e(r5) == true) goto L10;
        Intrinsics.e(r5);
        if (kotlin.text.h.U(r5, "com.live.party", false, 2, null) == true) goto L7;
        return false;
    L7:
        if (kotlin.text.h.U(r5, "bbs_crop", false, 2, null) == true) goto L9;
        return false;
    L9:
        return true;
    L10:
        return false;
    }

    @NotNull
    public final File b() {
        File r0 = com.yy.base.utils.filestorage.b.l().i("bbs_crop");
        File r1 = new File(r0.getAbsolutePath() + "/.nomedia");
    L7:
        e = move-exception;
        com.yy.base.logger.m.w("RecordFileUitls", "Empty Catch on createDir", new Object[]{e});
    L9:
        Intrinsics.e(r0);
        return r0;
    L4:
        if (r1.exists() == true) goto L9;
        r1.createNewFile();     // Catch: IOException -> L7
        goto L9
    }

    @NotNull
    public final File c(@Nullable String r5) {
        return new File(b(), "bbs_thub_" + com.yy.base.utils.n0.g(r5) + ".jpg");
    }
}
