package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class s2<T> extends FutureTask<T> implements Comparable<s2<T>> {

    @NotNull
    public volatile hb a;

    public s2(@Nullable Runnable r1, T r2, @NotNull hb r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.PRIORITY);
        super(r1, null);
        this.a = r3;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object r2) {
        s2 r3 = (s2) r2;
        Intrinsics.checkNotNullParameter(r3, "other");
        return Intrinsics.h(this.a.a, r3.a.a);
    }
}
