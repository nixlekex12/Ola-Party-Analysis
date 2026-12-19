package com.yy.hiyo.channel.component.teamup.startgame;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends YYConstraintLayout {
    public c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        r3();
    }

    private final void r3() {
        View.inflate(getContext(), R.layout.layout_teamup_start_game_view, this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void s3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "bg");
        g.Q((ImageView) findViewById(R.id.bg_start_game), r2);
    }

    public final void t3(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "desc");
        ((YYTextView) findViewById(R.id.tv_start_game)).setText(r2);
    }
}
