package com.yy.hiyo.gamelist.home.adapter.item.coingradegame;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.CustomViewFlipper;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.press.d;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import net.ihago.rec.srv.home.GoldCoinGradeType;
import net.ihago.rec.srv.home.UserTag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends BaseGameHolder<CoinGradeItemData> {

    @NotNull
    private final YYTextView q;

    @NotNull
    private final CustomViewFlipper r;

    @NotNull
    private final TextView s;

    @NotNull
    private final Group t;

    @NotNull
    private final Group u;

    @NotNull
    private final YYTextView v;

    @NotNull
    private final YYTextView w;

    @NotNull
    private final com.yy.hiyo.gamelist.home.ui.widget.flipper.a x;

    @Nullable
    private a y;

    public final class a implements Runnable {
        private final int a;
        final /* synthetic */ b b;

        public a(b r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.Y(this.b, null);
            b.X(this.b).e(this.a);
        }
    }

    public b(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "itemLayout");
        super(r5, 0, 2, null);
        View r0 = this.itemView.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tv_desc)");
        this.q = (YYTextView) r0;
        View r1 = this.itemView.findViewById(R.id.play_num_flipper);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.play_num_flipper)");
        CustomViewFlipper r2 = (CustomViewFlipper) r1;
        this.r = r2;
        View r3 = this.itemView.findViewById(R.id.tv_play);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tv_play)");
        this.s = (TextView) r3;
        View r4 = this.itemView.findViewById(R.id.group_grade_primary);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.group_grade_primary)");
        this.t = (Group) r4;
        View r6 = this.itemView.findViewById(R.id.group_senior);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.group_senior)");
        this.u = (Group) r6;
        View r7 = this.itemView.findViewById(R.id.tv_grade_primary);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.tv_grade_primary)");
        YYTextView r8 = (YYTextView) r7;
        this.v = r8;
        View r9 = this.itemView.findViewById(R.id.tv_grade_senior);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.tv_grade_senior)");
        YYTextView r10 = (YYTextView) r9;
        this.w = r10;
        com.yy.hiyo.gamelist.home.ui.widget.flipper.a r11 = new com.yy.hiyo.gamelist.home.ui.widget.flipper.a();
        this.x = r11;
        d.c(r5);
        k.H(r8);
        k.H(r10);
        R(8);
        S(true, true, true, true);
        r11.d(x0.d(R.dimen.new_home_desc));
        r11.c(x0.b(R.color.color_bbbbbb));
        r2.setAdapter(r11);
        r2.setFlipInterval(4000);
        r2.setRandOffset(1000);
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.ui.widget.flipper.a X(b r0) {
        return r0.x;
    }

    public static final /* synthetic */ void Y(b r0, a r1) {
        r0.y = r1;
    }

    private final void Z(int r2) {
        a r0 = this.y;
        if (r0 == null) goto L5;
        u.Y(r0);
    L5:
        a r1 = new a(this, r2);
        this.y = r1;
        u.U(r1);
    }

    private final void c0(CoinGradeItemData r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        UserTag r0 = r6.getUserTag();
        if (r0 == null) goto L14;
        String r1 = r0.id;
        if (r1 == null) goto L14;
        if (r1.length() <= 0) goto L11;
        boolean r2 = true;
    L12:
        if (r2 != true) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L21;
        d0 r4 = d0.a;
        String r5 = x0.k(R.string.tips_interest_label_game);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_interest_label_game)");
        Object[] r7 = new Object[1];
        UserTag r8 = r6.getUserTag();
        if (r8 == null) goto L19;
        String r9 = r8.name;
    L20:
        r7[0] = r9;
        String r10 = String.format(r5, Arrays.copyOf(r7, 1));
        Intrinsics.checkNotNullExpressionValue(r10, "format(format, *args)");
    L23:
        if (TextUtils.isEmpty(r10) == true) goto L26;
        this.q.setVisibility(0);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
        this.q.setText(r10);
        return;
    L26:
        if (r6.player <= 0) goto L28;
        this.q.setVisibility(8);
        this.r.setVisibility(0);
        this.s.setVisibility(0);
        Z(r6.player);
        return;
    L28:
        this.q.setVisibility(8);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
        return;
    L19:
        r9 = null;
        goto L20
    L21:
        r10 = r6.desc;
        goto L23
    L11:
        r2 = false;
    L14:
        r3 = false;
        goto L15
    }

    private final void d0(CoinGradeItemData r3) {
        CoinGradeInfo r4 = r3.getCoinGradeInfo();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getGradType() != GoldCoinGradeType.GOLD_COIN_GRADE_LOWER.getValue()) goto L9;
        k.Y(this.t);
        k.E(this.u);
        YYTextView r0 = this.v;
    L7:
        r0.setText(String.valueOf(r4.getInitialBet()));
        return;
    L9:
        if (r4.getGradType() != GoldCoinGradeType.GOLD_COIN_GRADE_HIGHER.getValue()) goto L13;
        k.E(this.t);
        k.Y(this.u);
        r0 = this.w;
        goto L7
    }

    private final void e0() {
        if (this.r.getVisibility() != 0) goto L6;
        this.r.s();
        return;
    }

    private final void f0() {
        if (this.r.getVisibility() != 0) goto L6;
        this.r.l();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        b0((CoinGradeItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.c, com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        e0();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r1) {
        super.G(r1);
        f0();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void P(RoundImageView r1, AGameItemData r2) {
        a0(r1, (CoinGradeItemData) r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void Q(AGameItemData r1) {
        b0((CoinGradeItemData) r1);
    }

    protected void a0(@NotNull RoundImageView r8, @NotNull CoinGradeItemData r9) {
        Intrinsics.checkNotNullParameter(r8, "bgImageView");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        g.Q(r8, CommonExtensionsKt.C(r9.squareCover, 103, 0, false, 6, null));
    }

    protected void b0(@NotNull CoinGradeItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.Q(r2);
        c0(r2);
        d0(r2);
    }
}
