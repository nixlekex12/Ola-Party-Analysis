package com.yy.hiyo.camera.album.extensions;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.bumptech.glide.load.DecodeFormat;
import com.live.party.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityKt$getShortcutImage$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ Drawable $drawable;
    final /* synthetic */ Activity $this_getShortcutImage;
    final /* synthetic */ String $tmb;

    ActivityKt$getShortcutImage$1(Activity r1, String r2, Drawable r3, Function0<Unit> r4) {
        this.$this_getShortcutImage = r1;
        this.$tmb = r2;
        this.$drawable = r3;
        this.$callback = r4;
        super(0);
    }

    public static /* synthetic */ void a(Function0 r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.invoke();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        com.bumptech.glide.request.i r0 = new com.bumptech.glide.request.i().m(DecodeFormat.PREFER_ARGB_8888).k0(true).h(com.bumptech.glide.load.engine.h.b).l();
        Intrinsics.checkNotNullExpressionValue(r0, "RequestOptions()\n       …\n            .fitCenter()");
        int r1 = (int) this.$this_getShortcutImage.getResources().getDimension(R.dimen.shortcut_size);
        com.bumptech.glide.h<Drawable> r2 = com.bumptech.glide.c.w(this.$this_getShortcutImage).j().J0(this.$tmb);
        com.bumptech.glide.request.d r3 = r2.s0(r0).e().z0(r1, r1);
        Drawable r4 = this.$drawable;     // Catch: Exception -> L6
        Intrinsics.f(r4, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");     // Catch: Exception -> L6
        ((LayerDrawable) r4).setDrawableByLayerId(R.id.shortcut_image, (Drawable) r3.get());     // Catch: Exception -> L6
    L4:
        Activity r5 = this.$this_getShortcutImage;
        final Function0<Unit> r6 = this.$callback;
        r5.runOnUiThread(new i(r6));
    }
}
