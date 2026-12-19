package com.yy.hiyo.plugintools.voter.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class VoteTypeView extends YYFrameLayout {

    @NotNull
    private final kotlin.j a;

    public VoteTypeView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public VoteTypeView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = kotlin.k.b(new VoteTypeView$iconView$2(this));
        View.inflate(r2, R.layout.view_vote_type, this);
    }

    private final RecycleImageView getIconView() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-iconView>(...)");
        return (RecycleImageView) r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setType(int r2) {
        if (r2 != 2) goto L5;
        RecycleImageView r3 = getIconView();
        int r0 = R.drawable.icon_vote_type_diamond;
    L9:
        r3.setImageResource(r0);
        return;
    L5:
        if (r2 != 3) goto L11;
        r3 = getIconView();
        r0 = R.drawable.icon_vote_type_gift;
        goto L9
    }
}
