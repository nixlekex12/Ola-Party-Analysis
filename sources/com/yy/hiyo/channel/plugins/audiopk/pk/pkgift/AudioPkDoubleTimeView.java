package com.yy.hiyo.channel.plugins.audiopk.pk.pkgift;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.plugins.audiopk.databinding.m;
import com.yy.weight.CircleProgressView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class AudioPkDoubleTimeView extends YYFrameLayout {

    @NotNull
    public static final a d = null;

    @NotNull
    private final m a;
    private int b;
    private long c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public AudioPkDoubleTimeView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        m r7 = m.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.a = r7;
        r7.c.setProgressListener(new e(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = m.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void gc(AudioPkDoubleTimeView r0, int r1) {
        hc(r0, r1);
    }

    private static final void hc(AudioPkDoubleTimeView r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("PkDoubleTimeView", "updateView setProgressListener " + r4, new Object[0]);
        r3.b = r4;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc() {
        CircleProgressView r0 = this.a.c;
        if (r0 == null) goto L5;
        r0.d();
    L5:
        this.b = 0;
        this.c = 0;
    }

    public final void lc(long r7, int r9) {
        int r0 = this.b;
        if (r0 != 0) goto L5;
    L7:
        this.a.b.setImageResource(r9);
        this.c = SystemClock.elapsedRealtime() + r7;
        this.a.c.i(0, 100, r7, 1);
        com.yy.base.logger.m.l("PkDoubleTimeView", "updateView runProgressAnim " + r7, new Object[0]);
        return;
    L5:
        if (r0 == 100) goto L7;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        long r0 = this.c - SystemClock.elapsedRealtime();
        if (r0 <= 0) goto L6;
        this.a.c.i(0, 100, r0, 1);
        com.yy.base.logger.m.l("PkDoubleTimeView", "updateView runProgressAnim " + r0, new Object[0]);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CircleProgressView r0 = this.a.c;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }
}
