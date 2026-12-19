package com.yy.hiyo.record.imagecrop.view;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class DoubleFakeSeekBar extends InheritedSeekBar {
    public DoubleFakeSeekBar(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public DoubleFakeSeekBar(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
    }

    public final void d(int r2) {
        setProgress((getMax() / 2) + r2);
    }

    public final int getDoubleProgress() {
        return getProgress() - (getMax() / 2);
    }

    @Override // com.yy.hiyo.videoeffect.widget.InheritedSeekBar
    @NotNull
    public String getDrawText() {
        return String.valueOf(getDoubleProgress());
    }

    @Override // android.widget.ProgressBar
    public int getProgress() {
        return super.getProgress();
    }
}
