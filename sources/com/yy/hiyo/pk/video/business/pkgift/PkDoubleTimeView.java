package com.yy.hiyo.pk.video.business.pkgift;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.weight.CircleProgressView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.show.api.pk.ActionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class PkDoubleTimeView extends YYFrameLayout {

    @NotNull
    public static final a d = null;
    private int a;
    private long b;

    @NotNull
    private final com.yy.hiyo.pk.databinding.c c;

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

    public PkDoubleTimeView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.pk.databinding.c r7 = com.yy.hiyo.pk.databinding.c.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ubleViewBinding::inflate)");
        this.c = r7;
        r7.c.setProgressListener(new h(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.pk.databinding.c.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void gc(PkDoubleTimeView r0, int r1) {
        hc(r0, r1);
    }

    private static final void hc(PkDoubleTimeView r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a = r2;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc() {
        CircleProgressView r0 = this.c.c;
        if (r0 == null) goto L5;
        r0.d();
    L5:
        this.a = 0;
    }

    public final void lc(long r8, int r10) {
        int r0 = this.a;
        if (r0 != 0) goto L5;
    L7:
        this.b = r8;
        this.c.c.i(0, 100, r8, 1);
        m.l("PkDoubleTimeView", "updateView runProgressAnim " + r8, new Object[0]);
        if (r10 != ActionType.ACTION_TYPE_FREEZE.getValue()) goto L10;
        RecycleImageView r9 = this.c.b;
        int r11 = R.drawable.room_pk_gift_freeze;
    L11:
        com.yy.base.imageloader.g.P(r9, r11);
        return;
    L10:
        r9 = this.c.b;
        r11 = R.drawable.icon_pk_speed;
        goto L11
    L5:
        if (r0 == 100) goto L7;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CircleProgressView r0 = this.c.c;
        if (r0 == null) goto L6;
        r0.d();
        return;
    }
}
