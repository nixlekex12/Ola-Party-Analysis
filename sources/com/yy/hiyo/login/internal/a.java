package com.yy.hiyo.login.internal;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.login.b;
import com.yy.hiyo.login.security.setting.h;
import com.yy.hiyo.login.snapchat.f;
import com.yy.hiyo.login.tiktok.TikTokController;
import com.yy.socialplatformbase.data.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: com.yy.hiyo.login.internal.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC2055a implements Runnable {
        final /* synthetic */ h a;
        final /* synthetic */ long b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ String f;
        final /* synthetic */ String g;

        public RunnableC2055a(h r1, long r2, int r4, String r5, String r6, String r7) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // java.lang.Runnable
        public final void run() {
            h r0 = this.a;
            long r1 = this.b;
            int r3 = this.c;
            String r4 = this.d;
            String r5 = this.f;
            String r6 = "";
            if (r5 != null) goto L5;
            r5 = "";
        L5:
            String r7 = this.g;
            if (r7 == null) goto L9;
            r6 = r7;
        L9:
            r0.Y5(r1, r3, r4, r5, r6);
        }
    }

    public static final void a(@NotNull h r12, @NotNull b r13, long r14, @Nullable String r16, @Nullable String r17) {
        Intrinsics.checkNotNullParameter(r12, "<this>");
        Intrinsics.checkNotNullParameter(r13, "loginAdapter");
        if ((r13 instanceof com.yy.hiyo.login.google.a) == false) goto L6;
        int r6 = 6;
    L24:
        if (r6 != (-1)) goto L27;
        m.d("ThirdPartyProfileUploadService", "updateProfile abort, not support platform: " + r13, new Object[0]);
        return;
    L27:
        c r0 = r13.xO();
        if (r0 == null) goto L32;
        com.yy.socialplatformbase.data.b r1 = r0.a;
        if (r1 == null) goto L32;
        String r2 = r1.a;
    L33:
        if (r2 != null) goto L35;
        r2 = "";
    L35:
        u.T(new RunnableC2055a(r12, r14, r6, r2, r16, r17), 2000, com.yy.weight.extensions.a.C2724a.b.a());
        return;
    L32:
        r2 = null;
        goto L33
    L6:
        if ((r13 instanceof com.yy.hiyo.login.facebook.a) == false) goto L9;
        r6 = 5;
        goto L24
    L9:
        if ((r13 instanceof TikTokController) == false) goto L12;
        r6 = 31;
        goto L24
    L12:
        if ((r13 instanceof com.yy.hiyo.login.line.a) == false) goto L15;
        r6 = 1;
        goto L24
    L15:
        if ((r13 instanceof com.yy.hiyo.login.vk.a) == false) goto L18;
        r6 = 8;
        goto L24
    L18:
        if ((r13 instanceof f) == false) goto L21;
        r6 = 14;
        goto L24
    L21:
        if ((r13 instanceof com.yy.hiyo.login.hw.a) == false) goto L23;
        r6 = 19;
        goto L24
    L23:
        r6 = -1;
        goto L24
    }
}
