package com.yy.hiyo.match_game;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.Gender;
import com.yy.appbase.ui.dialog.w;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.y0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.bean.a2;
import com.yy.hiyo.channel.base.bean.b2;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.match_game.base.bean.MatchGameItemBean;
import com.yy.hiyo.teamup.list.bean.FilterCategoryBean;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import com.yy.hiyo.teamup.list.bean.Match;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PlayMatchPanel extends com.yy.appbase.ui.panel.a implements com.yy.appbase.common.event.c {

    @NotNull
    public static final a t = null;

    @NotNull
    private final List<MatchGameItemBean> a;
    private final int b;

    @Nullable
    private DefaultWindow c;

    @Nullable
    private YYRecyclerView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYImageView h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final List<FilterCategoryBean> l;

    @NotNull
    private final com.yy.hiyo.game.service.i m;

    @NotNull
    private final me.drakeet.multitype.f n;

    @NotNull
    private final List<Object> o;

    @Nullable
    private MatchGameItemBean p;

    @NotNull
    private final kotlin.j q;

    @Nullable
    private com.yy.hiyo.match_game.base.service.c r;

    @NotNull
    private final kotlin.j s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.common.event.b {
        final /* synthetic */ PlayMatchPanel a;

        b(PlayMatchPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.event.b
        public void ne(@NotNull com.yy.appbase.common.event.a r2, @Nullable Map<String, ? extends Object> r3) {
            Intrinsics.checkNotNullParameter(r2, "event");
            if ((r2 instanceof com.yy.hiyo.match_game.base.bean.b) == false) goto L14;
            com.yy.hiyo.match_game.base.bean.b r4 = (com.yy.hiyo.match_game.base.bean.b) r2;
            if (r4.a().getSelected() == false) goto L15;
            PlayMatchPanel.i0(this.a, r4.a());
            PlayMatchPanel r5 = this.a;
            String r6 = r4.a().getGid();
            Intrinsics.e(r6);
            PlayMatchPanel.h0(r5, r6);
            d.a.a(PlayMatchPanel.c0(this.a));
            YYTextView r7 = PlayMatchPanel.Z(this.a);
            if (r7 == null) goto L10;
            r7.setEnabled(true);
        L10:
            YYTextView r8 = PlayMatchPanel.Z(this.a);
            if (r8 == null) goto L16;
            r8.setBackgroundResource(R.color.color_ffb802);
            return;
        L16:
            return;
        L15:
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements u.b {
        final /* synthetic */ PlayMatchPanel a;

        c(PlayMatchPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.match_game.u.b
        public void a(@NotNull String r12, @NotNull y0<List<a2>> r13) {
            Intrinsics.checkNotNullParameter(r12, "gid");
            Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.DATA);
            List<a2> r14 = r13.a();
            if (r14 == null) goto L21;
            PlayMatchPanel r0 = this.a;
            Iterator<T> r15 = r14.iterator();
        L6:
            if (r15.hasNext() == false) goto L21;
            a2 r1 = (a2) r15.next();
            if (Intrinsics.c(r1.e(), "selector") == true) goto L12;
            if (Intrinsics.c(r1.e(), "multi_selector") == false) goto L6;
        L12:
            if ((!r1.b().isEmpty()) == false) goto L6;
            List r2 = PlayMatchPanel.b0(r0);
            FilterCategoryBean r3 = new FilterCategoryBean();
            r3.setField(r1.c());
            r3.setText(r1.d());
            r3.setFieldType(r1.e());
            r3.getContentList().clear();
            Iterator<T> r4 = r1.b().iterator();
            int r5 = 0;
        L15:
            if (r4.hasNext() == false) goto L20;
            Object r6 = r4.next();
            int r7 = r5 + 1;
            if (r5 >= 0) goto L19;
            r.v();
        L19:
            b2 r8 = (b2) r6;
            r3.getContentList().add(new Match(r8.e(), r8.d(), r8.c(), r8.c()));
            r5 = r7;
            goto L15
        L20:
            r2.add(r3);
        L21:
            Object r16 = PlayMatchPanel.g0(this.a).get(0);
            PlayMatchPanel.g0(this.a).clear();
            PlayMatchPanel.g0(this.a).add(r16);
            PlayMatchPanel.g0(this.a).addAll(PlayMatchPanel.b0(this.a));
            PlayMatchPanel.Y(this.a).notifyDataSetChanged();
        }
    }

    static {
        t = new a(null);
    }

    public PlayMatchPanel(@NotNull List<MatchGameItemBean> r2, @NotNull Context r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "games");
        Intrinsics.checkNotNullParameter(r3, "mContext");
        super(r3);
        this.a = r2;
        this.b = r4;
        LazyThreadSafetyMode r5 = LazyThreadSafetyMode.NONE;
        this.i = kotlin.k.a(r5, PlayMatchPanel$teamUpConfigManager$2.INSTANCE);
        this.j = kotlin.k.a(r5, new PlayMatchPanel$mDialogLinkManager$2(this));
        this.k = kotlin.k.a(r5, PlayMatchPanel$genderSelectDialog$2.INSTANCE);
        this.l = new ArrayList();
        this.m = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        this.n = new me.drakeet.multitype.f();
        this.o = new ArrayList();
        this.q = kotlin.k.b(new PlayMatchPanel$gameInfoUpdateListener$2(this));
        this.s = kotlin.k.a(r5, PlayMatchPanel$firstTimeMatch$2.INSTANCE);
        j0();
        setOnClickListener(new n());
        d.a.g(r4);
    }

    public static /* synthetic */ void U(PlayMatchPanel r0, View r1) {
        k0(r0, r1);
    }

    public static /* synthetic */ void V(PlayMatchPanel r0, View r1) {
        m0(r0, r1);
    }

    public static /* synthetic */ void W(View r0) {
        X(r0);
    }

    private static final void X(View r0) {
    }

    public static final /* synthetic */ me.drakeet.multitype.f Y(PlayMatchPanel r0) {
        return r0.n;
    }

    public static final /* synthetic */ YYTextView Z(PlayMatchPanel r0) {
        return r0.f;
    }

    public static final /* synthetic */ List b0(PlayMatchPanel r0) {
        return r0.l;
    }

    public static final /* synthetic */ boolean c0(PlayMatchPanel r0) {
        return r0.getFirstTimeMatch();
    }

    public static final /* synthetic */ com.yy.hiyo.game.service.callback.u d0(PlayMatchPanel r0) {
        return r0.getGameInfoUpdateListener();
    }

    public static final /* synthetic */ com.yy.hiyo.game.service.i f0(PlayMatchPanel r0) {
        return r0.m;
    }

    public static final /* synthetic */ List g0(PlayMatchPanel r0) {
        return r0.o;
    }

    private final boolean getFirstTimeMatch() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    private final com.yy.hiyo.game.service.callback.u getGameInfoUpdateListener() {
        return (com.yy.hiyo.game.service.callback.u) this.q.getValue();
    }

    private final w getGenderSelectDialog() {
        return (w) this.k.getValue();
    }

    private final com.yy.framework.core.ui.dialog.frame.h getMDialogLinkManager() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.j.getValue();
    }

    private final u getTeamUpConfigManager() {
        return (u) this.i.getValue();
    }

    public static final /* synthetic */ void h0(PlayMatchPanel r0, String r1) {
        r0.p0(r1);
    }

    public static final /* synthetic */ void i0(PlayMatchPanel r0, MatchGameItemBean r1) {
        r0.p = r1;
    }

    private final void j0() {
        View r0 = LayoutInflater.from(this.mContext).inflate(R.layout.panel_play_match, null);
        this.d = (YYRecyclerView) r0.findViewById(R.id.rv_filter_list);
        this.f = (YYTextView) r0.findViewById(R.id.tv_match);
        this.g = (YYTextView) r0.findViewById(R.id.tv_selected_game);
        this.h = (YYImageView) r0.findViewById(R.id.iv_close);
        r0.setBackground(x0.e(R.drawable.bg_match_panel));
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, (int) (((double) w0.f()) * 0.7d));
        r1.addRule(12);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        setContent(r0, r1);
        this.n.w(com.yy.hiyo.match_game.base.bean.a.class, com.yy.hiyo.match_game.vh.d.g.a(this));
        this.n.w(FilterCategoryBean.class, com.yy.hiyo.match_game.vh.f.f.a(this));
        this.n.y(this.o);
        YYRecyclerView r2 = this.d;
        if (r2 == null) goto L6;
        r2.setLayoutManager(new LinearLayoutManager(this.mContext));
    L6:
        YYRecyclerView r3 = this.d;
        if (r3 == null) goto L10;
        r3.setAdapter(this.n);
    L10:
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestInVoiceRoomGameList(null);
        this.m.addGameInfoListener(getGameInfoUpdateListener(), true);
        YYTextView r4 = this.f;
        if (r4 == null) goto L13;
        r4.setOnClickListener(new o(this));
    L13:
        YYImageView r5 = this.h;
        if (r5 == null) goto L17;
        r5.setOnClickListener(new p(this));
        return;
    }

    private static final void k0(PlayMatchPanel r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Object r6 = r4.o.get(0);
        Object r1 = null;
        if ((r6 instanceof com.yy.hiyo.match_game.base.bean.a) == false) goto L5;
        com.yy.hiyo.match_game.base.bean.a r7 = (com.yy.hiyo.match_game.base.bean.a) r6;
    L6:
        if (r7 == null) goto L30;
        List<MatchGameItemBean> r8 = r7.a();
        if (r8 == null) goto L31;
        Iterator<T> r9 = r8.iterator();
    L11:
        if (r9.hasNext() == false) goto L15;
        Object r0 = r9.next();
        if (((MatchGameItemBean) r0).getSelected() == false) goto L11;
        r1 = r0;
    L15:
        MatchGameItemBean r2 = (MatchGameItemBean) r1;
        if (r2 == null) goto L32;
        String r10 = r2.getGid();
        if (r10 == null) goto L21;
        d.a.b(r10, r4.getFirstTimeMatch(), r4.b);
    L21:
        if (Intrinsics.c(r2.getGid(), "secretcall") == false) goto L25;
        UserInfoKS r11 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r11, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        Gender r12 = r4.n0(r11);
        Gender r3 = Gender.NONE;
        if (r12 != r3) goto L25;
        r4.getMDialogLinkManager().x(r4.getGenderSelectDialog());
        r4.getGenderSelectDialog().u(r3);
        w r13 = r4.getGenderSelectDialog();
        String r14 = x0.k(R.string.gender_select_dialog_continue);
        Intrinsics.checkNotNullExpressionValue(r14, "getString(\n             …                        )");
        r13.s(r14);
        return;
    L25:
        r4.o0(r2);
        return;
    L32:
        return;
    L31:
        return;
    L30:
        return;
    L5:
        r7 = null;
        goto L6
    }

    private static final void m0(PlayMatchPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hide(true);
    }

    private final Gender n0(UserInfoKS r6) {
        if ((r6.flatBit & 2) == 2) goto L5;
        int r7 = r6.sex;
        if (r7 == 0) goto L13;
        if (r7 == 1) goto L15;
        return Gender.NONE;
    L15:
        return Gender.MALE;
    L13:
        return Gender.FEMALE;
    L5:
        return Gender.NONE;
    }

    private final void o0(MatchGameItemBean r9) {
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<T> r1 = this.l.iterator();
    L4:
        if (r1.hasNext() == false) goto L21;
        FilterCategoryBean r2 = (FilterCategoryBean) r1.next();
        Iterator<FilterContentBean> r3 = r2.getContentList().iterator();
    L7:
        if (r3.hasNext() == false) goto L4;
        FilterContentBean r4 = r3.next();
        if (r4.isSelect() == false) goto L7;
        String r5 = r2.getField();
        CharSequence r6 = (CharSequence) r0.get(r2.getField());
        if (r6 != null) goto L13;
    L16:
        boolean r7 = true;
    L17:
        if (r7 == false) goto L19;
        String r8 = r4.getFiled();
    L20:
        r0.put(r5, r8);
        goto L7
    L19:
        r8 = ((String) r0.get(r2.getField())) + ',' + r4.getFiled();
        goto L20
    L13:
        if (r6.length() == 0) goto L16;
        r7 = false;
        goto L17
    L21:
        com.yy.hiyo.match_game.base.service.c r10 = this.r;
        if (r10 == null) goto L24;
        r10.a(r9, r0);
    L24:
        t(this.c);
    }

    private final void p0(String r3) {
        this.l.clear();
        getTeamUpConfigManager().c(r3, new c(this));
    }

    @Nullable
    public final com.yy.hiyo.match_game.base.service.c getCallback$match_game_release() {
        return this.r;
    }

    @Override // com.yy.appbase.common.event.c
    @NotNull
    public com.yy.appbase.common.event.b getEventHandler() {
        return new b(this);
    }

    public final int getFrom() {
        return this.b;
    }

    @NotNull
    public final List<MatchGameItemBean> getGames() {
        return this.a;
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        com.yy.hiyo.match_game.base.service.c r0 = this.r;
        if (r0 == null) goto L6;
        r0.g();
        return;
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        com.yy.hiyo.match_game.base.service.c r0 = this.r;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }

    public final void q0(@Nullable DefaultWindow r2) {
        this.c = r2;
        if (r2 == null) goto L8;
        e0 r3 = r2.getPanelLayer();
        if (r3 == null) goto L9;
        r3.xc(this, false);
        return;
    L9:
        return;
    }

    public final void setCallback$match_game_release(@Nullable com.yy.hiyo.match_game.base.service.c r1) {
        this.r = r1;
    }

    public final void t(@Nullable DefaultWindow r2) {
        if (r2 == null) goto L7;
        e0 r3 = r2.getPanelLayer();
        if (r3 == null) goto L8;
        r3.jc(this, false);
        return;
    L8:
        return;
    }
}
