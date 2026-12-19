package com.yy.hiyo.bbs.bussiness.discovery.holder.share;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.hiyo.bbs.bussiness.discovery.bean.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends c<n> {
    public a(@NotNull ViewGroup r2, int r3, @NotNull Function2<? super Integer, ? super com.yy.hiyo.bbs.base.bean.c, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r4, "onInviteClickedListener");
        super(r2, r3, true, r4);
        ViewGroup.LayoutParams r5 = A().getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        int r6 = w0.d(-1.0f);
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r5)).topMargin = r6;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_bbs_new_space_layout;
    }
}
