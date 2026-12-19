package com.yy.hiyo.channel.component.invite.friendV2;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.appbase.util.w;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.friend.behavior.g;
import com.yy.hiyo.channel.component.invite.friendV2.channel.ChannelItemHolder;
import com.yy.hiyo.mvp.base.h;
import com.yy.weight.viewpager.YYViewPager;
import java.util.Iterator;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends CoordinatorLayout implements com.yy.hiyo.channel.component.invite.base.a {
    static final /* synthetic */ l<Object>[] o = null;

    @NotNull
    private final h a;

    @NotNull
    private final j b;

    @NotNull
    private final g c;

    @NotNull
    private final com.yy.hiyo.channel.component.invite.friend.b d;

    @NotNull
    private final com.yy.hiyo.channel.component.invite.friend.data.j f;

    @NotNull
    private final InvitePanelFrom g;

    @NotNull
    private final com.yy.hiyo.channel.component.invite.friendV2.header.d h;

    @NotNull
    private final SlidingTabLayout i;

    @NotNull
    private final YYViewPager j;

    @NotNull
    private final com.yy.hiyo.channel.component.invite.friendV2.a k;

    @NotNull
    private final com.yy.base.event.kvo.helper.a l;

    @NotNull
    private final w m;

    @NotNull
    private final Handler n;

    public static final class a implements com.yy.hiyo.channel.component.invite.friendV2.header.d.a {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.invite.friendV2.header.d.a
        public void a(int r6) {
            e.b(this.a).a(r6);
            e.c(this.a).W(r6);
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "share_btn_click");
            String r2 = "1";
            if (r6 != 1) goto L5;
            String r7 = "2";
        L27:
            com.yy.yylite.commonbase.hiido.a r8 = r0.p("share_channel", r7);
            if (e.a(this.a).t3().N() == false) goto L31;
        L34:
            com.yy.yylite.commonbase.hiido.a r9 = r8.p("user_type", r2);
            String r1 = e.a(this.a).e();
            String r3 = "";
            if (r1 != null) goto L37;
            r1 = "";
        L37:
            com.yy.yylite.commonbase.hiido.a r10 = r9.p("roomid", r1);
            com.yy.hiyo.channel.base.service.plugin.a r4 = e.a(this.a).R2();
            if (r4 == null) goto L42;
            ChannelPluginData r5 = r4.yf();
            if (r5 == null) goto L42;
            String r11 = r5.getId();
        L43:
            if (r11 == null) goto L46;
            r3 = r11;
        L46:
            com.yy.yylite.commonbase.hiido.a r12 = r10.p("gid", r3);
            Intrinsics.checkNotNullExpressionValue(r12, "obtain()\n               ….curPluginData?.id ?: \"\")");
            com.yy.hiyo.channel.component.profile.profilecard.helper.c.a(r12);
            return;
        L42:
            r11 = null;
            goto L43
        L31:
            if (e.a(this.a).T2().W8() == false) goto L33;
            r2 = "2";
            goto L34
        L33:
            r2 = "3";
            goto L34
        L5:
            if (r6 != 2) goto L7;
            r7 = "3";
            goto L27
        L7:
            if (r6 != 3) goto L9;
            r7 = "4";
            goto L27
        L9:
            if (r6 != 5) goto L11;
            r7 = "1";
            goto L27
        L11:
            if (r6 != 7) goto L13;
            r7 = "6";
            goto L27
        L13:
            if (r6 != 10) goto L15;
            r7 = "5";
            goto L27
        L15:
            if (r6 != 18) goto L17;
            r7 = "11";
            goto L27
        L17:
            if (r6 == 19) goto L19;
            r7 = "-1";
            goto L27
        L19:
            r7 = "10";
            goto L27
        }

        @Override // com.yy.hiyo.channel.component.invite.friendV2.header.d.a
        public void p() {
            e.c(this.a).V();
        }
    }

    public static final class b extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            com.yy.hiyo.channel.component.invite.friendV2.b r0 = e.d(this.a);
            if (r0 == null) goto L6;
            r0.bs(new CurrentHolderPosition(r4, CurrentHolderPosition.From.USER));
            return;
        }
    }

    public static final class c implements com.yy.weight.tablayout.e {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.e
        public void H7(int r1) {
        }

        @Override // com.yy.weight.tablayout.e
        public /* synthetic */ boolean M0(int r1) {
            return com.yy.weight.tablayout.d.a(this, r1);
        }

        @Override // com.yy.weight.tablayout.e
        public void o4(int r6) {
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_share_tab_click");
            String r1 = e.a(this.a).e();
            String r2 = "";
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            com.yy.yylite.commonbase.hiido.a r3 = r0.p("room_id", r1);
            com.yy.hiyo.channel.base.service.plugin.a r4 = e.a(this.a).R2();
            com.yy.hiyo.channel.component.invite.friendV2.c r5 = null;
            if (r4 == null) goto L10;
            ChannelPluginData r7 = r4.yf();
            if (r7 == null) goto L10;
            String r8 = r7.getId();
        L11:
            if (r8 != null) goto L13;
            r8 = "";
        L13:
            com.yy.yylite.commonbase.hiido.a r9 = r3.p("gid", r8);
            com.yy.hiyo.channel.component.invite.friendV2.b r10 = e.d(this.a);
            if (r10 == null) goto L21;
            FriendPageData r11 = r10.getData();
            if (r11 == null) goto L21;
            com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.component.invite.friendV2.c> r12 = r11.getHolderList();
            if (r12 == null) goto L21;
            r5 = (com.yy.hiyo.channel.component.invite.friendV2.c) r.k0(r12, r6);
        L21:
            if ((r5 instanceof com.yy.hiyo.channel.component.invite.friendV2.recent.c) == false) goto L24;
            r2 = "Recent";
        L29:
            com.yy.yylite.commonbase.hiido.a r13 = r9.p("channel_share_but_source", r2);
            Intrinsics.checkNotNullExpressionValue(r13, "obtain()\n               …                        )");
            com.yy.hiyo.channel.component.profile.profilecard.helper.c.a(r13);
            return;
        L24:
            if ((r5 instanceof com.yy.hiyo.channel.component.invite.friendV2.friend.d) == false) goto L27;
            r2 = "Friends";
            goto L29
        L27:
            if ((r5 instanceof ChannelItemHolder) == false) goto L29;
            r2 = "Channel";
        L10:
            r8 = null;
            goto L11
        }
    }

    public static final class d implements com.yy.appbase.common.e<Boolean> {
        final /* synthetic */ e a;

        d(e r1) {
            this.a = r1;
        }

        public void a(@Nullable Boolean r3) {
            if (r3 == null) goto L4;
            boolean r4 = r3.booleanValue();
        L5:
            if (r4 == false) goto L8;
            com.yy.hiyo.channel.component.invite.friendV2.header.d r5 = e.e(this.a);
            com.yy.hiyo.channel.base.bean.invite.c r0 = e.b(this.a).c();
            r0.d(true);
            r5.k(r0);
            return;
        L8:
            return;
        L4:
            r4 = false;
            goto L5
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(Boolean r1) {
            a(r1);
        }
    }

    static {
        o = new l[]{z.i(new PropertyReference1Impl(e.class, "friendPageService", "getFriendPageService()Lcom/yy/hiyo/channel/component/invite/friendV2/ISharePageService;", 0))};
    }

    @JvmOverloads
    public e(@NotNull h r2, @NotNull j r3, @NotNull g r4, @NotNull com.yy.hiyo.channel.component.invite.friend.b r5, @NotNull com.yy.hiyo.channel.component.invite.friend.data.j r6, @NotNull InvitePanelFrom r7) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r4, "friendInviteBehavior");
        Intrinsics.checkNotNullParameter(r5, "friendListCallback");
        Intrinsics.checkNotNullParameter(r6, "friendDataProvider");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.FROM);
        super(r2.getContext());
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
        this.g = r7;
        this.l = new com.yy.base.event.kvo.helper.a(this);
        this.m = new w(com.yy.hiyo.channel.component.invite.friendV2.b.class);
        this.n = new Handler(Looper.getMainLooper());
        View.inflate(getContext(), R.layout.dialog_invite_list_page_channel_v2, this);
        com.yy.hiyo.channel.component.invite.friendV2.header.d r8 = com.yy.hiyo.channel.component.invite.friendV2.header.d.g((YYLinearLayout) findViewById(R.id.share_to_friend_platform_container), new a(this), r3);
        Intrinsics.checkNotNullExpressionValue(r8, "inflate(\n               … }, channel\n            )");
        this.h = r8;
        View r9 = findViewById(R.id.share_to_friend_content);
        YYViewPager r10 = (YYViewPager) r9;
        com.yy.hiyo.channel.component.invite.friendV2.a r11 = new com.yy.hiyo.channel.component.invite.friendV2.a();
        this.k = r11;
        r10.setAdapter(r11);
        r10.addOnPageChangeListener(new b(this));
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById<YYViewPager…\n            })\n        }");
        this.j = r10;
        View r12 = findViewById(R.id.share_to_friend_sliding_tabbar);
        SlidingTabLayout r13 = (SlidingTabLayout) r12;
        r13.setOnTabSelectListener(new c(this));
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById<SlidingTabL…         })\n            }");
        this.i = r13;
    }

    public static final /* synthetic */ j a(e r0) {
        return r0.b;
    }

    public static final /* synthetic */ g b(e r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.b c(e r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.invite.friendV2.b d(e r0) {
        return r0.getFriendPageService();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.invite.friendV2.header.d e(e r0) {
        return r0.h;
    }

    private final void f() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "share_pg_show");
        if (this.b.t3().N() == false) goto L6;
        String r1 = "1";
    L9:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("user_type", r1);
        String r3 = this.b.e();
        String r4 = "";
        if (r3 != null) goto L12;
        r3 = "";
    L12:
        com.yy.yylite.commonbase.hiido.a r5 = r2.p("roomid", r3);
        com.yy.hiyo.channel.base.service.plugin.a r6 = this.b.R2();
        if (r6 == null) goto L17;
        ChannelPluginData r7 = r6.yf();
        if (r7 == null) goto L17;
        String r8 = r7.getId();
    L18:
        if (r8 == null) goto L21;
        r4 = r8;
    L21:
        com.yy.yylite.commonbase.hiido.a r9 = r5.p("gid", r4);
        Intrinsics.checkNotNullExpressionValue(r9, "obtain()\n            .ev….curPluginData?.id ?: \"\")");
        com.yy.hiyo.channel.component.profile.profilecard.helper.c.a(r9);
        return;
    L17:
        r8 = null;
        goto L18
    L6:
        if (this.b.T2().W8() == false) goto L8;
        r1 = "2";
        goto L9
    L8:
        r1 = "3";
        goto L9
    }

    private final com.yy.hiyo.channel.component.invite.friendV2.b getFriendPageService() {
        return (com.yy.hiyo.channel.component.invite.friendV2.b) this.m.a(this, o[0]);
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public /* bridge */ /* synthetic */ View getPage() {
        return getPage();
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    @NotNull
    public e getPage() {
        return this;
    }

    @KvoMethodAnnotation(name = "holder", sourceClass = FriendPageData.class)
    public final void itemHolderUpdated(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 == null) goto L6;
        com.yy.hiyo.channel.component.invite.friendV2.a r0 = this.k;
        r0.d(r3);
        r0.notifyDataSetChanged();
        this.i.setViewPager(this.j);
        return;
    }

    @KvoMethodAnnotation(name = "currentHolderPosition", sourceClass = FriendPageData.class)
    @Nullable
    public final CurrentHolderPosition moveTabToPosition(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        CurrentHolderPosition r5 = (CurrentHolderPosition) r4.o();
        if (r5 != null) goto L5;
        return null;
    L5:
        if (this.j.getCurrentItem() == r5.b()) goto L9;
        this.j.setCurrentItem(r5.b(), true);
        return r5;
    L9:
        return r5;
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public void onHide() {
        this.l.a();
        Iterator<com.yy.hiyo.channel.component.invite.friendV2.c> r0 = this.k.b().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.hiyo.channel.component.invite.friendV2.c r1 = r0.next();
        if (Intrinsics.c(this.k.c().get(r1), Boolean.TRUE) == false) goto L4;
        r1.onDetached();
        goto L4
    L8:
        com.yy.hiyo.channel.component.invite.friendV2.b r2 = getFriendPageService();
        if (r2 == null) goto L11;
        r2.Oa();
    L11:
        com.yy.hiyo.channel.component.invite.friendV2.channel.d r3 = (com.yy.hiyo.channel.component.invite.friendV2.channel.d) ServiceManagerProxy.getService(com.yy.hiyo.channel.component.invite.friendV2.channel.d.class);
        if (r3 == null) goto L14;
        r3.S9();
    L14:
        com.yy.hiyo.channel.component.invite.friendV2.recent.a r4 = (com.yy.hiyo.channel.component.invite.friendV2.recent.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.component.invite.friendV2.recent.a.class);
        if (r4 == null) goto L23;
        r4.Xq();
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.base.a
    public void onShow() {
        com.yy.hiyo.channel.base.bean.invite.c r0 = this.c.c();
        Intrinsics.checkNotNullExpressionValue(r0, "friendInviteBehavior.platformShareData");
        r0.d(false);
        this.h.k(r0);
        this.c.e(new d(this));
        com.yy.hiyo.channel.component.invite.friendV2.b r1 = getFriendPageService();
        if (r1 == null) goto L5;
        r1.D7(this.a.getContext(), this.b, this.c, this.d, this.f, this.g);
        this.l.d(r1.getData());
    L5:
        f();
    }
}
