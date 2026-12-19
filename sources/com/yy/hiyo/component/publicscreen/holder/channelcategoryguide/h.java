package com.yy.hiyo.component.publicscreen.holder.channelcategoryguide;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.invite.InviteFriendKvoData;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends BaseVH<com.yy.appbase.invite.a> {

    @NotNull
    public static final a m = null;

    @NotNull
    private final Function1<InviteFriendKvoData, Unit> d;

    @NotNull
    private YYImageView f;

    @NotNull
    private YYTextView g;

    @NotNull
    private YYTextView h;

    @NotNull
    private View i;

    @NotNull
    private YYTextView j;

    @NotNull
    private final com.yy.base.event.kvo.helper.a k;

    @NotNull
    private InviteFriendKvoData l;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.holder.channelcategoryguide.h$a$a, reason: collision with other inner class name */
        public static final class C1788a extends BaseItemBinder<com.yy.appbase.invite.a, h> {
            final /* synthetic */ Function1<InviteFriendKvoData, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1788a(Function1<? super InviteFriendKvoData, Unit> r1) {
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
            protected h q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_channel_invite_firends, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new h(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.invite.a, h> a(@NotNull Function1<? super InviteFriendKvoData, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "onClick");
            return new C1788a(r2);
        }
    }

    static {
        m = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull View r3, @NotNull Function1<? super InviteFriendKvoData, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "onClick");
        super(r3, null, 2, null);
        this.d = r4;
        View r5 = r3.findViewById(R.id.ivIcon);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.ivIcon)");
        this.f = (YYImageView) r5;
        View r6 = r3.findViewById(R.id.tvName);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.tvName)");
        this.g = (YYTextView) r6;
        View r7 = r3.findViewById(R.id.tv_status);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.tv_status)");
        this.h = (YYTextView) r7;
        View r8 = r3.findViewById(R.id.ivMoreIcon);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.ivMoreIcon)");
        this.i = r8;
        View r9 = r3.findViewById(R.id.tvMore);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.tvMore)");
        this.j = (YYTextView) r9;
        this.k = new com.yy.base.event.kvo.helper.a(this);
        this.l = new InviteFriendKvoData();
        this.h.setOnClickListener(new g(this));
        k.Q(this.h);
    }

    private static final void A(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.invoke(r0.l);
    }

    private final void C(int r5) {
        if (this.h.getVisibility() != 4) goto L6;
        return;
    L6:
        if (r5 != 2) goto L8;
        YYTextView r6 = this.h;
        int r0 = R.string.btn_invite_friend_invited_capitalize;
    L14:
        r6.setText(r0);
        this.h.setBackgroundResource(R.drawable.shape_invite_friend_status_disable);
    L15:
        YYTextView r7 = this.h;
        int r1 = x0.b(R.color.white);
    L16:
        r7.setTextColor(r1);
        return;
    L8:
        if (r5 == 3) goto L12;
        if (r5 == 4) goto L11;
        this.h.setText(R.string.btn_invite_friend_invitable_capitalize);
        this.h.setBackgroundResource(R.drawable.shape_invite_friend_status_invitable);
        goto L15
    L11:
        r6 = this.h;
        r0 = R.string.btn_invite_friend_notified_capitalize;
        goto L14
    L12:
        this.h.setText(R.string.btn_invite_friend_notifyable_capitalize);
        this.h.setBackgroundResource(R.drawable.shape_fff9e5_24dp_round);
        r7 = this.h;
        r1 = Color.parseColor("#FFC102");
        goto L16
    }

    public static /* synthetic */ void w(h r0, View r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void x(h r0, View r1) {
        y(r0, r1);
    }

    private static final void y(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.invoke(r0.l);
    }

    private final void z(com.yy.appbase.invite.a r2) {
        if (Intrinsics.c("lastItem", r2.d) == false) goto L5;
        k.Y(this.i);
        k.Y(this.j);
        k.E(this.f);
        k.E(this.g);
        k.E(this.h);
        View r3 = this.itemView;
        View.OnClickListener r0 = new f(this);
    L6:
        r3.setOnClickListener(r0);
        return;
    L5:
        k.E(this.i);
        k.E(this.j);
        k.Y(this.f);
        k.Y(this.g);
        k.Y(this.h);
        r3 = this.itemView;
        r0 = null;
        goto L6
    }

    public void B(@NotNull com.yy.appbase.invite.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.l.setInviteFriendData(r4);
        z(r4);
        com.yy.appbase.kvo.a r0 = r4.a;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r0, "mFriend");
        this.k.d(this.l);
        com.yy.base.imageloader.g.Q(this.f, r0.b());
        this.g.setText(r0.c());
        C(r4.b);
        return;
    }

    @KvoMethodAnnotation(name = "inviteState", sourceClass = InviteFriendKvoData.class, thread = 1)
    public final void onInviteResult(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source()");
        C(((InviteFriendKvoData) r3).getInviteState());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        this.k.a();
        InviteFriendKvoData r0 = this.l;
        if (r0 == null) goto L6;
        this.k.d(r0);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.k.a();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((com.yy.appbase.invite.a) r1);
    }
}
