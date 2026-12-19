package com.yy.hiyo.channel.plugins.audiopk.pk.warning;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.t;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.pk.base.audio.bean.k;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PkWarningViewModel extends AbsAudioPkPresenter implements e {

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> h;

    @Nullable
    private PkWarningView i;
    private boolean j;

    public PkWarningViewModel() {
        this.h = new com.yy.appbase.safelivedata.a();
    }

    public static /* synthetic */ void qf(PkWarningViewModel r0, Boolean r1) {
        tf(r0, r1);
    }

    public static /* synthetic */ void rf(PkWarningViewModel r0, k r1) {
        uf(r0, r1);
    }

    private static final void tf(PkWarningViewModel r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = com.yy.appbase.extension.a.a(r2);
        PkWarningView r4 = r1.i;
        if (r3 == false) goto L6;
        if (r4 == null) goto L9;
        r4.i();
        return;
    L9:
        return;
    L6:
        if (r4 == null) goto L11;
        r4.j();
        return;
    }

    private static final void uf(PkWarningViewModel r1, k r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        r1.vf(r2);
    }

    private final void vf(k r7) {
        com.yy.appbase.safelivedata.a<Boolean> r0 = this.h;
        if (r7 == null) goto L5;
        Long r1 = Long.valueOf(r7.d());
    L7:
        if (CommonExtensionsKt.p(r1) > 0) goto L9;
    L17:
        boolean r8 = false;
    L18:
        r0.q(Boolean.valueOf(r8));
        return;
    L9:
        if (this.j == true) goto L17;
        if (r7 == null) goto L13;
        String r9 = r7.a();
        if (r9 == null) goto L13;
    L15:
        if (Intrinsics.c(r9, e()) == false) goto L17;
        r8 = true;
    L13:
        r9 = "";
        goto L15
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void T5(@NotNull String r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "pkId");
        if (r3 == 100) goto L6;
        this.h.q(Boolean.FALSE);
        return;
    }

    public final void sf(boolean r1) {
        this.j = r1;
        com.yy.hiyo.pk.base.audio.b r2 = kf();
        if (r2 == null) goto L7;
        t<k> r3 = r2.c();
        if (r3 == null) goto L7;
        k r4 = r3.f();
    L8:
        vf(r4);
        return;
    L7:
        r4 = null;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "container");
        if ((r8 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r2 = ((AudioPkContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        PkWarningView r0 = new PkWarningView(r2, null, 0, 6, null);
        this.i = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r8).c(r0);
        this.h.j(mo770getLifeCycleOwner(), new a(this));
        com.yy.hiyo.pk.base.audio.b r9 = kf();
        if (r9 == null) goto L11;
        t<k> r10 = r9.c();
        if (r10 == null) goto L12;
        r10.j(mo770getLifeCycleOwner(), new b(this));
        return;
    L12:
        return;
    }
}
