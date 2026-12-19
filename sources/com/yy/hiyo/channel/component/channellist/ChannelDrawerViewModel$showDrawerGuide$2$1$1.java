package com.yy.hiyo.channel.component.channellist;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.drawerlayout.widget.DrawerLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class ChannelDrawerViewModel$showDrawerGuide$2$1$1 extends Lambda implements Function0<com.yy.hiyo.highlight.parameter.b> {
    final /* synthetic */ ChannelDrawerViewModel this$0;

    ChannelDrawerViewModel$showDrawerGuide$2$1$1(ChannelDrawerViewModel r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.hiyo.highlight.parameter.b invoke() {
        com.yy.hiyo.highlight.parameter.b.a r0 = new com.yy.hiyo.highlight.parameter.b.a();
        DrawerLayout r1 = ChannelDrawerViewModel.cf(this.this$0);
        DrawerLayout r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("mDrawerLayout");
        r1 = null;
    L5:
        View r3 = r1.getChildAt(0);
        Intrinsics.checkNotNullExpressionValue(r3, "mDrawerLayout.getChildAt(0)");
        com.yy.hiyo.highlight.parameter.b.a r4 = r0.e(r3);
        DrawerLayout r5 = ChannelDrawerViewModel.cf(this.this$0);
        if (r5 != null) goto L8;
        Intrinsics.x("mDrawerLayout");
        r5 = null;
    L8:
        LayoutInflater r6 = LayoutInflater.from(r5.getContext());
        DrawerLayout r7 = ChannelDrawerViewModel.cf(this.this$0);
        if (r7 != null) goto L11;
        Intrinsics.x("mDrawerLayout");
    L12:
        View r8 = r6.inflate(R.layout.guide_drawer_swipe, new FrameLayout(r2.getContext()), false);
        ChannelDrawerViewModel r9 = this.this$0;
        TextView r10 = (TextView) r8.findViewById(R.id.content);
        if (r9.getMvpContext().l() == false) goto L15;
        int r11 = R.string.channel_drawer_swipe_tips;
    L16:
        r10.setText(x0.k(r11));
        Intrinsics.checkNotNullExpressionValue(r8, "from(mDrawerLayout.conte…                        }");
        return r4.h(r8).c(new com.yy.hiyo.highlight.shape.c(CommonExtensionsKt.d(Float.valueOf(6.0f)).floatValue(), CommonExtensionsKt.d(Float.valueOf(6.0f)).floatValue(), 0.0f, 4, null)).b(r.e(com.yy.hiyo.highlight.parameter.a.c.a)).a();
    L15:
        r11 = R.string.drawer_swipe_tips;
        goto L16
    L11:
        r2 = r7;
        goto L12
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.highlight.parameter.b invoke() {
        return invoke();
    }
}
