package com.yy.hiyo.channel.plugins.general.teamup.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CreateNoTeamUpPanelView extends YYConstraintLayout {
    private CreateTeamUpCardBtnView d;

    public CreateNoTeamUpPanelView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public CreateNoTeamUpPanelView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        r3();
    }

    private final void r3() {
        View.inflate(getContext(), R.layout.layout_no_team_up_create_panel, this);
        View r0 = findViewById(R.id.emptyCreateBtn);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.emptyCreateBtn)");
        this.d = (CreateTeamUpCardBtnView) r0;
        String r1 = x0.k(R.string.tips_create_team_up_room_channel_play);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_…eam_up_room_channel_play)");
        setText(r1);
    }

    private final void setText(String r2) {
        CreateTeamUpCardBtnView r0 = this.d;
        if (r0 != null) goto L5;
        Intrinsics.x("tvBtn");
        r0 = null;
    L5:
        r0.setText(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCreateListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        CreateTeamUpCardBtnView r0 = this.d;
        if (r0 != null) goto L5;
        Intrinsics.x("tvBtn");
        r0 = null;
    L5:
        r0.setCreateListener(r2);
        setOnClickListener(r2);
    }
}
