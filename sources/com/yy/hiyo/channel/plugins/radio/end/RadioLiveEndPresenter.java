package com.yy.hiyo.channel.plugins.radio.end;

import android.text.TextUtils;
import android.view.View;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.module.radio.IRadioLiveEndPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.ECategory;
import net.ihago.room.api.rrec.GetChannelsByCategoryReq;
import net.ihago.room.api.rrec.GetChannelsByCategoryRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class RadioLiveEndPresenter extends IRadioLiveEndPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements b {

    @NotNull
    private final String h;

    @Nullable
    private f i;
    private long j;

    @Nullable
    private String k;
    private int l;

    @Nullable
    private String m;
    private boolean n;

    @Nullable
    private RelationInfo o;
    private boolean p;
    private boolean q;

    @NotNull
    private final com.yy.base.event.kvo.helper.a r;

    public static final class a extends k<GetChannelsByCategoryRes> {
        final /* synthetic */ RadioLiveEndPresenter g;

        a(RadioLiveEndPresenter r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetChannelsByCategoryRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            RadioLiveEndPresenter.mf(this.g, false);
            if (this.g.isDestroyed() == false) goto L5;
            return;
        L5:
            f r0 = RadioLiveEndPresenter.lf(this.g);
            if (r0 == null) goto L8;
            r0.J3();
        L8:
            m.d(RadioLiveEndPresenter.kf(this.g), "GetChannelsByCategoryReq, code=" + r6 + ", reason=" + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetChannelsByCategoryRes) r1, r2, r4);
        }

        public void x(@NotNull GetChannelsByCategoryRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            RadioLiveEndPresenter.mf(this.g, false);
            if (this.g.isDestroyed() == false) goto L6;
            return;
        L6:
            if (r.u(r3) == false) goto L10;
            f r4 = RadioLiveEndPresenter.lf(this.g);
            if (r4 == null) goto L14;
            r4.setRecommendInfo(r2.channels);
            return;
        L14:
            return;
        L10:
            f r6 = RadioLiveEndPresenter.lf(this.g);
            if (r6 == null) goto L16;
            r6.J3();
            return;
        }
    }

    public RadioLiveEndPresenter() {
        this.h = "RadioLiveEndPresenter";
        this.r = new com.yy.base.event.kvo.helper.a(this);
    }

    public static final /* synthetic */ String kf(RadioLiveEndPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ f lf(RadioLiveEndPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ void mf(RadioLiveEndPresenter r0, boolean r1) {
        r0.q = r1;
    }

    private final void nf() {
        if (this.p == false) goto L6;
        return;
    L6:
        if (this.j <= 0) goto L9;
        RelationInfo r0 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(this.j);
        this.o = r0;
        com.yy.base.event.kvo.helper.a r1 = this.r;
        Intrinsics.e(r0);
        r1.d(r0);
        this.p = true;
        return;
    }

    private final void qf() {
        if (this.n == false) goto L5;
        return;
    L5:
        this.n = true;
        f r0 = this.i;
        if (r0 == null) goto L8;
        r0.H3();
    L8:
        RelationInfo r1 = this.o;
        if (r1 == null) goto L12;
        com.hgrouter.service.b r2 = ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IRelationService::class.java)");
        com.yy.hiyo.relation.base.a.C2277a.b((com.yy.hiyo.relation.base.a) r2, r1.getUid(), com.yy.hiyo.channel.utils.e.a(getChannel()).getValue(), null, null, 12, null);
        return;
    }

    private final void yf() {
        RelationInfo r0 = this.o;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isFollow() == false) goto L11;
        f r1 = this.i;
        if (r1 == null) goto L16;
        boolean r2 = false;
    L9:
        r1.setFollowBtnVisible(r2);
        return;
    L16:
        return;
    L11:
        if (this.n == true) goto L18;
        r1 = this.i;
        if (r1 == null) goto L19;
        r2 = true;
        goto L9
    L19:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRadioLiveEndPresenter
    public boolean jf() {
        f r0 = this.i;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        f r0 = this.i;
        if (r0 == null) goto L5;
        r0.L3(ff());
    L5:
        this.i = null;
        if (this.p == false) goto L9;
        this.r.a();
        return;
    }

    public void pf() {
        f r0 = this.i;
        boolean r2 = false;
        if (r0 != null) goto L5;
    L7:
        if (r2 == false) goto L13;
        RadioPresenter r3 = (RadioPresenter) getPresenter(RadioPresenter.class);
        if (r3 == null) goto L11;
        r3.Wf(true);
    L11:
        r0.setVisibility(8);
        return;
    L13:
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        r2 = true;
        goto L7
    }

    public void rf() {
        if (this.j > 0) goto L5;
        return;
    L5:
        ((ProfileCardPresenter) getPresenter(ProfileCardPresenter.class)).Cf(this.j, true, OpenProfileFrom.FROM_SEAT, Boolean.FALSE, null, null);
    }

    public void sf() {
        ((RadioTopBarPresenter) getPresenter(RadioTopBarPresenter.class)).Ig();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "container");
        if ((r7 instanceof YYPlaceHolderView) == false) goto L6;
        f r0 = new f(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.i = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r7).c(r0);
    L11:
        if (this.i != null) goto L13;
        m.d(com.yy.appbase.extensions.b.a(this), "setContainer: mView is null!", new Object[0]);
    L13:
        f r8 = this.i;
        if (r8 == null) goto L16;
        r8.setPresenter(this);
    L16:
        xf();
        if (this.j > 0) goto L19;
        return;
    L19:
        if (TextUtils.isEmpty(this.k) == true) goto L21;
    L22:
        f r1 = this.i;
        if (r1 == null) goto L25;
        r1.B3(this.j, this.k, this.l, this.m);
    L25:
        nf();
        return;
    L21:
        if (TextUtils.isEmpty(this.m) == false) goto L22;
        return;
    L6:
        if ((r7 instanceof f) == false) goto L11;
        if (this.i != null) goto L11;
        com.yy.hiyo.channel.cbase.utils.a.a(r7.getClass());
        this.i = (f) r7;
        goto L11
    }

    public void tf() {
        if (this.n == true) goto L12;
        RelationInfo r0 = this.o;
        if (r0 == null) goto L12;
        Intrinsics.e(r0);
        if (r0.isFollow() == true) goto L9;
        qf();
        goto L12
    L9:
        f r1 = this.i;
        if (r1 == null) goto L12;
        r1.setFollowBtnVisible(false);
    L12:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.N(this.j);
    }

    public void uf() {
        GetChannelsByCategoryReq r0 = new GetChannelsByCategoryReq.Builder().cat_id(Integer.valueOf(ECategory.ERadioVideo.getValue())).offset(0).ret_num(4).build();
        f r1 = this.i;
        if (r1 == null) goto L5;
        r1.setLoadingVisible(true);
    L5:
        this.q = true;
        r.o().M(r0, new a(this));
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void updateFollowStatus(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.checkNotNullExpressionValue(r7, "event.source<RelationInfo>()");
        RelationInfo r8 = (RelationInfo) r7;
        m.l(this.h, "updateFollowStatus follow status: %d", new Object[]{Integer.valueOf(r8.getRelation().getValue())});
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        this.n = false;
        if (r8.isFollow() == false) goto L10;
        f r9 = this.i;
        if (r9 == null) goto L12;
        r9.D3(true);
        return;
    L12:
        return;
    L10:
        yf();
    }

    public void vf(@Nullable String r2) {
        f r0 = this.i;
        if (r0 == null) goto L6;
        r0.z3(r2);
        return;
    }

    public void wf(@Nullable UserInfoKS r7) {
        if (r7 == null) goto L8;
        long r1 = r7.uid;
        this.j = r1;
        String r3 = r7.avatar;
        this.k = r3;
        int r4 = r7.sex;
        this.l = r4;
        String r5 = r7.nick;
        this.m = r5;
        f r0 = this.i;
        if (r0 == null) goto L6;
        r0.B3(r1, r3, r4, r5);
    L6:
        nf();
        return;
    }

    public void xf() {
        f r0 = this.i;
        if (r0 != null) goto L5;
    L12:
        f r1 = this.i;
        if (r1 != null) goto L15;
    L17:
        boolean r2 = false;
    L18:
        if (r2 == false) goto L23;
        RadioPresenter r3 = (RadioPresenter) getPresenter(RadioPresenter.class);
        if (r3 == null) goto L24;
        r3.Wf(false);
        return;
    L24:
        return;
    L23:
        return;
    L15:
        if (r1.getVisibility() != 0) goto L17;
        r2 = true;
        goto L18
    L5:
        if (r0.getVisibility() == 0) goto L8;
        r0.setVisibility(0);
        yf();
        uf();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.P();
        goto L12
    L8:
        if (this.q == true) goto L12;
        if (r0.K3() == false) goto L12;
        uf();
        goto L12
    }
}
