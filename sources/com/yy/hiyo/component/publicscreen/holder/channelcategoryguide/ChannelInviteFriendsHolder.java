package com.yy.hiyo.component.publicscreen.holder.channelcategoryguide;

import android.graphics.Rect;
import android.os.Message;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelInviteFriendsMsg;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ChannelInviteFriendsHolder extends com.yy.hiyo.component.publicscreen.holder.e<ChannelInviteFriendsMsg> {

    @NotNull
    public static final a B = null;

    @NotNull
    private final Runnable A;

    @NotNull
    private final List<Object> s;

    @NotNull
    private final me.drakeet.multitype.f t;

    @NotNull
    private final YYRecyclerView u;

    @NotNull
    private final View v;

    @NotNull
    private final View w;

    @NotNull
    private final List<UserInfoKS> x;

    @NotNull
    private String y;

    @Nullable
    private ActInfo z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends RecyclerView.l {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            RecyclerView.a0 r6 = r4.findContainingViewHolder(r3);
            if (r6 == null) goto L5;
            int r7 = r6.getAdapterPosition();
        L6:
            if (r7 == 0) goto L9;
            r2.left = CommonExtensionsKt.d(6).intValue();
            return;
        L9:
            return;
        L5:
            r7 = -1;
            goto L6
        }
    }

    static {
        B = new a(null);
    }

    public ChannelInviteFriendsHolder(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        super(r3, true);
        ArrayList r4 = new ArrayList();
        this.s = r4;
        this.t = new me.drakeet.multitype.f(r4);
        View r5 = this.itemView.findViewById(R.id.recyclerView);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById<YY…rView>(R.id.recyclerView)");
        this.u = (YYRecyclerView) r5;
        View r6 = this.itemView.findViewById(R.id.layoutOne);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.layoutOne)");
        this.v = r6;
        View r7 = this.itemView.findViewById(R.id.layoutTwo);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.layoutTwo)");
        this.w = r7;
        this.x = new ArrayList();
        this.y = "";
        m0();
        com.yy.hiyo.relation.base.friend.a r8 = (com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class);
        if (r8 == null) goto L5;
        FriendInfoList r9 = r8.Yf();
    L6:
        if (r9 == null) goto L13;
        List<com.yy.hiyo.relation.base.friend.data.a> r10 = r9.getFriendList();
        if (r10 == null) goto L13;
        Iterator<T> r11 = r10.iterator();
    L11:
        if (r11.hasNext() == false) goto L13;
        com.yy.hiyo.relation.base.friend.data.a r0 = (com.yy.hiyo.relation.base.friend.data.a) r11.next();
        this.x.add(r0.a());
    L13:
        this.itemView.findViewById(R.id.iv_c_invite).setOnClickListener(new d(this));
        this.A = new e(this);
        return;
    L5:
        r9 = null;
        goto L6
    }

    public static /* synthetic */ void i0(ChannelInviteFriendsHolder r0, View r1) {
        k0(r0, r1);
    }

    public static /* synthetic */ void j0(ChannelInviteFriendsHolder r0) {
        o0(r0);
    }

    private static final void k0(ChannelInviteFriendsHolder r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.d == null) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.e;
        r0.obj = r3;
        com.yy.hiyo.component.publicscreen.callback.e r4 = r2.d;
        Intrinsics.e(r4);
        r4.b(r0);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.component.publicscreen.callback.e l0(ChannelInviteFriendsHolder r0) {
        return r0.d;
    }

    private final void m0() {
        this.u.setAdapter(this.t);
        this.u.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
        this.u.addItemDecoration(new b());
        this.t.w(com.yy.appbase.invite.a.class, h.m.a(new ChannelInviteFriendsHolder$initRecyclerView$2(this)));
    }

    private static final void o0(ChannelInviteFriendsHolder r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ActInfo r4 = r3.z;
        if (r4 == null) goto L6;
        com.yy.hiyo.cactivity.base.report.a.a.g("appoint_note_show", r4.cid, r4.act_id);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void M() {
        super.M();
        u.X(this.A, 500);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void N() {
        super.N();
        u.Z(this.A);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        n0((ChannelInviteFriendsMsg) r1);
    }

    public void n0(@Nullable ChannelInviteFriendsMsg r5) {
        super.P(r5);
        if (r5 == null) goto L22;
        this.y = r5.getGid();
        if (r5.getFriendsList().size() >= 2) goto L7;
        k.Y(this.v);
        k.E(this.w);
    L18:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "friend_rec_messages_show"));
        return;
    L7:
        k.E(this.v);
        k.Y(this.w);
        this.s.clear();
        int r0 = 0;
        Iterator<T> r6 = r5.getFriendsList().iterator();
    L9:
        if (r6.hasNext() == false) goto L17;
        Object r2 = r6.next();
        int r3 = r0 + 1;
        if (r0 >= 0) goto L13;
        r.v();
    L13:
        com.yy.appbase.invite.a r4 = (com.yy.appbase.invite.a) r2;
        if (r0 >= 2) goto L17;
        this.s.add(r4);
        r0 = r3;
    L17:
        List<Object> r7 = this.s;
        com.yy.appbase.invite.a r1 = new com.yy.appbase.invite.a();
        r1.d = "lastItem";
        r7.add(r1);
        this.t.notifyDataSetChanged();
        goto L18
    }
}
