package com.yy.hiyo.channel.module.endpage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.module.endpage.stasrtlevelupgrade.StarLevelUpgradePage;
import com.yy.hiyo.channel.module.endpage.view.EndPageDataItemBaseView;
import com.yy.hiyo.channel.module.endpage.view.EndRowView;
import com.yy.hiyo.channel.module.endpage.view.StarRewardHolder;
import com.yy.hiyo.channel.module.endpage.view.StarRewardInfoView;
import com.yy.hiyo.channel.module.endpage.viewmodel.EndContext;
import com.yy.hiyo.channel.module.endpage.viewmodel.EndVM;
import com.yy.hiyo.channel.module.endpage.viewmodel.StarInfoVM;
import com.yy.weight.YYPlaceHolderView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import net.ihago.money.api.anchorlevel.GetLiveInfoForCloseRes;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmRes;
import net.ihago.money.api.starry.GetLiveResultRes;
import net.ihago.money.api.starry.LevelUpRecord;
import net.ihago.money.api.starry.TaskResult;
import net.ihago.money.api.starry.TaskType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChannelEndFullPage extends b {
    private boolean A;
    private StarRewardHolder B;
    private EndContext l;
    private EndVM m;
    private YYLinearLayout n;
    private YYTextView o;
    private YYTextView p;
    private YYTextView q;
    private EndPageDataItemBaseView r;
    private EndPageDataItemBaseView s;
    private EndPageDataItemBaseView t;
    private YYTextView u;
    private YYTextView v;
    private YYPlaceHolderView w;
    private EndRowView x;
    private int y;

    @Nullable
    private com.yy.hiyo.channel.module.endpage.data.c z;

    public ChannelEndFullPage(@NotNull Context r2, @Nullable n r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    public static /* synthetic */ void Ac(View r0) {
        setEndPageData$lambda$4(r0);
    }

    public static /* synthetic */ void Bc(ChannelEndFullPage r0, View r1) {
        Sc(r0, r1);
    }

    public static /* synthetic */ void Cc(ChannelEndFullPage r0, View r1) {
        Tc(r0, r1);
    }

    public static /* synthetic */ void Ec(StarLevelUpgradePage r0, com.yy.hiyo.channel.module.endpage.viewmodel.e r1) {
        Ic(r0, r1);
    }

    private final void Fc(LevelUpRecord r9) {
        com.yy.base.logger.m.l("ChannelEndFullPage", "checkLevelUp " + r9.level + ", " + r9.pass_ratio, new Object[0]);
        if (r9.__isDefaultInstance() == true) goto L10;
        Long r0 = r9.level;
        Intrinsics.checkNotNullExpressionValue(r0, "data.level");
        if (r0.longValue() <= 0) goto L10;
        com.yy.weight.extensions.k.J(this);
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        final StarLevelUpgradePage r1 = new StarLevelUpgradePage(r3, null, 0, 6, null);
        r1.setLevelPassRate((int) r9.pass_ratio.longValue());
        r1.setMCloseCallback(new ChannelEndFullPage$checkLevelUp$1(this, this, r1));
        EndVM r2 = this.m;
        if (r2 != null) goto L9;
        Intrinsics.x("endVm");
        r2 = null;
    L9:
        StarInfoVM r4 = r2.cc();
        Long r5 = r9.level;
        Intrinsics.checkNotNullExpressionValue(r5, "data.level");
        r4.bf(r5.longValue()).j(r4.mo770getLifeCycleOwner(), new h(r1, this));
        r4.bf(r9.level.longValue() + 1).j(r4.mo770getLifeCycleOwner(), new i(r1));
        return;
    L10:
        com.yy.weight.extensions.k.Y(this);
    }

    private static final void Ic(StarLevelUpgradePage r1, com.yy.hiyo.channel.module.endpage.viewmodel.e r2) {
        Intrinsics.checkNotNullParameter(r1, "$page");
        if (r2 == null) goto L6;
        r1.setNextLevelReward(r2);
        return;
    }

    private static final void Jc(StarLevelUpgradePage r3, ChannelEndFullPage r4, com.yy.hiyo.channel.module.endpage.viewmodel.e r5) {
        Intrinsics.checkNotNullParameter(r3, "$page");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 != null) goto L6;
        return;
    L6:
        if (r3.getParent() != null) goto L8;
    L16:
        r3.setUpgradeReward(r5);
        ViewParent r6 = r4.getParent();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.ViewGroup");
        r3.z3((ViewGroup) r6);
        return;
    L8:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r3.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r0).removeView(r3);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L16;
        throw e;
    }

    private final void Kc(int r7) {
        int r0 = this.y;
        boolean r1 = false;
        if (r0 == r7) goto L5;
        Vc(r0, false);
        Vc(r7, true);
    L5:
        this.y = r7;
        dd(r7);
        ad(this.y);
        cd(this.y);
        EndVM r2 = this.m;
        StarRewardHolder r3 = null;
        if (r2 != null) goto L8;
        Intrinsics.x("endVm");
        r2 = null;
    L8:
        StarInfoVM r4 = r2.cc();
        r4.jf(r7);
        if (r7 == 0) goto L21;
        if (r7 != 1) goto L12;
        StarRewardHolder r8 = this.B;
        if (r8 != null) goto L17;
        Intrinsics.x("rewardHolder");
    L18:
        View r9 = r3.d().getContentView();
        if (r9 == null) goto L38;
        com.yy.weight.extensions.k.E(r9);
        return;
    L38:
        return;
    L17:
        r3 = r8;
        goto L18
    L12:
        if (r7 == 2) goto L21;
        return;
    L21:
        StarRewardHolder r10 = this.B;
        if (r10 != null) goto L24;
        Intrinsics.x("rewardHolder");
    L25:
        View r11 = r3.d().getContentView();
        if ((r11 instanceof EndRowView) == false) goto L33;
        if (((EndRowView) r11).getNumber().length() <= 0) goto L30;
        r1 = true;
    L30:
        if (r1 == false) goto L40;
    L36:
        com.yy.weight.extensions.k.Y(r11);
        r4.m765if();
        return;
    L40:
        return;
    L33:
        if ((r11 instanceof StarRewardInfoView) == true) goto L35;
        return;
    L35:
        if (((StarRewardInfoView) r11).v3() == true) goto L36;
        return;
    L24:
        r3 = r10;
        goto L25
    }

    private final int Mc(int r6) {
        EndVM r0 = this.m;
        Object r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("endVm");
        r0 = null;
    L5:
        GetLiveResultRes r2 = r0.df().f();
        if (r2 == null) goto L32;
        List<TaskResult> r3 = r2.task_results;
        if (r3 == null) goto L33;
        Iterator<T> r4 = r3.iterator();
    L11:
        if (r4.hasNext() == false) goto L21;
        Object r5 = r4.next();
        Integer r7 = ((TaskResult) r5).type;
        if (r7 != null) goto L16;
    L18:
        boolean r8 = false;
    L19:
        if (r8 == false) goto L11;
        r1 = r5;
        goto L21
    L16:
        if (r7.intValue() != r6) goto L18;
        r8 = true;
    L21:
        TaskResult r9 = (TaskResult) r1;
        if (r9 == null) goto L34;
        Long r10 = r9.value;
        if (r10 != null) goto L26;
        return 0;
    L26:
        return (int) r10.longValue();
    L34:
        return 0;
    L33:
        return 0;
    L32:
        return 0;
    }

    private final void Nc() {
        EndVM r0 = this.m;
        if (r0 != null) goto L5;
        Intrinsics.x("endVm");
        r0 = null;
    L5:
        r0.df().j(r0.mo770getLifeCycleOwner(), new g(this));
    }

    private static final void Oc(ChannelEndFullPage r7, GetLiveResultRes r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.base.logger.m.l("ChannelEndFullPage", "observeLiveData " + r8, new Object[0]);
        if (r8 != null) goto L6;
        com.yy.weight.extensions.k.Y(r7);
        return;
    L6:
        List<TaskResult> r0 = r8.task_results;
        Intrinsics.checkNotNullExpressionValue(r0, "it.task_results");
        Iterator<T> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L39;
        TaskResult r2 = (TaskResult) r1.next();
        com.yy.base.logger.m.l("ChannelEndFullPage", "task result: type " + r2.type + ", value " + r2.value, new Object[0]);
        Integer r4 = r2.type;
        int r5 = TaskType.TASK_RECEIVE_GIFT.getValue();
        if (r4 == null) goto L15;
        if (r4.intValue() != r5) goto L15;
        r7.cd(r7.y);
    L15:
        int r6 = TaskType.TASK_FANS.getValue();
        if (r4 != null) goto L19;
    L21:
        int r9 = TaskType.TASK_LIVE_TIME.getValue();
        if (r4 == null) goto L27;
        if (r4.intValue() != r9) goto L27;
    L20:
        r7.dd(r7.y);
    L27:
        int r10 = TaskType.TASK_FANS_CLUB.getValue();
        if (r4 == null) goto L33;
        if (r4.intValue() != r10) goto L33;
        r7.setFansClubData(CommonExtensionsKt.p(r2.value));
    L33:
        int r11 = TaskType.TASK_FANS_CLUB_OPEN_NOBLE.getValue();
        if (r4 == null) goto L8;
        if (r4.intValue() != r11) goto L8;
        r7.setFansNobleData(CommonExtensionsKt.p(r2.value));
        goto L8
    L19:
        if (r4.intValue() != r6) goto L21;
    L39:
        LevelUpRecord r12 = r8.level_up_record;
        if (r12 == null) goto L42;
        Intrinsics.checkNotNullExpressionValue(r12, "it.level_up_record");
        r7.Fc(r12);
        return;
    L42:
        com.yy.weight.extensions.k.Y(r7);
    }

    private static final void Sc(ChannelEndFullPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Kc(0);
    }

    private static final void Tc(ChannelEndFullPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Kc(1);
    }

    private static final void Uc(ChannelEndFullPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Kc(2);
    }

    private final void Vc(int r3, boolean r4) {
        YYTextView r0 = null;
        if (r3 != 0) goto L5;
        YYTextView r5 = this.o;
        if (r5 != null) goto L19;
        String r6 = "mTabAllView";
    L18:
        Intrinsics.x(r6);
    L20:
        Yc(r0, r4);
        return;
    L19:
        r0 = r5;
        goto L20
    L5:
        if (r3 != 1) goto L7;
        r5 = this.q;
        if (r5 != null) goto L19;
        r6 = "mTabAudioView";
        goto L18
    L7:
        if (r3 != 2) goto L22;
        r5 = this.p;
        if (r5 != null) goto L19;
        r6 = "mTabVideoView";
        goto L18
    }

    private final void Yc(YYTextView r1, boolean r2) {
        if (r2 == false) goto L4;
        r1.setBackground(x0.e(R.drawable.bg_1affffff_12));
        int r3 = R.color.white;
    L5:
        r1.setTextColor(x0.b(r3));
        return;
    L4:
        r1.setBackgroundToNull();
        r3 = R.color.color_66ffffff;
        goto L5
    }

    private final void ad(int r6) {
        com.yy.hiyo.channel.module.endpage.data.c r0 = this.z;
        if (r0 == null) goto L21;
        if (r6 != 0) goto L6;
        long r1 = r0.d();
    L19:
        bd(r1);
        return;
    L6:
        if (r6 != 1) goto L8;
        r1 = r0.c();
        goto L19
    L8:
        if (r6 != 2) goto L22;
        EndVM r7 = this.m;
        Long r2 = null;
        if (r7 != null) goto L13;
        Intrinsics.x("endVm");
        r7 = null;
    L13:
        GetLiveResultRes r8 = r7.df().f();
        if (r8 == null) goto L16;
        r2 = r8.add_jin_dou;
    L16:
        r1 = Math.max(CommonExtensionsKt.p(r2), CommonExtensionsKt.p(Long.valueOf(r0.e())));
        goto L19
    L22:
        return;
    }

    private final void bd(long r7) {
        getBeanView().setVisibility(0);
        String r0 = "";
        if (r7 < 0) goto L7;
        String r2 = p1.t(r7, 3);
        if (r2 == null) goto L11;
    L10:
        r0 = r2;
    L11:
        EndPageDataItemBaseView r3 = getBeanView();
        String r4 = x0.k(R.string.btn_bean_income);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.btn_bean_income)");
        r3.r(r0, r4);
        com.yy.base.logger.m.l("ChannelEndFullPage", "setBeansData beansStr:%s beans:%s", new Object[]{r0, Long.valueOf(r7)});
        return;
    L7:
        r2 = p1.t(0, 3);
        if (r2 != null) goto L10;
        goto L10
    }

    private final void cd(int r9) {
        EndVM r0 = this.m;
        Long r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("endVm");
        r0 = null;
    L5:
        GetLiveResultRes r2 = r0.df().f();
        if (r2 == null) goto L25;
        List<TaskResult> r3 = r2.task_results;
        if (r3 == null) goto L25;
        Iterator<T> r4 = r3.iterator();
    L11:
        if (r4.hasNext() == false) goto L21;
        Object r5 = r4.next();
        Integer r6 = ((TaskResult) r5).type;
        int r7 = TaskType.TASK_RECEIVE_GIFT.getValue();
        if (r6 != null) goto L16;
    L18:
        boolean r8 = false;
    L19:
        if (r8 == false) goto L11;
    L22:
        TaskResult r10 = (TaskResult) r5;
        if (r10 == null) goto L25;
        Long r11 = r10.value;
    L26:
        long r12 = CommonExtensionsKt.p(r11);
        if (r12 <= 0) goto L29;
        long r13 = r12;
    L33:
        com.yy.base.logger.m.l("ChannelEndFullPage", "updateCharmVisible index " + r9 + ", taskValue " + r12 + ", " + r13 + ", " + this.z, new Object[0]);
        setCharismaData(r13);
        if (r9 == 0) goto L40;
        if (r9 != 1) goto L37;
        setLiveCharmVisible(false);
        return;
    L37:
        if (r9 == 2) goto L40;
        return;
    L40:
        setLiveCharmVisible(this.A);
        return;
    L29:
        com.yy.hiyo.channel.module.endpage.data.c r14 = this.z;
        if (r14 == null) goto L32;
        r1 = Long.valueOf(r14.a());
    L32:
        r13 = CommonExtensionsKt.p(r1);
        goto L33
    L16:
        if (r6.intValue() != r7) goto L18;
        r8 = true;
        goto L19
    L21:
        r5 = null;
    L25:
        r11 = null;
        goto L26
    }

    private final void dd(int r4) {
        com.yy.hiyo.channel.module.endpage.data.b r0 = getMEndPageData();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r4 != 0) goto L7;
        ed(pc(r0), r0.d(), r0.f(), true);
        return;
    L7:
        if (r4 != 1) goto L9;
        ed(mc(r0), r0.a(), r0.b(), false);
        return;
    L9:
        if (r4 != 2) goto L18;
        ed(getLiveTime(), r0.l(), getFansData(), false);
        return;
    }

    private final void ed(int r3, int r4, int r5, boolean r6) {
        setDurationData(r3);
        if (r6 == false) goto L6;
        if (r4 < 0) goto L7;
        com.yy.weight.extensions.k.Y(getAudienceView());
        EndPageDataItemBaseView r7 = getAudienceView();
        String r8 = p1.t(r4, 1);
        Intrinsics.checkNotNullExpressionValue(r8, "getFormatedNumber(enterCount.toLong(), 1)");
        String r0 = x0.k(R.string.title_audience);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_audience)");
        r7.r(r8, r0);
    L7:
        if (r5 < 0) goto L10;
        getFansView().setVisibility(0);
        EndPageDataItemBaseView r9 = getFansView();
        String r10 = p1.t(r5, 1);
        Intrinsics.checkNotNullExpressionValue(r10, "getFormatedNumber(fanCount.toLong(), 1)");
        String r11 = x0.k(R.string.title_new_fans);
        Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.title_new_fans)");
        r9.r(r10, r11);
        return;
    L10:
        return;
    L6:
        com.yy.weight.extensions.k.E(getAudienceView());
        goto L7
    }

    private final int getFansData() {
        int r0 = this.y;
        EndContext r1 = null;
        if (r0 != 0) goto L10;
        EndContext r2 = this.l;
        if (r2 != null) goto L7;
        Intrinsics.x("endContext");
    L25:
        return r1.g().f();
    L7:
        r1 = r2;
        goto L25
    L10:
        if (r0 != 1) goto L16;
        EndContext r3 = this.l;
        if (r3 != null) goto L14;
        Intrinsics.x("endContext");
    L26:
        return r1.g().b();
    L14:
        r1 = r3;
        goto L26
    L16:
        int r4 = Mc(TaskType.TASK_FANS.getValue());
        if (r4 > 0) goto L27;
        EndContext r5 = this.l;
        if (r5 != null) goto L22;
        Intrinsics.x("endContext");
    L24:
        return r1.g().m();
    L22:
        r1 = r5;
        goto L24
    L27:
        return r4;
    }

    private final int getLiveTime() {
        int r0 = this.y;
        EndContext r1 = null;
        if (r0 != 0) goto L10;
        EndContext r2 = this.l;
        if (r2 != null) goto L7;
        Intrinsics.x("endContext");
    L25:
        return r1.g().k();
    L7:
        r1 = r2;
        goto L25
    L10:
        if (r0 != 1) goto L16;
        EndContext r3 = this.l;
        if (r3 != null) goto L14;
        Intrinsics.x("endContext");
    L26:
        return r1.g().c();
    L14:
        r1 = r3;
        goto L26
    L16:
        int r4 = Mc(TaskType.TASK_LIVE_TIME.getValue());
        if (r4 > 0) goto L27;
        EndContext r5 = this.l;
        if (r5 != null) goto L22;
        Intrinsics.x("endContext");
    L24:
        return r1.g().n();
    L22:
        r1 = r5;
        goto L24
    L27:
        return r4;
    }

    private final void setCharismaData(long r3) {
        if (this.A == true) goto L5;
    L10:
        setLiveCharmVisible(false);
        return;
    L5:
        if (this.y == 1) goto L10;
        setLiveCharmVisible(true);
        EndPageDataItemBaseView r0 = this.s;
        if (r0 != null) goto L9;
        Intrinsics.x("charismaView");
        r0 = null;
    L9:
        String r4 = p1.t(r3, 1);
        Intrinsics.checkNotNullExpressionValue(r4, "getFormatedNumber(data, 1)");
        String r5 = x0.k(R.string.channel_drawer_charisma);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.channel_drawer_charisma)");
        r0.r(r4, r5);
    }

    private final void setDurationData(int r4) {
        EndPageDataItemBaseView r0 = this.r;
        if (r0 != null) goto L5;
        Intrinsics.x("durationTv");
        r0 = null;
    L5:
        String r5 = hc(r4);
        String r1 = x0.k(R.string.channel_drawer_title_live_time);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.channel_drawer_title_live_time)");
        r0.r(r5, r1);
    }

    private static final void setEndPageData$lambda$4(View r0) {
    }

    private final void setFansClubData(long r4) {
        EndRowView r0 = this.x;
        EndRowView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("fansClubView");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.Y(r0);
        EndRowView r2 = this.x;
        if (r2 != null) goto L8;
        Intrinsics.x("fansClubView");
    L9:
        String r5 = p1.t(r4, 1);
        Intrinsics.checkNotNullExpressionValue(r5, "getFormatedNumber(data, 1)");
        String r6 = x0.k(R.string.short_tips_new_fans_club_num);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.short_tips_new_fans_club_num)");
        r1.r(r5, r6);
        return;
    L8:
        r1 = r2;
        goto L9
    }

    private final void setFansNobleData(long r8) {
        EndRowView r3 = null;
        if (r8 < 0) goto L27;
        EndPageDataItemBaseView r4 = this.t;
        if (r4 != null) goto L7;
        Intrinsics.x("fansNobleView");
        r4 = null;
    L7:
        com.yy.weight.extensions.k.Y(r4);
        EndPageDataItemBaseView r5 = this.t;
        if (r5 != null) goto L10;
        Intrinsics.x("fansNobleView");
        r5 = null;
    L10:
        String r9 = p1.t(r8, 1);
        Intrinsics.checkNotNullExpressionValue(r9, "getFormatedNumber(data, 1)");
        String r10 = x0.k(R.string.short_tips_task_open_noble_count);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.short…ps_task_open_noble_count)");
        r5.r(r9, r10);
        EndPageDataItemBaseView r11 = this.t;
        if (r11 != null) goto L14;
        Intrinsics.x("fansNobleView");
        r11 = null;
    L14:
        if ((r11 instanceof EndRowView) == false) goto L16;
        EndRowView r12 = (EndRowView) r11;
    L17:
        if (r12 == null) goto L19;
        r12.setHasDivider(false);
    L19:
        EndPageDataItemBaseView r13 = this.s;
        if (r13 != null) goto L23;
        Intrinsics.x("charismaView");
        r13 = null;
    L23:
        if ((r13 instanceof EndRowView) == false) goto L25;
        r3 = (EndRowView) r13;
    L25:
        if (r3 == null) goto L39;
        r3.setHasDivider(true);
        return;
    L39:
        return;
    L16:
        r12 = null;
        goto L17
    L27:
        EndPageDataItemBaseView r14 = this.t;
        if (r14 != null) goto L30;
        Intrinsics.x("fansNobleView");
        r14 = null;
    L30:
        com.yy.weight.extensions.k.E(r14);
        EndPageDataItemBaseView r15 = this.s;
        if (r15 != null) goto L34;
        Intrinsics.x("charismaView");
        r15 = null;
    L34:
        if ((r15 instanceof EndRowView) == false) goto L36;
        r3 = (EndRowView) r15;
    L36:
        if (r3 == null) goto L41;
        r3.setHasDivider(false);
        return;
    }

    private final void setLiveCharmVisible(boolean r3) {
        EndRowView r1 = null;
        if (r3 == false) goto L12;
        EndPageDataItemBaseView r4 = this.s;
        if (r4 != null) goto L7;
        Intrinsics.x("charismaView");
        r4 = null;
    L7:
        com.yy.weight.extensions.k.Y(r4);
        EndPageDataItemBaseView r5 = getBeanView();
        if ((r5 instanceof EndRowView) == false) goto L10;
        r1 = (EndRowView) r5;
    L10:
        if (r1 == null) goto L22;
        boolean r6 = true;
    L20:
        r1.setHasDivider(r6);
        return;
    L22:
        return;
    L12:
        EndPageDataItemBaseView r7 = this.s;
        if (r7 != null) goto L15;
        Intrinsics.x("charismaView");
        r7 = null;
    L15:
        com.yy.weight.extensions.k.E(r7);
        EndPageDataItemBaseView r8 = getBeanView();
        if ((r8 instanceof EndRowView) == false) goto L18;
        r1 = (EndRowView) r8;
    L18:
        if (r1 == null) goto L23;
        r6 = false;
        goto L20
    }

    public static /* synthetic */ void uc(StarLevelUpgradePage r0, ChannelEndFullPage r1, com.yy.hiyo.channel.module.endpage.viewmodel.e r2) {
        Jc(r0, r1, r2);
    }

    public static /* synthetic */ void wc(ChannelEndFullPage r0, GetLiveResultRes r1) {
        Oc(r0, r1);
    }

    public static /* synthetic */ void xc(ChannelEndFullPage r0, View r1) {
        Uc(r0, r1);
    }

    @Override // com.yy.hiyo.channel.module.endpage.b
    public int getLayoutId() {
        return R.layout.layout_channel_end_full_page;
    }

    @Override // com.yy.hiyo.channel.module.endpage.b, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.module.endpage.b
    public void jc() {
        super.jc();
        com.yy.weight.extensions.k.J(this);
        View r0 = findViewById(R.id.tabView);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.tabView)");
        this.n = (YYLinearLayout) r0;
        View r1 = findViewById(R.id.tabAllView);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.tabAllView)");
        this.o = (YYTextView) r1;
        View r2 = findViewById(R.id.tabVideoView);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.tabVideoView)");
        this.p = (YYTextView) r2;
        View r3 = findViewById(R.id.tabAudioView);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.tabAudioView)");
        this.q = (YYTextView) r3;
        View r4 = findViewById(R.id.durationView);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.durationView)");
        this.r = (EndPageDataItemBaseView) r4;
        View r5 = findViewById(R.id.charismaView);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.charismaView)");
        this.s = (EndPageDataItemBaseView) r5;
        View r6 = findViewById(R.id.fansNobleView);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.fansNobleView)");
        this.t = (EndPageDataItemBaseView) r6;
        View r7 = findViewById(R.id.roomIdTv);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.roomIdTv)");
        this.u = (YYTextView) r7;
        View r8 = findViewById(R.id.roomCreateTimeTv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.roomCreateTimeTv)");
        this.v = (YYTextView) r8;
        View r9 = findViewById(R.id.rewardView);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.rewardView)");
        this.w = (YYPlaceHolderView) r9;
        View r10 = findViewById(R.id.fansClubView);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.fansClubView)");
        this.x = (EndRowView) r10;
        EndPageDataItemBaseView r11 = this.s;
        EndRowView r12 = null;
        if (r11 != null) goto L6;
        Intrinsics.x("charismaView");
        r11 = null;
    L6:
        if ((r11 instanceof EndRowView) == false) goto L8;
        r12 = (EndRowView) r11;
    L8:
        if (r12 == null) goto L11;
        r12.setHasDivider(false);
        return;
    }

    public final void setAnchorLevel(@Nullable GetLiveInfoForCloseRes r1) {
    }

    public final void setCurrLiveData(@Nullable GetShowAnchorCurrentLiveCharmRes r5) {
        if (r5 == null) goto L8;
        com.yy.hiyo.channel.module.endpage.data.c r6 = com.yy.hiyo.channel.module.endpage.data.c.f.a(r5);
        this.z = r6;
        if (r6 == null) goto L6;
        qc(r6.d(), r6.b());
        com.yy.weight.extensions.k.Y(getBeanView());
        cd(this.y);
    L6:
        ad(this.y);
        com.yy.base.logger.m.l("ChannelEndFullPage", "setCurrLiveData " + this.z, new Object[0]);
        return;
    }

    public final void setEndContext(@NotNull EndContext r4) {
        Intrinsics.checkNotNullParameter(r4, "endContext");
        this.l = r4;
        this.m = (EndVM) r4.getViewModel(EndVM.class);
        YYPlaceHolderView r0 = this.w;
        EndVM r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("rewardView");
        r0 = null;
    L5:
        EndVM r2 = this.m;
        if (r2 != null) goto L8;
        Intrinsics.x("endVm");
    L9:
        this.B = new StarRewardHolder(r0, r1.cc());
        return;
    L8:
        r1 = r2;
        goto L9
    }

    @Override // com.yy.hiyo.channel.module.endpage.b
    public void setEndPageData(@Nullable com.yy.hiyo.channel.module.endpage.data.b r9) {
        super.setEndPageData(r9);
        if (r9 == null) goto L41;
        YYTextView r2 = null;
        if (r9.n() > 0) goto L7;
    L24:
        YYLinearLayout r0 = this.n;
        if (r0 != null) goto L27;
        Intrinsics.x("mTabView");
        r0 = null;
    L27:
        com.yy.weight.extensions.k.E(r0);
    L29:
        if (r9.n() <= 0) goto L31;
        boolean r1 = true;
    L32:
        this.A = r1;
        if (r9.j() <= 0) goto L39;
        d0 r3 = d0.a;
        String r4 = x0.k(R.string.end_page_create_room_time_reference_only);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.end_p…room_time_reference_only)");
        String r10 = String.format(r4, Arrays.copyOf(new Object[]{s1.g(r9.j(), "year-mon-day hour:min")}, 1));
        Intrinsics.checkNotNullExpressionValue(r10, "format(format, *args)");
        YYTextView r5 = this.v;
        if (r5 != null) goto L37;
        Intrinsics.x("mCreateRoomTimeTv");
    L38:
        r2.setText(r10);
        goto L39
    L37:
        r2 = r5;
    L39:
        Kc(this.y);
        goto L41
    L31:
        r1 = false;
        goto L32
    L7:
        if (r9.c() <= 0) goto L24;
        YYLinearLayout r6 = this.n;
        if (r6 != null) goto L11;
        Intrinsics.x("mTabView");
        r6 = null;
    L11:
        com.yy.weight.extensions.k.Y(r6);
        YYTextView r7 = this.o;
        if (r7 != null) goto L14;
        Intrinsics.x("mTabAllView");
        r7 = null;
    L14:
        r7.setBackground(x0.e(R.drawable.bg_1affffff_12));
        YYTextView r8 = this.o;
        if (r8 != null) goto L17;
        Intrinsics.x("mTabAllView");
        r8 = null;
    L17:
        r8.setOnClickListener(new c(this));
        YYTextView r11 = this.q;
        if (r11 != null) goto L20;
        Intrinsics.x("mTabAudioView");
        r11 = null;
    L20:
        r11.setOnClickListener(new d(this));
        YYTextView r12 = this.p;
        if (r12 != null) goto L23;
        Intrinsics.x("mTabVideoView");
        r12 = null;
    L23:
        r12.setOnClickListener(new e(this));
    L41:
        if (this.A == false) goto L43;
        Nc();
    L44:
        setOnClickListener(new f());
        return;
    L43:
        com.yy.weight.extensions.k.Y(this);
        goto L44
    }

    @Override // com.yy.hiyo.channel.module.endpage.b
    @SuppressLint({"SetTextI18n"})
    public void setRoomId(@Nullable String r6) {
        if (TextUtils.isEmpty(r6) == true) goto L13;
        YYTextView r0 = this.u;
        YYTextView r1 = null;
        if (r0 != null) goto L7;
        Intrinsics.x("mRoomIdTv");
        r0 = null;
    L7:
        r0.setText("ID:" + r6);
        YYTextView r7 = this.u;
        if (r7 != null) goto L10;
        Intrinsics.x("mRoomIdTv");
    L11:
        r1.setVisibility(0);
        return;
    L10:
        r1 = r7;
        goto L11
    }
}
