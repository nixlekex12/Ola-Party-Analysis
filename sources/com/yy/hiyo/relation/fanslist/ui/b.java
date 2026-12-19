package com.yy.hiyo.relation.fanslist.ui;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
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
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.e;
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
    private d j;
    private com.yy.base.event.kvo.helper.a k;
    private UserBBSMedalInfo l;

    class a implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r2) {
            if (b.s(this.a) == null) goto L7;
            b.s(this.a).a(this.a.getData());
            return true;
        L7:
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.relation.fanslist.ui.b$b, reason: collision with other inner class name */
    class ViewOnClickListenerC2280b implements View.OnClickListener {
        final /* synthetic */ b a;

        ViewOnClickListenerC2280b(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            com.yy.appbase.user.d.a(b.t(this.a));
        }
    }

    class c extends BaseItemBinder<com.yy.hiyo.relation.base.fans.b, b> {
        final /* synthetic */ d b;

        c(d r1) {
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
            r5.w(this.b);
            return r5;
        }
    }

    public interface d {
        void a(com.yy.hiyo.relation.base.fans.b r1);

        void b(com.yy.hiyo.relation.base.fans.b r1);
    }

    public b(View r2) {
        super(r2);
        this.k = new com.yy.base.event.kvo.helper.a(this);
        this.b = (CircleImageView) r2.findViewById(R.id.avatar);
        this.c = (YYTextView) r2.findViewById(R.id.nick_name);
        this.d = (YYTextView) r2.findViewById(R.id.tv_user_age);
        this.f = (YYTextView) r2.findViewById(R.id.tv_user_address);
        this.g = (FollowView) r2.findViewById(R.id.follow_view);
        this.i = (YYRelativeLayout) r2.findViewById(R.id.rl_info);
        this.h = (RecycleImageView) r2.findViewById(R.id.flic_bbs_logo);
        this.g.Cc();
        this.g.setClickInterceptor(new a(this));
        this.i.setOnClickListener(this);
        this.h.setOnClickListener(new ViewOnClickListenerC2280b(this));
    }

    static /* synthetic */ d s(b r0) {
        return r0.j;
    }

    static /* synthetic */ RecycleImageView t(b r0) {
        return r0.h;
    }

    public static BaseItemBinder u(d r1) {
        return new c(r1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.rl_info) goto L8;
        d r3 = this.j;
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
        UserBBSMedalInfo r0 = this.l;
        if (r0 == null) goto L6;
        this.k.d(r0);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.k.a();
        this.l = null;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.relation.base.fans.b r1) {
        v(r1);
    }

    public void v(com.yy.hiyo.relation.base.fans.b r7) {
        super.setData(r7);
        if (r7 != null) goto L5;
        return;
    L5:
        UserInfoKS r8 = r7.c();
        if (r8 == null) goto L25;
        g.S(this.b, r8.avatar + x1.s(75), 0, com.yy.appbase.ui.utils.b.a(r8.sex));
        this.c.setText(r8.nick);
        YYTextView r0 = this.d;
        int r1 = r8.sex;
        ESexType r2 = ESexType.ESTFemale;
        if (r1 != r2.getValue()) goto L10;
        int r3 = R.drawable.icon_female;
    L11:
        e.a(r0, r3, 0, 0, 0);
        YYTextView r4 = this.d;
        if (r8.sex != r2.getValue()) goto L14;
        int r5 = R.drawable.bg_profile_sex_female;
    L15:
        r4.setBackgroundResource(r5);
        this.d.setText(p1.p("%d", new Object[]{Integer.valueOf(m.e(r8.birthday))}));
        long r6 = r8.hideLocation;
        YYTextView r9 = this.f;
        if (r6 != 1) goto L18;
        r9.setVisibility(8);
    L23:
        UserBBSMedalInfo r10 = UserBBSMedalInfo.info(r8.uid);
        this.l = r10;
        this.k.d(r10);
        this.g.jc(r8.uid);
        return;
    L18:
        r9.setVisibility(0);
        if (TextUtils.isEmpty(r8.lastLoginLocation) == true) goto L21;
        YYTextView r11 = this.f;
        String r12 = r8.lastLoginLocation;
    L22:
        r11.setText(r12);
        goto L23
    L21:
        r11 = this.f;
        r12 = x0.k(R.string.profile_no_location);
        goto L22
    L14:
        r5 = R.drawable.bg_profile_sex_male;
        goto L15
    L10:
        r3 = R.drawable.icon_male;
        goto L11
    }

    public void w(d r1) {
        this.j = r1;
    }
}
