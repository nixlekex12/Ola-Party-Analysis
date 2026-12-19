package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.home.adapter.item.partygame.PartyGameItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.weight.LoadingView;
import com.yy.weight.image.RoundConerImageView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.rclayout.RCLinearLayout;
import com.yy.weight.rclayout.RCRelativeLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.VideoEntConf;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PartyGamePage extends com.yy.architecture.a implements com.yy.hiyo.gamelist.home.adapter.module.partygame.c {

    @NotNull
    public static final a H = null;

    @NotNull
    private AtomicBoolean A;
    private long B;
    private boolean C;

    @Nullable
    private PartyGameItemData D;

    @NotNull
    private final kotlin.j E;

    @NotNull
    private final kotlin.j F;

    @NotNull
    private final c G;

    @Nullable
    private com.yy.hiyo.gamelist.home.adapter.module.partygame.data.b a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private final String d;
    private final String f;
    private String g;

    @NotNull
    private List<RoomTabItem> h;

    @NotNull
    private final RoomItemAdapter i;

    @Nullable
    private Long j;

    @NotNull
    private View k;

    @Nullable
    private com.yy.base.callback.a<Boolean> l;
    private boolean m;
    private boolean n;
    private LoadingView o;
    private YYRecyclerView p;
    private YYTextView q;
    private CreateRoomView r;
    private RecycleImageView s;
    private YYTextView t;
    private RoundConerImageView u;
    private RoundImageView v;
    private YYTextView w;
    private RCRelativeLayout x;
    private ProgressBar y;
    private RCLinearLayout z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PartyGameStatusType.values().length];
            r0[PartyGameStatusType.MATCH.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[PartyGameStatusType.PLAYING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public static final class c extends com.yy.hiyo.video.base.player.g {
        final /* synthetic */ PartyGamePage a;

        c(PartyGamePage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void b(@NotNull com.yy.hiyo.video.base.player.b r6, long r7) {
            Intrinsics.checkNotNullParameter(r6, "player");
            Long r8 = PartyGamePage.Bc(this.a);
            if (r8 == null) goto L17;
            PartyGamePage r0 = this.a;
            long r1 = r8.longValue();
            if (r1 <= 0) goto L18;
            long r2 = r1 * ((long) 1000);
            if (r7 <= r2) goto L12;
            ProgressBar r9 = (ProgressBar) PartyGamePage.Fc(r0).findViewById(R.id.pbProgress);
            if (r9 == null) goto L20;
            r9.setProgress(100);
            return;
        L20:
            return;
        L12:
            ProgressBar r3 = (ProgressBar) PartyGamePage.Fc(r0).findViewById(R.id.pbProgress);
            if (r3 == null) goto L21;
            r3.setProgress((int) ((r7 * ((long) 100)) / r2));
            return;
        L21:
            return;
        L18:
            return;
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void d(@NotNull com.yy.hiyo.video.base.player.b r4) {
            Intrinsics.checkNotNullParameter(r4, "player");
            super.d(r4);
            com.yy.base.logger.m.l("PartyGamePage", "curr onPlayCompleteOneLoop url = %s", new Object[]{PartyGamePage.Kc(this.a)});
            d1.u("VIDEO_PLAY_RECORD" + com.yy.appbase.account.b.n() + PartyGamePage.Kc(this.a), true);
            this.a.l9(null, true);
            PartyGamePage.Oc(this.a);
            this.a.Yc();
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void j(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            com.yy.base.logger.m.l("PartyGamePage", "curr onPlayerStateUpdate newState = %s", new Object[]{Integer.valueOf(r3)});
            if (r3 == 3) goto L21;
            View r0 = null;
            if (r3 != 4) goto L7;
        L13:
            LoadingView r5 = PartyGamePage.Jc(this.a);
            if (r5 != null) goto L16;
            Intrinsics.x("mLoadingView");
            r5 = null;
        L16:
            com.yy.weight.extensions.k.E(r5);
            RoundImageView r6 = PartyGamePage.Ic(this.a);
            if (r6 != null) goto L19;
            Intrinsics.x("mIvVideoCover");
        L20:
            com.yy.weight.extensions.k.E(r0);
            return;
        L19:
            r0 = r6;
            goto L20
        L7:
            if (r3 == 6) goto L13;
            LoadingView r7 = PartyGamePage.Jc(this.a);
            if (r7 != null) goto L11;
            Intrinsics.x("mLoadingView");
        L12:
            com.yy.weight.extensions.k.Y(r0);
            return;
        L11:
            r0 = r7;
            goto L12
        L21:
            PartyGamePage.Mc(this.a);
        }
    }

    static {
        H = new a(null);
    }

    public PartyGamePage(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        this.b = "";
        this.c = "";
        this.d = x1.s(75);
        this.f = x1.s(380);
        this.h = new ArrayList();
        RoomItemAdapter r0 = new RoomItemAdapter(this.h);
        this.i = r0;
        this.A = new AtomicBoolean(false);
        this.E = kotlin.k.b(PartyGamePage$mVideoPlayerHandler$2.INSTANCE);
        this.F = kotlin.k.b(new PartyGamePage$autoUpdateStatusTask$2(this));
        View r1 = LayoutInflater.from(r5).inflate(R.layout.home_party_game_page_layout, this);
        Intrinsics.checkNotNullExpressionValue(r1, "inflater.inflate(R.layou…y_game_page_layout, this)");
        this.k = r1;
        initView();
        LinearLayoutManager r2 = new LinearLayoutManager(r5, 1, false);
        YYRecyclerView r6 = this.p;
        CreateRoomView r3 = null;
        if (r6 != null) goto L5;
        Intrinsics.x("roomRecyclerView");
        r6 = null;
    L5:
        r6.setLayoutManager(r2);
        YYRecyclerView r7 = this.p;
        if (r7 != null) goto L8;
        Intrinsics.x("roomRecyclerView");
        r7 = null;
    L8:
        r0.bindToRecyclerView(r7);
        YYTextView r8 = this.q;
        if (r8 != null) goto L11;
        Intrinsics.x("btnPlay");
        r8 = null;
    L11:
        r8.setOnClickListener(new l(this));
        CreateRoomView r9 = this.r;
        if (r9 != null) goto L14;
        Intrinsics.x("creteRoom");
    L15:
        r3.setOnClickListener(new m(this));
        r0.setOnItemClickListener(new n(this));
        this.G = new c(this);
        return;
    L14:
        r3 = r9;
        goto L15
    }

    public static final /* synthetic */ AtomicBoolean Ac(PartyGamePage r0) {
        return r0.A;
    }

    public static final /* synthetic */ Long Bc(PartyGamePage r0) {
        return r0.j;
    }

    public static final /* synthetic */ String Cc(PartyGamePage r0) {
        return r0.g;
    }

    public static final /* synthetic */ long Ec(PartyGamePage r2) {
        return r2.B;
    }

    public static final /* synthetic */ View Fc(PartyGamePage r0) {
        return r0.k;
    }

    public static final /* synthetic */ RoundImageView Ic(PartyGamePage r0) {
        return r0.v;
    }

    public static final /* synthetic */ LoadingView Jc(PartyGamePage r0) {
        return r0.o;
    }

    public static final /* synthetic */ String Kc(PartyGamePage r0) {
        return r0.b;
    }

    public static final /* synthetic */ void Mc(PartyGamePage r0) {
        r0.cd();
    }

    public static final /* synthetic */ void Nc(PartyGamePage r0, long r1) {
        r0.B = r1;
    }

    public static final /* synthetic */ void Oc(PartyGamePage r0) {
        r0.kd();
    }

    public static final /* synthetic */ void Sc(PartyGamePage r0) {
        r0.pd();
    }

    private final void Tc(RecyclerView r6, boolean r7) {
        LinearLayoutManager r0 = (LinearLayoutManager) r6.getLayoutManager();
        if (r0 == null) goto L15;
        int r1 = r0.getChildCount();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L21;
        View r3 = r0.getChildAt(r2);
        if (r3 == null) goto L14;
        RecyclerView.a0 r4 = r6.getChildViewHolder(r3);
        if ((r4 instanceof GameRoomHolder) == false) goto L14;
        GameRoomHolder r5 = (GameRoomHolder) r4;
        if (r7 == false) goto L13;
        r5.u();
        goto L14
    L13:
        r5.t();
    L14:
        r2 = r2 + 1;
        goto L5
    L21:
        return;
    }

    private final boolean Uc(RoomTabItem r6, RoomTabItem r7) {
        boolean r0 = Intrinsics.c(r6.boys_avatar_on_seat, r7.boys_avatar_on_seat);
        boolean r1 = Intrinsics.c(r6.girls_avatar_on_seat, r7.girls_avatar_on_seat);
        boolean r8 = Intrinsics.c(r6.avatar_on_game_seat, r7.avatar_on_game_seat);
        com.yy.base.logger.m.l("PartyGamePage", "avatarIsSame boys = " + r0 + " girls = " + r1 + " gameSeat = " + r8 + ' ', new Object[0]);
        if (r0 == false) goto L8;
        if (r1 == false) goto L9;
        if (r8 == false) goto L10;
        return true;
    L10:
        return false;
    L9:
        return false;
    L8:
        return false;
    }

    private final void Vc() {
        com.yy.base.logger.m.l("PartyGamePage", "cancelUpdateStatusTask", new Object[0]);
        u.Z(getAutoUpdateStatusTask());
    }

    private final void ad() {
        RCRelativeLayout r0 = this.x;
        if (r0 != null) goto L5;
        Intrinsics.x("roomContainer");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.E(r0);
        com.yy.base.callback.a<Boolean> r1 = this.l;
        if (r1 == null) goto L9;
        r1.onResponse(Boolean.FALSE);
        return;
    }

    private final void cd() {
        if (this.m == false) goto L5;
        return;
    L5:
        LoadingView r0 = this.o;
        if (r0 != null) goto L8;
        Intrinsics.x("mLoadingView");
        r0 = null;
    L8:
        com.yy.weight.extensions.k.Y(r0);
    }

    private final void dd() {
        com.yy.base.logger.m.l("PartyGamePage", "pauseAnimation", new Object[0]);
        YYRecyclerView r0 = this.p;
        if (r0 != null) goto L5;
        Intrinsics.x("roomRecyclerView");
        r0 = null;
    L5:
        Tc(r0, true);
        Vc();
    }

    private final void ed() {
        if (com.yy.base.utils.xml.a.e(1500) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.gamelist.home.adapter.module.partygame.data.c r1 = com.yy.hiyo.gamelist.home.adapter.module.partygame.data.c.a;
        String r0 = this.g;
        String r8 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("gid");
        String r4 = null;
    L9:
        com.yy.hiyo.gamelist.home.adapter.module.partygame.data.c.b(r1, "partygame_module_quickjoin_btn_click", null, r4, null, 10, null);
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        String r3 = this.g;
        if (r3 != null) goto L12;
        Intrinsics.x("gid");
    L13:
        GameInfo r5 = r2.getGameInfoByGid(r8);
        Message r6 = new Message();
        r6.what = com.yy.appbase.a.g.n;
        r6.getData().putInt("activity_type", 2);
        r6.obj = r5;
        FirstEntType r7 = FirstEntType.GAME_TAB;
        PartyGameItemData r9 = this.D;
        if (r9 == null) goto L19;
        AModuleData r10 = r9.moduleData;
        if (r10 == null) goto L19;
        String r11 = Long.valueOf(r10.tabId).toString();
        if (r11 == null) goto L19;
    L20:
        r6.getData().putParcelable("entry_info", new EntryInfo(r7, r11, null, 4, null));
        v.r().v(r6);
        return;
    L19:
        r11 = "-1";
        goto L20
    L12:
        r8 = r3;
        goto L13
    L8:
        r4 = r0;
        goto L9
    }

    public static /* synthetic */ void gc(PartyGamePage r0, BaseQuickAdapter r1, View r2, int r3) {
        qc(r0, r1, r2, r3);
    }

    private static final void gd(PartyGamePage r6, boolean r7, com.yy.base.callback.a r8, com.yy.appbase.common.m r9) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        r6.Vc();
        r6.A.set(true);
        if ((r9 instanceof com.yy.appbase.common.n) == false) goto L27;
        com.yy.appbase.common.n r10 = (com.yy.appbase.common.n) r9;
        List r0 = ((com.yy.appbase.common.k) r10.a()).a();
        com.yy.base.logger.m.l("PartyGamePage", "refresh res success", new Object[0]);
        r6.i.w(!r7);
        r6.i.replaceData(r0);
        r6.A.set(false);
        CreateRoomView r1 = null;
        if (r0.size() >= 3) goto L11;
        CreateRoomView r11 = r6.r;
        if (r11 != null) goto L9;
        Intrinsics.x("creteRoom");
    L10:
        com.yy.weight.extensions.k.Y(r1);
    L16:
        if (r8 == null) goto L19;
        r8.onResponse(Boolean.TRUE);
    L19:
        if ((r10.a() instanceof com.yy.appbase.unifyconfig.config.data.a) == false) goto L23;
        Object r12 = r10.a();
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.appbase.unifyconfig.config.data.AppendData<net.ihago.room.api.rrec.RoomTabItem>");
        long r13 = ((com.yy.appbase.unifyconfig.config.data.a) r12).c();
    L21:
        r6.B = r13;
    L25:
        com.yy.base.logger.m.l("PartyGamePage", "refresh interval = " + r6.B, new Object[0]);
        r6.pd();
        return;
    L23:
        if ((r10.a() instanceof com.yy.appbase.unifyconfig.config.data.c) == false) goto L25;
        Object r14 = r10.a();
        Intrinsics.f(r14, "null cannot be cast to non-null type com.yy.appbase.unifyconfig.config.data.FirstData<net.ihago.room.api.rrec.RoomTabItem>");
        r13 = ((com.yy.appbase.unifyconfig.config.data.c) r14).c();
        goto L21
    L9:
        r1 = r11;
        goto L10
    L11:
        CreateRoomView r15 = r6.r;
        if (r15 != null) goto L14;
        Intrinsics.x("creteRoom");
    L15:
        com.yy.weight.extensions.k.E(r1);
        goto L16
    L14:
        r1 = r15;
        goto L15
    L27:
        if ((r9 instanceof com.yy.appbase.common.l) == false) goto L35;
        r6.A.set(false);
        com.yy.base.logger.m.l("PartyGamePage", "refresh res fail", new Object[0]);
        if (com.yy.base.g.f == false) goto L31;
        Context r16 = r6.getContext();
        StringBuilder r17 = new StringBuilder();
        r17.append("request load more error, code:");
        com.yy.appbase.common.l r18 = (com.yy.appbase.common.l) r9;
        r17.append(r18.a());
        r17.append(", msg:");
        r17.append(r18.b());
        ToastUtils.q(r16, r17.toString(), 0);
    L31:
        if (r8 == null) goto L36;
        r8.onResponse(Boolean.FALSE);
        return;
    L36:
        return;
    }

    private final Runnable getAutoUpdateStatusTask() {
        return (Runnable) this.F.getValue();
    }

    private final q getMVideoPlayerHandler() {
        return (q) this.E.getValue();
    }

    public static /* synthetic */ void hc(PartyGamePage r0, View r1) {
        pc(r0, r1);
    }

    private final void hd(RoomTabItem r5) {
        PartyGameStatusType r0 = PartyGameStatusType.Companion.a(r5);
        int r1 = b.a[r0.ordinal()];
        int r2 = 2;
        if (r1 == 1) goto L6;
        if (r1 == 2) goto L7;
        r2 = 3;
    L7:
        com.yy.hiyo.gamelist.home.adapter.module.partygame.data.c r3 = com.yy.hiyo.gamelist.home.adapter.module.partygame.data.c.a;
        String r4 = r5.id;
        Intrinsics.checkNotNullExpressionValue(r4, "tabItem.id");
        String r6 = r5.gameid;
        Intrinsics.checkNotNullExpressionValue(r6, "tabItem.gameid");
        r3.a("partygame_module_room_click", r4, r6, String.valueOf(r2));
        return;
    L6:
        r2 = 1;
        goto L7
    }

    private final void id() {
        com.yy.base.logger.m.l("PartyGamePage", "restartAnimation", new Object[0]);
        YYRecyclerView r1 = this.p;
        if (r1 != null) goto L5;
        Intrinsics.x("roomRecyclerView");
        r1 = null;
    L5:
        Tc(r1, false);
        pd();
    }

    private final void initView() {
        View r0 = this.k.findViewById(R.id.mLoadingView);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.mLoadingView)");
        this.o = (LoadingView) r0;
        View r1 = this.k.findViewById(R.id.roomRecyclerView);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.roomRecyclerView)");
        this.p = (YYRecyclerView) r1;
        View r2 = this.k.findViewById(R.id.btnPlay);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.btnPlay)");
        this.q = (YYTextView) r2;
        View r3 = this.k.findViewById(R.id.creteRoom);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.creteRoom)");
        this.r = (CreateRoomView) r3;
        View r4 = this.k.findViewById(R.id.ivGameBg);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.ivGameBg)");
        this.s = (RecycleImageView) r4;
        View r5 = this.k.findViewById(R.id.tvGameName);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tvGameName)");
        this.t = (YYTextView) r5;
        View r6 = this.k.findViewById(R.id.ivGameIcon);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.ivGameIcon)");
        this.u = (RoundConerImageView) r6;
        View r7 = this.k.findViewById(R.id.tvPlayCount);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.tvPlayCount)");
        this.w = (YYTextView) r7;
        View r8 = this.k.findViewById(R.id.roomContainer);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.roomContainer)");
        this.x = (RCRelativeLayout) r8;
        View r9 = this.k.findViewById(R.id.pbProgress);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.pbProgress)");
        this.y = (ProgressBar) r9;
        View r10 = this.k.findViewById(R.id.videoContainer);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.videoContainer)");
        this.z = (RCLinearLayout) r10;
        View r11 = this.k.findViewById(R.id.mIvVideoCover);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.mIvVideoCover)");
        this.v = (RoundImageView) r11;
    }

    public static /* synthetic */ void jc(PartyGamePage r0, boolean r1, com.yy.base.callback.a r2, com.yy.appbase.common.m r3) {
        gd(r0, r1, r2, r3);
    }

    private final void kd() {
        RCRelativeLayout r0 = this.x;
        LoadingView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("roomContainer");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.Y(r0);
        RoundImageView r2 = this.v;
        if (r2 != null) goto L8;
        Intrinsics.x("mIvVideoCover");
        r2 = null;
    L8:
        com.yy.weight.extensions.k.E(r2);
        ProgressBar r3 = this.y;
        if (r3 != null) goto L11;
        Intrinsics.x("pbProgress");
        r3 = null;
    L11:
        com.yy.weight.extensions.k.E(r3);
        LoadingView r4 = this.o;
        if (r4 != null) goto L14;
        Intrinsics.x("mLoadingView");
    L15:
        com.yy.weight.extensions.k.E(r1);
        Yc();
        com.yy.base.callback.a<Boolean> r5 = this.l;
        if (r5 == null) goto L19;
        r5.onResponse(Boolean.TRUE);
        return;
    L19:
        return;
    L14:
        r1 = r4;
        goto L15
    }

    public static /* synthetic */ void lc(PartyGamePage r0, View r1) {
        mc(r0, r1);
    }

    private static final void mc(PartyGamePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.ed();
    }

    private static final void pc(PartyGamePage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.xml.a.e(1500) == false) goto L5;
        return;
    L5:
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.d.y0;
        String r5 = r2.g;
        if (r5 != null) goto L8;
        Intrinsics.x("gid");
        r5 = null;
    L8:
        r4.obj = r5;
        v.r().v(r4);
    }

    private final void pd() {
        Object[] r0 = new Object[0];
        if (this.B != 0) goto L6;
        com.yy.base.logger.m.l("PartyGamePage", "updateAutoRefreshInterval interval is 0", r0);
        return;
    L6:
        com.yy.base.logger.m.l("PartyGamePage", "updateAutoRefreshInterval", r0);
        Vc();
        u.r(getAutoUpdateStatusTask(), this.B * ((long) 1000));
    }

    private static final void qc(PartyGamePage r6, BaseQuickAdapter r7, View r8, int r9) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        RoomTabItem r10 = r6.h.get(r9);
        EnterParam r11 = EnterParam.obtain(r10.id, EnterParam.e.p);
        FirstEntType r1 = FirstEntType.GAME_TAB;
        PartyGameItemData r0 = r6.D;
        if (r0 == null) goto L8;
        AModuleData r2 = r0.moduleData;
        if (r2 == null) goto L8;
        String r3 = Long.valueOf(r2.tabId).toString();
        if (r3 == null) goto L8;
    L9:
        r11.entryInfo = new EntryInfo(r1, r3, null, 4, null);
        Message r12 = Message.obtain();
        r12.what = com.yy.appbase.a.d.f;
        r12.obj = r11;
        v.r().v(r12);
        r6.hd(r10);
        return;
    L8:
        r3 = "-1";
        goto L9
    }

    public static final /* synthetic */ boolean uc(PartyGamePage r0, RoomTabItem r1, RoomTabItem r2) {
        return r0.Uc(r1, r2);
    }

    public static final /* synthetic */ RoomItemAdapter wc(PartyGamePage r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.adapter.module.partygame.data.b xc(PartyGamePage r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.partygame.c
    public void M() {
        com.yy.base.logger.m.l("PartyGamePage", "startAnimation", new Object[0]);
        this.m = false;
        id();
    }

    public final void Yc() {
        getMVideoPlayerHandler().a();
        ProgressBar r0 = this.y;
        LoadingView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("pbProgress");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.E(r0);
        LoadingView r2 = this.o;
        if (r2 != null) goto L8;
        Intrinsics.x("mLoadingView");
    L9:
        com.yy.weight.extensions.k.E(r1);
        this.C = true;
        return;
    L8:
        r1 = r2;
        goto L9
    }

    public void bd(@NotNull PartyGameItemData r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        this.D = r7;
        VideoEntConf r0 = r7.getVideoEntConf();
        Long r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.videoUrl;
    L6:
        String r3 = "";
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        this.b = r2;
        VideoEntConf r4 = r7.getVideoEntConf();
        if (r4 == null) goto L12;
        String r5 = r4.coverUrl;
    L13:
        if (r5 == null) goto L16;
        r3 = r5;
    L16:
        this.c = r3;
        this.g = r7.getGid();
        this.a = new com.yy.hiyo.gamelist.home.adapter.module.partygame.data.b(r7.getGid());
        RecycleImageView r6 = this.s;
        if (r6 != null) goto L19;
        Intrinsics.x("ivGameBg");
        r6 = null;
    L19:
        com.yy.base.imageloader.g.s0(r6, r7.getBiggerBgUrl()).p(R.drawable.bg_party_game_default).w(true).y(CommonExtensionsKt.d(100).intValue(), CommonExtensionsKt.d(120).intValue()).m();
        YYTextView r8 = this.t;
        if (r8 != null) goto L22;
        Intrinsics.x("tvGameName");
        r8 = null;
    L22:
        r8.setText(r7.title);
        RoundConerImageView r9 = this.u;
        if (r9 != null) goto L25;
        Intrinsics.x("ivGameIcon");
        r9 = null;
    L25:
        com.yy.base.imageloader.g.Q(r9, r7.squareCover + this.d);
        YYTextView r10 = this.w;
        if (r10 != null) goto L28;
        Intrinsics.x("tvPlayCount");
        r10 = null;
    L28:
        r10.setText(x0.l(R.string.home_ruby_game_play_num, new Object[]{Integer.valueOf(r7.player)}));
        VideoEntConf r11 = r7.getVideoEntConf();
        if (r11 == null) goto L31;
        r1 = r11.duration;
    L31:
        this.j = r1;
        return;
    L12:
        r5 = null;
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.partygame.c
    public void l9(@Nullable final com.yy.base.callback.a<Boolean> r4, final boolean r5) {
        com.yy.hiyo.gamelist.home.adapter.module.partygame.data.b r0 = this.a;
        if (r0 == null) goto L8;
        LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<RoomTabItem>>> r1 = r0.h(r5);
        if (r1 == null) goto L9;
        r1.j(getLifecycleOwner(), new k(this, r5, r4));
        return;
    L9:
        return;
    }

    public final void od() {
        ProgressBar r0 = this.y;
        RCLinearLayout r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("pbProgress");
        r0 = null;
    L5:
        com.yy.weight.extensions.k.Y(r0);
        RCLinearLayout r2 = this.z;
        if (r2 != null) goto L8;
        Intrinsics.x("videoContainer");
        r2 = null;
    L8:
        com.yy.weight.extensions.k.Y(r2);
        LoadingView r3 = this.o;
        if (r3 != null) goto L11;
        Intrinsics.x("mLoadingView");
        r3 = null;
    L11:
        com.yy.weight.extensions.k.Y(r3);
        RoundImageView r4 = this.v;
        if (r4 != null) goto L14;
        Intrinsics.x("mIvVideoCover");
        r4 = null;
    L14:
        com.yy.weight.extensions.k.Y(r4);
        com.yy.hiyo.gamelist.home.adapter.module.partygame.data.c r5 = com.yy.hiyo.gamelist.home.adapter.module.partygame.data.c.a;
        String r6 = this.g;
        if (r6 != null) goto L17;
        Intrinsics.x("gid");
        String r7 = null;
    L18:
        com.yy.hiyo.gamelist.home.adapter.module.partygame.data.c.b(r5, "partygame_module_video_show", null, r7, null, 10, null);
        com.yy.base.logger.m.l("PartyGamePage", "VideoPlayer start", new Object[0]);
        q r8 = getMVideoPlayerHandler();
        RCLinearLayout r9 = this.z;
        if (r9 != null) goto L21;
        Intrinsics.x("videoContainer");
    L22:
        r8.d(r1, this.b, this.G, 1);
        this.C = false;
        return;
    L21:
        r1 = r9;
        goto L22
    L17:
        r7 = r6;
        goto L18
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pause();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        com.yy.base.logger.m.l("PartyGamePage", "onWindowInvisble", new Object[0]);
        super.onWindowInvisible();
        if (this.C == true) goto L6;
        pause();
    L6:
        if (this.m == true) goto L9;
        dd();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        com.yy.base.logger.m.l("PartyGamePage", "onWindowRealVisible", new Object[0]);
        super.onWindowRealVisible();
        if (this.C == true) goto L6;
        com.yy.base.logger.m.l("PartyGamePage", "VideoPlayer restart", new Object[0]);
        getMVideoPlayerHandler().c();
    L6:
        if (this.m == true) goto L9;
        id();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.partygame.c
    public void pause() {
        com.yy.base.logger.m.l("PartyGamePage", "VideoPlayer pause", new Object[0]);
        getMVideoPlayerHandler().b();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.partygame.c
    public boolean q6() {
        RCRelativeLayout r0 = this.x;
        if (r0 != null) goto L6;
        Intrinsics.x("roomContainer");
        r0 = null;
    L6:
        if (r0.getVisibility() != 0) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.partygame.c
    public void setShowListCallback(@Nullable com.yy.base.callback.a<Boolean> r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.partygame.c
    public void show() {
        boolean r0 = d1.g("VIDEO_PLAY_RECORD" + com.yy.appbase.account.b.n() + this.b, false);
        com.yy.base.logger.m.l("PartyGamePage", "show played = " + r0 + " url = " + this.b, new Object[0]);
        if (r0 == false) goto L5;
    L8:
        kd();
        if (this.n == true) goto L11;
        com.yy.base.logger.m.l("PartyGamePage", "show first fetch data", new Object[0]);
        l9(null, true);
        this.n = true;
        return;
    L11:
        com.yy.base.logger.m.l("PartyGamePage", "show not fetch data", new Object[0]);
        return;
    L5:
        if (r.e(this.b) == true) goto L8;
        ad();
        od();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.partygame.c
    public void stopAnimation() {
        com.yy.base.logger.m.l("PartyGamePage", "stopAnimation", new Object[0]);
        this.m = true;
        dd();
    }
}
