package com.yy.hiyo.channel.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FamilyPartyFlagView extends YYConstraintLayout implements View.OnClickListener {
    private YYImageView d;

    @Nullable
    private a f;

    public interface a {
        void onClick();
    }

    public FamilyPartyFlagView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public FamilyPartyFlagView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public FamilyPartyFlagView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        r3();
    }

    private final void r3() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_family_party_flag, this);
        setBackgroundResource(R.drawable.shape_bg_family_party_flag);
        View r0 = findViewById(R.id.iv_arrow);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.iv_arrow)");
        this.d = (YYImageView) r0;
        setOnClickListener(this);
    }

    @Nullable
    public final a getClickListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r1) {
        a r2 = this.f;
        if (r2 == null) goto L6;
        r2.onClick();
        return;
    }

    public final void s3(boolean r2) {
        if (r2 == false) goto L4;
        k.E(this);
    L4:
        YYImageView r3 = this.d;
        if (r3 != null) goto L7;
        Intrinsics.x("mIvArrow");
        r3 = null;
    L7:
        r3.setImageResource(R.drawable.icon_family_party_down);
    }

    public final void setClickListener(@Nullable a r1) {
        this.f = r1;
    }

    public final void t3() {
        if (getVisibility() == 0) goto L5;
        k.Y(this);
    L5:
        YYImageView r0 = this.d;
        if (r0 != null) goto L8;
        Intrinsics.x("mIvArrow");
        r0 = null;
    L8:
        r0.setImageResource(R.drawable.icon_family_party_up);
    }
}
