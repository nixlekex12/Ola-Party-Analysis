package com.yy.hiyo.cactivity.mine;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import com.yy.hiyo.cactivity.base.view.ActStatusView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.channel.srv.callact.AwardGradeType;
import net.ihago.channel.srv.callact.AwardWinnerStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class MineAwardHolder extends BaseItemBinder.ViewHolder<b> {

    @NotNull
    private final MineAwardService b;

    @NotNull
    private final com.yy.hiyo.cactivity.databinding.c c;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[AwardGradeType.values().length];
            r0[AwardGradeType.AGT_FIRST.ordinal()] = 1;     // Catch: NoSuchFieldError -> L18
        L31:
            r0[AwardGradeType.AGT_SECOND.ordinal()] = 2;     // Catch: NoSuchFieldError -> L19
        L43:
            r0[AwardGradeType.AGT_THIRD.ordinal()] = 3;     // Catch: NoSuchFieldError -> L20
        L33:
            r0[AwardGradeType.AGT_FOURTH.ordinal()] = 4;     // Catch: NoSuchFieldError -> L21
        L35:
            r0[AwardGradeType.AGT_FIFTH.ordinal()] = 5;     // Catch: NoSuchFieldError -> L22
        L11:
            a = r0;
            int[] r1 = new int[AwardWinnerStatus.values().length];
            r1[AwardWinnerStatus.AWS_WAIT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L23
        L29:
            r1[AwardWinnerStatus.AWS_SENT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L24
        L37:
            r1[AwardWinnerStatus.AWS_RECEIVED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L25
        L27:
            r1[AwardWinnerStatus.AWS_EXPIRED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L26
        L16:
            b = r1;
        }
    }

    public MineAwardHolder(@NotNull LayoutInflater r2, @NotNull ViewGroup r3, @NotNull MineAwardService r4, @NotNull com.yy.hiyo.cactivity.databinding.c r5) {
        Intrinsics.checkNotNullParameter(r2, "inflater");
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "service");
        Intrinsics.checkNotNullParameter(r5, "bind");
        super(r5.b());
        this.b = r4;
        this.c = r5;
    }

    public /* synthetic */ MineAwardHolder(LayoutInflater r1, ViewGroup r2, MineAwardService r3, com.yy.hiyo.cactivity.databinding.c r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = com.yy.hiyo.cactivity.databinding.c.c(r1, r2, false);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
    L5:
        this(r1, r2, r3, r4);
    }

    public static /* synthetic */ void s(MineAwardHolder r0, b r1, View r2) {
        y(r0, r1, r2);
    }

    public static /* synthetic */ void t(b r0, MineAwardHolder r1, View r2) {
        w(r0, r1, r2);
    }

    public static final /* synthetic */ void u(MineAwardHolder r0, b r1) {
        r0.x(r1);
    }

    private static final void w(b r8, MineAwardHolder r9, View r10) {
        Intrinsics.checkNotNullParameter(r8, "$data");
        Intrinsics.checkNotNullParameter(r9, "this$0");
        ActItemSource r11 = ActItemSource.MineAwards;
        com.yy.hiyo.cactivity.base.service.h r0 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG();
        String r1 = r8.a().act_info.act_id;
        Intrinsics.checkNotNullExpressionValue(r1, "data.award.act_info.act_id");
        r0.b(r1, r11.getValue());
        com.yy.hiyo.cactivity.base.report.a.a.k("my_activity_list_activity_click", r8.a().act_info.cid, r8.a().act_info.act_id, 4, j0.k(new Pair[]{o.a("enter_source", "2"), o.a("act_status", "2"), o.a("my_act_tag_id", "3"), o.a("item_num", String.valueOf(r9.getBindingAdapterPosition())), o.a("line_num", String.valueOf((r9.getBindingAdapterPosition() / 2) + 1))}));
    }

    private final void x(final b r9) {
        int r0 = a.b[r9.b().ordinal()];
        if (r0 != 1) goto L5;
        this.c.g.setBackgroundColor(-4330);
        this.c.g.setTextColor(-16777216);
        float r1 = 18;
        this.c.g.setText(ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.ca_award_gift, com.yy.weight.span.d.a(w0.d(r1), w0.d(r1)), com.yy.weight.span.c.f()).d().append(x0.k(R.string.ca_mine_award_to_receive)).l());
        this.c.g.setOnClickListener(new g(this, r9));
        return;
    L5:
        if (r0 != 2) goto L7;
    L9:
        this.c.g.setBackgroundColor(-789257);
        this.c.g.setTextColor(-6710887);
        YYTextView r10 = this.c.g;
        float r2 = 18;
        IChainSpan r3 = ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.ca_award_gift_grey, com.yy.weight.span.d.a(w0.d(r2), w0.d(r2)), com.yy.weight.span.c.f()).d();
        String r4 = x0.k(R.string.ca_mine_award_received);
    L10:
        r10.setText(r3.append(r4).l());
        this.c.g.setOnClickListener(null);
        return;
    L7:
        if (r0 == 3) goto L9;
        this.c.g.setBackgroundColor(-789257);
        this.c.g.setTextColor(-6710887);
        r10 = this.c.g;
        float r5 = 18;
        r3 = ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.ca_award_gift_grey, com.yy.weight.span.d.a(w0.d(r5), w0.d(r5)), com.yy.weight.span.c.f()).d();
        r4 = x0.k(R.string.ca_mine_award_expired);
        goto L10
    }

    private static final void y(final MineAwardHolder r2, final b r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        r2.b.g(r3.a(), new MineAwardHolder$updateBtnStatus$1$1(r3, r2));
        com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "my_reward_list_award_receive_icon_click", null, 2, null);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        com.yy.hiyo.cactivity.base.report.a.a.k("act_item_show", getData().a().act_info.cid, getData().a().act_info.act_id, ActItemSource.MineAwards.getValue(), j0.o(j0.e(new Pair("item_num", String.valueOf(getBindingAdapterPosition()))), com.yy.hiyo.cactivity.base.bean.b.c(getData().a().act_info)));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(b r1) {
        v(r1);
    }

    public void v(@NotNull final b r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        RoundImageView r0 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r0, "bind.ivCover");
        float r2 = 40;
        com.yy.weight.extensions.k.q(r0, r7.a().act_info.cover, w0.d(r2), w0.d(r2));
        this.c.i.setText(r7.a().act_info.name);
        ActStatusView r1 = this.c.h;
        Integer r3 = r7.a().act_info.status;
        Intrinsics.checkNotNullExpressionValue(r3, "data.award.act_info.status");
        int r4 = r3.intValue();
        Long r5 = r7.a().act_info.start_at;
        Intrinsics.checkNotNullExpressionValue(r5, "data.award.act_info.start_at");
        r1.r3(r4, r5.longValue());
        this.c.h.s3();
        TextView r6 = this.c.d;
        Integer r8 = r7.a().winner.grade_type;
        Intrinsics.checkNotNullExpressionValue(r8, "data.award.winner.grade_type");
        AwardGradeType r9 = AwardGradeType.fromValue(r8.intValue());
        if (r9 != null) goto L5;
        int r10 = -1;
    L7:
        if (r10 != 1) goto L9;
        int r11 = R.string.ca_award_first_grade;
    L22:
        String r12 = x0.k(r11);
    L23:
        r6.setText(r12);
        float r13 = 18;
        this.c.b.setText(ChainSpan.b.c(ChainSpan.h, null, 1, null).append(x0.k(R.string.ca_mine_award_price)).q(R.drawable.icon_diamond_36, com.yy.weight.span.d.a(w0.d(r13), w0.d(r13)), com.yy.weight.span.c.f()).append("" + m.a(r7.a())).l());
        x(r7);
        this.c.b().setOnClickListener(new h(r7, this));
        return;
    L9:
        if (r10 != 2) goto L11;
        r11 = R.string.ca_award_second_grade;
        goto L22
    L11:
        if (r10 != 3) goto L13;
        r11 = R.string.ca_award_third_grade;
        goto L22
    L13:
        if (r10 != 4) goto L15;
        r11 = R.string.ca_award_fourth_grade;
        goto L22
    L15:
        if (r10 == 5) goto L17;
        r12 = "";
        goto L23
    L17:
        r11 = R.string.ca_award_fifth_grade;
        goto L22
    L5:
        r10 = a.a[r9.ordinal()];
        goto L7
    }
}
