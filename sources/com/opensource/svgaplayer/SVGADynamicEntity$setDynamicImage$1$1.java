package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.os.Handler;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
final class SVGADynamicEntity$setDynamicImage$1$1 extends Lambda implements Function1<InputStream, Unit> {
    final /* synthetic */ String $forKey;
    final /* synthetic */ Handler $handler;
    final /* synthetic */ SVGADynamicEntity this$0;

    SVGADynamicEntity$setDynamicImage$1$1(Handler r1, SVGADynamicEntity r2, String r3) {
        this.$handler = r1;
        this.this$0 = r2;
        this.$forKey = r3;
        super(1);
    }

    public static /* synthetic */ void a(SVGADynamicEntity r0, Bitmap r1, String r2) {
        invoke$lambda$1$lambda$0(r0, r1, r2);
    }

    private static final void invoke$lambda$1$lambda$0(SVGADynamicEntity r1, Bitmap r2, String r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$it");
        Intrinsics.checkNotNullParameter(r3, "$forKey");
        r1.n(r2, r3);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InputStream r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull InputStream r5) {
        Intrinsics.checkNotNullParameter(r5, "stream");
        final Bitmap r6 = com.opensource.svgaplayer.bitmap.h.f(r5, null, 2, null);
        if (r6 == null) goto L6;
        Handler r0 = this.$handler;
        final SVGADynamicEntity r1 = this.this$0;
        final String r2 = this.$forKey;
        r0.post(new j(r1, r6, r2));
        return;
    }
}
