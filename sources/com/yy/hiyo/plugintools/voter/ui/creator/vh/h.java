package com.yy.hiyo.plugintools.voter.ui.creator.vh;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.plugintools.databinding.f0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class h extends BaseItemBinder.ViewHolder<r> {

    @NotNull
    private final f0 b;

    @NotNull
    private final a c;

    public h(@NotNull f0 r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
    }

    public static /* synthetic */ void s(h r0, r r1, View r2) {
        u(r0, r1, r2);
    }

    private static final void u(h r2, r r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        a r0 = r2.c;
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r0.a(r4, r3, r2.getBindingAdapterPosition(), PanelItemType.NONE);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(r r1) {
        t(r1);
    }

    public void t(@NotNull final r r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.b.b().setOnClickListener(new g(this, r5));
        this.b.b.setText(x0.k(R.string.tips_voter_entrance_panel_number));
        YYTextView r0 = this.b.c;
        if (r5.a() <= 0) goto L5;
        String r6 = x0.l(R.string.tips_voter_entrance_panel_number_ok, new Object[]{Integer.valueOf(r5.a())});
    L6:
        r0.setText(r6);
        return;
    L5:
        r6 = x0.k(R.string.tips_voter_entrance_panel_number_unselect);
        goto L6
    }
}
