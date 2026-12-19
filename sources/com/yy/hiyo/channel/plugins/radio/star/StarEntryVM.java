package com.yy.hiyo.channel.plugins.radio.star;

import android.view.View;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.weight.YYPlaceHolderView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class StarEntryVM extends BaseChannelPresenter<RadioPage, ChannelPageContext<RadioPage>> implements d {

    @NotNull
    private final kotlin.j h;

    @Nullable
    private WeakReference<StarEntryView> i;

    @NotNull
    private final kotlin.j j;

    public StarEntryVM() {
        this.h = kotlin.k.b(new StarEntryVM$model$2(this));
        this.j = kotlin.k.b(new StarEntryVM$upgradeEvent$2(this));
    }

    public static /* synthetic */ void jf(RadioPage r0, StarEntryVM r1, Boolean r2) {
        pf(r0, r1, r2);
    }

    public static final /* synthetic */ c kf(StarEntryVM r0) {
        return r0.lf();
    }

    private final c lf() {
        return (c) this.h.getValue();
    }

    private static final void pf(RadioPage r8, StarEntryVM r9, Boolean r10) {
        Intrinsics.checkNotNullParameter(r8, "$page");
        Intrinsics.checkNotNullParameter(r9, "this$0");
        View r0 = r8.q0();
        YYPlaceHolderView r1 = null;
        StarEntryView r2 = null;
        if (com.yy.appbase.extension.a.a(r10) == true) goto L5;
        if (r0 == null) goto L19;
        com.yy.weight.extensions.k.E(r0);
    L19:
        if ((r0 instanceof YYPlaceHolderView) == false) goto L21;
        r1 = (YYPlaceHolderView) r0;
    L21:
        if (r1 == null) goto L29;
        View r11 = r1.getContentView();
        if (r11 == null) goto L30;
        com.yy.weight.extensions.k.E(r11);
        return;
    L30:
        return;
    L29:
        return;
    L5:
        if ((r0 instanceof YYPlaceHolderView) == false) goto L8;
        StarEntryView r12 = new StarEntryView(r8.getActivityContext(), null, 0, 6, null);
        ((YYPlaceHolderView) r0).c(r12);
        r12.setViewModel(r9);
        WeakReference<StarEntryView> r13 = new WeakReference(r12);
    L7:
        r9.i = r13;
        return;
    L8:
        WeakReference<StarEntryView> r14 = r9.i;
        if (r14 == null) goto L14;
        if (r14 == null) goto L12;
        r2 = r14.get();
    L12:
        if (r2 == null) goto L14;
        return;
    L14:
        if ((r0 instanceof StarEntryView) == false) goto L28;
        com.yy.hiyo.channel.cbase.utils.a.a(r0.getClass());
        ((StarEntryView) r0).setViewModel(r9);
        r13 = new WeakReference(r0);
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        nf((RadioPage) r1, r2);
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<com.yy.appbase.eventobserver.a<Boolean>> mf() {
        return (com.yy.appbase.safelivedata.a) this.j.getValue();
    }

    public void nf(@NotNull final RadioPage r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        if (r4 == true) goto L6;
        lf().g().j(mo770getLifeCycleOwner(), new e(r3, this));
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (ff() == false) goto L9;
        WeakReference<StarEntryView> r0 = this.i;
        if (r0 == null) goto L9;
        StarEntryView r1 = r0.get();
        if (r1 == null) goto L9;
        r1.ec();
    L9:
        this.i = null;
    }

    public void qf() {
        d.a.a(this);
    }
}
