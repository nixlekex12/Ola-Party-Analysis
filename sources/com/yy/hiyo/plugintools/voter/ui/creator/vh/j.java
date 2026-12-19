package com.yy.hiyo.plugintools.voter.ui.creator.vh;

import android.annotation.SuppressLint;
import android.view.View;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.plugintools.databinding.h0;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class j extends BaseItemBinder.ViewHolder<s> {

    @NotNull
    private final h0 b;

    @NotNull
    private final b c;

    public j(@NotNull h0 r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
    }

    public static /* synthetic */ void s(j r0, s r1, View r2) {
        u(r0, r1, r2);
    }

    private static final void u(j r2, s r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        boolean r5 = !r2.c.b(r3.b().a().uid);
        r2.v(r5);
        r2.c.a(r3, r5);
    }

    private final void v(boolean r2) {
        if (r2 == false) goto L4;
        YYImageView r3 = this.b.k;
        int r0 = R.drawable.button_selected;
    L5:
        r3.setImageResource(r0);
        return;
    L4:
        r3 = this.b.k;
        r0 = R.drawable.icon_vote_un_select;
        goto L5
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(s r1) {
        t(r1);
    }

    @SuppressLint({"SetTextI18n"})
    public void t(@NotNull final s r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.b.b().setOnClickListener(new i(this, r5));
        RoundImageView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.headerIcon");
        String r1 = r5.b().a().avatar;
        Intrinsics.checkNotNullExpressionValue(r1, "data.user.userInfoKS.avatar");
        float r2 = 40;
        HgImageLoader.t(r0).l(r1).y(w0.d(r2), w0.d(r2)).m();
        this.b.j.setText(r5.b().a().nick);
        v(this.c.b(r5.b().a().uid));
        this.b.g.setText("ID:" + r5.b().a().vid);
        if (r5.a() <= 0) goto L9;
        YYView r3 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.llIdTvLine");
        com.yy.weight.extensions.k.Y(r3);
        YYTextView r4 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.llMicTv");
        com.yy.weight.extensions.k.Y(r4);
        if (r5.c() == false) goto L7;
        YYTextView r6 = this.b.i;
        int r7 = R.string.tips_voter_entrance_panel_search_anchor;
    L8:
        r6.setText(x0.k(r7));
        return;
    L7:
        r6 = this.b.i;
        r7 = R.string.tips_voter_entrance_panel_search_mic;
        goto L8
    L9:
        YYView r8 = this.b.h;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.llIdTvLine");
        com.yy.weight.extensions.k.E(r8);
        YYTextView r9 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.llMicTv");
        com.yy.weight.extensions.k.E(r9);
    }
}
