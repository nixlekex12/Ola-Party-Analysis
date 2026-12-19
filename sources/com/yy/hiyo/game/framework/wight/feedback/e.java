package com.yy.hiyo.game.framework.wight.feedback;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends RecyclerView.a0 {

    @NotNull
    private View b;

    @NotNull
    private final String c;

    @NotNull
    private final YYTextView d;

    @Nullable
    private c f;

    @Nullable
    private b g;

    public e(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "rootView");
        super(r2);
        this.b = r2;
        this.c = "FeedBackTypeViewHolder";
        View r3 = r2.findViewById(R.id.fk_types);
        Intrinsics.checkNotNullExpressionValue(r3, "rootView.findViewById(R.id.fk_types)");
        YYTextView r4 = (YYTextView) r3;
        this.d = r4;
        r4.setOnClickListener(new d(this));
    }

    public static /* synthetic */ void s(e r0, View r1) {
        t(r0, r1);
    }

    private static final void t(e r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        b r3 = r1.g;
        if (r3 == null) goto L6;
        r3.a(r1.f, r1.getPosition());
        return;
    }

    private final String v(int r2) {
        return m.j.a(r2);
    }

    public final void u(int r2, @Nullable c r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.f = r3;
        this.d.setText(v(r3.a()));
        if (r3.b() == false) goto L7;
        YYTextView r4 = this.d;
        boolean r5 = true;
    L8:
        r4.setActivated(r5);
        return;
    L7:
        r4 = this.d;
        r5 = false;
        goto L8
    }

    public final void w(@Nullable b r1) {
        this.g = r1;
    }
}
