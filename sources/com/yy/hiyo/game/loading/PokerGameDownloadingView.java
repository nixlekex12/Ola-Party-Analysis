package com.yy.hiyo.game.loading;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.IntRange;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.hiyo.game.base.databinding.PokerGameDownloadViewBinding;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PokerGameDownloadingView extends YYFrameLayout {
    private boolean a;

    @NotNull
    private final PokerGameDownloadViewBinding b;

    @JvmOverloads
    public PokerGameDownloadingView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        PokerGameDownloadViewBinding r7 = PokerGameDownloadViewBinding.inflate(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Pok…loadViewBinding::inflate)");
        this.b = r7;
        r7.getRoot().setBackgroundResource(R.drawable.bg_poker_loading_schedule);
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = PokerGameDownloadViewBinding.inflate(r8, this);
        goto L7
    }

    public final void destroy() {
        this.a = true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @SuppressLint({"SetTextI18n"})
    public final void setProgress(@IntRange int r3) {
        if (this.a == false) goto L6;
        return;
    L6:
        if (this.b.downloadProgressBar.getProgress() == r3) goto L9;
        this.b.downloadProgressBar.setProgress(r3);
        YYTextView r0 = this.b.downloadProgressTv;
        StringBuilder r1 = new StringBuilder();
        r1.append(r3);
        r1.append('%');
        r0.setText(r1.toString());
        return;
    }
}
