package com.yy.im.module.room.refactor.viewmodel;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.im.chatim.IMContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class r0 extends BaseItemBinder<com.yy.im.model.a, PrivacyGuideHolder> {

    @NotNull
    private final IMContext b;

    public r0(@NotNull IMContext r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.b = r2;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
        return q(r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder
    public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
        return q(r1, r2);
    }

    @NotNull
    protected PrivacyGuideHolder q(@NotNull LayoutInflater r8, @NotNull ViewGroup r9) {
        Intrinsics.checkNotNullParameter(r8, "inflater");
        Intrinsics.checkNotNullParameter(r9, "parent");
        return new PrivacyGuideHolder(this.b, r9, null, null, 12, null);
    }
}
