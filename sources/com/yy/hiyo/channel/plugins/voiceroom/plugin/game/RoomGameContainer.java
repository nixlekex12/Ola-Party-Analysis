package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.lifecycle.LiveData;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.databinding.i5;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.GamePreparePresenter;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RoomGameContainer extends YYConstraintLayout {

    @NotNull
    private final g0 d;

    @NotNull
    private final i5 f;

    @Nullable
    private com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.p g;
    private boolean h;

    @JvmOverloads
    public RoomGameContainer(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, null, 6, null);
    }

    @JvmOverloads
    public RoomGameContainer(@NotNull Context r4, @NotNull g0 r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "viewFactory");
        super(r4, r6);
        this.d = r5;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        i5 r9 = i5.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Roo…rChannelBinding::inflate)");
        this.f = r9;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = i5.b(r10, this);
        goto L7
    }

    public /* synthetic */ RoomGameContainer(Context r1, g0 r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = new w();
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = null;
    L8:
        this(r1, r2, r3);
    }

    private static final void B3(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    public static /* synthetic */ void r3(Function1 r0, Object r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void s3(Function1 r0, Object r1) {
        z3(r0, r1);
    }

    public static final /* synthetic */ boolean t3(RoomGameContainer r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.p u3(RoomGameContainer r0) {
        return r0.g;
    }

    public static final /* synthetic */ i5 v3(RoomGameContainer r0) {
        return r0.f;
    }

    public static final /* synthetic */ g0 w3(RoomGameContainer r0) {
        return r0.d;
    }

    public static final /* synthetic */ void y3(RoomGameContainer r0, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.p r1) {
        r0.g = r1;
    }

    private static final void z3(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    public final void destroy() {
        this.h = true;
        com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.p r0 = this.g;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.g = null;
    }

    @NotNull
    public final YYFrameLayout getGamingContainer() {
        YYFrameLayout r0 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.gamingContainer");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setPreparePresenter(@NotNull final GamePreparePresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "presenter");
        LiveData<Boolean> r0 = r4.S9();
        com.yy.hiyo.mvp.base.i r1 = ((com.yy.hiyo.channel.cbase.context.c) r4.getMvpContext()).G2();
        final Function1<Boolean, Unit> r2 = new AnonymousClass1(this, r4);
        r0.j(r1, new j0(r2));
    }

    public final void setPresenter(@NotNull com.yy.hiyo.channel.plugins.voiceroom.plugin.b r4) {
        Intrinsics.checkNotNullParameter(r4, "presenter");
        LiveData<Boolean> r0 = r4.R2();
        com.yy.hiyo.mvp.base.i r5 = r4.getMvpContext().G2();
        final Function1<Boolean, Unit> r1 = new C40261(this);
        r0.j(r5, new k0(r1));
    }
}
