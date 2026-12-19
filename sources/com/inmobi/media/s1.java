package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.ads.InMobiBanner;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class s1 extends Handler {
    public static final String b = null;

    @NotNull
    public final InMobiBanner a;

    static {
        b = s1.class.getSimpleName();
    }

    public s1(@NotNull InMobiBanner r3) {
        Intrinsics.checkNotNullParameter(r3, "mInmobiBanner");
        Looper r0 = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(r0, "getMainLooper()");
        this(r3, r0);
    }

    public s1(@NotNull InMobiBanner r2, @NotNull Looper r3) {
        Intrinsics.checkNotNullParameter(r2, "mInmobiBanner");
        Intrinsics.checkNotNullParameter(r3, "looper");
        super(r3);
        this.a = r2;
    }

    @Override // android.os.Handler
    public void handleMessage(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        if (r2.what != 1) goto L5;
        this.a.refreshBanner$media_release();
        return;
    L5:
        Intrinsics.checkNotNullExpressionValue(b, "TAG");
    }
}
