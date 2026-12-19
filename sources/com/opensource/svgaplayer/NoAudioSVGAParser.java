package com.opensource.svgaplayer;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class NoAudioSVGAParser extends SVGAParser {
    public NoAudioSVGAParser(@Nullable Context r1) {
        super(r1);
    }

    @Override // com.opensource.svgaplayer.SVGAParser
    protected void y(@NotNull final z r1, @Nullable final SVGAParser.b r2, @Nullable final String r3, @Nullable SVGAParser.c r4) {
        Intrinsics.checkNotNullParameter(r1, "videoItem");
        r1.H(new NoAudioSVGAParser$doVideoEntityPrepare$1(this, r1, r2, r3));
    }
}
