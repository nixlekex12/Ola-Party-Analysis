package com.yy.hiyo.user.profile.leaderboard.viewholder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.tb;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.c2;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.i;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundConerImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class d extends BaseItemBinder.ViewHolder<TeamUpGameInfoBean> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final RoundConerImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @Nullable
    private List<c2> h;

    @NotNull
    private final b i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.leaderboard.viewholder.d$a$a, reason: collision with other inner class name */
        public static final class C2411a extends BaseItemBinder<TeamUpGameInfoBean, d> {
            C2411a() {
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
            protected d q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = k(r3, r4, R.layout.view_leaderboard_item);
                Intrinsics.checkNotNullExpressionValue(r5, "createItemView(\n        …                        )");
                return new d(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<TeamUpGameInfoBean, d> a() {
            return new C2411a();
        }
    }

    public static final class b implements com.yy.appbase.unifyconfig.e<tb> {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        public void a(@Nullable tb r3) {
            if (this.a.getData() != null) goto L5;
            return;
        L5:
            if (d.v(this.a) == null) goto L14;
            TeamUpGameInfoBean r0 = this.a.getData();
            Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean");
            TeamUpGameInfoBean r1 = r0;
            d r2 = this.a;
            if (r3 == null) goto L10;
            List<String> r4 = r3.b(r1.getGid());
        L11:
            List r5 = d.v(r2);
            Intrinsics.e(r5);
            d.x(r2, r4, r5);
            return;
        L10:
            r4 = null;
            goto L11
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((tb) r1);
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpGameInfoBean a;
        final /* synthetic */ d b;

        c(TeamUpGameInfoBean r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            c0 r4 = ServiceManagerProxy.d();
            if (r4 == null) goto L10;
            m1 r5 = (m1) r4.U(m1.class);
            if (r5 == null) goto L11;
            List<c2> r6 = r5.Dq(this.a);
            if (r6 == null) goto L12;
            d r7 = this.b;
            d.w(r7, r6);
            UnifyConfig.INSTANCE.registerListener(BssCode.TEAM_UP_GAME_CARD_SHOW_INFO_CONFIG, d.u(r7));
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    static {
        j = new a(null);
    }

    public d(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.rciv_game_cover);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.rciv_game_cover)");
        this.b = (RoundConerImageView) r0;
        View r1 = r3.findViewById(R.id.tv_game_name);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_game_name)");
        this.c = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.lineView);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.lineView)");
        this.d = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.tv_game_play_count);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_game_play_count)");
        this.f = (YYTextView) r4;
        View r5 = r3.findViewById(R.id.tv_game_win_count);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tv_game_win_count)");
        this.g = (YYTextView) r5;
        r3.setOnClickListener(new com.yy.hiyo.user.profile.leaderboard.viewholder.c(this));
        this.i = new b(this);
    }

    private final void B(TeamUpGameInfoBean r4) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        m1 r1 = (m1) r0.U(m1.class);
        if (r1 == null) goto L9;
        r1.F9(r4.getGid(), new c(r4, this));
        return;
    L9:
        return;
    }

    private final void C(List<String> r14, List<c2> r15) {
        StringBuilder r0 = new StringBuilder();
        int r3 = 0;
        if (r14 == null) goto L22;
        Iterator<T> r5 = r14.iterator();
        int r6 = 0;
    L6:
        if (r5.hasNext() == false) goto L22;
        Object r7 = r5.next();
        int r8 = r6 + 1;
        if (r6 >= 0) goto L10;
        r.v();
    L10:
        String r9 = (String) r7;
        ArrayList r10 = new ArrayList();
        Iterator<T> r11 = r15.iterator();
    L12:
        if (r11.hasNext() == false) goto L16;
        Object r12 = r11.next();
        if (Intrinsics.c(((c2) r12).c(), r9) == false) goto L12;
        r10.add(r12);
        goto L12
    L16:
        c2 r13 = (c2) r.k0(r10, 0);
        if (r13 == null) goto L21;
        r0.append(r13.a() + ": " + y(r13.b()));
        if (r6 == (r14.size() - 1)) goto L21;
        r0.append("   |   ");
    L21:
        r6 = r8;
    L22:
        if (r14 != null) goto L24;
    L27:
        boolean r16 = true;
    L28:
        if (r16 == false) goto L39;
        Iterator<T> r17 = r15.iterator();
    L31:
        if (r17.hasNext() == false) goto L39;
        Object r18 = r17.next();
        int r19 = r3 + 1;
        if (r3 >= 0) goto L35;
        r.v();
    L35:
        c2 r20 = (c2) r18;
        r0.append(r20.a() + ": " + y(r20.b()));
        if (r3 == (r15.size() - 1)) goto L38;
        r0.append("   |   ");
    L38:
        r3 = r19;
    L39:
        YYTextView r110 = this.g;
        if (r110 == null) goto L56;
        r110.setText(r0.toString());
        return;
    L56:
        return;
    L24:
        if (r14.isEmpty() == true) goto L27;
        r16 = false;
        goto L28
    }

    public static /* synthetic */ void s(d r0, View r1) {
        t(r0, r1);
    }

    private static final void t(d r8, View r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        TeamUpGameInfoBean r10 = r8.getData();
        if (r10 == null) goto L5;
        String r11 = r10.getGid();
    L6:
        String r12 = CommonExtensionsKt.h(r11);
        if (r12 == null) goto L14;
        WebEnvSettings r0 = new WebEnvSettings();
        boolean r1 = true;
        r0.hideTitleBar = true;
        if (r8.getData().getFromUid() != com.yy.appbase.account.b.n()) goto L12;
        r1 = false;
    L12:
        r0.url = UriProvider.n1(r12, Boolean.valueOf(r1), Long.valueOf(r8.getData().getFromUid()), false);
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r0);
        return;
    L14:
        return;
    L5:
        r11 = null;
        goto L6
    }

    public static final /* synthetic */ b u(d r0) {
        return r0.i;
    }

    public static final /* synthetic */ List v(d r0) {
        return r0.h;
    }

    public static final /* synthetic */ void w(d r0, List r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void x(d r0, List r1, List r2) {
        r0.C(r1, r2);
    }

    private final String y(List<String> r6) {
        StringBuilder r0 = new StringBuilder();
        Iterator<T> r1 = r6.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L12;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        r.v();
    L8:
        r0.append((String) r3);
        if (r2 == (r6.size() - 1)) goto L11;
        r0.append("/");
    L11:
        r2 = r4;
        goto L4
    L12:
        String r7 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "sb.toString()");
        return r7;
    }

    private final GameInfo z(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L10;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        i r1 = (i) r0.U(i.class);
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getGameInfoByGid(r4);
    L11:
        return null;
    L10:
        return null;
    }

    public void A(@NotNull TeamUpGameInfoBean r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        k.E(this.d);
        k.E(this.f);
        String r0 = r5.getGid();
        if (r0 == null) goto L7;
        GameInfo r1 = z(r0);
        if (r1 == null) goto L7;
        g.S(this.b, r1.getIconUrl() + x1.s(75), R.drawable.ico_profile_default_avatar, R.drawable.ico_profile_default_avatar);
    L7:
        YYTextView r2 = this.c;
        GameInfo r3 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByIdWithType(r5.getGid(), GameInfoSource.IN_VOICE_ROOM);
        if (r3 == null) goto L10;
        String r4 = r3.getGname();
    L11:
        r2.setText(r4);
        B(r5);
        return;
    L10:
        r4 = null;
        goto L11
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        UnifyConfig.INSTANCE.unregisterListener(BssCode.TEAM_UP_GAME_CARD_SHOW_INFO_CONFIG, this.i);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(TeamUpGameInfoBean r1) {
        A(r1);
    }
}
