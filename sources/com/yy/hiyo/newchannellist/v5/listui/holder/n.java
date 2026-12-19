package com.yy.hiyo.newchannellist.v5.listui.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class n extends m<com.yy.hiyo.newchannellist.f> {

    @NotNull
    private final ViewGroup c;

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.j d;

    public n(@NotNull ViewGroup r3, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r4, @NotNull com.yy.hiyo.newchannellist.databinding.j r5) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "binding");
        YYConstraintLayout r0 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, r4);
        this.c = r3;
        this.d = r5;
        FontUtils.d(r5.k, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        FontUtils.d(r5.j, FontUtils.b(FontUtils.FontType.HagoNumber));
    }

    public /* synthetic */ n(ViewGroup r1, com.yy.hiyo.newchannellist.v5.listui.n r2, com.yy.hiyo.newchannellist.databinding.j r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = com.yy.hiyo.newchannellist.databinding.j.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    private final void D(List<String> r7) {
        this.d.f.removeAllViews();
        Iterator<T> r8 = r7.iterator();
        int r0 = 0;
    L4:
        if (r8.hasNext() == false) goto L12;
        Object r1 = r8.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        String r3 = (String) r1;
        if (r0 == 9) goto L15;
        RecycleImageView r4 = new RecycleImageView(this.c.getContext());
        com.yy.base.imageloader.g.s0(r4, r3).w(true).y(com.yy.base.imageloader.o.s(100, true), com.yy.base.imageloader.o.s(100, true)).p(R.drawable.icon_avatar_default_female).m();
        this.d.f.addView(r4);
        r0 = r2;
        goto L4
    L15:
        return;
    }

    public void E(@NotNull com.yy.hiyo.newchannellist.f r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        RecycleImageView r0 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivFlag");
        A(r0, r8.K());
        com.yy.base.imageloader.g.s0(this.d.b, r8.I()).y(com.yy.base.imageloader.o.s((int) (((double) a1.f().m()) * 0.5d), true), com.yy.base.imageloader.o.s((int) (((double) a1.f().m()) * 0.5d), true)).p(R.drawable.ic_default_channel_avatar).m();
        this.d.k.setText(r8.L());
        this.d.j.setText(String.valueOf(r8.J()));
        D(r8.H());
        this.d.c.b(r8, true);
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        E((com.yy.hiyo.newchannellist.f) r1);
    }
}
