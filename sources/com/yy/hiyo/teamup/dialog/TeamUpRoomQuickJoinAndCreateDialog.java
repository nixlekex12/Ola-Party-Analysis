package com.yy.hiyo.teamup.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class TeamUpRoomQuickJoinAndCreateDialog implements com.yy.framework.core.ui.dialog.frame.f {
    private Dialog a;

    public static final class a extends BaseItemBinder<com.yy.hiyo.teamup.dialog.a, com.yy.hiyo.teamup.dialog.b> {
        final /* synthetic */ TeamUpRoomQuickJoinAndCreateDialog b;

        /* JADX INFO: renamed from: com.yy.hiyo.teamup.dialog.TeamUpRoomQuickJoinAndCreateDialog$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C2348a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[TeamUpQuickJoinCardType.values().length];
                r0[TeamUpQuickJoinCardType.GAME.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
            L9:
                r0[TeamUpQuickJoinCardType.CREATE_ROOM.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
            L5:
                a = r0;
            }
        }

        a(TeamUpRoomQuickJoinAndCreateDialog r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(com.yy.hiyo.teamup.dialog.b r0, TeamUpRoomQuickJoinAndCreateDialog r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(com.yy.hiyo.teamup.dialog.b r1, TeamUpRoomQuickJoinAndCreateDialog r2, View r3) {
            Intrinsics.checkNotNullParameter(r1, "$this_apply");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            com.yy.hiyo.teamup.dialog.a r4 = r1.getData();
            if (r4 != null) goto L5;
            return;
        L5:
            TeamUpQuickJoinCardType r5 = r4.e();
            int r6 = C2348a.a[r5.ordinal()];
            if (r6 != 1) goto L8;
            TeamUpRoomQuickJoinAndCreateDialog.c(r2, r4);
            return;
        L8:
            if (r6 != 2) goto L14;
            TeamUpRoomQuickJoinAndCreateDialog.b(r2);
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @NotNull
        protected com.yy.hiyo.teamup.dialog.b r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.item_team_up_quick_match_card, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "view");
            final com.yy.hiyo.teamup.dialog.b r6 = new com.yy.hiyo.teamup.dialog.b(r5);
            final TeamUpRoomQuickJoinAndCreateDialog r7 = this.b;
            r6.itemView.setOnClickListener(new k(r6, r7));
            return r6;
        }
    }

    @SourceDebugExtension
    public static final class b extends RecyclerView.l {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r4, @NotNull View r5, @NotNull RecyclerView r6, @NotNull RecyclerView.x r7) {
            Intrinsics.checkNotNullParameter(r4, "outRect");
            Intrinsics.checkNotNullParameter(r5, "view");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Intrinsics.checkNotNullParameter(r7, "state");
            RecyclerView.m r8 = r6.getLayoutManager();
            Intrinsics.f(r8, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            GridLayoutManager r9 = (GridLayoutManager) r8;
            int r10 = r9.getPosition(r5);
            if ((r10 % r9.k()) != 0) goto L7;
            r4.left = w0.d(15);
            float r11 = 5;
        L5:
            r4.right = w0.d(r11);
            if ((r10 / r9.k()) == 0) goto L14;
            r4.top = w0.d(10);
            return;
        L14:
            return;
        L7:
            if ((r10 % r9.k()) != (r9.k() - 1)) goto L9;
            r4.left = w0.d(5);
            r11 = 15;
            goto L5
        L9:
            r11 = 5;
            r4.left = w0.d(r11);
            goto L5
        }
    }

    public TeamUpRoomQuickJoinAndCreateDialog() {
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        e(r0, r1);
    }

    public static final /* synthetic */ void b(TeamUpRoomQuickJoinAndCreateDialog r0) {
        r0.d();
    }

    public static final /* synthetic */ void c(TeamUpRoomQuickJoinAndCreateDialog r0, com.yy.hiyo.teamup.dialog.a r1) {
        r0.f(r1);
    }

    private final void d() {
        Dialog r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("dialog");
        r0 = null;
    L5:
        r0.cancel();
        v r1 = v.r();
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.E0;
        Bundle r3 = new Bundle();
        r3.putInt(RemoteMessageConst.FROM, com.yy.hiyo.channel.base.bean.create.a.b.v);
        r3.putInt("fromCreate", 25);
        r3.putInt("roomType", 5);
        r2.setData(r3);
        r1.v(r2);
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quickteam_window_create_ganguproom_click");
        Intrinsics.checkNotNullExpressionValue(r4, "obtain()\n            .ev…create_ganguproom_click\")");
        com.yy.appbase.extensions.e.b(r4);
    }

    private static final void e(Dialog r1, View r2) {
        r1.cancel();
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quickteam_window_cancel_click");
        Intrinsics.checkNotNullExpressionValue(r3, "obtain()\n               …eam_window_cancel_click\")");
        com.yy.appbase.extensions.e.b(r3);
    }

    private final void f(com.yy.hiyo.teamup.dialog.a r6) {
        Dialog r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("dialog");
        r0 = null;
    L5:
        r0.cancel();
        GameInfo r7 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r6.a());
        if (r7 != null) goto L9;
        m.l("TeamUpRoomQuickJoinAndC", "quick join room game info is null", new Object[0]);
        return;
    L9:
        v r1 = v.r();
        Message r2 = new Message();
        r2.what = com.yy.framework.core.d.SHOW_ROOM_GAME_MATCH_PAGE;
        r2.obj = r7;
        Bundle r3 = new Bundle();
        r3.putInt("key_first_ent_type", FirstEntType.OTHER_ROOM_LIST.getValue());
        r3.putString("key_sec_ent_type", "4");
        r3.putString("key_third_ent_type", "1");
        r2.setData(r3);
        r1.v(r2);
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quickteam_window_game_click");
        String r8 = r7.gid;
        if (r8 != null) goto L12;
        r8 = "";
    L12:
        com.yy.yylite.commonbase.hiido.a r9 = r4.p("gid", r8);
        Intrinsics.checkNotNullExpressionValue(r9, "obtain()\n            .ev…gid\", gameInfo.gid ?: \"\")");
        com.yy.appbase.extensions.e.b(r9);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 987237;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r13) {
        if (r13 != null) goto L4;
        return;
    L4:
        this.a = r13;
        Window r0 = r13.getWindow();
        if (r0 == null) goto L7;
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.width = -1;
        r1.height = -2;
        r0.setAttributes(r1);
        r0.setGravity(80);
        r0.setWindowAnimations(R.style.DialogAnimation);
    L7:
        r13.setContentView(R.layout.layout_team_up_quick_join_and_create_dialog);
        r13.findViewById(R.id.quick_join_and_create_close).setOnClickListener(new j(r13));
        YYRecyclerView r2 = (YYRecyclerView) r13.findViewById(R.id.quick_join_and_create_card_container);
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r3 == null) goto L28;
        List<GameInfo> r4 = r3.getCreateRoomGameList();
        if (r4 == null) goto L28;
        ArrayList r5 = new ArrayList();
        Iterator<T> r6 = r4.iterator();
    L13:
        if (r6.hasNext() == false) goto L23;
        GameInfo r7 = (GameInfo) r6.next();
        com.yy.hiyo.teamup.dialog.a r8 = null;
        if (r7 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue(r7, "gameInfo ?: return@mapNotNull null");
        if (r7.getIsOutterGame() == false) goto L21;
        TeamUpQuickJoinCardType r9 = TeamUpQuickJoinCardType.GAME;
        String r10 = r7.gid;
        Intrinsics.checkNotNullExpressionValue(r10, "gameInfo.gid");
        String r11 = r7.getGname();
        Intrinsics.checkNotNullExpressionValue(r11, "gameInfo.gname");
        String r12 = r7.getIconUrl();
        Intrinsics.checkNotNullExpressionValue(r12, "gameInfo.iconUrl");
        r8 = new com.yy.hiyo.teamup.dialog.a(r9, r10, r11, r12, R.drawable.icon_game_default);
    L21:
        if (r8 == null) goto L13;
        r5.add(r8);
        goto L13
    L23:
        List r14 = r.N0(r5, 3);
        if (r14 == null) goto L28;
        List r15 = r.X0(r14);
        if (r15 == null) goto L28;
        TeamUpQuickJoinCardType r16 = TeamUpQuickJoinCardType.CREATE_ROOM;
        String r17 = x0.k(R.string.btn_team_up_matching_optimization_strategy_create_room);
        Intrinsics.checkNotNullExpressionValue(r17, "getString(R.string.btn_t…ion_strategy_create_room)");
        r15.add(new com.yy.hiyo.teamup.dialog.a(r16, "", r17, "", R.drawable.team_up_quick_join_and_create_icon));
    L29:
        me.drakeet.multitype.f r18 = new me.drakeet.multitype.f(r15);
        r18.w(com.yy.hiyo.teamup.dialog.a.class, new a(this));
        r2.setAdapter(r18);
        final Context r19 = r13.getContext();
        r2.setLayoutManager(new AnonymousClass4(r19));
        r2.addItemDecoration(new b());
        com.yy.yylite.commonbase.hiido.a r110 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quickteam_window_show");
        Intrinsics.checkNotNullExpressionValue(r110, "obtain()\n            .ev… \"quickteam_window_show\")");
        com.yy.appbase.extensions.e.b(r110);
        return;
    L28:
        r15 = r.m();
        goto L29
    }
}
