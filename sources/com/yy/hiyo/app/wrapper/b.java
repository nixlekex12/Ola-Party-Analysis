package com.yy.hiyo.app.wrapper;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import com.yy.hiyo.MainActivity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements com.yy.appbase.service.app.a {
    public b() {
    }

    public static /* synthetic */ void b(b r0) {
        d(r0);
    }

    private final void c(boolean r3) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.APP_EXIT;
        r0.obj = Boolean.valueOf(r3);
        v.r().n(r0);
    }

    private static final void d(b r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c(true);
    }

    @Override // com.yy.appbase.service.app.a
    public void Ax() {
        u.X(new a(this), 500);
    }

    @Override // com.yy.appbase.service.app.a
    @NotNull
    public Intent Hh(@NotNull Context r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intent r0 = new Intent(r3, MainActivity.class);
        r0.setPackage(r3.getPackageName());
        r0.setData(Uri.parse("olaparty://" + r4));
        return r0;
    }

    @Override // com.yy.appbase.service.app.a
    @NotNull
    public Intent lD(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        return new Intent(r3, MainActivity.class);
    }

    @Override // com.yy.appbase.service.app.a
    @NotNull
    public String xm() {
        String r0 = com.yy.base.utils.g.b();
        Intrinsics.checkNotNullExpressionValue(r0, "getBranchName()");
        return r0;
    }
}
