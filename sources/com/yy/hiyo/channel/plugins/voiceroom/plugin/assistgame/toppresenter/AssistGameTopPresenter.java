package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.component.topbar.TopView;
import com.yy.hiyo.channel.component.topbar.VoiceRoomTopPresenter;
import com.yy.hiyo.channel.component.topbar.g;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppanel.AssistGameTopPanelPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class AssistGameTopPresenter extends VoiceRoomTopPresenter {
    public AssistGameTopPresenter() {
    }

    private static final void Bg(AssistGameTopPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ((AssistGameTopPanelPresenter) r0.getPresenter(AssistGameTopPanelPresenter.class)).lf();
    }

    public static /* synthetic */ void zg(AssistGameTopPresenter r0, View r1) {
        Bg(r0, r1);
    }

    public void Ag() {
        if ((yf() instanceof TopView) == false) goto L6;
        g r0 = yf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.component.topbar.TopView");
        Cg();
        ((RecycleImageView) ((TopView) r0).findViewById(R.id.assistGameCollapseIv)).setOnClickListener(new a(this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    @NotNull
    protected g Cf() {
        FragmentActivity r1 = ((c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        return new AssistTopView(r1, null, 0, 6, null);
    }

    public final void Cg() {
        if ((yf() instanceof b) == false) goto L6;
        g r0 = yf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.IAssistTopView");
        ((b) r0).H1();
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.component.topbar.e
    public boolean Jd() {
        return true;
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void dg(int r1) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void fg(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof AssistTopView) == false) goto L6;
        kg((g) r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        super.ta(r2);
        Ag();
    }
}
