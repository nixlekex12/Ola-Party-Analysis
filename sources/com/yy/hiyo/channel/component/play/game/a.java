package com.yy.hiyo.channel.component.play.game;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends RecyclerView.a0 {

    @Nullable
    private TextView b;

    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = (TextView) r2.findViewById(R.id.title);
    }

    public final void s(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        TextView r0 = this.b;
        if (r0 == null) goto L7;
        r0.setText(r2.getGname());
        return;
    }
}
