package com.yy.hiyo.bbs.bussiness.publish;

import com.yy.appbase.service.ServiceManagerProxy;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    public static /* synthetic */ void a(String r0) {
        h(r0);
    }

    public static /* synthetic */ void b(String r0) {
        f(r0);
    }

    public static /* synthetic */ void c(String r0) {
        l(r0);
    }

    public static /* synthetic */ void d(String r0) {
        j(r0);
    }

    private static final void f(String r6) {
        n0 r0 = n0.j.a();
        Intrinsics.e(r6);
        String r1 = r0.r(r6, ".mp4");
        com.yy.base.logger.m.l("PreUploadVideo", "Video File size:" + (new File(r6).length() / ((long) Segment.SHARE_MINIMUM)) + "kb", new Object[0]);
        ((com.yy.appbase.service.z) ServiceManagerProxy.c().U(com.yy.appbase.service.z.class)).gO(r1);
    }

    private static final void h(String r6) {
        n0 r0 = n0.j.a();
        Intrinsics.e(r6);
        String r1 = r0.s(r6);
        com.yy.base.logger.m.l("PreUploadVideo", "Video File size:" + (new File(r6).length() / ((long) Segment.SHARE_MINIMUM)) + "kb", new Object[0]);
        ((com.yy.appbase.service.z) ServiceManagerProxy.c().U(com.yy.appbase.service.z.class)).gO(r1);
    }

    private static final void j(String r6) {
        n0 r0 = n0.j.a();
        Intrinsics.e(r6);
        String r1 = r0.r(r6, ".mp4");
        com.yy.base.logger.m.l("PreUploadVideo", "Video File size:" + (new File(r6).length() / ((long) Segment.SHARE_MINIMUM)) + "kb", new Object[0]);
        ((com.yy.appbase.service.z) ServiceManagerProxy.c().U(com.yy.appbase.service.z.class)).Va(r1, r6, false);
    }

    private static final void l(String r6) {
        n0 r0 = n0.j.a();
        Intrinsics.e(r6);
        String r1 = r0.s(r6);
        com.yy.base.logger.m.l("PreUploadVideo", "Video image File size:" + (new File(r6).length() / ((long) Segment.SHARE_MINIMUM)) + "kb", new Object[0]);
        ((com.yy.appbase.service.z) ServiceManagerProxy.c().U(com.yy.appbase.service.z.class)).Va(r1, r6, true);
    }

    public final void e(@Nullable final String r3) {
        if (com.yy.base.utils.p1.G(r3) == false) goto L5;
        com.yy.base.taskexecutor.u.q(new d(r3));
        return;
    L5:
        com.yy.base.logger.m.d("PreUploadVideo", "preUploadVideo mVideoPath is null", new Object[0]);
    }

    public final void g(@Nullable final String r3) {
        if (com.yy.base.utils.p1.G(r3) == false) goto L5;
        com.yy.base.taskexecutor.u.q(new c(r3));
        return;
    L5:
        com.yy.base.logger.m.d("PreUploadVideo", "preUploadVideo mCoverPath is null", new Object[0]);
    }

    public final void i(@Nullable final String r3) {
        if (com.yy.base.utils.p1.G(r3) == false) goto L5;
        com.yy.base.taskexecutor.u.q(new f(r3));
        return;
    L5:
        com.yy.base.logger.m.d("PreUploadVideo", "preUploadVideo mVideoPath is null", new Object[0]);
    }

    public final void k(@Nullable final String r3) {
        if (com.yy.base.utils.p1.G(r3) == false) goto L5;
        com.yy.base.taskexecutor.u.q(new e(r3));
        return;
    L5:
        com.yy.base.logger.m.d("PreUploadVideo", "preUploadVideo mCoverPath is null", new Object[0]);
    }
}
