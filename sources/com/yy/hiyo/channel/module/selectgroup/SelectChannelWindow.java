package com.yy.hiyo.channel.module.selectgroup;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.architecture.LifecycleWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.databinding.k2;
import com.yy.hiyo.mvp.base.h;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SelectChannelWindow extends LifecycleWindow implements com.yy.appbase.room.b {

    @NotNull
    private final k2 c;

    @NotNull
    private final me.drakeet.multitype.f d;

    public static final class a implements com.yy.hiyo.channel.module.selectgroup.callback.b {
        final /* synthetic */ com.yy.hiyo.channel.module.selectgroup.callback.c a;

        a(com.yy.hiyo.channel.module.selectgroup.callback.c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.selectgroup.callback.b
        public void a(int r2, @NotNull com.yy.hiyo.channel.module.selectgroup.data.a r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r3, "item");
            this.a.kM(r2, r3, r4);
        }

        @Override // com.yy.hiyo.channel.module.selectgroup.callback.b
        public void b(@NotNull com.yy.hiyo.channel.module.selectgroup.data.a r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
        }
    }

    public SelectChannelWindow(@NotNull h r6, @NotNull final com.yy.hiyo.channel.module.selectgroup.callback.c r7, @NotNull g0 r8) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "callback");
        Intrinsics.checkNotNullParameter(r8, "uiCallBacks");
        super(r6, r8, "SelectChannelWindow");
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        boolean r1 = true;
        LayoutInflater r3 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r4 = true;
    L7:
        k2 r11 = k2.c(r3, r9, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…elSelectBinding::inflate)");
        this.c = r11;
        me.drakeet.multitype.f r12 = new me.drakeet.multitype.f();
        this.d = r12;
        r11.f.setNavigationOnClickListener(new f(this));
        r11.b.setOnClickListener(new g(r7));
        r12.w(com.yy.hiyo.channel.module.selectgroup.data.a.class, d.g.a(new a(r7)));
        r11.c.setLayoutManager(new LinearLayoutManager(getContext()));
        r11.c.setAdapter(r12);
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r13 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        if (r9 != null) goto L14;
        r1 = false;
    L14:
        r11 = k2.c(r13, r9, r1);
        goto L15
    }

    private static final void Ac(SelectChannelWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Activity r2 = k.n(r0);
        if (r2 == null) goto L6;
        r2.onBackPressed();
        return;
    }

    private static final void Bc(com.yy.hiyo.channel.module.selectgroup.callback.c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.K();
    }

    public static /* synthetic */ void wc(com.yy.hiyo.channel.module.selectgroup.callback.c r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void xc(SelectChannelWindow r0, View r1) {
        Ac(r0, r1);
    }

    public final void Cc(@NotNull List<com.yy.hiyo.channel.module.selectgroup.data.a> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.d.y(r2);
        this.d.notifyDataSetChanged();
    }

    public final void Ec(int r3, boolean r4) {
        if (this.d.s() != null) goto L5;
        return;
    L5:
        if (this.d.s().size() <= r3) goto L11;
        Object r0 = this.d.s().get(r3);
        if ((r0 instanceof com.yy.hiyo.channel.module.selectgroup.data.a) == false) goto L12;
        ((com.yy.hiyo.channel.module.selectgroup.data.a) r0).q(r4);
        this.d.notifyItemChanged(r3);
        return;
    L12:
        return;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
