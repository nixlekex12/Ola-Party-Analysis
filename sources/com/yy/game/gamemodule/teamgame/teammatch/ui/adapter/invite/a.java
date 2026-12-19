package com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.teamgame.IInviteCallback;
import com.yy.hiyo.game.base.teamgame.ITeamInviteAdapter;
import com.yy.hiyo.game.base.teamgame.InviteEntrance;
import com.yy.hiyo.game.base.teamgame.InviteEntranceItem;
import com.yy.hiyo.game.base.teamgame.InviteFriendData;
import com.yy.hiyo.game.base.teamgame.InviteFriendItem;
import com.yy.hiyo.game.base.teamgame.InviteItem;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends RecyclerView.Adapter<c> implements ITeamInviteAdapter {
    private final List<InviteItem> i;
    private IInviteCallback j;
    private boolean k;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.a$a, reason: collision with other inner class name */
    private static final class C0953a extends c<InviteEntranceItem> {

        /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.a$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0954a implements View.OnClickListener {
            final /* synthetic */ IInviteCallback a;
            final /* synthetic */ C0953a b;

            ViewOnClickListenerC0954a(C0953a r1, IInviteCallback r2) {
                this.b = r1;
                this.a = r2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public void onClick(View r3) {
                Data r4 = this.b.b;
                if (r4 != 0) goto L5;
                return;
            L5:
                if (((InviteEntranceItem) r4).data == 0) goto L14;
                IInviteCallback r0 = this.a;
                if (r0 != null) goto L9;
                return;
            L9:
                if (((InviteEntrance) ((InviteEntranceItem) r4).data).platForm != 0) goto L11;
                r0.onHagoClick();
                return;
            L11:
                r0.onSharePlatformClick(((InviteEntrance) ((InviteEntranceItem) r4).data).platForm);
                return;
            }
        }

        C0953a(IInviteCallback r3, View r4) {
            super(r3, r4);
            this.c = (CircleImageView) r4.findViewById(R.id.iv_avatar);
            this.d = (YYView) r4.findViewById(R.id.iv_status);
            this.f = (YYTextView) r4.findViewById(R.id.tv_name);
            YYTextView r0 = (YYTextView) r4.findViewById(R.id.tv_invite);
            this.g = r0;
            r0.setEnabled(false);
            r4.setOnClickListener(new ViewOnClickListenerC0954a(this, r3));
            FontUtils.d(this.g, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.a.c
        /* bridge */ /* synthetic */ void s(int r1, InviteItem r2, IInviteCallback r3) {
            t(r1, (InviteEntranceItem) r2, r3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void t(int r1, InviteEntranceItem r2, IInviteCallback r3) {
            this.b = r2;
            this.h = r3;
            this.d.setVisibility(8);
            Data r4 = this.b;
            if (r4 == 0) goto L11;
            InviteEntrance r5 = (InviteEntrance) ((InviteEntranceItem) r4).data;
            if (r5 == null) goto L12;
            this.c.setImageDrawable(x0.e(r5.drawableRes));
            this.f.setText(r5.name);
            if (TextUtils.isEmpty(r5.desc) == false) goto L9;
            this.g.setVisibility(4);
            return;
        L9:
            this.g.setVisibility(0);
            this.g.setText(r5.desc);
            return;
        L12:
            return;
        }
    }

    public static final class b extends c<InviteFriendItem> {
        private boolean i;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.a$b$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0955a implements View.OnClickListener {
            final /* synthetic */ IInviteCallback a;
            final /* synthetic */ b b;

            ViewOnClickListenerC0955a(b r1, IInviteCallback r2) {
                this.b = r1;
                this.a = r2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public void onClick(View r3) {
                Data r0 = this.b.b;
                if (r0 != 0) goto L5;
                return;
            L5:
                if (((InviteFriendItem) r0).data != 0) goto L7;
                return;
            L7:
                if (((InviteFriendData) ((InviteFriendItem) r0).data).mFriends != null) goto L10;
                return;
            L10:
                if (((InviteFriendData) ((InviteFriendItem) r0).data).mFriends.l() == true) goto L19;
                if (((InviteFriendData) ((InviteFriendItem) this.b.b).data).mFriends.k() == true) goto L19;
                Data r1 = this.b.b;
                if (((InviteFriendData) ((InviteFriendItem) r1).data).inviteState != 0) goto L19;
                IInviteCallback r4 = this.a;
                if (r4 == null) goto L27;
                r4.onInviteClick((InviteFriendData) ((InviteFriendItem) r1).data);
                return;
            L27:
                return;
            L19:
                if (((InviteFriendData) ((InviteFriendItem) this.b.b).data).mFriends.l() == false) goto L23;
                Context r5 = r3.getContext();
                int r2 = R.string.short_tips_in_team_can_not_invite;
            L21:
                ToastUtils.q(r5, x0.k(r2), 0);
                return;
            L23:
                if (((InviteFriendData) ((InviteFriendItem) this.b.b).data).mFriends.k() == false) goto L30;
                r5 = r3.getContext();
                r2 = R.string.short_tips_in_game_can_not_invite;
                goto L21
            }
        }

        public b(IInviteCallback r1, View r2, boolean r3) {
            super(r1, r2);
            this.i = r3;
            this.c = (CircleImageView) r2.findViewById(R.id.iv_avatar);
            this.d = (YYView) r2.findViewById(R.id.iv_status);
            this.f = (YYTextView) r2.findViewById(R.id.tv_name);
            this.g = (YYTextView) r2.findViewById(R.id.tv_invite);
            r2.setOnClickListener(new ViewOnClickListenerC0955a(this, r1));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @KvoMethodAnnotation(name = "inviteState", sourceClass = InviteFriendData.class, thread = 1)
        public void onInviteChange(com.yy.base.event.kvo.b r3) {
            this.g.setVisibility(0);
            if (((InviteFriendData) ((InviteFriendItem) this.b).data).inviteState != 0) goto L5;
            boolean r4 = true;
        L6:
            this.g.setVisibility(0);
            if (this.i == false) goto L12;
            YYTextView r0 = this.g;
            if (r4 == true) goto L13;
            int r1 = -6710887;
        L14:
            r0.setTextColor(r1);
            YYTextView r2 = this.g;
            if (r4 == false) goto L17;
            Drawable r5 = x0.e(R.drawable.shape_invite_text_enable);
        L18:
            r2.setBackgroundDrawable(r5);
            YYTextView r6 = this.g;
            if (r4 == false) goto L21;
            int r7 = R.string.invite;
        L22:
            r6.setText(x0.k(r7));
            return;
        L21:
            r7 = R.string.invited;
            goto L22
        L17:
            r5 = null;
        L13:
            r1 = x0.b(R.color.invite_text_color);
            goto L14
        L12:
            r0 = this.g;
            goto L13
        L5:
            r4 = false;
            goto L6
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.a.c
        /* bridge */ /* synthetic */ void s(int r1, InviteItem r2, IInviteCallback r3) {
            t(r1, (InviteFriendItem) r2, r3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void t(int r2, InviteFriendItem r3, IInviteCallback r4) {
            this.b = r3;
            this.h = r4;
            if (r3 == null) goto L19;
            com.yy.appbase.kvo.a r5 = ((InviteFriendData) r3.data).mFriends;
            if (r5 == null) goto L17;
            g.K(this.c, r5.b() + x1.s(75), com.yy.appbase.ui.utils.b.a(r5.f()));
            this.f.setText(r5.c());
            Drawable r6 = null;
            if (r5.k() == false) goto L11;
            int r7 = R.drawable.shape_in_game_no_border;
        L9:
            r6 = x0.e(r7);
        L16:
            this.d.setBackgroundDrawable(r6);
            goto L17
        L11:
            if (r5.l() == false) goto L14;
            r7 = R.drawable.shape_in_team_no_border;
            goto L9
        L14:
            if (r5.m() == false) goto L16;
            r7 = R.drawable.shape_online_no_border;
        L17:
            com.yy.base.event.kvo.a.h((e) ((InviteFriendItem) this.b).data, this, "onInviteChange");
            com.yy.base.event.kvo.a.a((e) ((InviteFriendItem) this.b).data, this, "onInviteChange");
            return;
        }
    }

    public static abstract class c<Data extends InviteItem> extends RecyclerView.a0 {
        protected Data b;
        protected CircleImageView c;
        protected YYView d;
        protected YYTextView f;
        protected YYTextView g;
        protected IInviteCallback h;

        public c(IInviteCallback r1, View r2) {
            super(r2);
            this.h = r1;
        }

        abstract void s(int r1, Data r2, IInviteCallback r3);
    }

    public a() {
        this.i = new ArrayList();
        this.k = false;
    }

    public a(boolean r2) {
        this.i = new ArrayList();
        this.k = r2;
    }

    @Override // com.yy.hiyo.game.base.teamgame.ITeamInviteAdapter
    public RecyclerView.Adapter getAdapter() {
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        if (r2 < this.i.size()) goto L7;
        return -1;
    L7:
        return this.i.get(r2).type().intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        r((c) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NonNull c r3, int r4) {
        if (r4 >= this.i.size()) goto L6;
        r3.s(r4, this.i.get(r4), this.j);
        return;
    }

    @NonNull
    public c s(@NonNull ViewGroup r5, int r6) {
        int r1 = R.layout.item_user_invite_land;
        if (r6 != 0) goto L11;
        if (this.k == true) goto L9;
        r1 = R.layout.item_user_invite;
    L9:
        return new b(this.j, LayoutInflater.from(r5.getContext()).inflate(r1, r5, false), this.k);
    L11:
        if (r6 == 1) goto L13;
        return null;
    L13:
        if (this.k == true) goto L17;
        r1 = R.layout.item_user_invite;
    L17:
        return new C0953a(this.j, LayoutInflater.from(r5.getContext()).inflate(r1, r5, false));
    }

    @Override // com.yy.hiyo.game.base.teamgame.ITeamInviteAdapter
    public void setCallback(IInviteCallback r1) {
        this.j = r1;
    }

    @Override // com.yy.hiyo.game.base.teamgame.ITeamInviteAdapter
    public void setDatas(List<InviteItem> r2) {
        this.i.clear();
        if (r2 == null) goto L5;
        this.i.addAll(r2);
    L5:
        notifyDataSetChanged();
    }
}
