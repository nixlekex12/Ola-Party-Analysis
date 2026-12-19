package com.yy.hiyo.gamelist.home.adapter.item.withfriends;

import android.view.View;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.duowan.hiyo.soloshow.base.e;
import com.duowan.hiyo.soloshow.base.g;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.gamelist.databinding.u;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c extends com.yy.hiyo.gamelist.home.adapter.item.b<ThreeDFriendData> {

    @NotNull
    private final u f;

    public c(@NotNull u r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.f = r2;
        r2.b().setOnClickListener(new a(this));
    }

    public static /* synthetic */ void I(c r0, long r1) {
        L(r0, r1);
    }

    public static /* synthetic */ void J(c r0, View r1) {
        K(r0, r1);
    }

    private static final void K(final c r11, View r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        String r0 = r11.w().getUserInfo().cid;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L10:
        if (r2 == false) goto L12;
        e r3 = (e) ServiceManagerProxy.getService(e.class);
        SoloShowType r5 = SoloShowType.OpenFashionShow;
        Long r6 = r11.w().getUserInfo().users.uid;
        Intrinsics.checkNotNullExpressionValue(r6, "itemData.userInfo.users.uid");
        g r4 = new g(r5, r6.longValue(), "ThreeDFriendsHolder");
        r4.s(SoloShowEntrance.GameTab);
        r3.Rm(r4);
    L13:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "play_with_friends_click").p("game_id", r11.w().getUserInfo().gid).p("room_id", r11.w().getUserInfo().cid);
        String r8 = r11.w().getUserInfo().cid;
        Intrinsics.checkNotNullExpressionValue(r8, "itemData.userInfo.cid");
        if (r8.length() <= 0) goto L16;
        r1 = true;
    L16:
        if (r1 == false) goto L18;
        String r9 = "1";
    L19:
        i.O(r7.p("user_state", r9));
        e r13 = (e) ServiceManagerProxy.getService(e.class);
        Long r10 = r11.w().getUserInfo().users.uid;
        Intrinsics.checkNotNullExpressionValue(r10, "itemData.userInfo.users.uid");
        r13.UN(r10.longValue(), new b(r11));
        return;
    L18:
        r9 = "2";
        goto L19
    L12:
        EnterParam.b r14 = EnterParam.of(r11.w().getUserInfo().cid);
        r14.a0(new EntryInfo(FirstEntType.GAME_TAB, "play_with_friends", null, 4, null));
        ((t) ServiceManagerProxy.getService(t.class)).zd(r14.V());
        goto L13
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L10
    }

    private static final void L(c r6, long r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_ride_click");
        String r1 = "1";
        if (r7 != 0) goto L5;
        String r2 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.a r3 = r0.p("if_soloshow", r2).p("soloshow_page_source", "8").p("other_uid", r6.w().getUserInfo().users.uid.longValue() + "");
        Long r8 = r6.w().getUserInfo().users.uid;
        long r4 = com.yy.appbase.account.b.n();
        if (r8 != null) goto L10;
    L12:
        r1 = "2";
    L13:
        i.O(r3.p("subject_object", r1).p("soloshow_id", String.valueOf(r7)));
        return;
    L10:
        if (r8.longValue() != r4) goto L12;
    L5:
        r2 = "1";
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        M((ThreeDFriendData) r1);
    }

    protected void M(@NotNull ThreeDFriendData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.A(r4);
        com.yy.base.imageloader.g.C(this.f.b, r4.getUserInfo().users.avatar3d, 46, 46);
        this.f.d.setText(r4.getUserInfo().users.nick);
        String r5 = r4.getUserInfo().cid;
        if (r5 != null) goto L5;
    L8:
        boolean r6 = true;
    L10:
        if (r6 == false) goto L12;
        YYSvgaImageView r7 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.onlineSvga");
        k.E(r7);
        this.f.c.I();
        return;
    L12:
        YYSvgaImageView r8 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.onlineSvga");
        k.Y(r8);
        YYSvgaImageView r9 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.onlineSvga");
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.gamelist.a.e;
        Intrinsics.checkNotNullExpressionValue(r0, "game_top_friend_online");
        ViewExtensionsKt.k(r9, r0);
        return;
    L5:
        if (r5.length() == 0) goto L8;
        r6 = false;
        goto L10
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void h() {
        super.h();
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "play_with_friends_expose").p("game_id", w().getUserInfo().gid).p("room_id", w().getUserInfo().cid);
        String r1 = w().getUserInfo().cid;
        Intrinsics.checkNotNullExpressionValue(r1, "itemData.userInfo.cid");
        if (r1.length() <= 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        String r3 = "1";
    L9:
        i.O(r0.p("user_state", r3));
        return;
    L8:
        r3 = "2";
        goto L9
    L5:
        r2 = false;
        goto L6
    }
}
