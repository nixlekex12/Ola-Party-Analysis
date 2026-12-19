package com.yy.hiyo.channel.component.setting.window;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar;
import com.yy.hiyo.channel.databinding.p1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelAddWhiteWindow extends LifecycleWindow implements com.yy.appbase.room.b, ChannelMemberTopBar.b {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.a c;

    @NotNull
    private final p1 d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final List<com.yy.hiyo.channel.component.setting.data.i> g;

    public static final class a implements com.yy.hiyo.channel.component.setting.callback.b {
        final /* synthetic */ ChannelAddWhiteWindow a;

        a(ChannelAddWhiteWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.setting.callback.b
        public void a(@NotNull com.yy.hiyo.channel.component.setting.data.i r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            com.yy.hiyo.channel.component.setting.callback.a r0 = this.a.getCallback();
            UserInfoKS r6 = r4.c().c();
            if (r6 == null) goto L5;
            Long r7 = Long.valueOf(r6.uid);
        L6:
            r0.zn(r7, r5);
            return;
        L5:
            r7 = null;
            goto L6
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
    public ChannelAddWhiteWindow(@NotNull com.yy.hiyo.mvp.base.h r6, @NotNull g0 r7, @NotNull com.yy.hiyo.channel.component.setting.callback.a r8) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "uiCallBacks");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r6, r7, "ChannelAddWhiteWindow");
        this.c = r8;
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r2 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r3 = true;
    L7:
        p1 r11 = p1.c(r2, r9, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…AddWhiteBinding::inflate)");
        this.d = r11;
        me.drakeet.multitype.f r12 = new me.drakeet.multitype.f();
        this.f = r12;
        ArrayList r0 = new ArrayList();
        this.g = r0;
        r12.w(com.yy.hiyo.channel.component.setting.data.i.class, com.yy.hiyo.channel.component.setting.adapter.viewholder.g.g.a(new a(this)));
        r12.y(r0);
        YYRecyclerView r1 = r11.b;
        r1.setLayoutManager(new LinearLayoutManager(r1.getContext(), 1, false));
        r1.setAdapter(r12);
        ChannelMemberTopBar r13 = r11.f;
        String r14 = x0.k(R.string.title_white_add);
        Intrinsics.checkNotNullExpressionValue(r14, "getString(R.string.title_white_add)");
        r13.setLeftTitle(r14);
        r11.f.setCallback(this);
        return;
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r15 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        if (r9 == null) goto L13;
        boolean r4 = true;
    L14:
        r11 = p1.c(r15, r9, r4);
        goto L15
    L13:
        r4 = false;
        goto L14
    }

    @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
    public void R(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        this.c.R(r2);
    }

    @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
    public void X() {
        this.c.X();
    }

    @NotNull
    public final com.yy.hiyo.channel.component.setting.callback.a getCallback() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
    @Nullable
    public DefaultWindow getCurWindow() {
        return this;
    }

    @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
    public void ma() {
    }

    @Override // com.yy.hiyo.channel.component.setting.view.ChannelMemberTopBar.b
    public void onBack() {
        if (this.d.f.getMode() == 1) goto L5;
        this.c.onBack();
        return;
    L5:
        this.d.f.b0(0);
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void wc(@NotNull List<com.yy.hiyo.channel.component.setting.data.i> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.g.clear();
        this.g.addAll(r2);
        this.f.notifyDataSetChanged();
    }

    public final void xc(int r3) {
        if (this.g.size() <= r3) goto L6;
        this.g.get(r3).j(true);
        this.f.notifyItemChanged(r3);
        return;
    }
}
