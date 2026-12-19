package com.yy.hiyo.channel.plugins.ktv.upgrade;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.base.bean.p0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class PopularityUpgradeRewardedLayout extends YYConstraintLayout {

    @NotNull
    private final RecycleImageView d;

    @NotNull
    private final YYTextView f;

    public PopularityUpgradeRewardedLayout(@Nullable Context r2) {
        super(r2);
        View.inflate(getContext(), R.layout.layout_ktv_popularity_upgrade_rewarded, this);
        View r3 = findViewById(R.id.mRivIcon);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.mRivIcon)");
        this.d = (RecycleImageView) r3;
        View r4 = findViewById(R.id.mTvRewardedName);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.mTvRewardedName)");
        this.f = (YYTextView) r4;
    }

    public PopularityUpgradeRewardedLayout(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        View.inflate(getContext(), R.layout.layout_ktv_popularity_upgrade_rewarded, this);
        View r3 = findViewById(R.id.mRivIcon);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.mRivIcon)");
        this.d = (RecycleImageView) r3;
        View r4 = findViewById(R.id.mTvRewardedName);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.mTvRewardedName)");
        this.f = (YYTextView) r4;
    }

    public PopularityUpgradeRewardedLayout(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        View.inflate(getContext(), R.layout.layout_ktv_popularity_upgrade_rewarded, this);
        View r4 = findViewById(R.id.mRivIcon);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.mRivIcon)");
        this.d = (RecycleImageView) r4;
        View r5 = findViewById(R.id.mTvRewardedName);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.mTvRewardedName)");
        this.f = (YYTextView) r5;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void r3(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "iconUrl");
        Intrinsics.checkNotNullParameter(r3, "rewardedContent");
        g.Q(this.d, r2);
        this.f.setText(r3);
    }

    public final void setData(@NotNull p0 r2) {
        Intrinsics.checkNotNullParameter(r2, "popularityLevel");
        r3(r2.a(), r2.b());
    }
}
