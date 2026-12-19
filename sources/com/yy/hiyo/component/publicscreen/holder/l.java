package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.channel.base.bean.AssistGameFriendsBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.LatentFriendsMsg;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class l extends d<LatentFriendsMsg> {

    @NotNull
    public static final a x = null;

    @NotNull
    private final RoundImageView r;

    @NotNull
    private final RoundImageView s;
    private long t;

    @NotNull
    private final com.yy.base.event.kvo.helper.a u;
    private boolean v;

    @NotNull
    private String w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("AssistGameFollowFriendsHolder", "onError message:" + r3 + " id:" + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            com.yy.base.logger.m.l("AssistGameFollowFriendsHolder", "onUISuccess", new Object[0]);
            if (r5.isEmpty() == true) goto L6;
            com.yy.base.imageloader.g.Q(l.h0(this.a), r5.get(0).avatar + com.yy.base.utils.x1.s(75));
            return;
        }
    }

    static {
        x = new a(null);
    }

    public l(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2, r3);
        View r4 = this.itemView.findViewById(R.id.iv_user);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.iv_user)");
        this.r = (RoundImageView) r4;
        View r5 = this.itemView.findViewById(R.id.btn_follow);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.btn_follow)");
        RoundImageView r6 = (RoundImageView) r5;
        this.s = r6;
        this.u = new com.yy.base.event.kvo.helper.a(this);
        this.w = "";
        r6.setOnClickListener(new j(this));
    }

    public static /* synthetic */ void e0(l r0, View r1) {
        g0(r0, r1);
    }

    public static /* synthetic */ void f0(l r0, UserInfoKS r1) {
        k0(r0, r1);
    }

    private static final void g0(l r9, View r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (r9.t != 0) goto L5;
        return;
    L5:
        if (r9.v == true) goto L9;
        com.hgrouter.service.b r11 = ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        Intrinsics.checkNotNullExpressionValue(r11, "getService(IRelationService::class.java)");
        com.yy.hiyo.relation.base.a.C2277a.b((com.yy.hiyo.relation.base.a) r11, r9.t, EPath.PATH_VOICE.getValue(), null, null, 12, null);
        r9.i0();
        return;
    }

    public static final /* synthetic */ RoundImageView h0(l r0) {
        return r0.r;
    }

    private final void i0() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_enter_type", "45").p("gid", this.w));
    }

    private static final void k0(l r1, UserInfoKS r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$uInfo");
        com.yy.base.imageloader.g.Q(r1.r, r2.avatar + com.yy.base.utils.x1.s(75));
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    private final void onFollowStatusChanged(com.yy.base.event.kvo.b r2) {
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source()");
        if (((RelationInfo) r3).isFollow() == false) goto L5;
        this.s.setAlpha(0.3f);
        boolean r4 = true;
    L6:
        this.v = r4;
        return;
    L5:
        this.s.setAlpha(1.0f);
        r4 = false;
        goto L6
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        j0((LatentFriendsMsg) r1);
    }

    public void j0(@Nullable LatentFriendsMsg r7) {
        super.P(r7);
        com.yy.base.logger.m.l("AssistGameFollowFriendsHolder", "bindView", new Object[0]);
        if (r7 == null) goto L19;
        AssistGameFriendsBean r8 = r7.getAssistGameFriendsBean();
        if (r8 == null) goto L20;
        this.w = r8.getGid();
        List<Long> r2 = r8.getList();
        if (r2 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == true) goto L21;
        this.t = r8.getList().get(0).longValue();
        RelationInfo r9 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(this.t);
        this.u.d(r9);
        final UserInfoKS r10 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(this.t);
        Intrinsics.checkNotNullExpressionValue(r10, "getService(IUserInfoServ…    .getUserInfo(userUid)");
        if (r10.ver <= 0) goto L17;
        com.yy.base.taskexecutor.u.W(new k(this, r10));
        return;
    L17:
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(this.t, new b(this));
        return;
    L21:
        return;
    L9:
        if (r2.isEmpty() == true) goto L12;
        r3 = false;
        goto L13
    L20:
        return;
    }
}
