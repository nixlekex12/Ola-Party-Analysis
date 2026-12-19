package com.yy.hiyo.channel.module.recommend.partymaster;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class PartyMasterWindow extends DefaultWindow {

    @NotNull
    private final FragmentActivity a;

    @NotNull
    private final PartyMasterListPage b;

    public PartyMasterWindow(@NotNull FragmentActivity r3, @NotNull e r4) {
        Intrinsics.checkNotNullParameter(r3, "cxt");
        Intrinsics.checkNotNullParameter(r4, "controller");
        super(r3, r4, "PartyMasterWindow");
        this.a = r3;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        PartyMasterListPage r5 = new PartyMasterListPage(r0, r4);
        this.b = r5;
        getBaseLayer().addView(r5);
    }

    @NotNull
    public final PartyMasterListPage getPage() {
        return this.b;
    }

    public final void onBackPress() {
        this.a.onBackPressed();
    }
}
