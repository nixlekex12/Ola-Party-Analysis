package com.yy.hiyo.bbs.bussiness.family;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.EntranceView;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.t1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.bussiness.post.channelpost.ui.ChannelPostListPage;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelTag;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.webservice.WebEnvSettings;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.mgr.FamilyTheme;
import net.ihago.channel.srv.mgr.FamilyThemeInfo;
import net.ihago.channel.srv.mgr.MemberWithStatus;
import net.ihago.money.api.family.GetFamilyProfileRes;

/* JADX INFO: loaded from: classes6.dex */
public class s extends YYRelativeLayout {
    private TextView a;
    private TextView b;
    private TextView c;
    private TextView d;
    private View f;
    private RecycleImageView g;
    private RecycleImageView h;
    private RecycleImageView i;
    private SlidingTabLayout j;
    private ViewPager k;
    private PagerAdapter l;
    private ChannelPostListPage m;
    private v n;
    private RecyclerView o;
    private me.drakeet.multitype.f p;
    private TextView q;
    private View r;
    private View s;
    private View t;
    private EntranceView u;
    private View v;
    private com.yy.hiyo.mvp.base.h w;
    private View x;
    private TextView y;

    class a extends PagerAdapter {
        final /* synthetic */ s h;

        a(s r1) {
            this.h = r1;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup r1, int r2, @NonNull Object r3) {
            r1.removeView((View) r3);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object r1) {
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int r2) {
            if (r2 != 0) goto L4;
            Context r3 = this.h.getContext();
            int r0 = R.string.my_family_dynamic;
        L6:
            return r3.getString(r0);
        L4:
            r3 = this.h.getContext();
            r0 = R.string.home_drawer_page_family;
            goto L6
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup r6, int r7) {
            if (r7 != 0) goto L6;
            s.W(this.h, new ChannelPostListPage(s.X(this.h), com.yy.hiyo.bbs.bussiness.family.d.d, com.yy.hiyo.bbs.bussiness.family.d.f, Boolean.FALSE));
            s.V(this.h).show();
            s.V(this.h).i();
            r6.addView(s.V(this.h), -1, -1);
            return s.V(this.h);
        L6:
            if (r7 != 1) goto L17;
            ChannelDetailInfo r8 = com.yy.hiyo.bbs.bussiness.family.d.d;
            if (r8 != null) goto L10;
        L13:
            String r9 = "";
        L14:
            s.d0(this.h, new v(this.h.getContext(), r9));
            r6.addView(s.c0(this.h));
            return s.c0(this.h);
        L10:
            if (r8.baseInfo == null) goto L13;
            r9 = t1.a(t1.a(UriProvider.O(), "familyId", com.yy.hiyo.bbs.bussiness.family.d.d.baseInfo.gid), "hideHeader", "true");
            goto L14
        L17:
            throw new IllegalArgumentException();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NonNull View r1, @NonNull Object r2) {
            if (r1 != r2) goto L4;
            return true;
        L4:
            return false;
        }
    }

    class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ s a;

