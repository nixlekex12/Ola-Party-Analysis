package com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CreateGameGroupView extends YYFrameLayout {
    private CreateGameView a;
    private YYTextView b;

    public CreateGameGroupView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public CreateGameGroupView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View r5 = View.inflate(r2, R.layout.layout_channel_create_game_empty, this);
        View r6 = r5.findViewById(R.id.createPartyView);
        Intrinsics.checkNotNullExpressionValue(r6, "mView.findViewById(R.id.createPartyView)");
        this.a = (CreateGameView) r6;
        View r7 = r5.findViewById(R.id.noCreatePartyView);
        Intrinsics.checkNotNullExpressionValue(r7, "mView.findViewById(R.id.noCreatePartyView)");
        this.b = (YYTextView) r7;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setClickCreateListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "l");
        CreateGameView r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("createPartyView");
        r0 = null;
    L5:
        r0.setOnClickListener(r2);
    }
}
