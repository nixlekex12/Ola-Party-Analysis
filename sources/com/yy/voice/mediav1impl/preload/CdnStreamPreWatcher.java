package com.yy.voice.mediav1impl.preload;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.voice.base.mediav1.bean.From;
import com.yy.hiyo.voice.base.mediav1.bean.c;
import com.yy.mediaservice.m0;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class CdnStreamPreWatcher extends CdnStreamPreLoader {

    @NotNull
    private final String j;

    @NotNull
    private final j k;

    public CdnStreamPreWatcher(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        super(r3);
        this.j = "CdnStreamPreWatcher_" + r3;
        this.k = k.b(CdnStreamPreWatcher$preloadContainer$2.INSTANCE);
    }

    public static final /* synthetic */ YYFrameLayout k(CdnStreamPreWatcher r0) {
        return r0.l();
    }

    private final YYFrameLayout l() {
        return (YYFrameLayout) this.k.getValue();
    }

    @Override // com.yy.voice.mediav1impl.preload.CdnStreamPreLoader, com.yy.mediaservice.c0
    public void a() {
        super.a();
        YYFrameLayout r0 = l();
        if (r0.getParent() != null) goto L5;
        return;
    L5:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    @Override // com.yy.voice.mediav1impl.preload.CdnStreamPreLoader
    public void i(@NotNull c r11) {
        Intrinsics.checkNotNullParameter(r11, "stream");
        com.yy.weight.extensions.k.w(this, new CdnStreamPreWatcher$onStreamReady$1(this));
        m.l(this.j, "onStreamReady " + r11, new Object[0]);
        h().s(0);
        h().c(l(), r11, new m0(false, From.SWIPE_LIST_PREVIEW, 0, null, 13, null));
    }
}
