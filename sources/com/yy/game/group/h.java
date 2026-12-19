package com.yy.game.group;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.unifyconfig.config.TeamMatchGameGroupThemeConfig;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e1;
import com.yy.hiyo.game.base.bean.GameGroupEnterParams;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends BaseVH<GroupInfo> {

    @NotNull
    public static final b k = null;

    @NotNull
    private final com.yy.game.databinding.d d;

    @Nullable
    private com.yy.hiyo.channel.base.service.j f;

    @Nullable
    private GroupInfo g;

    @NotNull
    private GameGroupEnterParams h;

    @Nullable
    private TeamMatchGameGroupThemeConfig i;
    private boolean j;

    public static final class a implements d1.k {
        a() {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void b(@Nullable String r1, int r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void c(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void k(@Nullable String r1, @Nullable String r2, @Nullable ChannelUser r3) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void l(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void m(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void n(@Nullable String r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void o(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public /* synthetic */ void p(String r1, JoinApplyRes r2) {
            e1.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void q(@Nullable String r1) {
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<GroupInfo, h> {
            final /* synthetic */ GameGroupEnterParams b;
            final /* synthetic */ TeamMatchGameGroupThemeConfig c;
            final /* synthetic */ boolean d;

            a(GameGroupEnterParams r1, TeamMatchGameGroupThemeConfig r2, boolean r3) {
                this.b = r1;
                this.c = r2;
                this.d = r3;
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
            protected h q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                com.yy.game.databinding.d r6 = com.yy.game.databinding.d.c(r4, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflate(inflater, parent, false)");
                return new h(this.b, this.c, this.d, r6);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<GroupInfo, h> a(@NotNull GameGroupEnterParams r2, @Nullable TeamMatchGameGroupThemeConfig r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "params");
            return new a(r2, r3, r4);
        }
    }

    static {
        k = new b(null);
    }

    public h(@NotNull GameGroupEnterParams r12, @Nullable TeamMatchGameGroupThemeConfig r13, boolean r14, @NotNull com.yy.game.databinding.d r15) {
        Intrinsics.checkNotNullParameter(r12, "params");
        Intrinsics.checkNotNullParameter(r15, "binding");
        YYConstraintLayout r0 = r15.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        String r1 = null;
        super(r0, null, 2, null);
        this.d = r15;
        this.h = r12;
        this.i = r13;
        this.j = r14;
        YYTextView r16 = r15.f;
        if (r14 == false) goto L5;
        int r17 = R.string.game_group_item_btn_apply;
    L6:
        r16.setText(x0.k(r17));
        TeamMatchGameGroupThemeConfig r18 = this.i;
        if (r18 == null) goto L50;
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r19 = r18.a(this.h.getGameId());
        if (r14 == false) goto L20;
        if (r19 == null) goto L12;
        String r110 = r19.getGame_group_recommend_item_bg();
    L13:
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r111 = r18.a(this.h.getGameId());
        if (r111 == null) goto L16;
        String r112 = r111.getAvater_frame_recommend();
    L17:
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r2 = r18.a(this.h.getGameId());
        if (r2 == null) goto L30;
        String r3 = r2.getGroup_game_item_btn_apply();
    L31:
        String r4 = r110;
        YYTextView r113 = r15.f;     // Catch: Exception -> L44
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r5 = r18.a(this.h.getGameId());     // Catch: Exception -> L44
        if (r5 == null) goto L36;
        String r6 = r5.getApply_btn_text_color();     // Catch: Exception -> L44
        if (r6 == null) goto L36;
    L37:
        r113.setTextColor(Color.parseColor(r6));     // Catch: Exception -> L44
        YYTextView r114 = r15.g;     // Catch: Exception -> L44
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r115 = r18.a(this.h.getGameId());     // Catch: Exception -> L44
        if (r115 == null) goto L41;
        String r116 = r115.getGroup_count_text_color();     // Catch: Exception -> L44
        if (r116 == null) goto L41;
    L42:
        r114.setTextColor(Color.parseColor(r116));     // Catch: Exception -> L44
    L46:
        i r117 = i.a;
        r117.b(this.itemView.getContext(), r4, this.itemView, 158.0f, 46.0f);
        r117.b(this.itemView.getContext(), r112, this.d.c, 158.0f, 46.0f);
        r117.b(this.itemView.getContext(), r3, this.d.f, 158.0f, 46.0f);
        Context r7 = this.itemView.getContext();
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r118 = r18.a(this.h.getGameId());
        if (r118 == null) goto L49;
        r1 = r118.getGame_group_count_icon();
    L49:
        r117.b(r7, r1, this.d.d, 158.0f, 46.0f);
    L41:
        r116 = "#62e4ff";
    L36:
        r6 = "#FFFFFF";
    L44:
        e = move-exception;
        com.yy.base.logger.m.e("GameGroupRecommendVH", e);
    L30:
        r3 = null;
        goto L31
    L16:
        r112 = null;
        goto L17
    L12:
        r110 = null;
        goto L13
    L20:
        if (r19 == null) goto L22;
        r110 = r19.getGame_group_join_item_bg();
    L23:
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r119 = r18.a(this.h.getGameId());
        if (r119 == null) goto L26;
        r112 = r119.getAvater_frame_join();
    L27:
        TeamMatchGameGroupThemeConfig.GameGroupThemeBean r8 = r18.a(this.h.getGameId());
        if (r8 == null) goto L30;
        r3 = r8.getGroup_game_item_btn_getin();
        goto L31
    L26:
        r112 = null;
        goto L27
    L22:
        r110 = null;
    L50:
        this.itemView.setOnClickListener(new g(this));
        return;
    L5:
        r17 = R.string.game_group_item_btn_get_it;
        goto L6
    }

    public static /* synthetic */ void w(h r0, View r1) {
        x(r0, r1);
    }

    private static final void x(h r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.y(r1.g);
        if (r1.j == false) goto L10;
        com.yy.hiyo.channel.base.service.j r3 = r1.f;
        if (r3 == null) goto L11;
        d1 r4 = r3.t3();
        if (r4 == null) goto L12;
        r4.kg("77", new a());
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void y(GroupInfo r8) {
        if (r8 == null) goto L9;
        String r9 = r8.id;
        if (this.j == false) goto L6;
        int r0 = 118;
    L7:
        EnterParam r10 = EnterParam.obtain(r9, r0);
        r10.entryInfo = new EntryInfo(FirstEntType.GAME, this.h.getGameId(), null, 4, null);
        r10.inGameId = this.h.getGameId();
        v.r().e(com.yy.appbase.a.d.f, r10);
        return;
    L6:
        r0 = 117;
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((GroupInfo) r1);
    }

    public void z(@NotNull GroupInfo r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        this.g = r8;
        this.d.h.setText(r8.name);
        this.d.g.setText(String.valueOf(r8.cmember_joined));
        com.yy.base.imageloader.g.Q(this.d.b, CommonExtensionsKt.C(r8.cover_url, 41, 41, false, 4, null));
        if (this.f != null) goto L6;
        this.f = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r8.id);
        return;
    }
}
