package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends DiscoverWithFollowHolder<com.yy.hiyo.bbs.bussiness.discovery.bean.b> {
    private final int B;

    public i(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        super(r2, r3, true);
        this.B = r3;
        ViewGroup.LayoutParams r4 = A().getLayoutParams();
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        int r5 = w0.d(-1.0f);
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r4)).topMargin = r5;
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.holder.BaseDiscoverHolder
    public int z() {
        return R.layout.item_discover_people_bbs_new_space_layout;
    }
}
