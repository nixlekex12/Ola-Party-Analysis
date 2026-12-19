package com.hiyo.hgimage.urlhandler;

import kotlin.j;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class InnerImageUrlHandler {

    @NotNull
    public static final InnerImageUrlHandler a = null;

    @NotNull
    private static final j b = null;

    @NotNull
    private static final j c = null;

    static {
        a = new InnerImageUrlHandler();
        b = k.b(InnerImageUrlHandler$aliImageUrlHandler$2.INSTANCE);
        c = k.b(InnerImageUrlHandler$defaultImageSizeChecker$2.INSTANCE);
    }

    private InnerImageUrlHandler() {
    }

    private final com.hiyo.hgimage.urlhandler.ali.a a() {
        return (com.hiyo.hgimage.urlhandler.ali.a) b.getValue();
    }

    private final a b() {
        return (a) c.getValue();
    }

    @NotNull
    public final b c() {
        com.hiyo.hgimage.a r0 = com.hiyo.hgimage.b.a();
        if (r0 == null) goto L7;
        b r1 = r0.i();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return b();
    }

    @NotNull
    public final c d() {
        com.hiyo.hgimage.a r0 = com.hiyo.hgimage.b.a();
        if (r0 == null) goto L7;
        c r1 = r0.j();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return a();
    }
}
