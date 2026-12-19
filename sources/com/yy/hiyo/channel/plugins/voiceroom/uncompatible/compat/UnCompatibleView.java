package com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.databinding.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.g;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class UnCompatibleView extends YYConstraintLayout implements g {

    @NotNull
    private final u d;

    public static final class a implements h0 {
        final /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a a;

        a(com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            m.l("FTVoiceRoom_UnCompatible", "取消 关闭游戏", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            m.l("FTVoiceRoom_UnCompatible", "确认 关闭游戏", new Object[0]);
            this.a.m5();
        }
    }

    @JvmOverloads
    public UnCompatibleView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        u r7 = u.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Cha…blePanelBinding::inflate)");
        this.d = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = u.b(r8, this);
        goto L7
    }

    public /* synthetic */ UnCompatibleView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private static final void B3(UnCompatibleView r0, com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$presenter");
        r0.v3(r1);
    }

    public static /* synthetic */ void r3(UnCompatibleView r0, com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a r1, View r2) {
        B3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a r0, GameInfo r1, View r2) {
        y3(r0, r1, r2);
    }

    public static /* synthetic */ void t3(UnCompatibleView r0, Boolean r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void u3(UnCompatibleView r0, com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a r1, GameInfo r2) {
        w3(r0, r1, r2);
    }

    private final void v3(com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a r4) {
        new h(getContext()).x(new f0.e().c(true).e(x0.k(R.string.short_tips_close_prepare)).d(new a(r4)).a());
    }

    private static final void w3(UnCompatibleView r6, final com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a r7, final GameInfo r8) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$presenter");
        if (r8 == null) goto L6;
        r6.d.f.setText(x0.l(R.string.team_match_player_count, new Object[]{r8.getMinPlayerCount() + "-8"}));
        RoundConerImageView r0 = r6.d.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.bgImage");
        k.s(r0, r8.getGamePrepareBgUrl());
        r6.d.d.setText(r8.getGname());
        r6.d.g.setOnClickListener(new f(r7, r8));
        return;
    }

    private static final void y3(com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a r0, GameInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$presenter");
        Intrinsics.checkNotNullParameter(r1, "$this_apply");
        r0.showGameRule(r1);
    }

    private static final void z3(UnCompatibleView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        RecycleImageView r3 = r1.d.c;
        if (com.yy.appbase.extension.a.a(r2) == false) goto L5;
        int r4 = 0;
    L6:
        r3.setVisibility(r4);
        return;
    L5:
        r4 = 8;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setPresenter(@NotNull final com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a r4) {
        Intrinsics.checkNotNullParameter(r4, "presenter");
        r4.V().j(r4.mo770getLifeCycleOwner(), new c(this, r4));
        r4.C0().j(r4.mo770getLifeCycleOwner(), new d(this));
        this.d.c.setOnClickListener(new e(this, r4));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.plugins.voiceroom.uncompatible.compat.a) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
