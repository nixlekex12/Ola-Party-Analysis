package com.yy.hiyo.channel.plugins.radio.bottom;

import android.content.Context;
import android.util.AttributeSet;
import androidx.lifecycle.LiveData;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class AbsLinkMicEntryView extends YYConstraintLayout implements com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @NotNull
    private final Runnable d;

    @Nullable
    private LiveData<Integer> f;

    @Nullable
    private WeakReference<f> g;
    private boolean h;

    @JvmOverloads
    public AbsLinkMicEntryView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.d = new a(this);
    }

    private static final void D3(f r1, AbsLinkMicEntryView r2, String r3, f r4, Boolean r5) {
        Intrinsics.checkNotNullParameter(r1, "$this_with");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$cid");
        Intrinsics.checkNotNullParameter(r4, "$presenter");
        if (r1.ib() != null) goto L5;
    L7:
        boolean r6 = false;
    L9:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L15;
        if (r6 == true) goto L15;
        com.yy.weight.extensions.k.Y(r2);
        Long r7 = ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class)).getAnchorLinkMicPrice(r3).f();
        if (r7 != null) goto L14;
        r7 = 0L;
    L14:
        long r8 = r7.longValue();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.r0(r4.c(), r8);
        return;
    L15:
        com.yy.weight.extensions.k.E(r2);
        return;
    L5:
        if (com.yy.appbase.extension.a.a(r1.ib()) == false) goto L7;
        r6 = true;
        goto L9
    }

    private static final void H3(AbsLinkMicEntryView r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.setIconBackgroundResource(CommonExtensionsKt.o(r2));
    }

    private static final void J3(AbsLinkMicEntryView r3, String r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        r3.h = false;
        r3.O3();
        return;
    L11:
        r3.h = true;
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r3.M3(r4);
        return;
    L5:
        if (r4.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private static final void L3(AbsLinkMicEntryView r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.B3(CommonExtensionsKt.o(r2));
    }

    private static final void N3(AbsLinkMicEntryView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h = false;
        r1.O3();
    }

    public static /* synthetic */ void r3(AbsLinkMicEntryView r0) {
        N3(r0);
    }

    public static /* synthetic */ void s3(AbsLinkMicEntryView r0, Integer r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void t3(AbsLinkMicEntryView r0, String r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void u3(AbsLinkMicEntryView r0, Integer r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void v3(f r0, AbsLinkMicEntryView r1, String r2, f r3, Boolean r4) {
        D3(r0, r1, r2, r3, r4);
    }

    public abstract void B3(int r1);

    public void C3(@NotNull final String r3, @NotNull final f r4, @NotNull com.yy.hiyo.mvp.base.i r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "presenter");
        Intrinsics.checkNotNullParameter(r5, "owner");
        this.g = new WeakReference(r4);
        r4.P6().j(r5, new b(r4, this, r3, r4));
        r4.Ib().j(r5, new c(this));
        r4.Rb().j(r5, new d(this));
        K3(r4.T3(), r5);
    }

    public void K3(@NotNull LiveData<Integer> r2, @NotNull com.yy.hiyo.mvp.base.i r3) {
        Intrinsics.checkNotNullParameter(r2, "waitCount");
        Intrinsics.checkNotNullParameter(r3, "owner");
        LiveData<Integer> r0 = this.f;
        if (r0 == null) goto L5;
        r0.p(r3);
    L5:
        r2.j(r3, new e(this));
        this.f = r2;
    }

    public void M3(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "avatar");
        u.Z(this.d);
        u.X(this.d, 5000);
    }

    public abstract void O3();

    public abstract void P3(boolean r1, long r2);

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        this.h = false;
        O3();
        setOnClickListener(null);
        this.f = null;
        com.yy.weight.extensions.k.E(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public abstract void setIconBackgroundResource(int r1);

    protected final void setShowingLastAvatar(boolean r1) {
        this.h = r1;
    }

    protected final void w3(@NotNull Function1<? super String, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        WeakReference<f> r0 = this.g;
        if (r0 == null) goto L8;
        f r1 = r0.get();
        if (r1 == null) goto L9;
        r1.B2(r2);
        return;
    L9:
        return;
    }

    protected final boolean y3() {
        WeakReference<f> r0 = this.g;
        if (r0 == null) goto L7;
        f r1 = r0.get();
        if (r1 == null) goto L7;
        return r1.N();
    L7:
        return false;
    }

    protected final boolean z3() {
        return this.h;
    }
}
