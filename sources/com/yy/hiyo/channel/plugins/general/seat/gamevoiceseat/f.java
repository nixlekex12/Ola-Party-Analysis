package com.yy.hiyo.channel.plugins.general.seat.gamevoiceseat;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.k;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f<T extends SeatItem> extends BaseItemBinder.ViewHolder<T> {

    @NotNull
    public static final a g = null;

    @Nullable
    private RoundImageView b;

    @Nullable
    private RecycleImageView c;

    @Nullable
    private k.a d;

    @Nullable
    private SVGAImageView f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements t {
        final /* synthetic */ f<T> a;

        b(f<T> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            m.d("GroupVoiceSeatItemHolder", "onError " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            m.l("GroupVoiceSeatItemHolder", "onUISuccess", new Object[0]);
            g.Q(f.t(this.a), r5.get(0).avatar + x1.s(75));
        }
    }

    static {
        g = new a(null);
    }

    public f(@NotNull View r2, @NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r2);
        initView();
    }

    private final void A(T r3, boolean r4) {
        int r0 = R.drawable.ico_game_voice_open_mic;
        if (r4 == false) goto L8;
        RecycleImageView r5 = this.c;
        if (r3.isMicOpen() == true) goto L15;
        r0 = R.drawable.ico_group_channel_owner;
    L15:
        g.P(r5, r0);
        if (r3.isMicOpen() == true) goto L18;
    L19:
        z();
        return;
    L18:
        if (r3.isMicForbidden() == true) goto L19;
        return;
    L8:
        r5 = this.c;
        if (r3.isMicForbidden() == false) goto L12;
        r0 = R.drawable.ico_game_voice_forbidden_mic;
        goto L15
    L12:
        if (r3.isMicOpen() == true) goto L15;
        r0 = R.drawable.ico_game_voice_mute_mic;
        goto L15
    }

    private final void initView() {
        RoundImageView r0 = (RoundImageView) this.itemView.findViewById(R.id.iv_avatar);
        this.b = r0;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new e(this));
    L5:
        this.c = (RecycleImageView) this.itemView.findViewById(R.id.owner_flag);
        SVGAImageView r1 = (SVGAImageView) this.itemView.findViewById(R.id.svgaSpeaking);
        this.f = r1;
        DyResLoader r2 = DyResLoader.a;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.channel.plugins.general.a.b;
        Intrinsics.checkNotNullExpressionValue(r3, "group_user_speaking");
        r2.m(r1, r3, false);
        SVGAImageView r4 = this.f;
        if (r4 == null) goto L10;
        r4.setVisibility(4);
        return;
    }

    public static /* synthetic */ void s(f r0, View r1) {
        u(r0, r1);
    }

    public static final /* synthetic */ RoundImageView t(f r0) {
        return r0.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void u(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        k.a r2 = r0.d;
        if (r2 == null) goto L6;
        r2.a1((SeatItem) r0.getData());
        return;
    }

    private final void x(long r3) {
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r3, new b(this));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((SeatItem) r1);
    }

    public void v(@NotNull T r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        x(r3.uid);
        if (r3.roleType != 15) goto L5;
        boolean r0 = true;
    L6:
        A(r3, r0);
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void w(@NotNull k.a r2) {
        Intrinsics.checkNotNullParameter(r2, "onSeatItemListener");
        this.d = r2;
    }

    public final void y() {
        SVGAImageView r0 = this.f;
        boolean r1 = false;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        SVGAImageView r2 = this.f;
        if (r2 != null) goto L9;
    L11:
        if (r1 == false) goto L16;
        SVGAImageView r3 = this.f;
        if (r3 == null) goto L17;
        r3.A();
        return;
    L17:
        return;
    L16:
        return;
    L9:
        if (r2.m() == true) goto L11;
        r1 = true;
        goto L11
    }

    public final void z() {
        SVGAImageView r0 = this.f;
        if (r0 == null) goto L6;
        r0.setVisibility(4);
    L6:
        SVGAImageView r1 = this.f;
        if (r1 == null) goto L10;
        r1.I();
        return;
    }
}
