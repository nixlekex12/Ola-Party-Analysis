package com.inmobi.media;

import android.content.Context;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class m5 implements l5 {

    @Nullable
    public rb a;

    @Nullable
    public dd b;

    public m5(@NotNull Context r12, double r13, @NotNull i7 r15, boolean r16, boolean r17, int r18, long r19, boolean r21) {
        Intrinsics.checkNotNullParameter(r12, "context");
        Intrinsics.checkNotNullParameter(r15, "logLevel");
        if (r17 == true) goto L6;
        this.b = new dd();
    L6:
        if (r16 == true) goto L10;
        rb r1 = new rb(r12, r13, r15, r19, r18, r21);
        this.a = r1;
        q7.a r2 = q7.a;
        Intrinsics.e(r1);
        r2.b(r1);
        return;
    }

    @Override // com.inmobi.media.l5
    public void a() {
        rb r0 = this.a;
        if (r0 == null) goto L6;
        r0.b();
    L6:
        q7.a.a(this.a);
    }

    @Override // com.inmobi.media.l5
    public void a(@NotNull l5.a r5) {
        Intrinsics.checkNotNullParameter(r5, "config");
        rb r1 = this.a;
        if (r1 == null) goto L10;
        Intrinsics.checkNotNullParameter(r5, "config");
        if (r1.i.get() == true) goto L11;
        k7 r0 = r1.e;
        i7 r2 = r5.a;
        r0.getClass();
        Intrinsics.checkNotNullParameter(r2, "logLevel");
        r0.a = r2;
        rc r3 = r1.f;
        r3.a = r5.b;
        return;
    L11:
        return;
    }

    @Override // com.inmobi.media.l5
    public void a(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
        rb r2 = this.a;
        if (r2 == null) goto L7;
        r2.a(i7.a, r5, r6);
    L7:
        if (this.b == null) goto L11;
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
        return;
    }

    @Override // com.inmobi.media.l5
    public void a(@NotNull String r8, @NotNull String r9, @NotNull Exception r10) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r10, "error");
        rb r3 = this.a;
        if (r3 == null) goto L7;
        r3.a(i7.c, r8, r9 + "\nError: " + kotlin.e.b(r10));
    L7:
        if (this.b == null) goto L11;
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r10, "error");
        return;
    }

    @Override // com.inmobi.media.l5
    public void a(boolean r3) {
        rb r0 = this.a;
        if (r0 != null) goto L6;
    L9:
        if (r3 == true) goto L20;
        rb r4 = this.a;
        boolean r1 = true;
        if (r4 != null) goto L14;
    L16:
        r1 = false;
    L17:
        if (r1 == true) goto L21;
        q7.a.a(this.a);
        this.a = null;
        return;
    L21:
        return;
    L14:
        if (r4.f.a() != true) goto L16;
    L20:
        return;
    L6:
        if (r0.i.get() == true) goto L9;
        r0.d = r3;
        goto L9
    }

    @Override // com.inmobi.media.l5
    public void b() {
        rb r0 = this.a;
        if (r0 == null) goto L7;
        r0.a();
        return;
    }

    @Override // com.inmobi.media.l5
    public void b(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
        rb r2 = this.a;
        if (r2 == null) goto L7;
        r2.a(i7.c, r5, r6);
    L7:
        if (this.b == null) goto L11;
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
        return;
    }

    @Override // com.inmobi.media.l5
    public void c(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
        rb r2 = this.a;
        if (r2 == null) goto L7;
        r2.a(i7.b, r5, r6);
    L7:
        if (this.b == null) goto L11;
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
        return;
    }

    @Override // com.inmobi.media.l5
    public void d(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "key");
        Intrinsics.checkNotNullParameter(r5, "value");
        rb r2 = this.a;
        if (r2 == null) goto L10;
        Intrinsics.checkNotNullParameter(r4, "key");
        Intrinsics.checkNotNullParameter(r5, "value");
        if (r2.i.get() == true) goto L11;
        r2.h.put(r4, r5);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.media.l5
    public void e(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
        rb r2 = this.a;
        if (r2 == null) goto L7;
        r2.a(i7.d, r5, r6);
    L7:
        if (this.b == null) goto L11;
        String r7 = Intrinsics.o("STATE_CHANGE: ", r6);
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
        return;
    }
}
