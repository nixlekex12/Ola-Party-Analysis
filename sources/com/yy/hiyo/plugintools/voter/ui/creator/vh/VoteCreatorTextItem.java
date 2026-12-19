package com.yy.hiyo.plugintools.voter.ui.creator.vh;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.plugintools.databinding.j0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class VoteCreatorTextItem extends BaseItemBinder.ViewHolder<u> {

    @NotNull
    private final j0 b;

    @NotNull
    private final a c;

    @NotNull
    private final a d;

    public VoteCreatorTextItem(@NotNull j0 r2, @NotNull a r3, @NotNull a r4) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "editListener");
        Intrinsics.checkNotNullParameter(r4, "delListener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public static /* synthetic */ void s(u r0, VoteCreatorTextItem r1, View r2) {
        v(r0, r1, r2);
    }

    public static final /* synthetic */ a t(VoteCreatorTextItem r0) {
        return r0.c;
    }

    private static final void v(u r8, VoteCreatorTextItem r9, View r10) {
        Intrinsics.checkNotNullParameter(r8, "$data");
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (r8.a() == false) goto L6;
        a r1 = r9.d;
        Intrinsics.checkNotNullExpressionValue(r10, "it");
        a.C2248a.a(r1, r10, r8, r9.getBindingAdapterPosition(), null, 8, null);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(u r1) {
        u(r1);
    }

    public void u(@NotNull final u r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        this.b.c.setOnClickListener(new k(r8, this));
        com.yy.weight.extensions.k.k(this.b.b, 0, new AnonymousClass2(this, r8), 1, null);
        if (r8.b() == false) goto L5;
        YYTextView r0 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.panelTextTipsLabel");
        com.yy.weight.extensions.k.Y(r0);
    L6:
        this.b.b.setText(r8.c());
        if (r8.a() == false) goto L9;
        YYImageView r9 = this.b.c;
        int r1 = R.drawable.icon_vote_del_text_red;
    L10:
        r9.setImageResource(r1);
        return;
    L9:
        r9 = this.b.c;
        r1 = R.drawable.icon_vote_del_text;
        goto L10
    L5:
        YYTextView r2 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.panelTextTipsLabel");
        com.yy.weight.extensions.k.E(r2);
        goto L6
    }
}
