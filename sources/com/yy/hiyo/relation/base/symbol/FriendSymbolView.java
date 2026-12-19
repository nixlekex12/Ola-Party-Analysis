package com.yy.hiyo.relation.base.symbol;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.yy.appbase.data.FriendSymbolInfo;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FriendSymbolView extends YYImageView {

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;
    private boolean f;
    private long g;

    @JvmOverloads
    public FriendSymbolView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.d = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void h(FriendSymbolInfo r0, View r1) {
        k(r0, r1);
    }

    private final void j(final FriendSymbolInfo r4, RelationInfo r5) {
        if (r4.shouldShow() == true) goto L5;
    L12:
        k.E(this);
        return;
    L5:
        if (r5.isFriend() == false) goto L12;
        k.Y(this);
        if (CommonExtensionsKt.k(r4.getSymbolIcon()) == false) goto L9;
        g.C(this, r4.getSymbolIcon(), 20, 20);
    L9:
        setOnClickListener(new b(r4));
        if (this.f == true) goto L14;
        a.a.d(r4.getUid(), r4.getType(), r4.getLevel());
        this.f = true;
        return;
    }

    private static final void k(FriendSymbolInfo r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "$symbolInfo");
        ((c) ServiceManagerProxy.getService(c.class)).rO(r2.getUid());
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void i(long r5) {
        if (this.g == r5) goto L6;
        this.g = r5;
        this.d.a();
        FriendSymbolInfo r0 = ((c) ServiceManagerProxy.getService(c.class)).I6(r5);
        this.d.e(r0.getClass().getName() + r5, r0);
        RelationInfo r1 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r5);
        this.d.e(r1.getClass().getName() + r5, r1);
        return;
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
        j(((c) ServiceManagerProxy.getService(c.class)).I6(r6.getUid()), r6);
    }

    @KvoMethodAnnotation(name = "kvo_is_wearing", sourceClass = FriendSymbolInfo.class, thread = 1)
    public final void updateSymbol(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r5, "event.source<FriendSymbolInfo>()");
        FriendSymbolInfo r6 = (FriendSymbolInfo) r5;
        j(r6, ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r6.getUid()));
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
        j(r6, ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r6.getUid()));
    }
}
