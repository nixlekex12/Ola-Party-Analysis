package com.yy.hiyo.channel.plugins.audiopk.pk.pkgift;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.hiyo.channel.base.widget.SvgaProgressView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class AudioSvgaProgress extends SvgaProgressView {
    public AudioSvgaProgress(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.widget.SvgaProgressView
    public int getLayoutId() {
        return R.layout.layout_audio_svga_progress;
    }

    @Override // com.yy.hiyo.channel.base.widget.SvgaProgressView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
