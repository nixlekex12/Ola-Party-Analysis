package com.yy.voice.mediav1impl.preload;

import com.yy.hiyo.voice.base.mediav1.bean.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends CdnStreamPreLoader {
    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        super(r2);
    }

    @Override // com.yy.voice.mediav1impl.preload.CdnStreamPreLoader, com.yy.mediaservice.c0
    public void a() {
        super.a();
    }

    @Override // com.yy.voice.mediav1impl.preload.CdnStreamPreLoader, com.yy.mediaservice.c0
    public void destroy() {
        if (e() == null) goto L5;
        h().w();
    L5:
        super.destroy();
    }

    @Override // com.yy.voice.mediav1impl.preload.CdnStreamPreLoader
    public void i(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "stream");
        if ((r2 instanceof com.yy.hiyo.voice.base.mediav1.bean.a) == false) goto L5;
        com.yy.hiyo.voice.base.mediav1.bean.a r3 = (com.yy.hiyo.voice.base.mediav1.bean.a) r2;
    L6:
        if (r3 == null) goto L9;
        h().v(r3);
        return;
    L9:
        return;
    L5:
        r3 = null;
        goto L6
    }
}
