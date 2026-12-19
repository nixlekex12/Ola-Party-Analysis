package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.view.View;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d<T> extends BaseVH<T> implements c1 {

    @Nullable
    private q1<List<com.yy.hiyo.channel.base.bean.c>> d;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, 0 == true ? 1 : 0);
        com.yy.weight.press.d.b r0 = new com.yy.weight.press.d.b();
        r0.a = com.yy.hiyo.channel.module.recommend.base.a.a.a();
        Unit r1 = Unit.a;
        com.yy.weight.press.d.e(r3, true, r0);
    }

    public void a() {
        w();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        if (this.d != null) goto L5;
        q1<List<com.yy.hiyo.channel.base.bean.c>> r0 = new q1();
        this.d = r0;
        r0.a(this);
    L5:
        androidx.lifecycle.t<List<com.yy.hiyo.channel.base.bean.c>> r1 = ChannelLabelBox.a.f();
        q1<List<com.yy.hiyo.channel.base.bean.c>> r2 = this.d;
        Intrinsics.e(r2);
        r1.k(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        if (this.d == null) goto L6;
        androidx.lifecycle.t<List<com.yy.hiyo.channel.base.bean.c>> r0 = ChannelLabelBox.a.f();
        q1<List<com.yy.hiyo.channel.base.bean.c>> r1 = this.d;
        Intrinsics.e(r1);
        r0.o(r1);
        this.d = null;
        return;
    }

    public abstract void w();
}
