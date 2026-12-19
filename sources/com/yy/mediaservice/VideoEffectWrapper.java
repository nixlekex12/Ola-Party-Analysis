package com.yy.mediaservice;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class VideoEffectWrapper {

    @NotNull
    public static final VideoEffectWrapper a = null;

    static {
        a = new VideoEffectWrapper();
    }

    private VideoEffectWrapper() {
    }

    public static /* synthetic */ void a(Function0 r0) {
        c(r0);
    }

    private final void b(final Function0<Unit> r2) {
        if (com.yy.voice.yyvoicemanager.b.e() == false) goto L5;
        r2.invoke();
        return;
    L5:
        com.yy.voice.yyvoicemanager.b.f(new c1(r2));
    }

    private static final void c(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$task");
        r1.invoke();
    }

    public final void d(@NotNull final tv.athena.live.component.videoeffect.render.b r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        b(new VideoEffectWrapper$initVideoEffectConfig$1(r2));
    }

    public final void e(@NotNull final String r2, @Nullable final com.yy.appbase.callback.b<String> r3) {
        Intrinsics.checkNotNullParameter(r2, "effectFile");
        b(new VideoEffectWrapper$playARGiftEffect$1(r2, r3));
    }

    public final void f(@NotNull final com.yy.hiyo.voice.base.bean.g r2) {
        Intrinsics.checkNotNullParameter(r2, "effect");
        b(new VideoEffectWrapper$updateVideoEffect$1(r2));
    }

    public final void g(@NotNull final tv.athena.live.component.videoeffect.render.a r2) {
        Intrinsics.checkNotNullParameter(r2, "effectRender");
        b(new VideoEffectWrapper$useMaskEffect$1(r2));
    }
}
