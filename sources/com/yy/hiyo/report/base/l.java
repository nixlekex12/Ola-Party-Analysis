package com.yy.hiyo.report.base;

import com.yy.appbase.http.CommonHttpHeader;
import com.yy.base.utils.n0;
import com.yy.base.utils.r;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.inform.srv.mgr.ReportReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class l {

    @NotNull
    public static final l a = null;

    static {
        a = new l();
    }

    private l() {
    }

    @JvmStatic
    @NotNull
    public static final String a(int r2, long r3, long r5, @NotNull List<String> r7, @NotNull List<String> r8, @NotNull List<String> r9, @NotNull List<String> r10) {
        Intrinsics.checkNotNullParameter(r7, "reportPictures");
        Intrinsics.checkNotNullParameter(r8, "reportTexts");
        Intrinsics.checkNotNullParameter(r9, "reportAudios");
        Intrinsics.checkNotNullParameter(r10, "reportVideos");
        String r4 = n0.g(CommonHttpHeader.getAuthToken() + r2 + r3 + r5 + r.c(r7) + r.c(r8) + r.c(r9) + r.c(r10));
        Intrinsics.checkNotNullExpressionValue(r4, "getMD5String(builder.toString())");
        return r4;
    }

    @JvmStatic
    public static final void b(@NotNull ReportReq.Builder r10) {
        Intrinsics.checkNotNullParameter(r10, "reqBuilder");
        int r1 = r10.report_type;
        long r2 = r10.t_uid;
        long r4 = r10.report_t;
        List<String> r6 = r10.imgs;
        Intrinsics.checkNotNullExpressionValue(r6, "reqBuilder.imgs");
        List<String> r7 = r10.texts;
        Intrinsics.checkNotNullExpressionValue(r7, "reqBuilder.texts");
        List<String> r8 = r10.audios;
        Intrinsics.checkNotNullExpressionValue(r8, "reqBuilder.audios");
        List<String> r9 = r10.videos;
        Intrinsics.checkNotNullExpressionValue(r9, "reqBuilder.videos");
        r10.sign = a(r1, r2, r4, r6, r7, r8, r9);
    }
}
