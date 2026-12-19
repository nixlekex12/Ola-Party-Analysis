package com.yy.hiyo.channel.component.invite.friend.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.data.relation.Relation;
import com.yy.base.event.kvo.b;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.i;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class InviteFollowView extends FollowView {
    private boolean I;

    public InviteFollowView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
        this.I = true;
        k.Q(getFollowTv());
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView
    public void Fc(@NotNull Relation r2) {
        Intrinsics.checkNotNullParameter(r2, "followStatus");
        super.Fc(r2);
        if (r2 != Relation.NONE) goto L5;
    L8:
        k.E(getFollowImg());
        if (qc() == false) goto L11;
        k.E(getFollowTv());
    L11:
        getFollowTv().setTextColor(i.e("#0B0505"));
        View r3 = getFollowContainer();
        int r0 = R.drawable.bg_follow_no_base;
    L12:
        r3.setBackgroundResource(r0);
        return;
    L5:
        if (r2 == Relation.FAN) goto L8;
        getFollowTv().setTextColor(i.e("#FFFFFF"));
        r3 = getFollowContainer();
        r0 = R.drawable.shape_invite_friend_status_disable;
        goto L12
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView
    public int getLayoutId() {
        return R.layout.layout_follow_state_invite;
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setShown(boolean r1) {
        this.I = r1;
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView
    public void updateFollowStatus(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        super.updateFollowStatus(r2);
        if (this.I == false) goto L5;
        int r3 = 0;
    L6:
        setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }
}
