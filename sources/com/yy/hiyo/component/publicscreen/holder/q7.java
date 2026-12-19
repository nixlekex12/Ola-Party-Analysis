package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.TeamUpGameFriendsBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpFriendsMsg;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class q7 extends d<TeamUpFriendsMsg> {

    @NotNull
    public static final a z = null;

    @NotNull
    private final RoundImageView r;

    @NotNull
    private final YYTextView s;

    @NotNull
    private final RecyclerView t;

    @NotNull
    private final l7 u;

    @NotNull
    private final List<Long> v;

    @NotNull
    private final com.yy.base.event.kvo.helper.a w;
    private boolean x;

    @NotNull
    private String y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Map<String, ? extends String>> {
        final /* synthetic */ String a;
        final /* synthetic */ q7 b;

        b(String r1, q7 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Map<String, ? extends String> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Map<String, String> r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L6;
            String r4 = this.a;
            q7 r0 = this.b;
            String r5 = r2.get(r4);
            com.yy.base.imageloader.g.Q(q7.g0(r0), r5 + com.yy.base.utils.x1.s(75));
            return;
        }
    }

    static {
        z = new a(null);
    }

    public q7(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2, r3);
        View r4 = this.itemView.findViewById(R.id.iv_game_bg);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.iv_game_bg)");
        this.r = (RoundImageView) r4;
        View r5 = this.itemView.findViewById(R.id.bt_follow_all);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.bt_follow_all)");
        YYTextView r6 = (YYTextView) r5;
        this.s = r6;
        View r7 = this.itemView.findViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.rv_list)");
        this.t = (RecyclerView) r7;
        this.u = new l7();
        this.v = new ArrayList();
        this.w = new com.yy.base.event.kvo.helper.a(this);
        this.y = "";
        r6.setOnClickListener(new p7(this));
    }

    public static /* synthetic */ void e0(q7 r0, View r1) {
        f0(r0, r1);
    }

    private static final void f0(q7 r9, View r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (r9.x == true) goto L11;
        Iterator<T> r11 = r9.v.iterator();
    L6:
        if (r11.hasNext() == false) goto L8;
        long r2 = ((Number) r11.next()).longValue();
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IRelationService::class.java)");
        com.yy.hiyo.relation.base.a.C2277a.b((com.yy.hiyo.relation.base.a) r0, r2, EPath.PATH_VOICE.getValue(), null, null, 12, null);
        goto L6
    L8:
        r9.i0(r9.v);
        return;
    }

    public static final /* synthetic */ RoundImageView g0(q7 r0) {
        return r0.r;
    }

    private final void h0(RelationInfo r2) {
        com.yy.base.event.kvo.a.a(r2, this, "onAllFollowStatusChanged");
    }

    private final void i0(List<Long> r9) {
        Iterator<T> r0 = r9.iterator();
        String r2 = "";
    L4:
        if (r0.hasNext() == false) goto L7;
        r2 = r2 + '#' + ((Number) r0.next()).longValue();
        goto L4
    L7:
        if (kotlin.text.h.P(r2, "#", false, 2, null) == false) goto L11;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129334").p("function_id", "g_follow_click").p("click_to_follow", String.valueOf(r9.size())).p("follow_uid", kotlin.text.h.L(r2, "#", "", false, 4, null)).p("gid", this.y));
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        j0((TeamUpFriendsMsg) r1);
    }

    public void j0(@Nullable TeamUpFriendsMsg r6) {
        super.P(r6);
        com.yy.base.logger.m.l("TeamUPGameFollowFriendsHolder", "bindView", new Object[0]);
        if (r6 == null) goto L30;
        TeamUpGameFriendsBean r1 = r6.getTeamUpGameFriendsBean();
        if (r1 == null) goto L15;
        String r2 = r1.getGid();
        if (r2 == null) goto L15;
        this.y = r2;
        ArrayList r3 = new ArrayList();
        r3.add(r2);
        com.yy.hiyo.channel.base.l r4 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r4 == null) goto L15;
        com.yy.hiyo.channel.base.service.j r5 = r4.T0();
        if (r5 == null) goto L15;
        com.yy.hiyo.channel.base.service.c r7 = r5.W2();
        if (r7 == null) goto L15;
        r7.X2(r3, new b(r2, this));
    L15:
        this.t.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
        if (this.t.getItemDecorationCount() != 0) goto L18;
        this.t.addItemDecoration(new i3(CommonExtensionsKt.d(2).intValue(), CommonExtensionsKt.d(10).intValue()));
    L18:
        this.t.setAdapter(this.u);
        TeamUpGameFriendsBean r8 = r6.getTeamUpGameFriendsBean();
        if (r8 == null) goto L33;
        this.u.u(r8.getList(), r8.getGid());
        this.v.clear();
        this.v.addAll(r8.getList());
        List<Long> r9 = this.v;
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r9, 10));
        Iterator<T> r10 = r9.iterator();
    L22:
        if (r10.hasNext() == false) goto L25;
        long r11 = ((Number) r10.next()).longValue();
        r0.add(((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r11));
        goto L22
    L25:
        if (r0.isEmpty() == true) goto L34;
        Iterator r12 = r0.iterator();
    L28:
        if (r12.hasNext() == false) goto L35;
        h0((RelationInfo) r12.next());
        goto L28
    L35:
        return;
    L34:
        return;
    L33:
        return;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public final void onAllFollowStatusChanged(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        Iterator<T> r7 = this.v.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        long r3 = ((Number) r7.next()).longValue();
        if (((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r3).isFollow() == true) goto L4;
        this.s.setBackground(com.yy.base.utils.x0.e(R.drawable.bg_text_ffc102_11dp_msg));
        boolean r8 = true;
    L9:
        if (r8 == true) goto L11;
        this.x = true;
        this.s.setBackground(com.yy.base.utils.x0.e(R.drawable.bg_text_4cffc102_11dp_msg));
        return;
    L11:
        this.x = false;
        return;
    L8:
        r8 = false;
        goto L9
    }
}
