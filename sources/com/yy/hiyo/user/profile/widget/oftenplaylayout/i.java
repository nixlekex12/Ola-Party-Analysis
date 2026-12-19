package com.yy.hiyo.user.profile.widget.oftenplaylayout;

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
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.c2;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.webservice.WebEnvSettings;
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
public final class i extends BaseItemBinder.ViewHolder<TeamUpGameInfoBean> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final RoundConerImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYTextView d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.widget.oftenplaylayout.i$a$a, reason: collision with other inner class name */
        public static final class C2428a extends BaseItemBinder<TeamUpGameInfoBean, i> {
            C2428a() {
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
            protected i q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = k(r3, r4, R.layout.item_game_history_v2);
                Intrinsics.checkNotNullExpressionValue(r5, "createItemView(\n        …                        )");
                return new i(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<TeamUpGameInfoBean, i> a() {
            return new C2428a();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ TeamUpGameInfoBean a;
        final /* synthetic */ i b;

        b(TeamUpGameInfoBean r1, i r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(TeamUpGameInfoBean r0, i r1, List r2, tb r3) {
            c(r0, r1, r2, r3);
        }

        private static final void c(TeamUpGameInfoBean r1, i r2, List r3, tb r4) {
            Intrinsics.checkNotNullParameter(r1, "$info");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$it");
            if (r4 == null) goto L5;
            List<String> r5 = r4.e(r1.getGid());
        L6:
            i.u(r2, r5, r3);
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void b(@Nullable Boolean r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            c0 r7 = ServiceManagerProxy.d();
            if (r7 == null) goto L10;
            m1 r8 = (m1) r7.U(m1.class);
            if (r8 == null) goto L11;
            final List<c2> r9 = r8.Dq(this.a);
            if (r9 == null) goto L12;
            final TeamUpGameInfoBean r10 = this.a;
            final i r0 = this.b;
            UnifyConfig.INSTANCE.registerListener(BssCode.TEAM_UP_GAME_CARD_SHOW_INFO_CONFIG, new j(r10, r0, r9));
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    static {
        f = new a(null);
    }

    public i(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.rciv_game_cover);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.rciv_game_cover)");
        this.b = (RoundConerImageView) r0;
        View r1 = r3.findViewById(R.id.tv_game_name);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_game_name)");
        this.c = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.tv_win_count);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_win_count)");
        this.d = (YYTextView) r2;
        r3.setOnClickListener(new h(this));
    }

    public static /* synthetic */ void s(i r0, View r1) {
        t(r0, r1);
    }

    private static final void t(i r8, View r9) {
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

    public static final /* synthetic */ void u(i r0, List r1, List r2) {
        r0.z(r1, r2);
    }

    private final String v(List<String> r6) {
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

    private final GameInfo w(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L10;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getGameInfoByGid(r4);
    L11:
        return null;
    L10:
        return null;
    }

    private final void y(TeamUpGameInfoBean r4) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        m1 r1 = (m1) r0.U(m1.class);
        if (r1 == null) goto L9;
        r1.F9(r4.getGid(), new b(r4, this));
        return;
    L9:
        return;
    }

    private final void z(List<String> r11, List<c2> r12) {
        StringBuilder r0 = new StringBuilder();
        if (r11 == null) goto L20;
        Iterator<T> r3 = r11.iterator();
        int r4 = 0;
    L6:
        if (r3.hasNext() == false) goto L20;
        Object r5 = r3.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L10;
        r.v();
    L10:
        String r7 = (String) r5;
        ArrayList r8 = new ArrayList();
        Iterator<T> r9 = r12.iterator();
    L12:
        if (r9.hasNext() == false) goto L16;
        Object r10 = r9.next();
        if (Intrinsics.c(((c2) r10).c(), r7) == false) goto L12;
        r8.add(r10);
        goto L12
    L16:
        c2 r13 = (c2) r.k0(r8, 0);
        if (r13 == null) goto L19;
        r0.append(r13.a() + ' ' + v(r13.b()) + ' ');
    L19:
        r4 = r6;
    L20:
        if (r11 != null) goto L22;
    L25:
        boolean r14 = true;
    L26:
        if (r14 == false) goto L30;
        c2 r15 = (c2) r.k0(r12, 0);
        if (r15 == null) goto L30;
        r0.append(r15.a() + ' ' + v(r15.b()));
    L30:
        YYTextView r16 = this.d;
        if (r16 == null) goto L43;
        r16.setText(r0.toString());
        return;
    L43:
        return;
    L22:
        if (r11.isEmpty() == true) goto L25;
        r14 = false;
        goto L26
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(TeamUpGameInfoBean r1) {
        x(r1);
    }

    public void x(@NotNull TeamUpGameInfoBean r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        String r0 = r5.getGid();
        if (r0 == null) goto L7;
        GameInfo r1 = w(r0);
        if (r1 == null) goto L7;
        com.yy.base.imageloader.g.S(this.b, r1.getIconUrl() + x1.s(75), R.drawable.ico_profile_default_avatar, R.drawable.ico_profile_default_avatar);
    L7:
        YYTextView r2 = this.c;
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r3 == null) goto L12;
        GameInfo r4 = r3.getGameInfoByIdWithType(r5.getGid(), GameInfoSource.IN_VOICE_ROOM);
        if (r4 == null) goto L12;
        String r6 = r4.getGname();
    L13:
        r2.setText(r6);
        y(r5);
        return;
    L12:
        r6 = null;
        goto L13
    }
}
