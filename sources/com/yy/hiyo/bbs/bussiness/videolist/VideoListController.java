package com.yy.hiyo.bbs.bussiness.videolist;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.i0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.w;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class VideoListController extends com.yy.framework.core.k implements com.yy.hiyo.bbs.bussiness.videolist.b {

    @NotNull
    private final Map<Long, f> a;

    @Nullable
    private VideoListWindow b;

    @Nullable
    private com.yy.hiyo.bbs.base.bean.p c;

    @Nullable
    private TagBean d;

    @Nullable
    private ShareData.b f;

    @Nullable
    private Function1<? super ShareData, Unit> g;
    private int h;
    private boolean i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private String k;
    private int l;

    @NotNull
    private final Runnable m;

    public static final class a implements com.yy.hiyo.bbs.bussiness.videolist.a {
        final /* synthetic */ VideoListController a;

        a(VideoListController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.videolist.a
        public void a(@NotNull g r2) {
            Intrinsics.checkNotNullParameter(r2, "pageInfo");
            VideoListWindow r0 = VideoListController.xO(this.a);
            if (r0 == null) goto L5;
            r0.hideLoading();
        L5:
            VideoListWindow r1 = VideoListController.xO(this.a);
            if (r1 == null) goto L9;
            r1.kd(r2);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.videolist.a
        public void onFailed(int r1, @Nullable String r2) {
            VideoListWindow r3 = VideoListController.xO(this.a);
            if (r3 == null) goto L6;
            r3.hideLoading();
            return;
        }
    }

    public static final class b implements com.yy.hiyo.bbs.bussiness.videolist.a {
        final /* synthetic */ VideoListController a;

        b(VideoListController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.videolist.a
        public void a(@NotNull g r3) {
            Intrinsics.checkNotNullParameter(r3, "pageInfo");
            VideoListController.FO(this.a, r3);
            VideoListWindow r4 = VideoListController.xO(this.a);
            if (r4 == null) goto L5;
            r4.hideLoading();
        L5:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_aggregation_page_show").p("originators_uid", this.a.ey()).p("view_mode", this.a.iE()));
        }

        @Override // com.yy.hiyo.bbs.bussiness.videolist.a
        public void onFailed(int r1, @Nullable String r2) {
            VideoListWindow r3 = VideoListController.xO(this.a);
            if (r3 == null) goto L6;
            r3.hideLoading();
            return;
        }
    }

    public static final class c implements com.yy.socialplatformbase.callback.l {
        final /* synthetic */ VideoListController a;

        c(VideoListController r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.callback.l
        public void a(int r17, @NotNull ShareData.b r18, @NotNull Function1<? super ShareData, Unit> r19) {
            Intrinsics.checkNotNullParameter(r18, "builder");
            Intrinsics.checkNotNullParameter(r19, "doShare");
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "share_panel_event_click").p("share_source", VideoListController.AO(this.a)).p("share_panel_type", VideoListController.zO(this.a, r17)));
            if (r17 == 13) goto L26;
            VideoListController.CO(this.a, r17);
            VideoListController.DO(this.a, r18);
            VideoListController.BO(this.a, r19);
            VideoListWindow r1 = VideoListController.xO(this.a);
            if (r1 == null) goto L28;
            g r2 = r1.getCurrentPageInfo();
            if (r2 == null) goto L29;
            VideoListController r3 = this.a;
            if (TextUtils.isEmpty(r2.c()) == true) goto L11;
            String r4 = String.valueOf(Uri.parse(r2.c()).getQueryParameter("extend"));
        L12:
            String r6 = r2.d();
            String r7 = r2.a();
            com.yy.hiyo.bbs.base.bean.p r5 = VideoListController.wO(r3);
            if (r5 == null) goto L15;
            int r8 = r5.a();
        L16:
            long r9 = r2.e();
            String r11 = URLEncoder.encode(r4);
            Intrinsics.checkNotNullExpressionValue(r11, "encode(extend)");
            com.yy.hiyo.bbs.base.bean.p r10 = VideoListController.wO(r3);
            if (r10 == null) goto L19;
            long r12 = r10.c();
        L20:
            com.yy.hiyo.bbs.base.bean.p r13 = VideoListController.wO(r3);
            if (r13 == null) goto L24;
            String r14 = r13.b();
            if (r14 == null) goto L24;
        L25:
            com.yy.hiyo.share.base.bean.a r15 = new com.yy.hiyo.share.base.bean.a(r6, r7, r8, r9, r11, r12, r14);
            r3.sendMessage(com.yy.framework.core.d.MSG_SHARE_CARD_AR_GAME, -1, 0, r15);
            return;
        L24:
            r14 = "";
            goto L25
        L19:
            r12 = 0;
            goto L20
        L15:
            r8 = 0;
            goto L16
        L11:
            r4 = "";
            goto L12
        L29:
            return;
        L28:
            return;
        L26:
            r19.invoke(VideoListController.yO(this.a, r18));
        }
    }

    public static final class d implements com.yy.hiyo.bbs.base.callback.g {
        final /* synthetic */ VideoListController a;

        d(VideoListController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void a(@NotNull TagBean r2) {
            Intrinsics.checkNotNullParameter(r2, "tagBean");
            VideoListWindow r0 = VideoListController.xO(this.a);
            if (r0 == null) goto L5;
            r0.id(r2);
        L5:
            VideoListController.EO(this.a, r2);
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void onError() {
        }
    }

    public VideoListController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.a = new LinkedHashMap();
        this.h = -1;
        this.j = kotlin.k.b(VideoListController$mUserInfo$2.INSTANCE);
        this.k = "";
        registerMessage(com.yy.framework.core.d.SHARE_CARD_INFO);
        z.i().p(com.yy.appbase.notify.a.j, this);
        this.l = 1;
        this.m = new com.yy.hiyo.bbs.bussiness.videolist.c(this);
    }

    public static final /* synthetic */ String AO(VideoListController r0) {
        return r0.MO();
    }

    public static final /* synthetic */ void BO(VideoListController r0, Function1 r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void CO(VideoListController r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void DO(VideoListController r0, ShareData.b r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void EO(VideoListController r0, TagBean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void FO(VideoListController r0, g r1) {
        r0.VO(r1);
    }

    private final void G() {
        VideoListWindow r0 = this.b;
        if (r0 == null) goto L5;
        r0.showLoading();
    L5:
        f r1 = IO();
        com.yy.hiyo.bbs.base.bean.p r2 = this.c;
        if (r2 == null) goto L8;
        long r3 = r2.c();
    L9:
        com.yy.hiyo.bbs.base.bean.p r4 = this.c;
        if (r4 == null) goto L13;
        String r5 = r4.b();
        if (r5 == null) goto L13;
    L14:
        g r6 = r1.g(true, r3, r5, new b(this));
        if (r6 == null) goto L18;
        VO(r6);
        return;
    L18:
        return;
    L13:
        r5 = "";
        goto L14
    L8:
        r3 = 0;
        goto L9
    }

    private final boolean GO() {
        if (PO() == true) goto L13;
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        com.yy.hiyo.bbs.base.bean.p r1 = this.c;
        if (r1 == null) goto L7;
        String r2 = r1.b();
    L8:
        GameInfo r3 = r0.getGameInfoByGid(r2);
        if (r3 == null) goto L11;
        ((IGameService) getServiceManager().U(IGameService.class)).Jk(r3);
    L12:
        SO();
        return false;
    L11:
        ToastUtils.l(getEnvironment().getContext(), R.string.game_info_error);
        goto L12
    L7:
        r2 = null;
        goto L8
    L13:
        return true;
    }

    private final UserInfoKS HO() {
        return (UserInfoKS) this.j.getValue();
    }

    private final f IO() {
        Map<Long, f> r0 = this.a;
        com.yy.hiyo.bbs.base.bean.p r1 = this.c;
        long r2 = 0;
        if (r1 == null) goto L5;
        long r4 = r1.c();
    L6:
        f r3 = r0.get(Long.valueOf(r4));
        if (r3 != null) goto L12;
        r3 = new f();
        Map<Long, f> r5 = this.a;
        com.yy.hiyo.bbs.base.bean.p r6 = this.c;
        if (r6 == null) goto L11;
        r2 = r6.c();
    L11:
        r5.put(Long.valueOf(r2), r3);
    L12:
        return r3;
    L5:
        r4 = 0;
        goto L6
    }

    private final ShareData JO(ShareData.b r39) {
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        com.yy.hiyo.bbs.base.bean.p r2 = this.c;
        String r3 = null;
        if (r2 == null) goto L5;
        String r4 = r2.b();
    L6:
        GameInfo r5 = r1.getGameInfoByGid(r4);
        StringBuilder r6 = new StringBuilder();
        r6.append(com.yy.base.env.a.a());
        r6.append("bbs/videoList?uid=");
        com.yy.hiyo.bbs.base.bean.p r7 = this.c;
        if (r7 == null) goto L9;
        Long r8 = Long.valueOf(r7.c());
    L10:
        r6.append(r8);
        r6.append("&type=");
        com.yy.hiyo.bbs.base.bean.p r9 = this.c;
        if (r9 == null) goto L13;
        Integer r10 = Integer.valueOf(r9.a());
    L14:
        r6.append(r10);
        r6.append("&gid=");
        com.yy.hiyo.bbs.base.bean.p r11 = this.c;
        if (r11 == null) goto L17;
        String r12 = r11.b();
    L18:
        r6.append(r12);
        String r13 = r6.toString();
        if (r5 == null) goto L21;
        String r14 = r5.getGname();
    L22:
        String r15 = "";
        if (r14 != null) goto L25;
        r14 = "";
    L25:
        com.yy.hiyo.bbs.base.bean.p r16 = this.c;
        if (r16 != null) goto L28;
    L30:
        boolean r17 = false;
    L32:
        if (r17 == true) goto L56;
        com.yy.hiyo.bbs.base.bean.p r18 = this.c;
        if (r18 != null) goto L36;
    L38:
        boolean r19 = false;
    L39:
        if (r19 == false) goto L56;
        d0 r20 = d0.a;
        String r21 = x0.k(R.string.title_video_list_share_host);
        Intrinsics.checkNotNullExpressionValue(r21, "getString(R.string.title_video_list_share_host)");
        Object[] r22 = new Object[1];
        UserInfoKS r110 = HO();
        if (r110 == null) goto L44;
        String r111 = r110.nick;
    L45:
        r22[0] = r111;
        String r23 = String.format(r21, Arrays.copyOf(r22, 1));
        Intrinsics.checkNotNullExpressionValue(r23, "format(format, *args)");
        String r24 = x0.k(R.string.subtitle_video_list_share_host_new);
        Intrinsics.checkNotNullExpressionValue(r24, "getString(R.string.subti…ideo_list_share_host_new)");
        Object[] r112 = new Object[1];
        if (r5 == null) goto L48;
        String r113 = r5.getGname();
    L49:
        r112[0] = r113;
        String r25 = String.format(r24, Arrays.copyOf(r112, 1));
        Intrinsics.checkNotNullExpressionValue(r25, "format(format, *args)");
        if (r5 == null) goto L52;
        String r26 = r5.getIconUrl();
    L53:
        if (r26 != null) goto L55;
        r26 = "";
    L55:
        String r27 = "";
        String r114 = r23;
        String r115 = r25;
        String r28 = "video_list_host";
        boolean r29 = false;
    L109:
        long r30 = com.yy.appbase.account.b.n();
        com.yy.hiyo.bbs.base.bean.p r31 = this.c;
        if (r31 == null) goto L112;
        r3 = Long.valueOf(r31.c()).toString();
    L112:
        ShareData r32 = r39.d(new HagoShareData(8, r28, r30, 0, r3, r14, r114, r115, r13, r26, false, null, null, false, r29, r27, null, null, null, 0, null, null, null, null, 0, 0, null, 134167552, null)).h(r115).i(r14).c(r13).e(r26).b();
        Intrinsics.checkNotNullExpressionValue(r32, "builder.hagoShareData(pa…imgPath(imageUrl).build()");
        return r32;
    L52:
        r26 = null;
        goto L53
    L48:
        r113 = null;
        goto L49
    L44:
        r111 = null;
        goto L45
    L36:
        if (com.yy.appbase.account.b.n() != r18.c()) goto L38;
        r19 = true;
    L56:
        d0 r33 = d0.a;
        String r34 = x0.k(R.string.title_video_list_share_guest);
        Intrinsics.checkNotNullExpressionValue(r34, "getString(R.string.title_video_list_share_guest)");
        Object[] r116 = new Object[2];
        UserInfoKS r117 = HO();
        if (r117 == null) goto L59;
        String r118 = r117.nick;
    L60:
        r116[0] = r118;
        VideoListWindow r119 = this.b;
        if (r119 == null) goto L65;
        g r120 = r119.getCurrentPageInfo();
        if (r120 == null) goto L65;
        String r121 = r120.d();
    L66:
        r116[1] = r121;
        String r35 = String.format(r34, Arrays.copyOf(r116, 2));
        Intrinsics.checkNotNullExpressionValue(r35, "format(format, *args)");
        com.yy.hiyo.bbs.base.bean.p r122 = this.c;
        if (r122 != null) goto L69;
    L71:
        boolean r123 = false;
    L72:
        if (r123 == false) goto L88;
        String r124 = x0.k(R.string.subtitle_video_list_share_star);
        Intrinsics.checkNotNullExpressionValue(r124, "getString(R.string.subtitle_video_list_share_star)");
        Object[] r125 = new Object[3];
        UserInfoKS r126 = HO();
        if (r126 == null) goto L76;
        String r127 = r126.nick;
    L77:
        r125[0] = r127;
        if (r5 == null) goto L80;
        String r36 = r5.getGname();
    L81:
        r125[1] = r36;
        VideoListWindow r37 = this.b;
        if (r37 == null) goto L86;
        g r38 = r37.getCurrentPageInfo();
        if (r38 == null) goto L86;
        String r40 = r38.d();
    L87:
        r125[2] = r40;
        String r41 = String.format(r124, Arrays.copyOf(r125, 3));
    L95:
        Intrinsics.checkNotNullExpressionValue(r41, "format(format, *args)");
        VideoListWindow r42 = this.b;
        if (r42 == null) goto L101;
        g r43 = r42.getCurrentPageInfo();
        if (r43 == null) goto L101;
        String r44 = r43.a();
        if (r44 == null) goto L101;
    L102:
        if (r5 == null) goto L104;
        String r45 = r5.getIconUrl();
    L105:
        if (r45 == null) goto L108;
        r15 = r45;
    L108:
        r27 = r15;
        r114 = r35;
        r115 = r41;
        r29 = true;
        r28 = "video_list_guest";
        r26 = r44;
        goto L109
    L104:
        r45 = null;
    L101:
        r44 = "";
    L86:
        r40 = null;
        goto L87
    L80:
        r36 = null;
        goto L81
    L76:
        r127 = null;
        goto L77
    L88:
        String r46 = x0.k(R.string.subtitle_video_list_share_guest);
        Intrinsics.checkNotNullExpressionValue(r46, "getString(R.string.subti…e_video_list_share_guest)");
        Object[] r128 = new Object[1];
        VideoListWindow r129 = this.b;
        if (r129 == null) goto L93;
        g r130 = r129.getCurrentPageInfo();
        if (r130 == null) goto L93;
        Long r131 = Long.valueOf(r130.e());
    L94:
        r128[0] = r131;
        r41 = String.format(r46, Arrays.copyOf(r128, 1));
    L93:
        r131 = null;
        goto L94
    L69:
        if (r122.a() != 2) goto L71;
        r123 = true;
    L65:
        r121 = null;
        goto L66
    L59:
        r118 = null;
        goto L60
    L28:
        if (r16.a() != 2) goto L30;
        r17 = true;
        goto L32
    L21:
        r14 = null;
        goto L22
    L17:
        r12 = null;
        goto L18
    L13:
        r10 = null;
        goto L14
    L9:
        r8 = null;
        goto L10
    L5:
        r4 = null;
        goto L6
    }

    private final ShareData KO(com.yy.hiyo.share.base.bean.b r7) {
        switch(this.h) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L4;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L4;
            case 8: goto L4;
            case 9: goto L7;
            case 10: goto L6;
            case 11: goto L5;
            default: goto L4;
        };
    L4:
        ShareData.b r8 = this.f;
        Intrinsics.e(r8);
        ShareData r9 = r8.b();
        Intrinsics.checkNotNullExpressionValue(r9, "{\n                mShare…r!!.build()\n            }");
        return r9;
    L5:
        ShareData.b r0 = this.f;
        Intrinsics.e(r0);
        ShareData.b r1 = r0.k(2);
    L10:
        ShareData.b r2 = r1.i(r7.d());
    L11:
        String r3 = r7.a();
    L12:
        ShareData.b r10 = r2.h(r3).c(r7.e());
    L19:
        ShareData r11 = r10.b();
        Intrinsics.checkNotNullExpressionValue(r11, "{\n                mShare…   .build()\n            }");
        return r11;
    L6:
        ShareData.b r4 = this.f;
        Intrinsics.e(r4);
        r10 = r4.h(r7.d() + '\n' + r7.a() + ' ' + r7.e());
        goto L19
    L7:
        ShareData.b r5 = this.f;
        Intrinsics.e(r5);
        r2 = r5.k(2).j(2);
        goto L11
    L8:
        ShareData.b r6 = this.f;
        Intrinsics.e(r6);
        r2 = r6.j(1).i(r7.d()).e(r7.c());
        r3 = r7.a() + '\n' + r7.e();
        goto L12
    L9:
        ShareData.b r12 = this.f;
        Intrinsics.e(r12);
        r1 = r12.k(2).j(2);
        goto L10
    L13:
        ShareData.b r13 = this.f;
        Intrinsics.e(r13);
        ShareData.b r14 = r13.k(1).i(r7.d());
        StringBuilder r15 = new StringBuilder();
    L15:
        r15.append(r7.d());
        r15.append('\n');
        r15.append(r7.a());
        r15.append('\n');
        r15.append(r7.e());
        ShareData.b r16 = r14.h(r15.toString()).e(r7.b());
    L17:
        r10 = r16.g(true);
        goto L19
    L14:
        ShareData.b r17 = this.f;
        Intrinsics.e(r17);
        r14 = r17.k(1).j(2);
        r15 = new StringBuilder();
        goto L15
    L16:
        ShareData.b r18 = this.f;
        Intrinsics.e(r18);
        r16 = r18.k(0).j(1).i(r7.d()).h(r7.a() + '\n' + r7.e());
        goto L17
    L18:
        ShareData.b r19 = this.f;
        Intrinsics.e(r19);
        r10 = r19.h(r7.d() + '\n' + r7.a() + ' ' + r7.e()).e(r7.b());
        goto L19
    }

    private final String LO(int r2) {
        if (r2 != 1) goto L5;
        return "5";
    L5:
        if (r2 != 2) goto L7;
        return "1";
    L7:
        if (r2 != 3) goto L9;
        return "3";
    L9:
        if (r2 != 5) goto L11;
        return "2";
    L11:
        if (r2 == 13) goto L17;
        switch(r2) {
            case 9: goto L16;
            case 10: goto L15;
            case 11: goto L14;
            default: goto L13;
        };
    L13:
        return "6";
    L14:
        return "9";
    L15:
        return "7";
    L16:
        return "4";
    L17:
        return "8";
    }

    private final String MO() {
        com.yy.hiyo.bbs.base.bean.p r0 = this.c;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        return "5";
    L10:
        VideoListWindow r3 = this.b;
        if (r3 == null) goto L17;
        g r4 = r3.getCurrentPageInfo();
        if (r4 == null) goto L17;
        if (com.yy.appbase.account.b.n() != r4.h()) goto L17;
    L18:
        if (r1 == false) goto L20;
        return "7";
    L20:
        return "6";
    L17:
        r1 = false;
        goto L18
    L5:
        if (r0.a() != 2) goto L7;
        r2 = true;
        goto L8
    }

    private final void NO(GameInfo r2) {
        String r3 = r2.gid;
        com.yy.hiyo.bbs.base.bean.p r0 = this.c;
        if (r0 == null) goto L5;
        String r1 = r0.b();
    L7:
        if (p1.k(r3, r1) == true) goto L9;
        return;
    L9:
        if (TextUtils.isEmpty(this.k) == true) goto L13;
        OO();
        ((i0) getServiceManager().U(i0.class)).nO(this.k);
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void OO() {
        this.i = false;
        VideoListWindow r0 = this.b;
        if (r0 == null) goto L5;
        r0.Uc();
    L5:
        this.l = 1;
        u.Y(this.m);
    }

    private final boolean PO() {
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        com.yy.hiyo.bbs.base.bean.p r1 = this.c;
        if (r1 == null) goto L5;
        String r2 = r1.b();
    L6:
        GameInfo r3 = r0.getGameInfoByGid(r2);
        if (r3 != null) goto L9;
    L12:
        return true;
    L9:
        if (((IGameService) getServiceManager().U(IGameService.class)).ry(r3) == true) goto L12;
        return false;
    L5:
        r2 = null;
        goto L6
    }

    private static final void QO(VideoListController r3, com.yy.hiyo.bbs.base.bean.b r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.hiyo.bbs.base.bean.p r0 = r3.c;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        String r2 = null;
        Map<String, w> r5 = r4.f();
        if (r1 == false) goto L17;
        if (r5 == null) goto L25;
        com.yy.hiyo.bbs.base.bean.p r6 = r3.c;
        if (r6 == null) goto L13;
        String r7 = r6.b();
    L14:
        w r8 = r5.get(r7);
        if (r8 == null) goto L25;
        r2 = r8.b();
        goto L25
    L13:
        r7 = null;
    L25:
        r3.k = r2 + "&openGameSource=19";
        if (r3.GO() == false) goto L29;
        ((i0) r3.getServiceManager().U(i0.class)).nO(r3.k);
        return;
    L29:
        return;
    L17:
        if (r5 == null) goto L25;
        com.yy.hiyo.bbs.base.bean.p r9 = r3.c;
        if (r9 == null) goto L21;
        String r10 = r9.b();
    L22:
        w r11 = r5.get(r10);
        if (r11 == null) goto L25;
        r2 = r11.d();
        goto L25
    L21:
        r10 = null;
        goto L22
    L5:
        if (r0.a() != 2) goto L7;
        r1 = true;
        goto L7
    }

    private final void RO(boolean r3) {
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        if (r0.isSupportStatusBar() == false) goto L5;
        r0.setTransparentState(getActivity(), r3);
        return;
    L5:
        FragmentActivity r1 = getActivity();
        if (r3 == false) goto L8;
        int r4 = -1;
    L9:
        r0.setStatusBarColor(r1, r4);
        return;
    L8:
        r4 = -16777216;
        goto L9
    }

    private static final String TO() {
        return "bbs";
    }

    private static final void UO(VideoListController r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.WO();
        r1.l++;
    }

    private final void VO(g r4) {
        VideoListWindow r0 = this.b;
        if (r0 == null) goto L5;
        r0.bd(r4);
    L5:
        com.yy.hiyo.bbs.base.service.j r1 = (com.yy.hiyo.bbs.base.service.j) getServiceManager().U(com.yy.hiyo.bbs.base.service.j.class);
        TagBean r2 = r4.g();
        if (r2 == null) goto L9;
        String r3 = r2.getMId();
        if (r3 == null) goto L9;
    L10:
        r1.tD(r3, new d(this));
        VideoListWindow r5 = this.b;
        if (r5 == null) goto L13;
        r5.gd(r4);
    L13:
        VideoListWindow r6 = this.b;
        if (r6 == null) goto L16;
        r6.kd(r4);
    L16:
        VideoListWindow r7 = this.b;
        if (r7 == null) goto L20;
        r7.Vc(r4);
        return;
    L20:
        return;
    L9:
        r3 = "";
        goto L10
    }

    private final void WO() {
        int r0 = (int) (new BigDecimal((Math.atan(((double) this.l) / 3.5d) / 3.141592653589793d) * ((double) 2)).setScale(2, 1).doubleValue() * ((double) 100));
        VideoListWindow r1 = this.b;
        if (r1 == null) goto L5;
        r1.ed(r0);
    L5:
        u.X(this.m, 1000);
    }

    private final void i9() {
        VideoListWindow r0 = this.b;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        Context r1 = getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "environment.context");
        VideoListWindow r2 = new VideoListWindow(r1, this, "VideoListWindow");
        this.b = r2;
        this.mWindowMgr.r(r2, true);
    }

    public static /* synthetic */ void tO(VideoListController r0) {
        UO(r0);
    }

    public static /* synthetic */ void uO(VideoListController r0, com.yy.hiyo.bbs.base.bean.b r1) {
        QO(r0, r1);
    }

    public static /* synthetic */ String vO() {
        return TO();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.bean.p wO(VideoListController r0) {
        return r0.c;
    }

    public static final /* synthetic */ VideoListWindow xO(VideoListController r0) {
        return r0.b;
    }

    public static final /* synthetic */ ShareData yO(VideoListController r0, ShareData.b r1) {
        return r0.JO(r1);
    }

    public static final /* synthetic */ String zO(VideoListController r0, int r1) {
        return r0.LO(r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.videolist.b
    public void Lr() {
        StringBuilder r0 = new StringBuilder();
        VideoListWindow r1 = this.b;
        if (r1 == null) goto L7;
        g r2 = r1.getCurrentPageInfo();
        if (r2 == null) goto L7;
        String r3 = r2.c();
    L8:
        r0.append(r3);
        r0.append("&openGameSource=19");
        this.k = r0.toString();
        if (GO() == false) goto L12;
        ((i0) getServiceManager().U(i0.class)).nO(this.k);
        return;
    L12:
        return;
    L7:
        r3 = null;
        goto L8
    }

    public final void SO() {
        if (this.i == false) goto L5;
        return;
    L5:
        this.i = true;
        u.Y(this.m);
        this.m.run();
    }

    @Override // com.yy.hiyo.bbs.bussiness.videolist.b
    public void dF() {
        ((com.yy.hiyo.bbs.base.service.g) getServiceManager().U(com.yy.hiyo.bbs.base.service.g.class)).mc(new e(this), true);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_aggregation_rank_click").p("originators_uid", ey()).p("view_mode", iE()));
    }

    @Override // com.yy.hiyo.bbs.bussiness.videolist.b
    public void dI(@NotNull g.b r4) {
        Intrinsics.checkNotNullParameter(r4, "videoData");
        if (this.i == false) goto L5;
        return;
    L5:
        Bundle r0 = new Bundle();
        r0.putString(RemoteMessageConst.Notification.URL, r4.d());
        r0.putFloat("width", r4.e());
        r0.putFloat("width", r4.b());
        r0.putString("cover_url", r4.a());
        VideoListWindow r1 = this.b;
        if (r1 == null) goto L11;
        g r2 = r1.getCurrentPageInfo();
        if (r2 == null) goto L11;
        String r3 = r2.c();
        if (r3 == null) goto L11;
    L12:
        r0.putString("jump_link", r3);
        Message r5 = new Message();
        r5.what = com.yy.appbase.a.A;
        r5.obj = r0;
        v.r().v(r5);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_aggregation_video_click").p("originators_uid", ey()).p("view_mode", iE()).p("challenger_uid", String.valueOf(r4.c())));
        return;
    L11:
        r3 = "";
        goto L12
    }

    @Override // com.yy.hiyo.bbs.bussiness.videolist.b
    @Nullable
    public String ey() {
        com.yy.hiyo.bbs.base.bean.p r0 = this.c;
        boolean r1 = false;
        if (r0 == null) goto L8;
        if (r0.a() != 2) goto L8;
        r1 = true;
    L8:
        if (r1 == false) goto L14;
        VideoListWindow r2 = this.b;
        if (r2 == null) goto L20;
        g r3 = r2.getCurrentPageInfo();
        if (r3 != null) goto L22;
        return null;
    L22:
        return r3.d();
    L20:
        return null;
    L14:
        VideoListWindow r4 = this.b;
        if (r4 == null) goto L23;
        g r5 = r4.getCurrentPageInfo();
        if (r5 != null) goto L19;
        return null;
    L19:
        return Long.valueOf(r5.h()).toString();
    L23:
        return null;
    }

    @Override // com.yy.hiyo.bbs.bussiness.videolist.b
    public void f() {
        this.mWindowMgr.p(true, this.b);
        this.b = null;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 == null) goto L5;
        Integer r0 = Integer.valueOf(r4.what);
    L6:
        int r1 = com.yy.appbase.a.C0726a.n;
        if (r0 != null) goto L10;
    L14:
        int r2 = com.yy.framework.core.d.SHARE_CARD_INFO;
        if (r0 != null) goto L18;
        return;
    L18:
        if (r0.intValue() != r2) goto L31;
        Object r5 = r4.obj;
        if ((r5 instanceof com.yy.hiyo.share.base.bean.b) == true) goto L22;
        return;
    L22:
        if (this.f != null) goto L24;
        return;
    L24:
        if (this.g != null) goto L26;
        return;
    L26:
        if (this.h == (-1)) goto L35;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.share.base.bean.ShareCardInfo");
        ShareData r6 = KO((com.yy.hiyo.share.base.bean.b) r5);
        Function1<? super ShareData, Unit> r3 = this.g;
        Intrinsics.e(r3);
        r3.invoke(r6);
        return;
    L35:
        return;
    L31:
        return;
    L10:
        if (r0.intValue() != r1) goto L14;
        Object r7 = r4.obj;
        if ((r7 instanceof com.yy.hiyo.bbs.base.bean.p) == false) goto L29;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.EnterVideoListParam");
        this.c = (com.yy.hiyo.bbs.base.bean.p) r7;
        i9();
        G();
        return;
    L29:
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.videolist.b
    @NotNull
    public String iE() {
        VideoListWindow r0 = this.b;
        boolean r1 = false;
        if (r0 == null) goto L9;
        g r2 = r0.getCurrentPageInfo();
        if (r2 == null) goto L9;
        if (com.yy.appbase.account.b.n() != r2.h()) goto L9;
        r1 = true;
    L9:
        if (r1 == false) goto L11;
        return "1";
    L11:
        return "2";
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        super.notify(r4);
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L12;
        Object r5 = r4.b;
        if ((r5 instanceof GameInfo) == false) goto L13;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.game.base.bean.GameInfo");
        NO((GameInfo) r5);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        if (r4.a != com.yy.appbase.notify.a.j) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.b, r2) == false) goto L6;
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r1) {
        super.onWindowHidden(r1);
        OO();
        this.k = "";
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        RO(false);
    }

    @Override // com.yy.hiyo.bbs.bussiness.videolist.b
    public void rw() {
        if (this.i == false) goto L5;
        return;
    L5:
        v r0 = v.r();
        int r1 = com.yy.appbase.a.s.a;
        TagBean r2 = this.d;
        if (r2 == null) goto L9;
        String r3 = r2.getMId();
        if (r3 == null) goto L9;
    L10:
        r0.e(r1, new w0(r3, 11, false, 4, null));
        return;
    L9:
        r3 = "";
        goto L10
    }

    @Override // com.yy.hiyo.bbs.bussiness.videolist.b
    public int ta() {
        com.yy.hiyo.bbs.base.bean.p r0 = this.c;
        if (r0 != null) goto L7;
        return 1;
    L7:
        return r0.a();
    }

    @Override // com.yy.hiyo.bbs.bussiness.videolist.b
    public void vi() {
        if (this.i == false) goto L5;
        return;
    L5:
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).fH(new com.yy.hiyo.bbs.bussiness.videolist.d(), new c(this), null);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "share_button_click").p("share_source", MO()));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "share_panel_show").p("share_source", MO()));
    }

    @Override // com.yy.hiyo.bbs.bussiness.videolist.b
    public void zh(boolean r7) {
        f r0 = IO();
        com.yy.hiyo.bbs.base.bean.p r1 = this.c;
        if (r1 == null) goto L5;
        long r2 = r1.c();
    L6:
        long r3 = r2;
        com.yy.hiyo.bbs.base.bean.p r4 = this.c;
        if (r4 == null) goto L10;
        String r5 = r4.b();
        if (r5 == null) goto L10;
    L11:
        r0.g(r7, r3, r5, new a(this));
        return;
    L10:
        r5 = "";
        goto L11
    L5:
        r2 = 0;
        goto L6
    }
}
