package com.yy.hiyo.channel.component.channelactivity.view.activity;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import com.yy.hiyo.cactivity.base.service.d;
import com.yy.hiyo.cactivity.base.service.h;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.databinding.s2;
import com.yy.hiyo.channel.plugins.family.base.g;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActItemView extends YYConstraintLayout {

    @NotNull
    private final s2 d;

    @JvmOverloads
    public ActItemView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        s2 r7 = s2.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…rActItemBinding::inflate)");
        this.d = r7;
        setBackgroundResource(R.drawable.bg_drawer_act_item);
        YYTextView r8 = r7.g;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvNum");
        k.H(r8);
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = s2.b(r9, this);
        goto L7
    }

    public /* synthetic */ ActItemView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void r3(com.yy.hiyo.cactivity.base.bean.a r0, View r1) {
        u3(r0, r1);
    }

    public static final /* synthetic */ s2 s3(ActItemView r0) {
        return r0.d;
    }

    private static final void u3(com.yy.hiyo.cactivity.base.bean.a r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "$actItem");
        j r5 = ((l) ServiceManagerProxy.getService(l.class)).tm(r3.d());
        if (r5 == null) goto L11;
        y r6 = r5.x();
        if (r6 == null) goto L11;
        ChannelDetailInfo r7 = r6.a1();
        if (r7 == null) goto L11;
        ChannelInfo r8 = r7.baseInfo;
        if (r8 == null) goto L11;
        Boolean r9 = Boolean.valueOf(r8.isFamily());
    L12:
        boolean r10 = com.yy.appbase.extension.a.a(r9);
        h r0 = ((d) ServiceManagerProxy.getService(d.class)).VG();
        String r1 = r3.a();
        if (r10 == false) goto L15;
        ActItemSource r2 = ActItemSource.Family;
    L16:
        r0.b(r1, r2.getValue());
        if (r10 == false) goto L19;
        g r11 = g.a;
        r11.j();
        r11.k(true, r3.d());
        return;
    L19:
        g.a.k(false, "");
        return;
    L15:
        r2 = ActItemSource.Drawer;
    L11:
        r9 = null;
        goto L12
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void t3(@NotNull final com.yy.hiyo.cactivity.base.bean.a r5) {
        Intrinsics.checkNotNullParameter(r5, "actItem");
        com.yy.base.imageloader.g.C(this.d.c, r5.e(), 108, 60);
        this.d.f.setText(r5.n());
        this.d.d.r3(r5.l(), r5.k());
        this.d.d.s3();
        this.d.g.setText(String.valueOf(r5.b()));
        ((d) ServiceManagerProxy.getService(d.class)).Q().a(r5.m(), new ActItemView$bindData$1(this, r5));
        setOnClickListener(new a(r5));
    }
}
