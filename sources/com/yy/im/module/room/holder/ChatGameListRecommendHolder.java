package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.game.service.IGameService;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatGameListRecommendHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final String TAG;

    @NotNull
    private final GameDownloadingView firstGameDownloadView;

    @NotNull
    private final RecycleImageView ivFirstGame;

    @NotNull
    private final RecycleImageView ivMyAvatar;

    @NotNull
    private final RecycleImageView ivOtherAvatar;

    @NotNull
    private final RecycleImageView ivSecondGame;

    @NotNull
    private final RecycleImageView ivThirdGame;
    private boolean mHasShow;

    @Nullable
    private com.yy.im.model.a mMessageData;

    @NotNull
    private final GameDownloadingView secondGameDownloadView;

    @NotNull
    private final GameDownloadingView thirdGameDownloadView;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatGameListRecommendHolder$a$a, reason: collision with other inner class name */
        public static final class C2586a extends BaseItemBinder<com.yy.im.model.a, ChatGameListRecommendHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2586a(com.yy.hiyo.mvp.base.h r1) {
                this.b = r1;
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
            protected ChatGameListRecommendHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_game_list_overdue_invited, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…                   false)");
                return new ChatGameListRecommendHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, ChatGameListRecommendHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2586a(r2);
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ ChatGameListRecommendHolder a;

        b(ChatGameListRecommendHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            if (r3.size() <= 0) goto L6;
            com.yy.base.imageloader.g.Q(ChatGameListRecommendHolder.access$getIvMyAvatar$p(this.a), r3.get(0).avatar);
            return;
        }
    }

    public static final class c implements com.yy.appbase.service.callback.t {
        final /* synthetic */ ChatGameListRecommendHolder a;

        c(ChatGameListRecommendHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            if (r3.size() <= 0) goto L6;
            com.yy.base.imageloader.g.Q(ChatGameListRecommendHolder.access$getIvOtherAvatar$p(this.a), r3.get(0).avatar);
            return;
        }
    }

    public static final class d {

        @NotNull
        private final GameDownloadingView a;

        @NotNull
        private final RecycleImageView b;

        @Nullable
        private final GameInfo c;

        @NotNull
        private final String d;

        @NotNull
        private final String e;

        public d(@NotNull GameDownloadingView r2, @NotNull RecycleImageView r3, @Nullable GameInfo r4, @NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r2, "mainView");
            Intrinsics.checkNotNullParameter(r3, "logoView");
            Intrinsics.checkNotNullParameter(r5, "gameId");
            Intrinsics.checkNotNullParameter(r6, "gameIcon");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @NotNull
        public final String a() {
            return this.e;
        }

        @NotNull
        public final String b() {
            return this.d;
        }

        @Nullable
        public final GameInfo c() {
            return this.c;
        }

        @NotNull
        public final RecycleImageView d() {
            return this.b;
        }

        @NotNull
        public final GameDownloadingView e() {
            return this.a;
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatGameListRecommendHolder(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "baseRecyclerAdapter");
        super(r2, r3);
        this.TAG = "ChatGameListRecommendHolder";
        View r4 = r2.findViewById(R.id.ivMyAvatar);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.ivMyAvatar)");
        this.ivMyAvatar = (RecycleImageView) r4;
        View r5 = r2.findViewById(R.id.ivOtherAvatar);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.ivOtherAvatar)");
        this.ivOtherAvatar = (RecycleImageView) r5;
        View r6 = r2.findViewById(R.id.ivFirstGame);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.ivFirstGame)");
        this.ivFirstGame = (RecycleImageView) r6;
        View r7 = r2.findViewById(R.id.ivSecondGame);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.ivSecondGame)");
        this.ivSecondGame = (RecycleImageView) r7;
        View r8 = r2.findViewById(R.id.ivThirdGame);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.ivThirdGame)");
        this.ivThirdGame = (RecycleImageView) r8;
        View r9 = r2.findViewById(R.id.firstGameDownloadView);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.firstGameDownloadView)");
        this.firstGameDownloadView = (GameDownloadingView) r9;
        View r10 = r2.findViewById(R.id.secondGameDownloadView);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.secondGameDownloadView)");
        this.secondGameDownloadView = (GameDownloadingView) r10;
        View r11 = r2.findViewById(R.id.thirdGameDownloadView);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.thirdGameDownloadView)");
        this.thirdGameDownloadView = (GameDownloadingView) r11;
    }

    public static final /* synthetic */ RecycleImageView access$getIvMyAvatar$p(ChatGameListRecommendHolder r0) {
        return r0.ivMyAvatar;
    }

    public static final /* synthetic */ RecycleImageView access$getIvOtherAvatar$p(ChatGameListRecommendHolder r0) {
        return r0.ivOtherAvatar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void doInnerUpdate(final com.yy.im.model.a r24, List<ListGameInfo> r25) {
        View r0 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r0, "this.itemView");
        com.yy.weight.extensions.k.Y(r0);
        if (r24 == null) goto L7;
        ImMessageDBBean r1 = r24.a;
        if (r1 == null) goto L7;
        long r2 = r1.getUid();
    L8:
        final long r10 = r2;
        com.yy.base.taskexecutor.u.q(new o0(this, r10));
        int r12 = 3;
        boolean r14 = true;
        int r15 = 2;
        GameDownloadingView[] r3 = {this.firstGameDownloadView, this.secondGameDownloadView, this.thirdGameDownloadView};
        RecycleImageView[] r4 = {this.ivFirstGame, this.ivSecondGame, this.ivThirdGame};
        d[] r7 = new d[3];
        int r5 = 0;
    L9:
        String r6 = "";
        Object r16 = null;
        if (r5 >= r12) goto L32;
        if (r5 < r25.size()) goto L14;
        ListGameInfo r8 = null;
    L15:
        GameDownloadingView r18 = r3[r5];
        RecycleImageView r19 = r4[r5];
        if (r8 == null) goto L18;
        r16 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r8.getId());
    L18:
        GameInfo r20 = r16;
        if (r8 == null) goto L24;
        String r13 = r8.getId();
        if (r13 == null) goto L24;
        String r21 = r13;
    L25:
        if (r8 == null) goto L30;
        String r9 = r8.getIcon();
        if (r9 == null) goto L30;
        String r22 = r9;
    L31:
        r7[r5] = new d(r18, r19, r20, r21, r22);
        r5 = r5 + 1;
        r12 = 3;
    L30:
        r22 = "";
    L24:
        r21 = "";
        goto L25
    L14:
        r8 = r25.get(r5);
        goto L15
    L32:
        if (r24 == null) goto L36;
        ImMessageDBBean r11 = r24.a;
        if (r11 == null) goto L36;
        Integer r17 = Integer.valueOf(r11.getNewGuideStrategyType());
    L38:
        if (r17 != null) goto L41;
    L43:
        if (r17 != null) goto L46;
    L48:
        if (r17 != null) goto L51;
    L53:
        int r110 = 0;
    L54:
        int r23 = 3;
        int r111 = 0;
    L55:
        if (r111 >= r23) goto L82;
        final d r26 = r7[r111];
        StringBuilder r27 = new StringBuilder();
        r27.append(r6);
        if (r111 >= r15) goto L59;
        String r28 = r26.b() + '#';
    L60:
        r27.append(r28);
        String r112 = r27.toString();
        final GameInfo r29 = r26.c();
        if (r29 == null) goto L80;
        RecycleImageView r30 = r26.d();
        if (r26.a().length() != 0) goto L65;
        boolean r31 = true;
    L66:
        if (r31 == false) goto L77;
        String r32 = r29.getIconUrl();
        if (r32 != null) goto L70;
    L73:
        boolean r33 = true;
    L74:
        if (r33 == false) goto L76;
        String r34 = r29.getImIconUrl();
    L78:
        com.yy.base.imageloader.g.Q(r30, r34);
        int r35 = com.yy.base.utils.w0.d(20.0f);
        r26.e().setType(r15);
        r26.e().setProgressBarWidth(r35);
        r26.e().setDefaultProgressBarWidth(r35);
        r26.e().setProgressTextContainerMarginTop(com.yy.base.utils.w0.d(2.0f));
        r26.e().setProgressSizeTextSize(5.0f);
        r26.e().setProgressTextSize(5.0f);
        r26.e().setDefaultLightWidth((int) (r35 * 1.5f));
        r26.e().setMarkBackground(-1291845632);
        r26.e().setSimpleProgressSize(r14);
        r26.e().setGameInfo(r29);
        r26.e().setBorderRadius(180);
        final int r36 = r110;
        r26.d().setOnClickListener(new p0(this, r26, r36, r10, r29, r24));
        goto L80
    L76:
        r34 = r29.getIconUrl();
        goto L78
    L70:
        if (r32.length() == 0) goto L73;
        r33 = false;
        goto L74
    L77:
        r34 = r26.a();
        goto L78
    L65:
        r31 = false;
    L80:
        r111 = r111 + 1;
        r6 = r112;
        r7 = r7;
        r23 = 3;
        r14 = true;
        r15 = 2;
        goto L55
    L59:
        r28 = r26.b();
        goto L60
    L82:
        if (this.mHasShow == true) goto L96;
        this.mHasShow = true;
        String r37 = String.valueOf(r10);
        if (r24 == null) goto L88;
        ImMessageDBBean r38 = r24.a;
        if (r38 == null) goto L88;
        r16 = Integer.valueOf(r38.getNewGuideStrategyType());
    L88:
        reportShow(r6, r37, String.valueOf(r16));
        return;
    L96:
        return;
    L51:
        if (r17.intValue() != 4) goto L53;
        r110 = 6;
        goto L54
    L46:
        if (r17.intValue() != 2) goto L48;
        r110 = 4;
        goto L54
    L41:
        if (r17.intValue() != 1) goto L43;
        r110 = 5;
    L36:
        r17 = null;
    L7:
        r2 = 0;
        goto L8
    }

    private static final void doInnerUpdate$lambda$2(ChatGameListRecommendHolder r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        ((com.yy.appbase.service.g0) r5.getServiceManager().U(com.yy.appbase.service.g0.class)).EB(com.yy.appbase.account.b.n(), new b(r5));
        ((com.yy.appbase.service.g0) r5.getServiceManager().U(com.yy.appbase.service.g0.class)).EB(r6, new c(r5));
    }

    private static final void doInnerUpdate$lambda$4$lambda$3(ChatGameListRecommendHolder r1, d r2, int r3, long r4, GameInfo r6, com.yy.im.model.a r7, View r8) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$item");
        Intrinsics.checkNotNullParameter(r6, "$gInfo");
        com.yy.im.module.room.refactor.a r9 = r1.getEventCallback();
        if (r9 == null) goto L5;
        r9.n(r2.b(), r3);
    L5:
        String r5 = r2.b();
        String r10 = String.valueOf(r4);
        boolean r11 = ((IGameService) r1.getServiceManager().U(IGameService.class)).ry(r6);
        if (r7 == null) goto L10;
        ImMessageDBBean r12 = r7.a;
        if (r12 == null) goto L10;
        Integer r13 = Integer.valueOf(r12.getNewGuideStrategyType());
    L11:
        r1.reportClick(r5, r10, r11, String.valueOf(r13));
        return;
    L10:
        r13 = null;
        goto L11
    }

    private final void reportClick(String r4, String r5, boolean r6, String r7) {
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "game_rcmd_layer_game_click").p("gid", r4).p("act_uid", r5);
        if (r6 == false) goto L5;
        String r9 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("if_download", r9).p("strategy_source", r7));
        return;
    L5:
        r9 = "0";
        goto L6
    }

    private final void reportShow(String r4, String r5, String r6) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "game_rcmd_layer_show").p("gid", r4).p("act_uid", r5).p("strategy_source", r6));
    }

    public static /* synthetic */ void s(ChatGameListRecommendHolder r0, long r1) {
        doInnerUpdate$lambda$2(r0, r1);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.util.List] */
    private static final void setData$lambda$1(final Ref$ObjectRef r2, final com.yy.im.model.a r3, final ChatGameListRecommendHolder r4) {
        Intrinsics.checkNotNullParameter(r2, "$gameInfoList");
        Intrinsics.checkNotNullParameter(r3, "$data");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        ImMessageDBBean r0 = r3.a;
        if (r0 == null) goto L5;
        String r1 = r0.getContent();
    L6:
        r2.element = com.yy.base.utils.json.a.i(r1, ListGameInfo.class);
        com.yy.base.taskexecutor.u.W(new n0(r3, r2, r4));
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void setData$lambda$1$lambda$0(com.yy.im.model.a r3, Ref$ObjectRef r4, ChatGameListRecommendHolder r5) {
        Intrinsics.checkNotNullParameter(r3, "$data");
        Intrinsics.checkNotNullParameter(r4, "$gameInfoList");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        r3.f(r4.element);
        if (r3 == r5.mMessageData) goto L15;
        ImMessageDBBean r6 = r3.a;
        Long r0 = null;
        if (r6 == null) goto L7;
        Long r7 = Long.valueOf(r6.id);
    L8:
        com.yy.im.model.a r1 = r5.mMessageData;
        if (r1 == null) goto L14;
        ImMessageDBBean r2 = r1.a;
        if (r2 == null) goto L14;
        r0 = Long.valueOf(r2.id);
    L14:
        if (Intrinsics.c(r7, r0) == true) goto L15;
        return;
    L7:
        r7 = null;
    L15:
        com.yy.im.model.a r8 = r5.mMessageData;
        List<ListGameInfo> r9 = (List) r4.element;
        if (r9 != null) goto L18;
        return;
    L18:
        r5.doInnerUpdate(r8, r9);
    }

    public static /* synthetic */ void t(com.yy.im.model.a r0, Ref$ObjectRef r1, ChatGameListRecommendHolder r2) {
        setData$lambda$1$lambda$0(r0, r1, r2);
    }

    public static /* synthetic */ void u(Ref$ObjectRef r0, com.yy.im.model.a r1, ChatGameListRecommendHolder r2) {
        setData$lambda$1(r0, r1, r2);
    }

    public static /* synthetic */ void v(ChatGameListRecommendHolder r0, d r1, int r2, long r3, GameInfo r5, com.yy.im.model.a r6, View r7) {
        doInnerUpdate$lambda$4$lambda$3(r0, r1, r2, r3, r5, r6, r7);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setData(@NotNull final com.yy.im.model.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.mMessageData = r4;
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        Object r1 = r4.c();
        if ((r1 instanceof List) == false) goto L5;
        T r2 = (List) r1;
    L6:
        r0.element = r2;
        if (r2 == 0) goto L9;
        doInnerUpdate(r4, (List) r2);
        return;
    L9:
        View r3 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r3, "this.itemView");
        com.yy.weight.extensions.k.E(r3);
        com.yy.base.taskexecutor.u.q(new q0(r0, r4, this));
        return;
    L5:
        r2 = 0;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
