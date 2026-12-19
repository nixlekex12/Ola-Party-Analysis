package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppanel;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.e;
import com.yy.weight.YYPlaceHolderView;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AssistGameTopPanelPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @Nullable
    private View h;

    @Nullable
    private RecycleImageView i;

    @Nullable
    private YYPlaceHolderView j;

    @Nullable
    private YYView k;

    @Nullable
    private YYConstraintLayout l;

    public AssistGameTopPanelPresenter() {
    }

    public static /* synthetic */ void jf(AssistGameTopPanelPresenter r0, View r1) {
        qf(r0, r1);
    }

    public static /* synthetic */ void kf(AssistGameTopPanelPresenter r0, View r1) {
        pf(r0, r1);
    }

    private static final void pf(AssistGameTopPanelPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.mf();
    }

    private static final void qf(AssistGameTopPanelPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.lf();
    }

    public final void lf() {
        YYConstraintLayout r0 = this.l;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        YYView r1 = this.k;
        if (r1 == null) goto L10;
        r1.setVisibility(8);
    L10:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_top_roommessage_btn_click").p("notice_state", "2"));
    }

    public final void mf() {
        YYConstraintLayout r0 = this.l;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        YYView r1 = this.k;
        if (r1 == null) goto L10;
        r1.setVisibility(0);
    L10:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_top_roommessage_btn_click").p("notice_state", "1"));
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_top_roommessage_show"));
    }

    public final void nf(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "root");
        this.h = r2;
        this.i = (RecycleImageView) r2.findViewById(R.id.topExpandIv);
        this.j = (YYPlaceHolderView) r2.findViewById(R.id.guideline);
        this.k = (YYView) r2.findViewById(R.id.topPanelEmptyView);
        this.l = (YYConstraintLayout) r2.findViewById(R.id.topPanelLayout);
        RecycleImageView r3 = this.i;
        if (r3 == null) goto L5;
        r3.setOnClickListener(new a(this));
    L5:
        YYPlaceHolderView r4 = this.j;
        if (r4 == null) goto L9;
        r4.setVisibility(8);
    L9:
        YYView r5 = this.k;
        if (r5 == null) goto L12;
        r5.setOnClickListener(new b(this));
    L12:
        rf();
    }

    public final void rf() {
        int r0 = e.a();
        RecycleImageView r1 = this.i;
        if (r1 == null) goto L8;
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if (r2 == null) goto L9;
        r2.height = r0;
        return;
    L9:
        return;
    }
}
