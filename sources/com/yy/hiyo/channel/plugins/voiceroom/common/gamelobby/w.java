package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class w extends RecyclerView.a0 {

    @NotNull
    private TextView b;

    public w(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        View r3 = r2.findViewById(R.id.first_choose);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById<TextView>(R.id.first_choose)");
        this.b = (TextView) r3;
    }

    public static /* synthetic */ void s(y r0, a0 r1, View r2) {
        u(r0, r1, r2);
    }

    private static final void u(y r1, a0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "$item");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r1.a(r2, r3);
    }

    public final void t(@NotNull final a0 r3, @NotNull final y r4) {
        Intrinsics.checkNotNullParameter(r3, "item");
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.b.setText(r3.b());
        this.b.setOnClickListener(new v(r4, r3));
    }

    @NotNull
    public final TextView v() {
        return this.b;
    }
}
