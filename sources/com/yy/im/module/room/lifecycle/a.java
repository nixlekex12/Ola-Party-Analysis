package com.yy.im.module.room.lifecycle;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a implements com.yy.appbase.im.a, com.yy.appbase.im.c {

    @NotNull
    private final Set<com.yy.appbase.im.c> a;

    public a() {
        this.a = new LinkedHashSet();
    }

    @Override // com.yy.appbase.im.a
    public void a(@NotNull com.yy.appbase.im.c r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a.add(r2);
    }

    @Override // com.yy.appbase.im.a
    public void b(@NotNull com.yy.appbase.im.c r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a.remove(r2);
    }

    @Override // com.yy.appbase.im.c
    public void c(long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.appbase.im.c) r0.next()).c(r3, r5);
        goto L4
    }

    @Override // com.yy.appbase.im.c
    public void d(long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gameId");
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.appbase.im.c) r0.next()).d(r3, r5);
        goto L4
    }
}
