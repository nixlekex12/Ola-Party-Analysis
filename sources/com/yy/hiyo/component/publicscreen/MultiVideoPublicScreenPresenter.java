package com.yy.hiyo.component.publicscreen;

import android.view.View;
import android.view.ViewGroup;
import com.yy.base.utils.a1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class MultiVideoPublicScreenPresenter extends VoicePublicScreenPresenter {
    public MultiVideoPublicScreenPresenter() {
    }

    @Override // com.yy.hiyo.component.publicscreen.VoicePublicScreenPresenter, com.yy.hiyo.component.publicscreen.PublicScreenPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        super.ta(r2);
        PublicScreenView r3 = gg();
        if (r3 == null) goto L8;
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if (r4 == null) goto L9;
        r4.height = a1.f().e() / 4;
        return;
    L9:
        return;
    }
}
