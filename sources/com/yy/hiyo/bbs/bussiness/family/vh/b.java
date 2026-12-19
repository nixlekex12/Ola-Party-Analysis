package com.yy.hiyo.bbs.bussiness.family.vh;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.w;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.h;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.l;
import net.ihago.channel.srv.mgr.MemberWithStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseItemBinder.ViewHolder<MemberWithStatus> {
    static final /* synthetic */ l<Object>[] i = null;

    @NotNull
    private final w b;

    @NotNull
    private final CircleImageView c;

    @NotNull
    private final RecycleImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final SVGAImageView g;
    private boolean h;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ b a;
        final /* synthetic */ Ref$ObjectRef<d> b;

        a(b r1, Ref$ObjectRef<d> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r2) {
            Intrinsics.checkNotNullParameter(r2, "svgaVideoEntity");
            if (Intrinsics.c(b.u(this.a).getTag(), this.b.element) == true) goto L5;
            return;
        L5:
            k.Y(b.u(this.a));
            b.u(this.a).A();
            b.v(this.a, true);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.family.vh.b$b, reason: collision with other inner class name */
    public static final class C1086b implements t {
        final /* synthetic */ b a;

        C1086b(b r1) {
            this.a = r1;
        }

        private final void c() {
            g.P(b.s(this.a), R.drawable.icon_avatar_default_female);
            b.t(this.a).setText("");
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            if (Intrinsics.c(b.s(this.a).getTag(R.id.vh_req_user_info), this) == false) goto L6;
            c();
            return;
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfoList");
            if (Intrinsics.c(b.s(this.a).getTag(R.id.vh_req_user_info), this) == false) goto L10;
            UserInfoKS r5 = (UserInfoKS) r.j0(r4);
            if (r5 != null) goto L8;
            c();
            return;
        L8:
            g.S(b.s(this.a), r5.avatar + x1.s(75), R.drawable.icon_avatar_default_female, R.drawable.icon_avatar_default_female);
            b.t(this.a).setText(r5.nick);
            return;
        }
    }

    static {
        i = new l[]{kotlin.jvm.internal.z.i(new PropertyReference1Impl(b.class, "userService", "getUserService()Lcom/yy/appbase/service/IUserInfoService;", 0))};
    }

    public b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        this.b = new w(g0.class);
        View r0 = r3.findViewById(R.id.avatarIv);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.avatarIv)");
        this.c = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.status);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.status)");
        this.d = (RecycleImageView) r1;
        View r2 = r3.findViewById(R.id.nickTv);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.nickTv)");
        this.f = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.svgaFollowWave);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.svgaFollowWave)");
        this.g = (SVGAImageView) r4;
    }

    public static final /* synthetic */ CircleImageView s(b r0) {
        return r0.c;
    }

    public static final /* synthetic */ YYTextView t(b r0) {
        return r0.f;
    }

    public static final /* synthetic */ SVGAImageView u(b r0) {
        return r0.g;
    }

    public static final /* synthetic */ void v(b r0, boolean r1) {
        r0.h = r1;
    }

    private final g0 w() {
        return (g0) this.b.a(this, i[0]);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        if (this.h == false) goto L6;
        this.g.A();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.g.I();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(MemberWithStatus r1) {
        x(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x(@NotNull MemberWithStatus r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        C1086b r0 = new C1086b(this);
        g.P(this.c, R.drawable.icon_avatar_default_female);
        this.f.setText("");
        this.c.setTag(R.id.vh_req_user_info, r0);
        g0 r1 = w();
        if (r1 == null) goto L5;
        Long r2 = r5.member.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "data.member.uid");
        r1.EB(r2.longValue(), r0);
    L5:
        Ref$ObjectRef r3 = new Ref$ObjectRef();
        k.J(this.d);
        Boolean r4 = r5.party_status.online;
        Intrinsics.checkNotNullExpressionValue(r4, "data.party_status.online");
        if (r4.booleanValue() == false) goto L22;
        Boolean r6 = r5.party_status.inroom;
        Intrinsics.checkNotNullExpressionValue(r6, "data.party_status.inroom");
        if (r6.booleanValue() == true) goto L10;
        Boolean r7 = r5.party_status.ingame;
        Intrinsics.checkNotNullExpressionValue(r7, "data.party_status.ingame");
        if (r7.booleanValue() == false) goto L20;
        k.Y(this.d);
        RecycleImageView r8 = this.d;
        int r9 = R.drawable.icon_tag_game;
    L21:
        r8.setImageResource(r9);
        goto L22
    L20:
        k.Y(this.d);
        r8 = this.d;
        r9 = R.drawable.icon_bbs_online;
        goto L21
    L10:
        if (Intrinsics.c("radio_video", r5.party_status.plugin) == false) goto L12;
    L15:
        T r10 = h.d;
    L16:
        r3.element = r10;
        goto L22
    L12:
        if (Intrinsics.c("multivideo", r5.party_status.plugin) == true) goto L15;
        r10 = h.c;
    L22:
        Object r11 = r3.element;
        if (r11 == null) goto L25;
        this.g.setTag(r11);
        DyResLoader.a.k(this.g, (d) r3.element, new a(this, r3));
        return;
    L25:
        this.g.I();
        k.J(this.g);
    }
}
