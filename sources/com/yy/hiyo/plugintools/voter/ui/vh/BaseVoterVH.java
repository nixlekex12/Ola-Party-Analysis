package com.yy.hiyo.plugintools.voter.ui.vh;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.plugintools.voter.data.VoterData;
import com.yy.hiyo.plugintools.voter.data.VoterStatus;
import com.yy.hiyo.plugintools.voter.ui.VoteTypeView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.money.api.vote.EVoteStatWay;
import net.ihago.money.api.vote.OptionItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class BaseVoterVH<T> extends BaseItemBinder.ViewHolder<T> {

    @NotNull
    private final j b;

    @NotNull
    private final com.yy.hiyo.plugintools.voter.callback.a c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    public BaseVoterVH(@NotNull final View r2, @NotNull j r3, @NotNull com.yy.hiyo.plugintools.voter.callback.a r4) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2);
        this.b = r3;
        this.c = r4;
        this.d = k.b(new BaseVoterVH$binder$2(this));
        this.f = k.b(new BaseVoterVH$mService$2(this));
        this.g = k.b(new BaseVoterVH$selectIc$2(r2));
        this.h = k.b(new BaseVoterVH$voteTypeView$2(r2));
        this.i = k.b(new BaseVoterVH$voteCountView$2(r2));
        this.j = k.b(new BaseVoterVH$voteProcess$2(r2));
    }

    private final YYProgressBar A() {
        return (YYProgressBar) this.j.getValue();
    }

    private final VoteTypeView B() {
        return (VoteTypeView) this.h.getValue();
    }

    private final void C() {
        if (I() == false) goto L5;
        RecycleImageView r0 = y();
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        return;
    L5:
        r0 = y();
        r1 = 8;
        goto L6
    }

    private final void D() {
        if (I() == false) goto L7;
        z().setVisibility(8);
        return;
    L7:
        if ((getData() instanceof com.yy.hiyo.plugintools.voter.data.c) == false) goto L10;
        T r0 = getData();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.plugintools.voter.data.VoteOptionItem");
        z().setVisibility(0);
        z().setText(x0.l(R.string.tips_vote_item_all_count, new Object[]{Long.valueOf(((com.yy.hiyo.plugintools.voter.data.c) r0).c())}));
        return;
    }

    private final void E() {
        if (I() == false) goto L7;
        A().setVisibility(8);
        return;
    L7:
        if ((getData() instanceof com.yy.hiyo.plugintools.voter.data.c) == false) goto L10;
        T r0 = getData();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.plugintools.voter.data.VoteOptionItem");
        com.yy.hiyo.plugintools.voter.data.c r1 = (com.yy.hiyo.plugintools.voter.data.c) r0;
        A().setVisibility(0);
        return;
    }

    private final void F() {
        if (x().getData().getStatus() == VoterStatus.VOTING) goto L5;
    L7:
        B().setVisibility(8);
        return;
    L5:
        if (x().getData().getVoteStatWay() == EVoteStatWay.STAT_FREE.getValue()) goto L7;
        B().setVisibility(0);
        B().setType(x().getData().getVoteStatWay());
        B().setOnClickListener(new b(this));
    }

    private static final void G(BaseVoterVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if ((r2.getData() instanceof com.yy.hiyo.plugintools.voter.data.c) == false) goto L9;
        T r4 = r2.getData();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.plugintools.voter.data.VoteOptionItem");
        int r0 = r2.x().getData().getVoteStatWay();
        com.yy.hiyo.plugintools.voter.callback.a r5 = r2.c;
        OptionItem r6 = ((com.yy.hiyo.plugintools.voter.data.c) r4).b();
        if (r0 != 2) goto L7;
        Long r7 = r6.id;
        Intrinsics.checkNotNullExpressionValue(r7, "this.item.id");
        r5.e(r7.longValue());
        return;
    L7:
        Long r8 = r6.uinfo.uid;
        Intrinsics.checkNotNullExpressionValue(r8, "this.item.uinfo.uid");
        r5.f(r8.longValue());
        return;
    }

    private static final void H(BaseVoterVH r1, Object r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.I() == false) goto L13;
        com.yy.hiyo.plugintools.voter.data.c r4 = (com.yy.hiyo.plugintools.voter.data.c) r2;
        if (r1.x().getData().getLocalSelects().contains(r4.b().id) == false) goto L8;
        r1.x().getData().getLocalSelects().remove(r4.b().id);
    L11:
        com.yy.hiyo.plugintools.voter.c.a.G(r1.b.R2().yf().getPluginId());
        return;
    L8:
        if (r1.x().getData().isSupportMulti() == true) goto L10;
        r1.x().getData().getLocalSelects().clear();
    L10:
        r1.x().getData().getLocalSelects().add(r4.b().id);
        goto L11
    }

    private final void M() {
        if ((getData() instanceof com.yy.hiyo.plugintools.voter.data.c) == false) goto L27;
        T r0 = getData();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.plugintools.voter.data.VoteOptionItem");
        int r1 = (int) ((((com.yy.hiyo.plugintools.voter.data.c) r0).c() / x().getData().getMaxVoteNum()) * 100);     // Catch: ArithmeticException -> L20
        YYProgressBar r2 = A();     // Catch: ArithmeticException -> L20
        if (r2 == null) goto L9;
        r2.setProgress(r1);     // Catch: ArithmeticException -> L20
    L9:
        if (r1 != 100) goto L15;
        YYProgressBar r3 = A();     // Catch: ArithmeticException -> L20
        if (r3 == null) goto L28;
        Drawable r4 = x0.e(R.drawable.vote_progress_bg_completed_drawable);     // Catch: ArithmeticException -> L20
    L14:
        r3.setProgressDrawable(r4);     // Catch: ArithmeticException -> L20
        return;
    L28:
        return;
    L15:
        r3 = A();     // Catch: ArithmeticException -> L20
        if (r3 == null) goto L30;
        r4 = x0.e(R.drawable.vote_progress_bg_loading_drawable);     // Catch: ArithmeticException -> L20
        goto L14
    L30:
        return;
    L20:
        YYProgressBar r5 = A();
        if (r5 == null) goto L31;
        r5.setProgress(0);
        return;
    L31:
        return;
    }

    public static /* synthetic */ void s(BaseVoterVH r0, Object r1, View r2) {
        H(r0, r1, r2);
    }

    public static /* synthetic */ void t(BaseVoterVH r0, View r1) {
        G(r0, r1);
    }

    private final com.yy.base.event.kvo.helper.a u() {
        return (com.yy.base.event.kvo.helper.a) this.d.getValue();
    }

    private final RecycleImageView y() {
        return (RecycleImageView) this.g.getValue();
    }

    private final YYTextView z() {
        return (YYTextView) this.i.getValue();
    }

    public final boolean I() {
        if (x().getData().getVoteStatWay() == EVoteStatWay.STAT_FREE.getValue()) goto L5;
    L9:
        return false;
    L5:
        if (x().getData().isSelected() == true) goto L9;
        if (x().getData().getStatus() != VoterStatus.VOTING) goto L9;
        return true;
    }

    public void J() {
    }

    public void K() {
    }

    public void L() {
    }

    @KvoMethodAnnotation(name = "key_local_select_ids", sourceClass = VoterData.class)
    public final void onLocalSelectChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if ((getData() instanceof com.yy.hiyo.plugintools.voter.data.c) == false) goto L10;
        T r3 = getData();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.plugintools.voter.data.VoteOptionItem");
        if (x().getData().getLocalSelects().contains(((com.yy.hiyo.plugintools.voter.data.c) r3).b().id) == false) goto L7;
        Drawable r4 = y().getDrawable();
        int r0 = 1;
    L8:
        r4.setLevel(r0);
        return;
    L7:
        r4 = y().getDrawable();
        r0 = 0;
        goto L8
    }

    @KvoMethodAnnotation(name = "key_voter_pick_list", sourceClass = VoterData.class)
    public final void onPickUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        K();
        J();
    }

    @KvoMethodAnnotation(name = "key_voter_selected", sourceClass = VoterData.class)
    public final void onSelectChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        C();
        D();
        E();
        K();
        J();
    }

    @KvoMethodAnnotation(name = "key_max_vote_num", sourceClass = VoterData.class)
    public final void onVoteProcessNumUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        M();
    }

    @KvoMethodAnnotation(name = "key_voter_status_key", sourceClass = VoterData.class)
    public final void onVoteStatusChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        F();
        L();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void setData(final T r3) {
        super.setData(r3);
        if ((r3 instanceof com.yy.hiyo.plugintools.voter.data.c) == false) goto L6;
        u().a();
        u().d(x().getData());
        this.itemView.setOnClickListener(new a(this, r3));
        return;
    }

    @NotNull
    public final com.yy.hiyo.plugintools.voter.callback.a v() {
        return this.c;
    }

    @NotNull
    public final j w() {
        return this.b;
    }

    @NotNull
    protected final com.yy.hiyo.plugintools.voter.service.a x() {
        Object r0 = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mService>(...)");
        return (com.yy.hiyo.plugintools.voter.service.a) r0;
    }
}
