package com.yy.hiyo.channel.component.profile.profilecard.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.data.FriendSymbolInfo;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.databinding.h5;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ProfileSymbolView extends YYConstraintLayout {

    @NotNull
    private final h5 d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;
    private boolean g;

    @Nullable
    private Function0<Unit> h;

    @JvmOverloads
    public ProfileSymbolView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        h5 r7 = h5.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Pro…mbolViewBinding::inflate)");
        this.d = r7;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = h5.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void r3(FriendSymbolInfo r0, ProfileSymbolView r1, View r2) {
        u3(r0, r1, r2);
    }

    private final void t3(final FriendSymbolInfo r4, RelationInfo r5) {
        if (r4.shouldShow() == true) goto L5;
    L12:
        k.E(this);
        return;
    L5:
        if (r5.isFriend() == false) goto L12;
        k.Y(this);
        if (CommonExtensionsKt.k(r4.getSymbolIcon()) == false) goto L9;
        com.yy.base.imageloader.g.C(this.d.d, r4.getSymbolIcon(), 20, 20);
    L9:
        setOnClickListener(new f(r4, this));
        if (this.g == true) goto L14;
        com.yy.hiyo.relation.base.symbol.a.a.d(r4.getUid(), r4.getType(), r4.getLevel());
        this.g = true;
        return;
    }

    private static final void u3(FriendSymbolInfo r2, ProfileSymbolView r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "$symbolInfo");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ((com.yy.hiyo.relation.base.symbol.c) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.symbol.c.class)).rO(r2.getUid());
        Function0<Unit> r5 = r3.h;
        if (r5 == null) goto L6;
        r5.invoke();
        return;
    }

    @Nullable
    public final Function0<Unit> getOnClickListener() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3(long r9) {
        this.f.a();
        FriendSymbolInfo r0 = com.yy.hiyo.relation.base.symbol.c.a.a((com.yy.hiyo.relation.base.symbol.c) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.symbol.c.class), r9, false, null, 6, null);
        this.f.e(r0.getClass().getName() + r9, r0);
        RelationInfo r1 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r9);
        this.f.e(r1.getClass().getName() + r9, r1);
        g0 r2 = (g0) ServiceManagerProxy.getService(g0.class);
        String r3 = r2.u3(com.yy.appbase.account.b.n()).avatar;
        String r10 = r2.u3(r9).avatar;
        com.yy.base.imageloader.g.C(this.d.b, r3, 24, 24);
        com.yy.base.imageloader.g.C(this.d.c, r10, 24, 24);
    }

    public final void setOnClickListener(@Nullable Function0<Unit> r1) {
        this.h = r1;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class)
    public final void updateRelation(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (r4.i() == false) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r5, "event.source<RelationInfo>()");
        RelationInfo r6 = (RelationInfo) r5;
        t3(((com.yy.hiyo.relation.base.symbol.c) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.symbol.c.class)).I6(r6.getUid()), r6);
    }

    @KvoMethodAnnotation(name = "kvo_is_wearing", sourceClass = FriendSymbolInfo.class, thread = 1)
    public final void updateSymbol(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r5, "event.source<FriendSymbolInfo>()");
        FriendSymbolInfo r6 = (FriendSymbolInfo) r5;
        t3(r6, ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r6.getUid()));
    }

    @KvoMethodAnnotation(name = "kvo_symbol_icon", sourceClass = FriendSymbolInfo.class, thread = 1)
    public final void updateSymbolIcon(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (r4.i() == false) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r5, "event.source<FriendSymbolInfo>()");
        FriendSymbolInfo r6 = (FriendSymbolInfo) r5;
        t3(r6, ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r6.getUid()));
    }
}
