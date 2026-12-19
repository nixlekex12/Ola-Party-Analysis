package com.yy.hiyo.teamup.list.viewholder;

import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.cc;
import com.yy.appbase.util.u;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.teamup.list.bean.TeamUpPlayerBean;
import com.yy.hiyo.teamup.list.bean.UserStatusBean;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpPlayerVH extends BaseVH<TeamUpPlayerBean> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final com.yy.hiyo.teamup.list.databinding.b d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.teamup.list.viewholder.TeamUpPlayerVH$a$a, reason: collision with other inner class name */
        public static final class C2353a extends BaseItemBinder<TeamUpPlayerBean, TeamUpPlayerVH> {
            C2353a() {
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected TeamUpPlayerVH q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                com.yy.hiyo.teamup.list.databinding.b r4 = com.yy.hiyo.teamup.list.databinding.b.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new TeamUpPlayerVH(r4);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<TeamUpPlayerBean, TeamUpPlayerVH> a() {
            return new C2353a();
        }
    }

    static {
        h = new a(null);
    }

    public TeamUpPlayerVH(@NotNull com.yy.hiyo.teamup.list.databinding.b r4) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        this.f = kotlin.k.b(TeamUpPlayerVH$searchService$2.INSTANCE);
        this.g = new com.yy.base.event.kvo.helper.a(this);
        this.itemView.setOnClickListener(new q(this));
        r4.l.setOnClickListener(new r(this));
    }

    private final com.yy.hiyo.teamup.list.base.d A() {
        return (com.yy.hiyo.teamup.list.base.d) this.f.getValue();
    }

    private final void B() {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", getData().getUid());
        r1.putInt("im_page_source", 18);
        r0.setData(r1);
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        v.r().n(r0);
    }

    private final void C() {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(getData().getUid()));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.B()));
        r0.setSource(26);
        v.r().d(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r0);
    }

    public static /* synthetic */ void w(TeamUpPlayerVH r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void x(TeamUpPlayerVH r0, View r1) {
        y(r0, r1);
    }

    private static final void y(TeamUpPlayerVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.C();
        com.yy.hiyo.teamup.list.o r4 = com.yy.hiyo.teamup.list.o.a;
        String r0 = r2.getData().getGid();
        YYImageView r5 = r2.d.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ivOnline");
        if (r5.getVisibility() != 0) goto L5;
        boolean r6 = true;
    L6:
        r4.r(r0, r6);
        return;
    L5:
        r6 = false;
        goto L6
    }

    private static final void z(TeamUpPlayerVH r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.B();
        com.yy.hiyo.teamup.list.o r4 = com.yy.hiyo.teamup.list.o.a;
        String r0 = r2.getData().getGid();
        YYImageView r5 = r2.d.g;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.ivOnline");
        if (r5.getVisibility() != 0) goto L5;
        boolean r6 = true;
    L6:
        r4.t(r0, r6);
        return;
    L5:
        r6 = false;
        goto L6
    }

    public void D(@NotNull TeamUpPlayerBean r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        if (u.j(this.itemView) == false) goto L5;
        return;
    L5:
        com.yy.base.imageloader.g.Q(this.d.c, r8.getAvatar());
        this.d.m.setText(r8.getNickname());
        boolean r1 = true;
        if (r8.getGid().length() != 0) goto L8;
        boolean r0 = true;
    L10:
        if (r0 == false) goto L12;
        YYConstraintLayout r2 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.labelLayout");
        com.yy.weight.extensions.k.J(r2);
    L17:
        if (r8.getSex() != ESexType.ESTFemale.getValue()) goto L19;
        int r3 = R.drawable.icon_teamup_female;
    L20:
        this.d.d.setImageResource(r3);
        if (r8.getCity().length() != 0) goto L23;
        boolean r4 = true;
    L25:
        if (r4 == false) goto L27;
        YYView r5 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.divider");
        com.yy.weight.extensions.k.E(r5);
        YYTextView r6 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tvCity");
        com.yy.weight.extensions.k.E(r6);
    L29:
        if (r8.getRankTitle().length() == 0) goto L33;
        r1 = false;
    L33:
        if (r1 == false) goto L35;
        YYTextView r7 = this.d.n;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvRank");
        com.yy.weight.extensions.k.E(r7);
    L36:
        this.g.d(A().Id(r8.getUid()));
        return;
    L35:
        YYTextView r9 = this.d.n;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tvRank");
        com.yy.weight.extensions.k.Y(r9);
        this.d.n.setText(r8.getRankTitle());
        goto L36
    L27:
        YYView r10 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.divider");
        com.yy.weight.extensions.k.Y(r10);
        YYTextView r11 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.tvCity");
        com.yy.weight.extensions.k.Y(r11);
        this.d.j.setText(r8.getCity());
        goto L29
    L23:
        r4 = false;
        goto L25
    L19:
        r3 = R.drawable.icon_teamup_male;
        goto L20
    L12:
        YYConstraintLayout r12 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.labelLayout");
        com.yy.weight.extensions.k.Y(r12);
        GameInfo r13 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByIdWithType(r8.getGid(), GameInfoSource.IN_VOICE_ROOM);
        if (r13 == null) goto L15;
        this.d.k.setText(r13.getGname());
    L15:
        com.yy.base.imageloader.g.Q(this.d.f, cc.b.a(r8.getGid()));
        goto L17
    L8:
        r0 = false;
        goto L10
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        D((TeamUpPlayerBean) r1);
    }

    @KvoMethodAnnotation(name = "online_status", sourceClass = UserStatusBean.class, thread = 1)
    public final void updateOnlineStatus(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        YYImageView r0 = this.d.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (Intrinsics.c(r3.o(), Boolean.TRUE) == false) goto L7;
        int r4 = 0;
    L8:
        r0.setVisibility(r4);
        return;
    L7:
        r4 = 8;
        goto L8
    }
}
