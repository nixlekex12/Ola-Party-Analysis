package com.yy.hiyo.channel.component.setting.window;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.databinding.r1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelBlackListWindow extends LifecycleWindow implements com.yy.appbase.room.b {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.f c;

    @NotNull
    private final r1 d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.h> g;

    public static final class a implements com.yy.hiyo.channel.component.setting.callback.l {
        final /* synthetic */ ChannelBlackListWindow a;

        a(ChannelBlackListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.l
        public void a(@NotNull com.yy.hiyo.channel.component.setting.data.h r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "item");
            this.a.getCallback().Ul(r2, r3);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ChannelBlackListWindow(@NotNull com.yy.hiyo.mvp.base.h r6, @NotNull g0 r7, @NotNull com.yy.hiyo.channel.component.setting.callback.f r8) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "uiCallBacks");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r6, r7, "ChannelBlackListWindow");
        this.c = r8;
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r2 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r3 = true;
    L7:
        r1 r11 = r1.c(r2, r9, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r11;
        me.drakeet.multitype.f r12 = new me.drakeet.multitype.f();
        this.f = r12;
        ArrayList r0 = new ArrayList();
        this.g = r0;
        r11.f.setNavigationOnClickListener(new e(this));
        r11.b.setOnClickListener(new f(this));
        r12.w(com.yy.hiyo.channel.component.setting.data.h.class, com.yy.hiyo.channel.component.setting.adapter.viewholder.i.g.a(new a(this)));
        YYRecyclerView r13 = r11.c;
        r13.setLayoutManager(new LinearLayoutManager(r13.getContext(), 1, false));
        r13.setAdapter(r12);
        r12.y(r0);
        return;
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r14 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        if (r9 == null) goto L13;
        boolean r1 = true;
    L14:
        r11 = r1.c(r14, r9, r1);
        goto L15
    L13:
        r1 = false;
        goto L14
    }

    private static final void Ac(ChannelBlackListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Activity r2 = com.yy.weight.extensions.k.n(r0);
        if (r2 == null) goto L6;
        r2.onBackPressed();
        return;
    }

    private static final void Bc(ChannelBlackListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.S1();
    }

    public static /* synthetic */ void wc(ChannelBlackListWindow r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void xc(ChannelBlackListWindow r0, View r1) {
        Bc(r0, r1);
    }

    public final void Cc(int r2) {
        if (this.g.size() <= r2) goto L6;
        this.g.remove(r2);
        this.f.notifyItemRemoved(r2);
        return;
    }

    public final void Ec(@NotNull List<com.yy.hiyo.channel.component.setting.data.h> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.g.clear();
        this.g.addAll(r2);
        if (r2.size() != 0) goto L5;
        this.d.d.showNoData(R.string.tips_black_no_data);
        return;
    L5:
        this.d.d.hideAllStatus();
        this.f.notifyDataSetChanged();
    }

    @NotNull
    public final com.yy.hiyo.channel.component.setting.callback.f getCallback() {
        return this.c;
    }

    @NotNull
    public final List<Long> getData() {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.g.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(Long.valueOf(((com.yy.hiyo.channel.component.setting.data.h) r1.next()).h()));
        goto L4
    L6:
        return r0;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void showError() {
    }
}
