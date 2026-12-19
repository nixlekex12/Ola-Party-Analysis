package com.yy.game.gamemodule.pkgame.gameresult.ui.rank;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.a1;
import com.yy.game.gamemodule.pkgame.gameresult.ui.r;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GameResultSupportRank extends r {

    @Nullable
    private final com.yy.game.gamemodule.pkgame.gameresult.l s0;
    private View t0;
    private TextView u0;
    private TextView v0;
    private View w0;
    private RankGameRecGroupView x0;
    private View y0;

    public GameResultSupportRank(@Nullable Context r1, @Nullable com.yy.game.gamemodule.pkgame.gameresult.l r2, @Nullable GameInfo r3) {
        super(r1, r2, r3);
        this.s0 = r2;
    }

    public static /* synthetic */ void U1(GameResultSupportRank r0, View r1) {
        Z1(r0, r1);
    }

    private static final void Z1(GameResultSupportRank r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.game.gamemodule.pkgame.gameresult.l r2 = r0.s0;
        if (r2 == null) goto L6;
        r2.d0();
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r, com.yy.game.gamemodule.pkgame.gameresult.n
    public void R0(int r3) {
        View r0 = this.t0;
        TextView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("winLayout");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.Y(r0);
        TextView r2 = this.v0;
        if (r2 != null) goto L8;
        Intrinsics.x("tvOtherWin");
    L9:
        r1.setText(String.valueOf(r3));
        return;
    L8:
        r1 = r2;
        goto L9
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r
    protected void V0() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r
    public void createView(@Nullable Context r5) {
        super.createView(r5);
        View r6 = this.i.findViewById(R.id.win_count_layout);
        Intrinsics.checkNotNullExpressionValue(r6, "mContent.findViewById<View>(R.id.win_count_layout)");
        this.t0 = r6;
        TextView r1 = null;
        if (r6 != null) goto L5;
        Intrinsics.x("winLayout");
        r6 = null;
    L5:
        View r7 = r6.findViewById(R.id.my_win_count);
        Intrinsics.checkNotNullExpressionValue(r7, "winLayout.findViewById(R.id.my_win_count)");
        this.u0 = (TextView) r7;
        View r8 = this.t0;
        if (r8 != null) goto L8;
        Intrinsics.x("winLayout");
        r8 = null;
    L8:
        View r9 = r8.findViewById(R.id.other_win_count);
        Intrinsics.checkNotNullExpressionValue(r9, "winLayout.findViewById(R.id.other_win_count)");
        this.v0 = (TextView) r9;
        View r10 = this.t0;
        if (r10 != null) goto L11;
        Intrinsics.x("winLayout");
        r10 = null;
    L11:
        View r11 = r10.findViewById(R.id.tv_win_rule);
        Intrinsics.checkNotNullExpressionValue(r11, "winLayout.findViewById(R.id.tv_win_rule)");
        this.w0 = r11;
        View r12 = this.i.findViewById(R.id.rec_group_view);
        Intrinsics.checkNotNullExpressionValue(r12, "mContent.findViewById(R.id.rec_group_view)");
        this.x0 = (RankGameRecGroupView) r12;
        View r13 = this.i.findViewById(R.id.ic_question);
        Intrinsics.checkNotNullExpressionValue(r13, "mContent.findViewById(R.id.ic_question)");
        this.y0 = r13;
        View r14 = this.l;
        if (r14 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue(r14, "mExpressView");
        com.yy.weight.extensions.k.E(r14);
    L14:
        YYImageView r15 = this.l0;
        if (r15 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue(r15, "imgLikeNew");
        com.yy.weight.extensions.k.E(r15);
    L17:
        View r16 = this.y0;
        if (r16 != null) goto L20;
        Intrinsics.x("ivQuestion");
        r16 = null;
    L20:
        r16.setOnClickListener(new d(this));
        if (CommonExtensionsKt.q(Integer.valueOf(a1.f().e())).intValue() > 680) goto L41;
        ViewGroup.LayoutParams r17 = this.j.getLayoutParams();
        if ((r17 instanceof ViewGroup.MarginLayoutParams) == false) goto L25;
        ViewGroup.MarginLayoutParams r18 = (ViewGroup.MarginLayoutParams) r17;
    L27:
        if (r18 == null) goto L29;
        r18.topMargin -= CommonExtensionsKt.d(40).intValue();
    L29:
        ViewGroup.LayoutParams r19 = this.H.getLayoutParams();
        if ((r19 instanceof ViewGroup.MarginLayoutParams) == false) goto L32;
        ViewGroup.MarginLayoutParams r20 = (ViewGroup.MarginLayoutParams) r19;
    L33:
        if (r20 == null) goto L35;
        r20.topMargin -= CommonExtensionsKt.d(40).intValue();
    L35:
        ViewGroup.LayoutParams r21 = this.k.getLayoutParams();
        if ((r21 instanceof ViewGroup.MarginLayoutParams) == false) goto L38;
        ViewGroup.MarginLayoutParams r22 = (ViewGroup.MarginLayoutParams) r21;
    L39:
        if (r22 == null) goto L41;
        r22.topMargin = CommonExtensionsKt.d(5).intValue();
        goto L41
    L38:
        r22 = null;
        goto L39
    L32:
        r20 = null;
        goto L33
    L25:
        r18 = null;
    L41:
        TextView r23 = this.v0;
        if (r23 != null) goto L44;
        Intrinsics.x("tvOtherWin");
        r23 = null;
    L44:
        com.yy.weight.extensions.k.H(r23);
        TextView r24 = this.u0;
        if (r24 != null) goto L47;
        Intrinsics.x("tvMyWin");
    L48:
        com.yy.weight.extensions.k.H(r1);
        return;
    L47:
        r1 = r24;
        goto L48
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r
    protected int getLayoutId() {
        if (this.g == false) goto L5;
        return R.layout.game_coin_result_layout_support_rank;
    L5:
        return R.layout.game_result_layout_support_rank;
    }

    @Nullable
    public final com.yy.game.gamemodule.pkgame.gameresult.l getUiCallbacks() {
        return this.s0;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r, com.yy.game.gamemodule.pkgame.gameresult.ui.BaseResultPager, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r
    protected void n1() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r, com.yy.game.gamemodule.pkgame.gameresult.n
    public void n3(boolean r4, @NotNull String r5, @NotNull List<GroupInfo> r6) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "groupInfos");
        RankGameRecGroupView r0 = this.x0;
        RankGameRecGroupView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("groupView");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.Y(r0);
        RankGameRecGroupView r2 = this.x0;
        if (r2 != null) goto L8;
        Intrinsics.x("groupView");
        r2 = null;
    L8:
        r2.J3(r4, r5, r6);
        com.yy.game.gamemodule.pkgame.gameresult.l r7 = this.s0;
        if (r7 == null) goto L11;
        r7.i2("goup_recommed_show");
    L11:
        RankGameRecGroupView r8 = this.x0;
        if (r8 != null) goto L14;
        Intrinsics.x("groupView");
    L15:
        r1.setReportListener(new GameResultSupportRank$updateRecGroupView$1(this));
        return;
    L14:
        r1 = r8;
        goto L15
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r
    protected void setTopBg(@NotNull Bitmap r3) {
        Intrinsics.checkNotNullParameter(r3, "bitmap");
        this.j.setBackgroundDrawable(new BitmapDrawable(r3));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r
    protected void t1(@Nullable YYImageView r1, int r2) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r
    protected void u0(@Nullable Context r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.r, com.yy.game.gamemodule.pkgame.gameresult.n
    public void y0(int r3) {
        View r0 = this.t0;
        TextView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("winLayout");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.Y(r0);
        TextView r2 = this.u0;
        if (r2 != null) goto L8;
        Intrinsics.x("tvMyWin");
    L9:
        r1.setText(String.valueOf(r3));
        return;
    L8:
        r1 = r2;
        goto L9
    }
}
