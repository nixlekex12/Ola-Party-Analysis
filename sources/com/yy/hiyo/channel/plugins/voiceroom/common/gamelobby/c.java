package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends YYConstraintLayout {
    private int d;

    @Nullable
    private View f;

    public static final class a implements y {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.y
        public void a(@NotNull a0 r2, @NotNull View r3) {
            Intrinsics.checkNotNullParameter(r2, "mode");
            Intrinsics.checkNotNullParameter(r3, "textView");
            c.y3(this.a, r2.a());
            View r4 = c.v3(this.a);
            if (r4 == null) goto L6;
            r4.setSelected(false);
        L6:
            r3.setSelected(true);
            c.w3(this.a, r3);
        }
    }

    public c(@NotNull Context r6, @NotNull List<a0> r7, @NotNull final x r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "multiModeInfo");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r6);
        View.inflate(r6, R.layout.layout_game_lobby_choose_mode, this);
        setBackgroundColor(-1);
        View r0 = findViewById(R.id.ok_btn);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.ok_btn)");
        View r1 = findViewById(R.id.rv_mode);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.rv_mode)");
        final RecyclerView r2 = (RecyclerView) r1;
        r2.setLayoutManager(new GridLayoutManager(r6, 2));
        r2.addItemDecoration(new c0());
        me.drakeet.multitype.f r9 = new me.drakeet.multitype.f();
        r9.w(a0.class, new z(new a(this)));
        r9.y(r7);
        r2.setAdapter(r9);
        ((YYTextView) r0).setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.a(r8, this));
        r2.post(new b(r2));
    }

    public static /* synthetic */ void r3(RecyclerView r0) {
        u3(r0);
    }

    public static /* synthetic */ void s3(x r0, c r1, View r2) {
        t3(r0, r1, r2);
    }

    private static final void t3(x r0, c r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.a(r1.d);
    }

    private static final void u3(RecyclerView r1) {
        Intrinsics.checkNotNullParameter(r1, "$rv");
        RecyclerView.a0 r2 = r1.findViewHolderForAdapterPosition(0);
        if ((r2 instanceof w) == false) goto L5;
        w r3 = (w) r2;
    L6:
        if (r3 == null) goto L11;
        TextView r4 = r3.v();
        if (r4 == null) goto L12;
        r4.performClick();
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r3 = null;
        goto L6
    }

    public static final /* synthetic */ View v3(c r0) {
        return r0.f;
    }

    public static final /* synthetic */ void w3(c r0, View r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void y3(c r0, int r1) {
        r0.d = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
