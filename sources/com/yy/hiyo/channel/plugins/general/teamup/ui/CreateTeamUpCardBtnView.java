package com.yy.hiyo.channel.plugins.general.teamup.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CreateTeamUpCardBtnView extends YYConstraintLayout {
    private YYTextView d;

    public CreateTeamUpCardBtnView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public CreateTeamUpCardBtnView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        r3();
    }

    private final void r3() {
        View.inflate(getContext(), R.layout.layout_create_team_up_card_btn, this);
        View r0 = findViewById(R.id.tvBtn);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.tvBtn)");
        this.d = (YYTextView) r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCreateListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        YYTextView r0 = this.d;
        if (r0 != null) goto L5;
        Intrinsics.x("tvBtn");
        r0 = null;
    L5:
        r0.setOnClickListener(r2);
    }

    public final void setText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        YYTextView r0 = this.d;
        if (r0 != null) goto L5;
        Intrinsics.x("tvBtn");
        r0 = null;
    L5:
        r0.setText(r2);
    }
}
