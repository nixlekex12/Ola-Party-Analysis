package com.yy.hiyo.bbs.bussiness.musiclist;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.bussiness.musiclist.ui.KtvMusicBarrageShowView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends k implements com.yy.hiyo.bbs.bussiness.musiclist.a, KtvMusicBarrageShowView.b {

    @Nullable
    private KtvMusicListWindow a;

    @NotNull
    private final String b;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.musiclist.data.b c;

    @NotNull
    private String d;

    public static final class a implements com.yy.hiyo.share.base.g {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull com.yy.hiyo.share.base.g.a r5) {
            Intrinsics.checkNotNullParameter(r5, "result");
            m.l(c.uO(this.a), "onResult, code:%d, msg: %s", new Object[]{Integer.valueOf(r5.a()), r5.b()});
        }
    }

    public static final class b implements com.yy.hiyo.bbs.bussiness.musiclist.b {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.musiclist.b
        public void a(@NotNull List<com.yy.hiyo.bbs.bussiness.musiclist.data.a> r4, @NotNull List<com.yy.hiyo.bbs.bussiness.musiclist.data.c> r5) {
            Intrinsics.checkNotNullParameter(r4, "barrageList");
            Intrinsics.checkNotNullParameter(r5, "musicList");
            m.l(c.uO(this.a), "requestData success", new Object[0]);
            KtvMusicListWindow r0 = c.tO(this.a);
            if (r0 == null) goto L6;
            r0.Cc(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.bbs.bussiness.musiclist.b
        public void b(long r3, @Nullable String r5) {
            m.d(c.uO(this.a), "getSongRank fail, code:%d, msg:%s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    public c(@Nullable com.yy.framework.core.m r1) {
        super(r1);
        this.b = "KtvMusicListController";
        this.d = "";
    }

    private final void hideWindow() {
        KtvMusicListWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    public static final /* synthetic */ KtvMusicListWindow tO(c r0) {
        return r0.a;
    }

    public static final /* synthetic */ String uO(c r0) {
        return r0.b;
    }

    private final void vO(String r4) {
        m.l(this.b, "requestData songId:%s", new Object[]{r4});
        d.a.a(r4, new b(this), Boolean.FALSE);
    }

    private final void wO(com.yy.hiyo.bbs.bussiness.musiclist.data.b r8) {
        if (this.a != null) goto L5;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        this.a = new KtvMusicListWindow(r2, this, "KtvMusicListWindow", this, this);
    L5:
        m.l(this.b, "showWindow songName:%s, singerName:%s, cover:%s", new Object[]{r8.e(), r8.c(), r8.a()});
        KtvMusicListWindow r0 = this.a;
        if (r0 == null) goto L8;
        r0.Ec(r8);
    L8:
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.hiyo.bbs.bussiness.musiclist.a
    public void N2() {
        com.yy.hiyo.bbs.bussiness.musiclist.data.b r1 = this.c;
        if (r1 == null) goto L17;
        if (r1 == null) goto L6;
        String r2 = r1.c();
    L7:
        if (r2 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == true) goto L17;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_click").p("hago_share_enter", "1"));
        m.l(this.b, "onShare", new Object[0]);
        HagoShareData.c r4 = HagoShareData.Companion;
        long r6 = com.yy.appbase.account.b.n();
        String r5 = x0.k(R.string.title_share_ktv_music_list);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.title_share_ktv_music_list)");
        com.yy.hiyo.bbs.bussiness.musiclist.data.b r7 = this.c;
        Intrinsics.e(r7);
        String r10 = r7.e();
        com.yy.hiyo.bbs.bussiness.musiclist.data.b r8 = this.c;
        Intrinsics.e(r8);
        String r9 = r8.c();
        Intrinsics.e(r9);
        String r12 = com.yy.base.env.a.a() + "bbs/post/detail?postId=" + this.d;
        com.yy.hiyo.bbs.bussiness.musiclist.data.b r11 = this.c;
        Intrinsics.e(r11);
        HagoShareData.a r13 = new HagoShareData.a(5, "bbs", r6, "", r5, r10, r9, r12, r11.a(), 0, null, null, null, null, null, null, 0, 0, 261632, null);
        r13.C(0);
        r13.H(false);
        com.yy.hiyo.bbs.bussiness.musiclist.data.b r14 = this.c;
        Intrinsics.e(r14);
        String r15 = r14.b();
        Intrinsics.e(r15);
        r13.M(r15);
        ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).IC(13, ShareData.builder().d(r13.a()).b(), new a(this));
        return;
    L9:
        if (r2.length() == 0) goto L12;
        r3 = false;
        goto L13
    L6:
        r2 = null;
    L17:
        m.l(this.b, "onShare data null", new Object[0]);
    }

    @Override // com.yy.hiyo.bbs.bussiness.musiclist.a
    public void ed(@Nullable String r6) {
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        m.l(this.b, "onPostClick postId null", new Object[0]);
        return;
    L12:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", "single_rank_pg_rank_click"));
        m.l(this.b, "onPostClick postId:%s", new Object[]{r6});
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.a;
        Bundle r3 = new Bundle();
        r3.putSerializable("bbs_post_detail_postid", r6);
        r3.putBoolean("needBackToSquare", false);
        r3.putInt("bbs_post_detail_from", 10);
        r0.setData(r3);
        v.r().v(r0);
        return;
    L5:
        if (r6.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L32;
        if (r4 == null) goto L10;
        Bundle r5 = r4.getData();
    L11:
        if (r5 == null) goto L33;
        com.yy.hiyo.bbs.bussiness.musiclist.data.b r1 = new com.yy.hiyo.bbs.bussiness.musiclist.data.b();
        this.c = r1;
        r1.f(String.valueOf(r5.getString("songCover")));
        com.yy.hiyo.bbs.bussiness.musiclist.data.b r2 = this.c;
        if (r2 == null) goto L16;
        r2.i(String.valueOf(r5.getString("songId")));
    L16:
        com.yy.hiyo.bbs.bussiness.musiclist.data.b r3 = this.c;
        if (r3 == null) goto L20;
        r3.j(String.valueOf(r5.getString("songName")));
    L20:
        com.yy.hiyo.bbs.bussiness.musiclist.data.b r6 = this.c;
        if (r6 == null) goto L24;
        r6.h(r5.getString("originSinger"));
    L24:
        com.yy.hiyo.bbs.bussiness.musiclist.data.b r7 = this.c;
        if (r7 == null) goto L28;
        r7.g(r5.getString("playerAvatar"));
    L28:
        this.d = String.valueOf(r5.getString("postId"));
        com.yy.hiyo.bbs.bussiness.musiclist.data.b r8 = this.c;
        if (r8 == null) goto L34;
        Intrinsics.e(r8);
        wO(r8);
        com.yy.hiyo.bbs.bussiness.musiclist.data.b r9 = this.c;
        Intrinsics.e(r9);
        vO(r9.d());
        return;
    L34:
        return;
    L33:
        return;
    L10:
        r5 = null;
        goto L11
    L32:
        return;
    L5:
        if (r4.what != com.yy.appbase.a.C0726a.g) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.musiclist.a
    public void onBack() {
        hideWindow();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.musiclist.ui.KtvMusicBarrageShowView.b
    public void ts(@NotNull com.yy.hiyo.bbs.bussiness.musiclist.data.a r4) {
        Intrinsics.checkNotNullParameter(r4, "item");
        if (r.e(r4.a()) == true) goto L6;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", "single_rank_pg_channel_enter_click"));
        EnterParam r5 = EnterParam.of(r4.a()).Z(65).V();
        r5.isRoom = true;
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r5;
        v.r().v(r0);
        return;
    }
}
