package com.yy.hiyo.channel.creator.sceneselect;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListViewItemInfo;
import com.duowan.hago.virtualscenelist.base.d;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.utils.SystemUtils;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.creator.databinding.j;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3DSceneSelectWindow extends LifecycleWindow2 {

    @NotNull
    public static final a n = null;

    @NotNull
    private static final String o = null;

    @NotNull
    private final h f;

    @Nullable
    private final String g;

    @NotNull
    private final com.yy.hiyo.channel.creator.sceneselect.b h;

    @NotNull
    private final j i;

    @Nullable
    private GameInfo j;
    private boolean k;

    @NotNull
    private final List<com.yy.hiyo.channel.creator.sceneselect.a> l;

    @NotNull
    private final f m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a() {
            return Party3DSceneSelectWindow.Ec();
        }
    }

    public static final class b implements com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a {
        final /* synthetic */ Party3DSceneSelectWindow a;

        b(Party3DSceneSelectWindow r1) {
            this.a = r1;
        }

        @Override // com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a
        @NotNull
        public com.yy.framework.core.ui.dialog.frame.h W() {
            com.yy.framework.core.ui.dialog.frame.h r0 = this.a.getDialogLinkManager();
            Intrinsics.checkNotNullExpressionValue(r0, "this@Party3DSceneSelectWindow.dialogLinkManager");
            return r0;
        }

        @Override // com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a
        public void X(@NotNull String r5, @NotNull VirtualSceneListItemInfo r6) {
            Intrinsics.checkNotNullParameter(r5, "sceneId");
            Intrinsics.checkNotNullParameter(r6, "itemInfo");
            long r0 = r6.getThemeInfo().getDeadline() - ((long) SystemUtils.b());
            if (r0 > 0) goto L5;
        L7:
            this.a.Nc(r6);
            return;
        L5:
            if (r0 >= 1800) goto L7;
            Party3DSceneSelectWindow.Fc(this.a, true);
            goto L7
        }

        @Override // com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a
        public void Y(@NotNull Function1<? super Boolean, Unit> r1) {
            com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a.C0264a.a(this, r1);
        }
    }

    static {
        n = new a(null);
        o = "newSceneExpect";
    }

    public Party3DSceneSelectWindow(@NotNull h r3, @Nullable String r4, @NotNull com.yy.hiyo.channel.creator.sceneselect.b r5) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "controllerParty3D");
        super(r3, r5, "SceneSelectWindow");
        this.f = r3;
        this.g = r4;
        this.h = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        j r8 = j.c(r7);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inding::inflate\n        )");
        this.i = r8;
        ArrayList r9 = new ArrayList();
        this.l = r9;
        this.m = new f(r9);
        r8.b().requestFocus();
        this.k = false;
        getBaseLayer().addView(r8.b());
        Unit r10 = Unit.a;
        Jc();
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = j.c(r11);
        goto L7
    }

    public static final /* synthetic */ j Ac(Party3DSceneSelectWindow r0) {
        return r0.i;
    }

    public static final /* synthetic */ f Bc(Party3DSceneSelectWindow r0) {
        return r0.m;
    }

    public static final /* synthetic */ List Cc(Party3DSceneSelectWindow r0) {
        return r0.l;
    }

    public static final /* synthetic */ String Ec() {
        return o;
    }

    public static final /* synthetic */ void Fc(Party3DSceneSelectWindow r0, boolean r1) {
        r0.k = r1;
    }

    private final void Ic(String r4) {
        if (r4 == null) goto L11;
        GameInfo r5 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(r4);
        if (r5 == null) goto L12;
        String r6 = r5.getBgPicUrl();
        if (r6 == null) goto L13;
        String r7 = CommonExtensionsKt.h(r6);
        if (r7 == null) goto L14;
        g.s0(this.i.b, r7).w(true).q(new ColorDrawable(-16777216)).y(o.i(), o.h()).t(true).m();
        return;
    L14:
        return;
    L13:
        return;
    L12:
        return;
    }

    private final void Jc() {
        this.i.c.setOnClickListener(new c(this));
    }

    private static final void Kc(Party3DSceneSelectWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Mc();
    }

    private final void Mc() {
        com.yy.hiyo.channel.creator.service.b r0 = (com.yy.hiyo.channel.creator.service.b) ServiceManagerProxy.c().U(com.yy.hiyo.channel.creator.service.b.class);
        Iterator<T> r1 = ((d) ServiceManagerProxy.getService(d.class)).qu().getPageList().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Object r2 = r1.next();
        if (((VirtualSceneListViewItemInfo) r2).isSelected() == false) goto L4;
    L9:
        VirtualSceneListViewItemInfo r3 = (VirtualSceneListViewItemInfo) r2;
        if (r3 == null) goto L12;
        r0.hN(r3.getItemInfo(), this.k);
    L12:
        this.h.onBack();
        return;
    L8:
        r2 = null;
        goto L9
    }

    private final void initView() {
        Ic(this.g);
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r1, this.i.c);
        Context r2 = getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r2, this.i.g);
        Context r3 = getContext();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r3, this.i.f);
        d r4 = (d) ServiceManagerProxy.getService(d.class);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        com.duowan.hago.virtualscenelist.base.bean.a r6 = new com.duowan.hago.virtualscenelist.base.bean.a();
        r6.k(this.g);
        r6.m(1);
        r6.l(false);
        r6.i(new b(this));
        Unit r7 = Unit.a;
        View r8 = r4.WK(r5, r6).getView();
        this.i.d.c(r8);
    }

    public static /* synthetic */ void xc(Party3DSceneSelectWindow r0, View r1) {
        Kc(r0, r1);
    }

    public final void Nc(@NotNull VirtualSceneListItemInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "itemInfo");
        this.j = r4.getGameInfo();
        String r5 = CommonExtensionsKt.h(r4.getGameInfo().getBgPicUrl());
        if (r5 == null) goto L6;
        g.s0(this.i.b, r5).w(true).q(new ColorDrawable(-16777216)).y(o.i(), o.h()).t(true).m();
        return;
    }

    public final boolean Oc() {
        Mc();
        return true;
    }

    @NotNull
    public final com.yy.hiyo.channel.creator.sceneselect.b getControllerParty3D() {
        return this.h;
    }

    @Nullable
    public final GameInfo getCurSelect() {
        return this.j;
    }

    @Nullable
    public final String getDefaultSelectSceneId() {
        return this.g;
    }

    @NotNull
    public final h getMvpContext() {
        return this.f;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow2, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.i.b().requestFocus();
    }

    public final void setCurSelect(@Nullable GameInfo r1) {
        this.j = r1;
    }
}
