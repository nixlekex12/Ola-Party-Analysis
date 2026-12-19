package com.yy.game.gamemodule.pkgame.gameresult.coin;

import android.app.Dialog;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.hiyo.coins.base.CoinActivityInfo;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements f, View.OnClickListener {

    @NotNull
    private final List<CoinActivityInfo> a;

    @NotNull
    private final e b;

    @Nullable
    private Dialog c;

    @Nullable
    private TextView d;

    @Nullable
    private ImageView f;

    @Nullable
    private RecyclerView g;

    public d(@NotNull List<CoinActivityInfo> r2, @NotNull e r3) {
        Intrinsics.checkNotNullParameter(r2, "items");
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void a(List r0, Dialog r1, BaseQuickAdapter r2, View r3, int r4) {
        b(r0, r1, r2, r3, r4);
    }

    private static final void b(List r1, Dialog r2, BaseQuickAdapter r3, View r4, int r5) {
        Intrinsics.checkNotNullParameter(r1, "$list");
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(((CoinActivityInfo) r1.get(r5)).getJumpUrl(), "");
        b.a.b(((CoinActivityInfo) r1.get(r5)).getGameId());
        r2.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.i0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        this.c = r5;
        r5.setContentView(R.layout.dialog_gold_game_result_back_guide);
        this.d = (TextView) r5.findViewById(R.id.tv_quit);
        this.f = (ImageView) r5.findViewById(R.id.iv_back);
        RecyclerView r0 = (RecyclerView) r5.findViewById(R.id.rl_items);
        this.g = r0;
        if (r0 == null) goto L8;
        r0.setLayoutManager(new LinearLayoutManager(r5.getContext(), 0, false));
    L8:
        final List r1 = r.N0(this.a, 3);
        RecyclerView r2 = this.g;
        if (r2 == null) goto L12;
        GuideItemAdapter r3 = new GuideItemAdapter(r1);
        r3.setOnItemClickListener(new c(r1, r5));
        r2.setAdapter(r3);
    L12:
        TextView r6 = this.d;
        if (r6 == null) goto L15;
        r6.setOnClickListener(this);
    L15:
        ImageView r7 = this.f;
        if (r7 == null) goto L19;
        r7.setOnClickListener(this);
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r1) {
        Dialog r2 = this.c;
        if (r2 == null) goto L5;
        r2.dismiss();
    L5:
        this.b.a();
        b.a.a();
    }
}
