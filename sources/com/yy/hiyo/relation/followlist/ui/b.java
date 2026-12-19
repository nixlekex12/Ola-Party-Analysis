package com.yy.hiyo.relation.followlist.ui;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.user.UserBBSMedalInfo;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.widget.LoopMicLabelView;
import com.yy.hiyo.channel.widget.RoomFollowView;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import net.ihago.medal.srv.mgr.MedalInfo;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class b extends BaseItemBinder.ViewHolder<com.yy.hiyo.relation.base.fans.b> implements View.OnClickListener {
    private CircleImageView b;
    private YYTextView c;
    private YYTextView d;
    private YYTextView f;
    private FollowView g;
    private RecycleImageView h;
    private YYRelativeLayout i;
    private e j;
    private LoopMicLabelView k;
    private RoomFollowView l;
    private com.yy.base.event.kvo.helper.a m;
    private UserBBSMedalInfo n;

    class a implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r2) {
            if (b.s(this.a) == null) goto L6;
            b.s(this.a).a(this.a.getData());
            return true;
        L6:
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.relation.followlist.ui.b$b, reason: collision with other inner class name */
    class ViewOnClickListenerC2305b implements View.OnClickListener {
        final /* synthetic */ b a;

        ViewOnClickListenerC2305b(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            com.yy.appbase.user.d.a(b.t(this.a));
        }
    }

    class c implements t {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NonNull List<UserInfoKS> r3) {
            if (r3.size() <= 0) goto L6;
            g.R(b.u(this.a), r3.get(0).avatar + x1.s(75), R.drawable.icon_default_photo);
            return;
        }
    }

    class d extends BaseItemBinder<com.yy.hiyo.relation.base.fans.b, b> {
        final /* synthetic */ e b;

        d(e r1) {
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
        protected b q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            b r5 = new b(r3.inflate(R.layout.follow_list_item_channel, r4, false));
            r5.y(this.b);
            return r5;
        }
    }

    public interface e {
        void a(com.yy.hiyo.relation.base.fans.b r1);

        void b(com.yy.hiyo.relation.base.fans.b r1);
    }

    public b(View r2) {
        super(r2);
        this.m = new com.yy.base.event.kvo.helper.a(this);
        this.i = (YYRelativeLayout) r2.findViewById(R.id.rl_info);
        this.b = (CircleImageView) r2.findViewById(R.id.avatar);
        this.c = (YYTextView) r2.findViewById(R.id.nick_name);
        this.d = (YYTextView) r2.findViewById(R.id.tv_user_age);
        this.f = (YYTextView) r2.findViewById(R.id.tv_user_address);
        this.g = (FollowView) r2.findViewById(R.id.follow_view);
        this.h = (RecycleImageView) r2.findViewById(R.id.flic_bbs_logo);
        this.k = (LoopMicLabelView) r2.findViewById(R.id.lmlv_carouselType);
        this.l = (RoomFollowView) r2.findViewById(R.id.rfv_btn_follow);
        this.i.setOnClickListener(this);
        this.g.Cc();
        this.g.setClickInterceptor(new a(this));
        this.h.setOnClickListener(new ViewOnClickListenerC2305b(this));
    }

    static /* synthetic */ e s(b r0) {
        return r0.j;
    }

    static /* synthetic */ RecycleImageView t(b r0) {
        return r0.h;
    }

    static /* synthetic */ CircleImageView u(b r0) {
        return r0.b;
    }

    private void v(com.yy.appbase.recommend.bean.d r4) {
        this.l.z3();
        this.l.t3(r4.getId(), true, null);
    }

    public static BaseItemBinder w(e r1) {
        return new d(r1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.rl_info) goto L8;
        e r3 = this.j;
        if (r3 == null) goto L9;
        r3.b(getData());
        return;
    L9:
        return;
    }

    @KvoMethodAnnotation(name = "medalInfoList", sourceClass = UserBBSMedalInfo.class, thread = 1)
    public void onUserBBSMedal(com.yy.base.event.kvo.b r3) {
        List r4 = (List) r3.o();
        if (r4 != null) goto L5;
    L8:
        this.h.setVisibility(8);
        return;
    L5:
        if (r4.isEmpty() == true) goto L8;
        this.h.setVisibility(0);
        g.Q(this.h, ((MedalInfo) r4.get(0)).url);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        UserBBSMedalInfo r0 = this.n;
        if (r0 == null) goto L6;
        this.m.d(r0);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.m.a();
        this.n = null;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.relation.base.fans.b r1) {
        x(r1);
    }

    public void x(com.yy.hiyo.relation.base.fans.b r9) {
        super.setData(r9);
        if (r9 != null) goto L5;
        return;
    L5:
        UserInfoKS r0 = r9.c();
        if (r0 == null) goto L25;
        this.d.setVisibility(0);
        this.g.setVisibility(0);
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        g.S(this.b, r0.avatar + x1.s(75), 0, com.yy.appbase.ui.utils.b.a(r0.sex));
        this.c.setText(r0.nick);
        YYTextView r10 = this.d;
        int r1 = r0.sex;
        ESexType r4 = ESexType.ESTFemale;
        if (r1 != r4.getValue()) goto L10;
        int r2 = R.drawable.icon_female;
    L11:
        com.yy.weight.e.a(r10, r2, 0, 0, 0);
        YYTextView r11 = this.d;
        if (r0.sex != r4.getValue()) goto L14;
        int r3 = R.drawable.bg_profile_sex_female;
    L15:
        r11.setBackgroundResource(r3);
        this.d.setText(p1.p("%d", new Object[]{Integer.valueOf(m.e(r0.birthday))}));
        if (r0.hideLocation != 1) goto L18;
        this.f.setVisibility(8);
    L23:
        this.n = UserBBSMedalInfo.info(r0.uid);
        this.g.lc(r0.uid, com.yy.hiyo.relation.base.follow.c.a.b("4"));
        this.m.d(this.n);
        return;
    L18:
        this.f.setVisibility(0);
        if (TextUtils.isEmpty(r0.lastLoginLocation) == true) goto L21;
        YYTextView r12 = this.f;
        String r5 = r0.lastLoginLocation;
    L22:
        r12.setText(r5);
        goto L23
    L21:
        r12 = this.f;
        r5 = x0.k(R.string.profile_no_location);
        goto L22
    L14:
        r3 = R.drawable.bg_profile_sex_male;
        goto L15
    L10:
        r2 = R.drawable.icon_male;
        goto L11
    L25:
        if (r9.a() == null) goto L35;
        this.d.setVisibility(8);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        this.k.setVisibility(0);
        this.l.setVisibility(0);
        com.yy.appbase.recommend.bean.d r13 = r9.a();
        this.c.setText(r13.getName());
        if (TextUtils.isEmpty(r13.getChannelAvatar()) == true) goto L30;
        g.R(this.b, r13.getChannelAvatar() + x1.s(75), R.drawable.icon_default_photo);
    L32:
        this.k.setCarouselFlag(r13.getCarouselType());
        v(r13);
        return;
    L30:
        if (r13.getOwnerUid() <= 0) goto L32;
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r13.getOwnerUid(), new c(this));
        goto L32
    }

    public void y(e r1) {
        this.j = r1;
    }
}
