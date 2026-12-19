package com.yy.im.module.room.refactor.viewmodel;

import android.view.View;
import android.view.ViewGroup;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.voice.base.offlinevoice.VoiceScene;
import com.yy.im.chatim.IMViewModel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class RecordVM extends IMViewModel {

    @Nullable
    private YYFrameLayout f;

    public RecordVM() {
    }

    public static /* synthetic */ void bf(ViewGroup.MarginLayoutParams r0, View r1, RecordVM r2) {
        df(r0, r1, r2);
    }

    private static final void df(ViewGroup.MarginLayoutParams r1, View r2, RecordVM r3) {
        Intrinsics.checkNotNullParameter(r2, "$emoticonView");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r1 == null) goto L6;
        r1.bottomMargin = r2.getMeasuredHeight();
    L6:
        YYFrameLayout r4 = r3.f;
        if (r4 == null) goto L11;
        r4.setLayoutParams(r1);
        return;
    }

    public final void H6() {
        if (ff() == false) goto L14;
        View r0 = getMvpContext().t().lf();
        if (r0 == null) goto L9;
        YYFrameLayout r1 = this.f;
        if (r1 == null) goto L9;
        r1.addView(r0);
    L9:
        YYFrameLayout r2 = this.f;
        if (r2 == null) goto L15;
        r2.setVisibility(0);
        return;
    L15:
        return;
    }

    public final void cf(@NotNull final View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "emoticonView");
        YYFrameLayout r0 = this.f;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L6:
        final ViewGroup.MarginLayoutParams r4 = (ViewGroup.MarginLayoutParams) r1;
        if (r3 == true) goto L15;
        if (r4 == null) goto L11;
        r4.bottomMargin = 0;
    L11:
        YYFrameLayout r5 = this.f;
        if (r5 == null) goto L18;
        r5.setLayoutParams(r4);
        return;
    L18:
        return;
    L15:
        r2.post(new s0(r4, r2, this));
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void ef(@Nullable YYFrameLayout r1) {
        this.f = r1;
    }

    public final boolean ff() {
        return ((com.yy.hiyo.voice.base.offlinevoice.f) getServiceManager().U(com.yy.hiyo.voice.base.offlinevoice.f.class)).Bk(VoiceScene.IM);
    }
}