        b(s r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "my_family_pg_show");
            if (r4 != 0) goto L5;
            String r1 = "2";
        L6:
            com.yy.yylite.commonbase.hiido.i.O(r0.p("pg_type", r1));
            if (r4 == 0) goto L9;
        L11:
            EntranceView r5 = s.f0(this.a);
            int r2 = 8;
        L12:
            r5.setVisibility(r2);
            return;
        L9:
            if (com.yy.hiyo.bbs.bussiness.family.d.f <= 1) goto L11;
            r5 = s.f0(this.a);
            r2 = 0;
            goto L12
        L5:
            r1 = "1";
            goto L6
        }
    }

    class c extends BaseItemBinder<MemberWithStatus, com.yy.hiyo.bbs.bussiness.family.vh.b> {
        final /* synthetic */ s b;

        c(s r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(com.yy.hiyo.bbs.bussiness.family.vh.b r0, View r1) {
            r(r0, r1);
        }

        private static /* synthetic */ void r(com.yy.hiyo.bbs.bussiness.family.vh.b r4, View r5) {
            MemberWithStatus r6 = r4.getData();
            if (r6.party_status.inroom.booleanValue() == false) goto L5;
            Message r7 = Message.obtain();
            r7.what = com.yy.appbase.a.d.f;
            EnterParam r0 = EnterParam.obtain(r6.party_status.cid, 147);
            r0.entryInfo = new EntryInfo(FirstEntType.FAMILY, "-1", "-1");
            r7.obj = r0;
            com.yy.framework.core.v.r().v(r7);
        L7:
            if (r6.party_status.inroom.booleanValue() == false) goto L16;
            if ("radio_video".equals(r6.party_status.plugin) == false) goto L11;
        L14:
            String r8 = "2";
        L22:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "family_member_head_click").p(" head_state", r8).p("click_source ", "1"));
            return;
        L11:
            if ("multivideo".equals(r6.party_status.plugin) == true) goto L14;
            r8 = "1";
            goto L22
        L16:
            if (r6.party_status.ingame.booleanValue() == false) goto L19;
            r8 = "3";
            goto L22
        L19:
            if (r6.party_status.online.booleanValue() == false) goto L21;
            r8 = "4";
            goto L22
        L21:
            r8 = "0";
            goto L22
        L5:
            Message r9 = Message.obtain();
            r9.what = com.yy.framework.core.d.IM_ROOM_SHOW;
            Bundle r1 = new Bundle();
            r1.putLong("target_uid", r6.member.uid.longValue());
            r1.putInt("im_page_source", 17);
            r9.setData(r1);
            com.yy.framework.core.v.r().n(r9);
            goto L7
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        protected /* bridge */ /* synthetic */ void d(@NonNull RecyclerView.a0 r1, @NonNull Object r2) {
            s((com.yy.hiyo.bbs.bussiness.family.vh.b) r1, (MemberWithStatus) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        protected /* bridge */ /* synthetic */ void l(@NonNull BaseItemBinder.ViewHolder r1, @NonNull MemberWithStatus r2) {
            s((com.yy.hiyo.bbs.bussiness.family.vh.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return t(r1, r2);
        }

        protected void s(@NonNull com.yy.hiyo.bbs.bussiness.family.vh.b r1, @NonNull MemberWithStatus r2) {
            r1.x(r2);
        }

        @NonNull
        protected com.yy.hiyo.bbs.bussiness.family.vh.b t(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            View r5 = r3.inflate(R.layout.item_my_family_user_online, r4, false);
            final com.yy.hiyo.bbs.bussiness.family.vh.b r6 = new com.yy.hiyo.bbs.bussiness.family.vh.b(r5);
            r5.setOnClickListener(new t(r6));
            return r6;
        }
    }

    class d extends RecyclerView.l {
        final /* synthetic */ s a;

        d(s r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NonNull Rect r1, @NonNull View r2, @NonNull RecyclerView r3, @NonNull RecyclerView.x r4) {
            super.getItemOffsets(r1, r2, r3, r4);
            RecyclerView.a0 r5 = r3.findContainingViewHolder(r2);
            if (r5 == null) goto L13;
            int r6 = r5.getAdapterPosition();
            if (e0.i() == false) goto L8;
            if (r6 != 0) goto L10;
            r1.right = com.yy.appbase.f.a;
            r1.left = w0.d(4.0f);
            return;
        L10:
            int r7 = w0.d(4.0f);
        L11:
            r1.left = r7;
            r1.right = w0.d(4.0f);
            return;
        L8:
            if (r6 != 0) goto L10;
            r7 = com.yy.appbase.f.a;
            goto L11
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ s a;

        e(s r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            ((h0) ServiceManagerProxy.d().U(h0.class)).sw(UriProvider.W(), "");
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ s a;

        f(s r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            Message r3 = Message.obtain();
            r3.what = com.yy.appbase.a.d.t;
            com.yy.framework.core.v.r().v(r3);
        }
    }

    class g implements com.yy.appbase.callback.b<GetFamilyProfileRes> {
        final /* synthetic */ s a;

        g(s r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetFamilyProfileRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            com.yy.base.logger.m.d("MyFamilyPage", "fetchData error : " + r2 + ", msg: " + r3, new Object[0]);
            ToastUtils.l(com.yy.base.g.b, R.string.get_my_family_failed);
        }

        public void a(GetFamilyProfileRes r4, Object... r5) {
            s.g0(this.a).setText("ID:" + r4.family_info.info.cute_id);
            s.h0(this.a).setText(r4.family_info.info.name);
            s.i0(this.a).setText(r4.family_info.info.member_count + "");
            s.j0(this.a).setText(r4.family_info.info.member_limit + "");
            com.yy.base.imageloader.g.Q(s.k0(this.a), r4.family_info.info.avatar);
            com.yy.base.imageloader.g.Q(s.m0(this.a), r4.family_info.info.avatar);
            if (r4.family_labels.isEmpty() == false) goto L5;
            s.Y(this.a).setVisibility(8);
            return;
        L5:
            s.Y(this.a).setVisibility(0);
            com.yy.base.imageloader.g.Q(s.Y(this.a), r4.family_labels.get(0).label_pic);
        }
    }

    class h implements com.yy.appbase.callback.b<List<FamilyTheme>> {
        final /* synthetic */ ChannelInfo a;
        final /* synthetic */ s b;

        h(s r1, ChannelInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        private String a(int r3, int r4, List<FamilyTheme> r5) {
            Iterator<FamilyTheme> r6 = r5.iterator();
        L4:
            if (r6.hasNext() == false) goto L16;
            FamilyTheme r0 = r6.next();
            if (r0.first_type.type.intValue() != r3) goto L4;
            Iterator<FamilyThemeInfo> r7 = r0.second_types.iterator();
        L9:
            if (r7.hasNext() == false) goto L15;
            FamilyThemeInfo r8 = r7.next();
            if (r8.type.intValue() != r4) goto L9;
            return r8.name;
        L15:
            return r0.first_type.name;
        L16:
            com.yy.base.logger.m.d("MyFamilyPage", "findThemeName not found, firstType %d, secondType %d", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4)});
            return "";
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<FamilyTheme> r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            s.b0(this.b).setVisibility(8);
            s.Z(this.b).setVisibility(8);
        }

        public void b(List<FamilyTheme> r2, Object... r3) {
            ChannelInfo r4 = this.a;
            String r5 = a(r4.firstType, r4.secondType, r2);
            if (com.yy.base.utils.r.e(r5) == true) goto L5;
            s.Z(this.b).setVisibility(0);
            s.Z(this.b).setText(r5);
            s.b0(this.b).setVisibility(0);
            return;
        L5:
            s.b0(this.b).setVisibility(8);
            s.Z(this.b).setVisibility(8);
        }
    }

    public s(com.yy.hiyo.mvp.base.h r2, int r3) {
        super(r2.getContext());
        this.w = r2;
        p0(r3);
    }

    public static /* synthetic */ void S(View r0) {
        v0(r0);
    }

    public static /* synthetic */ void T(View r0) {
        t0(r0);
    }

    public static /* synthetic */ void U(ChannelInfo r0, int r1, View r2) {
        u0(r0, r1, r2);
    }

    static /* synthetic */ ChannelPostListPage V(s r0) {
        return r0.m;
    }

    static /* synthetic */ ChannelPostListPage W(s r0, ChannelPostListPage r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.mvp.base.h X(s r0) {
        return r0.w;
    }

    static /* synthetic */ RecycleImageView Y(s r0) {
        return r0.i;
    }

    static /* synthetic */ TextView Z(s r0) {
        return r0.y;
    }

    static /* synthetic */ View b0(s r0) {
        return r0.x;
    }

    static /* synthetic */ v c0(s r0) {
        return r0.n;
    }

    static /* synthetic */ v d0(s r0, v r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ EntranceView f0(s r0) {
        return r0.u;
    }

    static /* synthetic */ TextView g0(s r0) {
        return r0.d;
    }

    static /* synthetic */ TextView h0(s r0) {
        return r0.a;
    }

    static /* synthetic */ TextView i0(s r0) {
        return r0.b;
    }

    static /* synthetic */ TextView j0(s r0) {
        return r0.c;
    }

    static /* synthetic */ RecycleImageView k0(s r0) {
        return r0.g;
    }

    static /* synthetic */ RecycleImageView m0(s r0) {
        return r0.h;
    }

    private void n0() {
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).H0(com.yy.hiyo.bbs.bussiness.family.d.d.baseInfo.gid, new g(this));
    }

    private void o0() {
        ChannelInfo r0 = com.yy.hiyo.bbs.bussiness.family.d.d.baseInfo;
        com.yy.base.logger.m.l("MyFamilyPage", "fetchFamilyTheme firstType %d, secondType %d", new Object[]{Integer.valueOf(r0.firstType), Integer.valueOf(r0.secondType)});
        if (r0.firstType <= 0) goto L5;
    L8:
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tJ(new h(this, r0));
        return;
    L5:
        if (r0.secondType > 0) goto L8;
        this.x.setVisibility(8);
        this.y.setVisibility(8);
    }

    private void p0(int r4) {
        View.inflate(getContext(), R.layout.activity_my_family, this);
        this.k = (ViewPager) findViewById(R.id.amf_pager);
        this.h = (RecycleImageView) findViewById(R.id.amf_bg);
        this.g = (RecycleImageView) findViewById(R.id.amf_logo);
        this.a = (TextView) findViewById(R.id.amf_title);
        this.f = findViewById(R.id.amf_back);
        this.b = (TextView) findViewById(R.id.amf_member_count_1);
        this.c = (TextView) findViewById(R.id.amf_member_count_2);
        this.x = findViewById(R.id.theme_divider_1);
        this.y = (TextView) findViewById(R.id.amf_theme_name);
        this.d = (TextView) findViewById(R.id.amf_id);
        this.i = (RecycleImageView) findViewById(R.id.amf_type);
        this.j = (SlidingTabLayout) findViewById(R.id.amf_tab_indicator);
        this.o = (RecyclerView) findViewById(R.id.memberModuleContainer);
        this.s = findViewById(R.id.memberModuleTopBarArrow);
        this.r = findViewById(R.id.memberModuleTopBar);
        this.q = (TextView) findViewById(R.id.memberModuleTopBarTitle);
        this.t = findViewById(R.id.memberModuleDivider);
        this.u = (EntranceView) findViewById(R.id.viewEntrance);
        this.v = findViewById(R.id.toDistribute);
        TextView r5 = this.b;
        FontUtils.FontType r0 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r5, FontUtils.b(r0));
        FontUtils.d(this.c, FontUtils.b(r0));
        FontUtils.d(this.d, FontUtils.b(r0));
        FontUtils.d(this.y, FontUtils.b(r0));
        this.l = new a(this);
        this.k.setOverScrollMode(2);
        this.k.setClipChildren(false);
        this.k.setAdapter(this.l);
        this.j.setViewPager(this.k);
        this.l.notifyDataSetChanged();
        this.k.setCurrentItem(1);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "my_family_pg_show").p("pg_type", "2"));
        this.k.addOnPageChangeListener(new b(this));
        q0();
        n0();
        o0();
        me.drakeet.multitype.f r6 = new me.drakeet.multitype.f();
        this.p = r6;
        r6.w(MemberWithStatus.class, new c(this));
        this.o.setAdapter(this.p);
        this.o.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.o.addItemDecoration(new d(this));
        r0();
        this.v.setOnClickListener(new q());
    }

    private void q0() {
        findViewById(R.id.amf_rule).setOnClickListener(new e(this));
        this.f.setOnClickListener(new f(this));
    }

    private void r0() {
        final int r0 = com.yy.hiyo.bbs.bussiness.family.d.f;
        final ChannelInfo r1 = com.yy.hiyo.bbs.bussiness.family.d.d.baseInfo;
        if (r0 <= 1) goto L7;
        this.u.setOnClickListener(new p(r1, r0));
        if (this.k.getCurrentItem() != 0) goto L9;
        EntranceView r2 = this.u;
        int r3 = 0;
    L8:
        r2.setVisibility(r3);
    L9:
        this.u.Bc(true, 6);
        return;
    L7:
        this.u.setOnClickListener(null);
        r2 = this.u;
        r3 = 8;
        goto L8
    }

    private static /* synthetic */ void t0(View r2) {
        String r3 = UriProvider.Q();
        if (com.yy.base.env.a.b(r3) == false) goto L5;
        ((i0) ServiceManagerProxy.d().U(i0.class)).nO(r3);
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "family_more_homepage"));
        return;
    L5:
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3;
        r0.backBtnResId = R.drawable.nav_back_white;
        r0.usePageTitle = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        ((h0) ServiceManagerProxy.d().U(h0.class)).loadUrl(r0);
        goto L6
    }

    private static /* synthetic */ void u0(ChannelInfo r6, int r7, View r8) {
        if (r6 != null) goto L6;
        com.yy.base.logger.m.l("MyFamilyPage", "onPostPublic cinfo is null", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("MyFamilyPage", "onPostPublic success", new Object[0]);
        ChannelTag r1 = r6.tag;
        if (r1 == null) goto L9;
        ChannelTagItem r2 = r1.getFirstTag();
    L10:
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.v;
        r3.arg1 = 6;
        r3.arg2 = -1;
        Bundle r4 = new Bundle();
        r4.putString(RemoteMessageConst.Notification.CHANNEL_ID, r6.gid);
        r4.putInt("userRole", r7);
        r3.setData(r4);
        if (r2 != null) goto L13;
    L25:
        com.yy.base.logger.m.l("MyFamilyPage", "onPostPublic success channel null", new Object[0]);
        r3.obj = null;
    L26:
        com.yy.framework.core.v.r().v(r3);
        return;
    L13:
        if (com.yy.base.utils.r.e(r2.getName()) == true) goto L25;
        if (com.yy.base.utils.r.e(r2.getTagId()) == true) goto L25;
        TagBean.a r9 = TagBean.newBuilder();
        String r10 = "";
        if (r2.getName() != null) goto L19;
        String r11 = "";
    L20:
        TagBean.a r12 = r9.o0(r11);
        if (r2.getTagId() == null) goto L24;
        r10 = r2.getTagId();
    L24:
        r3.obj = r12.Y(r10).f(true).h();
        goto L26
    L19:
        r11 = r2.getName();
        goto L20
    L9:
        r2 = null;
        goto L10
    }

    private static /* synthetic */ void v0(View r2) {
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.d.v;
        r3.obj = new com.yy.hiyo.bbs.bussiness.family.e.a(com.yy.hiyo.bbs.bussiness.family.d.d.baseInfo.gid);
        com.yy.framework.core.v.r().v(r3);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "family_member_more_click"));
    }

    public void destroy() {
        v r0 = this.n;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void refresh() {
        if (this.k.getAdapter() == null) goto L5;
        this.l.notifyDataSetChanged();
    L5:
        r0();
    }

    public boolean w0() {
        v r0 = this.n;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.uc() == false) goto L7;
        return true;
    }

    public void x0(@Nullable List<MemberWithStatus> r11, int r12) {
        if (r11 != null) goto L5;
    L11:
        this.s.setVisibility(8);
        this.r.setVisibility(8);
        this.q.setVisibility(8);
        this.o.setVisibility(8);
        this.t.setVisibility(8);
        com.yy.yylite.commonbase.hiido.a r13 = com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "family_member_state_show").p("is_online", "2");
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r13);
    L13:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "family_member_state_show").p("is_online", "1"));
        return;
    L5:
        if (r11.isEmpty() == true) goto L11;
        this.s.setVisibility(0);
        this.r.setVisibility(0);
        this.q.setVisibility(0);
        this.o.setVisibility(0);
        this.t.setVisibility(0);
        this.q.setText(x0.l(R.string.title_family_in_room2, new Object[]{Integer.valueOf(r12)}));
        this.p.y(r11);
        this.p.notifyDataSetChanged();
        if (r12 < 10) goto L10;
        this.r.setOnClickListener(new r());
        this.s.setVisibility(0);
        r13 = com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "family_member_more_show");
        goto L12
    L10:
        this.r.setOnClickListener(null);
        this.s.setVisibility(8);
        goto L13
    }
}
