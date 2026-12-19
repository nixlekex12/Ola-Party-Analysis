package com.yy.im.module.room.utils;

import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ViewDimension;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.o;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.proto.r;
import common.Header;
import ikxd.officalmsg.IKXDOfficalmsgProto;
import ikxd.officalmsg.SlipGameMsgReq;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes9.dex */
public class c {

    class a implements Runnable {
        final /* synthetic */ String a;

        a(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.game.service.bean.k r0 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_IM);
            r0.e(this.a);
            r0.f("default");
            ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).l6(r0, 3);
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<IKXDOfficalmsgProto> {
        final /* synthetic */ com.yy.im.module.room.callback.a d;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;

        b(com.yy.im.module.room.callback.a r1, String r2, boolean r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDOfficalmsgProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        public void m(@Nullable IKXDOfficalmsgProto r10) {
            if (r10 == null) goto L15;
            Header r0 = r10.header;
            if (r0 == null) goto L16;
            boolean r1 = true;
            com.yy.base.logger.m.l("ChatMessageEventHandler", "toggleGamePush response %s", new Object[]{r0});
            com.yy.im.module.room.callback.a r2 = this.d;
            String r4 = this.f;
            if (r10.header.code.longValue() != 0) goto L8;
            boolean r11 = true;
        L10:
            if (r11 != this.g) goto L13;
            r1 = false;
        L13:
            r2.onResponse(new androidx.core.util.d(r4, Boolean.valueOf(r1)));
            return;
        L8:
            r11 = false;
            goto L10
        L16:
            return;
        }
    }

    private static void a(String r3) {
        Message r0 = new Message();
        Bundle r1 = new Bundle();
        r1.putString("feedback_content", r3);
        r0.what = com.yy.hiyo.mixmodule.base.b.g;
        r0.arg1 = 7;
        r0.setData(r1);
        v.r().v(r0);
    }

    private static void b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20025737").p("gid", r3).p("function_id", "msg_click").p("page_id", "middle_page"));
        u.W(new a(r3));
    }

    public static void c(View r4, com.yy.im.model.a r5) {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        String r2 = r5.a.getReserve5();
        if (p1.E(r2) == false) goto L5;
        r2 = r5.a.getContent();
    L5:
        boolean r6 = o.l(r2);
        com.yy.hiyo.camera.base.b.a.e(r4);
        r1.putString(RemoteMessageConst.Notification.URL, r2);
        r1.putBoolean("hide_down_load", r6);
        r1.putParcelable("view_dimension", new ViewDimension(r4));
        r0.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO;
        r0.setData(r1);
        v.r().v(r0);
    }

    public static void d(@Nullable String r4) {
        Message r0 = new Message();
        Bundle r1 = new Bundle();
        r1.putString("feedback_content", "");
        if (TextUtils.isEmpty(r4) == true) goto L5;
        r1.putString("jump_url", r4);
    L5:
        r0.what = com.yy.hiyo.mixmodule.base.b.h;
        r0.arg1 = 7;
        r0.setData(r1);
        v.r().v(r0);
    }

    public static void e(View r1, String r2, String r3) {
        a(r2);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "succ_rec_issue_but_click").p("business_order_no", r3));
    }

    public static void f(Long r4) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", r4.longValue());
        r1.putInt("im_page_source", 10);
        r0.setData(r1);
        v.r().n(r0);
    }

    public static void g() {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.OPEN_WINDOW_QUIZ;
        v.r().v(r0);
    }

    public static void h(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.url_is_null), 0);
        return;
    L5:
        k(r1, r2);
    }

    public static void i(@Nonnull String r2) {
        ((i0) ServiceManagerProxy.d().U(i0.class)).nO(r2);
    }

    public static void j(String r3) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.SHOW_WINNING_STREAK_DIALOG;
        Bundle r1 = new Bundle();
        r1.putString("winning_streak_data", r3);
        r0.setData(r1);
        v.r().v(r0);
    }

    private static void k(String r2, String r3) {
        if (r2.startsWith("https://") == false) goto L5;
    L17:
        ((h0) ServiceManagerProxy.d().U(h0.class)).sw(r2, r3);
        return;
    L5:
        if (r2.startsWith("http://") == true) goto L17;
        if (r2.startsWith("app://") == false) goto L10;
    L11:
        Uri r4 = Uri.parse(r2);
        String r0 = r4.getQueryParameter("gameid");
        String r5 = r4.getQueryParameter("type");
        if (TextUtils.isEmpty(r5) == false) goto L14;
    L16:
        ((i0) ServiceManagerProxy.d().U(i0.class)).nO(r2);
        return;
    L14:
        if ("Single".equalsIgnoreCase(r5) == false) goto L16;
        b(r0);
        return;
    L10:
        if (com.yy.base.env.a.b(r2) == true) goto L11;
    }

    public static void l(String r4, boolean r5, com.yy.im.module.room.callback.a<androidx.core.util.d<String, Boolean>> r6) {
        com.yy.base.logger.m.l("ChatMessageEventHandler", "toggleGamePush response %s, isShowNotify %b", new Object[]{r4, Boolean.valueOf(r5)});
        SlipGameMsgReq.Builder r0 = new SlipGameMsgReq.Builder().gid(r4);
        if (r5 == false) goto L5;
        long r1 = 1;
    L6:
        r.o().G(new IKXDOfficalmsgProto.Builder().header(r.o().l("ikxd_offical_msg_d")).slip_game_msg_req(r0.status(Long.valueOf(r1)).build()).uri(ikxd.officalmsg.Uri.kUriSlipGameMsgReq).build(), new b(r6, r4, r5));
        return;
    L5:
        r1 = 0;
        goto L6
    }
}
