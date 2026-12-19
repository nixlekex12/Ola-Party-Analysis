package com.yy.hiyo.channel.module.search;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.a0;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.databinding.i2;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelSearchWindow extends LifecycleWindow {

    @NotNull
    private final h c;

    @NotNull
    private final i2 d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final List<com.yy.hiyo.channel.module.search.data.a> g;

    public static final class a implements i {
        final /* synthetic */ ChannelSearchWindow a;

        a(ChannelSearchWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.search.i
        public void M2(@NotNull com.yy.hiyo.channel.module.search.data.a r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            h r0 = this.a.getCallback();
            if (r0 == null) goto L6;
            r0.M2(r2, r3);
            return;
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
    public ChannelSearchWindow(@NotNull com.yy.hiyo.mvp.base.h r6, @NotNull g0 r7, int r8, @NotNull h r9) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "uiCallBacks");
        Intrinsics.checkNotNullParameter(r9, "callback");
        super(r6, r7, "ChannelSearchWindow");
        this.c = r9;
        ViewGroup r10 = getBaseLayer();
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r2 = LayoutInflater.from(r11);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r10 == null) goto L6;
        boolean r3 = true;
    L7:
        i2 r12 = i2.c(r2, r10, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(baseLayer…elSearchBinding::inflate)");
        this.d = r12;
        me.drakeet.multitype.f r13 = new me.drakeet.multitype.f();
        this.f = r13;
        ArrayList r0 = new ArrayList();
        this.g = r0;
        r12.b.setNavigationOnClickListener(new e(this));
        YYImageView r4 = r12.h;
        if (r4 == null) goto L18;
        r4.setOnClickListener(new f(this));
    L18:
        r12.g.setOnEditorActionListener(new g(this));
        r13.w(com.yy.hiyo.channel.module.search.data.a.class, com.yy.hiyo.channel.module.search.viewholder.c.h.a(new a(this)));
        r13.y(r0);
        YYRecyclerView r1 = r12.c;
        r1.setLayoutManager(new LinearLayoutManager(r1.getContext(), 1, false));
        r1.setAdapter(r13);
        YYEditText r14 = r12.g;
        if (r8 != 1) goto L21;
        int r15 = R.string.tips_family_search_input_hint;
    L22:
        r14.setHint(r15);
        return;
    L21:
        r15 = R.string.tips_channel_search_input_hint;
        goto L22
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r16 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        if (r10 == null) goto L13;
        boolean r5 = true;
    L14:
        r12 = i2.c(r16, r10, r5);
        goto L15
    L13:
        r5 = false;
        goto L14
    }

    public static /* synthetic */ boolean Ac(ChannelSearchWindow r0, TextView r1, int r2, KeyEvent r3) {
        return Ec(r0, r1, r2, r3);
    }

    private static final void Bc(ChannelSearchWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Activity r2 = k.n(r0);
        if (r2 == null) goto L6;
        r2.onBackPressed();
        return;
    }

    private static final void Cc(ChannelSearchWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.g.setText("");
    }

    private static final boolean Ec(ChannelSearchWindow r0, TextView r1, int r2, KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2 != 3) goto L7;
        r0.c.T8(r0.d.g.getText().toString());
        return true;
    L7:
        return true;
    }

    public static /* synthetic */ void wc(ChannelSearchWindow r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void xc(ChannelSearchWindow r0, View r1) {
        Bc(r0, r1);
    }

    public final void Fc(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d.d.hideAllStatus();
        this.d.d.showNetErrorTryAgain(r2);
    }

    public final void Ic(@NotNull List<com.yy.hiyo.channel.module.search.data.a> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.g.clear();
        this.g.addAll(r2);
        this.f.notifyDataSetChanged();
    }

    public final void Jc(int r2, boolean r3) {
        if (this.g.size() <= r2) goto L6;
        this.g.get(r2).i(r3);
        this.f.notifyItemChanged(r2);
        return;
    }

    @NotNull
    public final h getCallback() {
        return this.c;
    }

    @NotNull
    public final List<com.yy.hiyo.channel.module.search.data.a> getData() {
        return this.g;
    }

    public final void hideAllStatus() {
        this.d.d.hideAllStatus();
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.d.g.requestFocus();
        a0.d(getContext(), this.d.g);
    }

    public final void showNoData() {
        this.d.d.showNoData();
    }
}
