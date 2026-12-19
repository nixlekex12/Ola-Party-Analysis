package com.yy.hiyo.channel.component.invite.friend.viewholder;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.appbase.util.y;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.invite.friend.view.InviteFollowView;
import com.yy.hiyo.relation.base.symbol.FriendSymbolView;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class b extends BaseItemBinder.ViewHolder<com.yy.appbase.invite.a> {
    private View b;
    private CircleImageView c;
    private YYTextView d;
    private YYTextView f;
    private YYTextView g;
    private InviteFollowView h;
    private YYView i;
    private YYView j;
    private f k;
    private com.yy.hiyo.channel.base.service.j l;
    private HagoOfficialLabel m;
    private FriendSymbolView n;

    class a implements View.OnClickListener {
        final /* synthetic */ com.yy.appbase.invite.a a;
        final /* synthetic */ b b;

        a(b r1, com.yy.appbase.invite.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            int r3 = this.a.b;
            if (r3 == 3) goto L7;
            if (r3 == 1) goto L7;
            return;
        L7:
            if (b.s(this.b) == null) goto L11;
            b.s(this.b).T0(this.a);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.friend.viewholder.b$b, reason: collision with other inner class name */
    class ViewOnClickListenerC1303b implements View.OnClickListener {
        final /* synthetic */ com.yy.appbase.invite.a a;
        final /* synthetic */ b b;

        ViewOnClickListenerC1303b(b r1, com.yy.appbase.invite.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (b.s(this.b) == null) goto L6;
            b.s(this.b).v0(this.a);
            return;
        }
    }

    class c implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ com.yy.appbase.invite.a a;
        final /* synthetic */ b b;

        c(b r1, com.yy.appbase.invite.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r3) {
            if (b.t(this.b) != null) goto L5;
            return false;
        L5:
            if (b.t(this.b).R2() != null) goto L7;
            return false;
        L7:
            if (b.t(this.b).R2().yf() == null) goto L13;
            String r4 = b.t(this.b).R2().yf().getPluginId();
            RoomTrack.INSTANCE.onLatentFollowFriendClick(r4, this.a);
            return false;
        L13:
            return false;
        }
    }

    class d extends BaseItemBinder<com.yy.appbase.invite.a, b> {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;
        final /* synthetic */ f c;

        d(com.yy.hiyo.channel.base.service.j r1, f r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected b q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            b r5 = new b(r3.inflate(R.layout.item_invite_friend, r4, false), this.b);
            r5.z(this.c);
            return r5;
        }
    }

    class e implements com.yy.appbase.service.callback.d {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            if (r2 == false) goto L4;
            HagoOfficialLabel r3 = b.u(this.a);
            int r0 = 0;
        L5:
            r3.setVisibility(r0);
            return;
        L4:
            r3 = b.u(this.a);
            r0 = 8;
            goto L5
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            b.u(this.a).setVisibility(8);
        }
    }

    public interface f {
        void T0(com.yy.appbase.invite.a r1);

        void v0(com.yy.appbase.invite.a r1);
    }

    public b(View r2, com.yy.hiyo.channel.base.service.j r3) {
        super(r2);
        this.b = r2;
        this.c = (CircleImageView) r2.findViewById(R.id.iv_avatar);
        this.d = (YYTextView) r2.findViewById(R.id.tv_name);
        this.f = (YYTextView) r2.findViewById(R.id.tv_from);
        this.g = (YYTextView) r2.findViewById(R.id.tv_status);
        this.h = (InviteFollowView) r2.findViewById(R.id.tv_follow);
        this.i = (YYView) r2.findViewById(R.id.v_status);
        this.j = (YYView) r2.findViewById(R.id.type_icon);
        this.m = (HagoOfficialLabel) r2.findViewById(R.id.hagoOfficialIv);
        this.n = (FriendSymbolView) r2.findViewById(R.id.symbolView);
        com.yy.weight.extensions.k.Q(this.g);
        com.yy.weight.extensions.k.Q(this.d);
        com.yy.weight.extensions.k.R(this.f);
        this.l = r3;
    }

    private void A(com.yy.appbase.invite.a r5) {
        if (r5.a.j() != 1) goto L5;
        InviteFollowView r6 = this.h;
        boolean r0 = false;
    L6:
        r6.setShown(r0);
        return;
    L5:
        r6 = this.h;
        r0 = true;
        goto L6
    }

    private void C(int r4) {
        int r0 = R.drawable.shape_invite_friend_status_disable;
        if (r4 != 2) goto L9;
        YYTextView r5 = this.g;
        int r2 = R.string.btn_invite_friend_invited_capitalize;
    L5:
        r5.setText(r2);
        YYTextView r6 = this.g;
    L6:
        r6.setBackgroundResource(r0);
        YYTextView r7 = this.g;
        int r1 = x0.b(R.color.white);
    L7:
        r7.setTextColor(r1);
        return;
    L9:
        if (r4 != 3) goto L12;
        this.g.setText(R.string.btn_invite_friend_notifyable_capitalize);
        this.g.setBackgroundResource(R.drawable.shape_fff9e5_24dp_round);
        r7 = this.g;
        r1 = Color.parseColor("#FFC102");
        goto L7
    L12:
        if (r4 != 4) goto L14;
        r5 = this.g;
        r2 = R.string.btn_invite_friend_notified_capitalize;
        goto L5
    L14:
        this.g.setText(R.string.btn_invite_friend_invitable_capitalize);
        r6 = this.g;
        r0 = R.drawable.shape_invite_friend_status_invitable;
        goto L6
    }

    private void D(com.yy.appbase.invite.a r8) {
        if (r8.a.j() != 1) goto L5;
    L16:
        this.i.setVisibility(0);
        this.j.setVisibility(8);
        return;
    L5:
        if (r8.a.m() == true) goto L16;
        int r9 = (int) r8.a.h();
        if (r9 != 0) goto L10;
        this.i.setVisibility(8);
        this.j.setVisibility(0);
        YYView r10 = this.j;
        int r0 = R.drawable.icon_invite_type_fb;
    L14:
        r10.setBackgroundResource(r0);
        return;
    L10:
        if (r9 == 1) goto L12;
        this.i.setVisibility(0);
        this.j.setVisibility(8);
        return;
    L12:
        this.i.setVisibility(8);
        this.j.setVisibility(0);
        r10 = this.j;
        r0 = R.drawable.icon_invite_type_contact;
        goto L14
    }

    static /* synthetic */ f s(b r0) {
        return r0.k;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j t(b r0) {
        return r0.l;
    }

    static /* synthetic */ HagoOfficialLabel u(b r0) {
        return r0.m;
    }

    public static BaseItemBinder v(f r1, com.yy.hiyo.channel.base.service.j r2) {
        return new d(r2, r1);
    }

    private void x(com.yy.appbase.invite.a r3) {
        com.yy.hiyo.channel.base.service.j r0 = this.l;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.R2() != null) goto L7;
        return;
    L7:
        if (this.l.R2().yf() == null) goto L12;
        String r1 = this.l.R2().yf().getPluginId();
        RoomTrack.INSTANCE.onLatentFollowFriendShow(r1, r3);
        return;
    }

    public void B(long r3) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new e(this));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(com.yy.appbase.invite.a r1, List r2) {
        w(r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.appbase.invite.a r1) {
        y(r1);
    }

    public void w(com.yy.appbase.invite.a r2, List<Object> r3) {
        super.onPartialUpdate(r2, r3);
        if (r.f(r3) == false) goto L6;
        return;
    L6:
        if ((r3.get(0) instanceof Integer) == false) goto L9;
        C(((Integer) r3.get(0)).intValue());
        return;
    }

    public void y(com.yy.appbase.invite.a r14) {
        super.setData(r14);
        this.h.jc(r14.a.i());
        this.d.setText(r14.a.c());
        com.yy.base.imageloader.g.K(this.c, r14.a.b() + x1.s(75), com.yy.appbase.ui.utils.b.a(r14.a.f()));
        if (r14.c != 1) goto L6;
        Drawable r1 = y.a(r14.a.g());
    L16:
        this.i.setBackgroundDrawable(r1);
        D(r14);
        A(r14);
        C(r14.b);
        long r3 = r14.a.h();
        if (r3 != 0) goto L26;
        String r0 = r14.a.a();
        if (r0 != null) goto L21;
    L23:
        this.f.setVisibility(0);
        YYTextView r2 = this.f;
        String r4 = x0.l(R.string.xx_on_fb, new Object[]{r0});
    L24:
        r2.setText(r4);
    L63:
        this.g.setOnClickListener(new a(this, r14));
        this.b.setOnClickListener(new ViewOnClickListenerC1303b(this, r14));
        this.h.setClickInterceptor(new c(this, r14));
        B(r14.a.i());
        this.n.i(r14.a.i());
        return;
    L21:
        if (r0.length() <= 12) goto L23;
        r0 = r0.substring(0, 12) + "...";
        goto L23
    L26:
        if (r3 != 1) goto L34;
        String r5 = r14.a.a();
        if (r5 != null) goto L30;
    L32:
        this.f.setVisibility(0);
        r2 = this.f;
        r4 = x0.l(R.string.xx_on_contact, new Object[]{r5});
        goto L24
    L30:
        if (r5.length() <= 12) goto L32;
        r5 = r5.substring(0, 12) + "...";
        goto L32
    L34:
        if (r3 != 7) goto L37;
        this.f.setVisibility(0);
        this.f.setText(x0.k(R.string.short_tips_follow_each_people));
        goto L63
    L37:
        if (r3 == 11) goto L39;
    L62:
        this.f.setVisibility(8);
        goto L63
    L39:
        if (r14.a.e() == 0) goto L62;
        if (this.l == null) goto L62;
        if (ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class) == null) goto L62;
        if (this.l.R2() == null) goto L62;
        if (this.l.R2().yf() == null) goto L62;
        String r6 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.l.R2().yf().getPluginId()).getGname();
        if (TextUtils.isEmpty(r6) == true) goto L62;
        if (r14.a.e() != 1) goto L58;
        this.f.setVisibility(0);
        YYTextView r7 = this.f;
        String r8 = x0.l(R.string.short_tips_play_each_other, new Object[]{r6});
    L56:
        r7.setText(r8);
    L61:
        x(r14);
        goto L63
    L58:
        if (r14.a.e() != 2) goto L60;
        this.f.setVisibility(0);
        r7 = this.f;
        r8 = x0.l(R.string.short_tips_play_each_other_always, new Object[]{r6});
        goto L56
    L60:
        this.f.setVisibility(8);
        goto L61
    L6:
        if (r14.a.m() == true) goto L8;
        r1 = null;
        goto L16
    L8:
        if (r14.a.k() == false) goto L12;
        int r9 = R.drawable.shape_in_game;
    L10:
        r1 = x0.e(r9);
        goto L16
    L12:
        if (r14.a.l() == false) goto L14;
        r9 = R.drawable.shape_in_team;
        goto L10
    L14:
        r9 = R.drawable.shape_online;
        goto L10
    }

    public void z(f r1) {
        this.k = r1;
    }
}
