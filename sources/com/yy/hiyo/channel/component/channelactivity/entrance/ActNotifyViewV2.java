package com.yy.hiyo.channel.component.channelactivity.entrance;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x0;
import com.yy.hiyo.cactivity.base.view.ActStatusView;
import com.yy.hiyo.channel.databinding.h1;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleFrameLayout;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.AwardConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActNotifyViewV2 extends BubbleFrameLayout {

    @NotNull
    public static final a c = null;

    @NotNull
    private final h1 b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    @JvmOverloads
    public ActNotifyViewV2(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        h1 r7 = h1.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…fyViewV2Binding::inflate)");
        this.b = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = h1.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ ActNotifyViewV2(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @NotNull
    public final h1 getBinding() {
        return this.b;
    }

    @Override // com.yy.weight.bubble.BubbleFrameLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc(int r4, @NotNull ActInfo r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "actInfo");
        if (r4 == 0) goto L13;
        if (r4 == 1) goto L13;
        if (r4 != 2) goto L14;
        YYTextView r7 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvNew");
        com.yy.weight.extensions.k.E(r7);
        YYView r8 = this.b.d.getBinding().d;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.statusView.binding.stateIcon");
        ViewGroup.LayoutParams r0 = r8.getLayoutParams();
        if (r0 == null) goto L12;
        r0.width = CommonExtensionsKt.d(10).intValue();
        r0.height = CommonExtensionsKt.d(10).intValue();
        r8.setLayoutParams(r0);
        this.b.d.getBinding().b.setTextSize(12.0f);
        goto L14
    L12:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L14:
        ActStatusView r9 = this.b.d;
        Integer r1 = r5.status;
        Intrinsics.checkNotNullExpressionValue(r1, "actInfo.status");
        int r2 = r1.intValue();
        Long r3 = r5.start_at;
        Intrinsics.checkNotNullExpressionValue(r3, "actInfo.start_at");
        r9.r3(r2, r3.longValue());
        Drawable r10 = x0.e(R.drawable.discover_activity_time_icon);
        androidx.core.graphics.drawable.a.n(r10, com.yy.base.utils.i.e("#000000"));
        this.b.d.getBinding().f.setImageDrawable(r10);
        this.b.d.getBinding().c.setTextColor(com.yy.base.utils.i.e("#000000"));
        com.yy.base.imageloader.g.D(this.b.c, r5.cover, 30, 30, R.drawable.icon_avatar_default_male);
        YYPlaceHolderView r11 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.actAward");
        List<AwardConfig> r12 = r5.award_config;
        Intrinsics.checkNotNullExpressionValue(r12, "actInfo.award_config");
        com.yy.hiyo.cactivity.base.view.a.a(r11, !r12.isEmpty(), R.drawable.ca_icon_award_drawer_bubble);
        return;
    L13:
        YYTextView r13 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.tvNew");
        com.yy.weight.extensions.k.Y(r13);
        goto L14
    }
}
