package com.yy.hiyo.plugintools.voter.ui.creator.vh;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.plugintools.databinding.g0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class VoteCreatorMultiSelectItem extends BaseItemBinder.ViewHolder<q> {

    @NotNull
    private final g0 b;

    @NotNull
    private final Function1<Boolean, Unit> c;

    /* JADX WARN: Multi-variable type inference failed */
    public VoteCreatorMultiSelectItem(@NotNull g0 r8, @NotNull Function1<? super Boolean, Unit> r9) {
        Intrinsics.checkNotNullParameter(r8, "binding");
        Intrinsics.checkNotNullParameter(r9, "listener");
        super(r8.b());
        this.b = r8;
        this.c = r9;
        com.yy.weight.extensions.k.k(r8.b(), 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ void s(VoteCreatorMultiSelectItem r0, boolean r1) {
        r0.v(r1);
    }

    private final void v(boolean r2) {
        if (r2 == false) goto L4;
        YYImageView r3 = this.b.d;
        int r0 = R.drawable.icon_on;
    L5:
        r3.setImageResource(r0);
        return;
    L4:
        r3 = this.b.d;
        r0 = R.drawable.icon_off;
        goto L5
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(q r1) {
        u(r1);
    }

    @NotNull
    public final Function1<Boolean, Unit> t() {
        return this.c;
    }

    public void u(@NotNull q r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        v(r2.a());
    }
}
