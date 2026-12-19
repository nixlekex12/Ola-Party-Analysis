package com.yy.hiyo.channel.component.invite.pvp;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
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
import com.yy.hiyo.channel.component.invite.friend.view.InviteFollowView;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class f extends BaseItemBinder.ViewHolder<com.yy.appbase.invite.a> {
    private View b;
    private CircleImageView c;
    private YYTextView d;
    private YYTextView f;
    private YYTextView g;
    private InviteFollowView h;
    private YYView i;
    private YYView j;
    private InterfaceC1319f k;
    private HagoOfficialLabel l;

    class a implements View.OnClickListener {
        final /* synthetic */ com.yy.appbase.invite.a a;
        final /* synthetic */ f b;

        a(f r1, com.yy.appbase.invite.a r2) {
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
            if (f.s(this.b) == null) goto L11;
            f.s(this.b).T0(this.a);
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ com.yy.appbase.invite.a a;
        final /* synthetic */ f b;

        b(f r1, com.yy.appbase.invite.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (f.s(this.b) == null) goto L6;
            f.s(this.b).v0(this.a);
            return;
        }
    }

    class c implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r1) {
            return false;
        }
    }

    class d extends BaseItemBinder<com.yy.appbase.invite.a, f> {
        final /* synthetic */ InterfaceC1319f b;

        d(InterfaceC1319f r1) {
            this.b = r1;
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
        protected f q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            f r5 = new f(r3.inflate(R.layout.item_invite_friend, r4, false));
            r5.x(this.b);
            return r5;
        }
    }

    class e implements com.yy.appbase.service.callback.d {
        final /* synthetic */ f a;

        e(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            if (r2 == false) goto L4;
            HagoOfficialLabel r3 = f.t(this.a);
            int r0 = 0;
        L5:
            r3.setVisibility(r0);
            return;
        L4:
            r3 = f.t(this.a);
            r0 = 8;
            goto L5
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            f.t(this.a).setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.pvp.f$f, reason: collision with other inner class name */
    public interface InterfaceC1319f {
        void T0(com.yy.appbase.invite.a r1);

        void v0(com.yy.appbase.invite.a r1);
    }

    public f(View r2) {
        super(r2);
        this.b = r2;
        this.c = (CircleImageView) r2.findViewById(R.id.iv_avatar);
        this.d = (YYTextView) r2.findViewById(R.id.tv_name);
        this.f = (YYTextView) r2.findViewById(R.id.tv_from);
        this.g = (YYTextView) r2.findViewById(R.id.tv_status);
        this.h = (InviteFollowView) r2.findViewById(R.id.tv_follow);
        this.i = (YYView) r2.findViewById(R.id.v_status);
        this.j = (YYView) r2.findViewById(R.id.type_icon);
        this.l = (HagoOfficialLabel) r2.findViewById(R.id.hagoOfficialIv);
        com.yy.weight.extensions.k.Q(this.g);
        com.yy.weight.extensions.k.Q(this.d);
        com.yy.weight.extensions.k.R(this.f);
    }

    private void A(int r4) {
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

    private void B(com.yy.appbase.invite.a r8) {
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

    static /* synthetic */ InterfaceC1319f s(f r0) {
        return r0.k;
    }

    static /* synthetic */ HagoOfficialLabel t(f r0) {
        return r0.l;
    }

    public static BaseItemBinder u(InterfaceC1319f r1) {
        return new d(r1);
    }

    private void y(com.yy.appbase.invite.a r5) {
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

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(com.yy.appbase.invite.a r1, List r2) {
        v(r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.appbase.invite.a r1) {
        w(r1);
    }

    public void v(com.yy.appbase.invite.a r2, List<Object> r3) {
        super.onPartialUpdate(r2, r3);
        if (r.f(r3) == false) goto L6;
        return;
    L6:
        if ((r3.get(0) instanceof Integer) == false) goto L9;
        A(((Integer) r3.get(0)).intValue());
        return;
    }

    public void w(com.yy.appbase.invite.a r12) {
        super.setData(r12);
        this.h.jc(r12.a.i());
        this.d.setText(r12.a.c());
        com.yy.base.imageloader.g.K(this.c, r12.a.b() + x1.s(75), com.yy.appbase.ui.utils.b.a(r12.a.f()));
        if (r12.c != 1) goto L6;
        Drawable r0 = y.a(r12.a.g());
    L16:
        this.i.setBackgroundDrawable(r0);
        B(r12);
        y(r12);
        A(r12.b);
        long r2 = r12.a.h();
        if (r2 != 0) goto L26;
        String r3 = r12.a.a();
        if (r3 != null) goto L21;
    L23:
        this.f.setVisibility(0);
        YYTextView r1 = this.f;
        String r4 = x0.l(R.string.xx_on_fb, new Object[]{r3});
    L24:
        r1.setText(r4);
    L40:
        this.g.setOnClickListener(new a(this, r12));
        this.b.setOnClickListener(new b(this, r12));
        this.h.setClickInterceptor(new c(this));
        z(r12.a.i());
        return;
    L21:
        if (r3.length() <= 12) goto L23;
        r3 = r3.substring(0, 12) + "...";
        goto L23
    L26:
        if (r2 != 1) goto L34;
        String r5 = r12.a.a();
        if (r5 != null) goto L30;
    L32:
        this.f.setVisibility(0);
        r1 = this.f;
        r4 = x0.l(R.string.xx_on_contact, new Object[]{r5});
        goto L24
    L30:
        if (r5.length() <= 12) goto L32;
        r5 = r5.substring(0, 12) + "...";
        goto L32
    L34:
        if (r2 != 7) goto L37;
        this.f.setVisibility(0);
        r1 = this.f;
        r4 = x0.k(R.string.short_tips_follow_each_people);
        goto L24
    L37:
        if (r2 != 11) goto L39;
        int r6 = (r12.a.e() > 0 ? 1 : (r12.a.e() == 0 ? 0 : -1));
    L39:
        this.f.setVisibility(8);
        goto L40
    L6:
        if (r12.a.m() == true) goto L8;
        r0 = null;
        goto L16
    L8:
        if (r12.a.k() == false) goto L12;
        int r7 = R.drawable.shape_in_game;
    L10:
        r0 = x0.e(r7);
        goto L16
    L12:
        if (r12.a.l() == false) goto L14;
        r7 = R.drawable.shape_in_team;
        goto L10
    L14:
        r7 = R.drawable.shape_online;
        goto L10
    }

    public void x(InterfaceC1319f r1) {
        this.k = r1;
    }

    public void z(long r3) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new e(this));
    }
}
