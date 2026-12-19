package com.yy.hiyo.cactivity.base.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.d;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActStatusView extends YYConstraintLayout {

    @NotNull
    private com.yy.hiyo.cactivity.base.databinding.a d;

    @JvmOverloads
    public ActStatusView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.cactivity.base.databinding.a r7 = com.yy.hiyo.cactivity.base.databinding.a.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…atusViewBinding::inflate)");
        this.d = r7;
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.cactivity.base.databinding.a.b(r8, this);
        goto L7
    }

    @NotNull
    public final com.yy.hiyo.cactivity.base.databinding.a getBinding() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void r3(int r6, long r7) {
        if (r6 != ActStatus.ACT_STATUS_PROCESSING.getValue()) goto L5;
        YYImageView r8 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.timeIcon");
        k.E(r8);
        YYTextView r9 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.startTime");
        k.E(r9);
        YYView r10 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.stateIcon");
        k.Y(r10);
        YYTextView r11 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.actStatus");
        k.Y(r11);
        YYTextView r12 = this.d.b;
        String r13 = x0.k(R.string.title_discover_activity_processing);
    L6:
        r12.setText(r13);
        return;
    L5:
        YYView r14 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.stateIcon");
        k.E(r14);
        YYTextView r15 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.actStatus");
        k.E(r15);
        YYImageView r16 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.timeIcon");
        k.Y(r16);
        YYTextView r17 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.startTime");
        k.Y(r17);
        r12 = this.d.c;
        r13 = d.a.e(r7, "yyyyMMdd HHmm");
        goto L6
    }

    public final void s3() {
        Drawable r0 = x0.e(R.drawable.discover_activity_time_icon);
        androidx.core.graphics.drawable.a.n(r0, i.e("#999999"));
        this.d.f.setImageDrawable(r0);
        this.d.c.setTextColor(i.e("#999999"));
    }

    public final void setBinding(@NotNull com.yy.hiyo.cactivity.base.databinding.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }
}
