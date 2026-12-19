package com.yy.appbase.db.test.objectbox;

import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class c {

    @NotNull
    private final StringBuilder a;

    public c() {
        this.a = new StringBuilder();
    }

    public final void a() {
        StringBuilder r0 = new StringBuilder();
        r0.append('\n');
        r0.append(this.a);
        Log.i("final log", r0.toString());
    }

    public final void b(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        this.a.append(r4 + '\t' + r5 + '\n');
        Log.i(r4, r5);
    }

    public final void c() {
        this.a.append("\n");
    }
}
