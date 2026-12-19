package com.yy.hiyo.newchannellist.v5.itemtab;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.yy.appbase.f;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.i;
import com.yy.base.utils.p;
import com.yy.base.utils.w0;
import com.yy.weight.recyclerview.MaxHeightRecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class TabClickListener$globalFlagsListWindow$2 extends Lambda implements Function0<com.yy.hiyo.channel.module.recommend.base.covermedia.a> {
    final /* synthetic */ Context $context;
    final /* synthetic */ TabClickListener this$0;

    TabClickListener$globalFlagsListWindow$2(Context r1, TabClickListener r2) {
        this.$context = r1;
        this.this$0 = r2;
        super(0);
    }

    public static /* synthetic */ void a(com.yy.hiyo.channel.module.recommend.base.covermedia.a r0, View r1) {
        invoke$lambda$3$lambda$0(r0, r1);
    }

    public static /* synthetic */ void b(TabClickListener r0) {
        invoke$lambda$3$lambda$2(r0);
    }

    private static final void invoke$lambda$3$lambda$0(com.yy.hiyo.channel.module.recommend.base.covermedia.a r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$this_apply");
        r0.dismiss();
    }

    private static final void invoke$lambda$3$lambda$2(TabClickListener r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        int r0 = TabClickListener.f(r3).M().getSlidingTabInfoList().size();
        int r1 = TabClickListener.e(r3);
        if (r1 < 0) goto L6;
        if (r1 >= r0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L10;
        TabClickListener.f(r3).M().getSlidingTabInfoList().get(TabClickListener.e(r3)).setExpand(false);
        return;
    L10:
        return;
    L6:
        r2 = false;
        goto L7
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.covermedia.a invoke() {
        final com.yy.hiyo.channel.module.recommend.base.covermedia.a r6 = new com.yy.hiyo.channel.module.recommend.base.covermedia.a(this.$context, -1, -2, this.this$0, f.d);
        Context r0 = this.$context;
        final TabClickListener r1 = this.this$0;
        YYView r2 = new YYView(r0);
        r2.setBackgroundColor(1291845632);
        r6.c().addView(r2, -1, 0);
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) r3).weight = 1.0f;
        r2.setOnClickListener(new d(r6));
        r6.e().setPadding(0, w0.d(25), 0, 0);
        MaxHeightRecyclerView r4 = r6.e();
        GradientDrawable r5 = p.b(0);
        r5.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        r5.setColors(new int[]{i.e("#ffffff"), i.e("#e6ffffff")});
        r4.setBackground(r5);
        r6.setAnimationStyle(0);
        r6.setOnDismissListener(new e(r1));
        return r6;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.module.recommend.base.covermedia.a invoke() {
        return invoke();
    }
}
