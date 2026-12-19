package com.yy.im.chatim;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.d0;
import com.yy.appbase.socialmdeia.SocialMediaInfo;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.im.module.room.data.OfficialGamePushInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class o extends com.yy.im.module.room.refactor.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final com.yy.im.module.room.callback.c a;
    private final boolean b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public o(@NotNull com.yy.im.module.room.callback.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
        this.b = r3;
    }

    private final void T(ImMessageDBBean r9) {
        if (r9.getMsgType() != 38) goto L13;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20035545").p("function_id", "msg_click");
        if (r9.getBindType() != 2) goto L8;
        String r2 = "8";
    L11:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("msg_source", r2).p("act_uid", String.valueOf(r9.getToUserId())));
        return;
    L8:
        if (r9.getBindType() != 0) goto L10;
        r2 = "4";
        goto L11
    L10:
        r2 = "5";
        goto L11
    L13:
        if (r9.getMsgType() != 39) goto L22;
        r0 = com.yy.yylite.commonbase.hiido.a.o().d("20035545").p("function_id", "msg_click");
        if (r9.getBindType() != 2) goto L18;
        r2 = "7";
        goto L11
    L18:
        if (r9.getBindType() != 0) goto L20;
        r2 = "2";
        goto L11
    L20:
        r2 = "3";
        goto L11
    }

    private final void U(com.yy.im.model.a r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20026441").p("function_id", "click_message");
        Long r1 = null;
        if (r5 == null) goto L7;
        ImMessageDBBean r2 = r5.a;
        if (r2 == null) goto L7;
        String r3 = r2.getUuid();
    L8:
        com.yy.yylite.commonbase.hiido.a r4 = r0.p("message_id", r3);
        if (r5 == null) goto L13;
        ImMessageDBBean r6 = r5.a;
        if (r6 == null) goto L13;
        String r7 = r6.getJumpUrl();
    L14:
        com.yy.yylite.commonbase.hiido.a r8 = r4.p("jump_url", r7);
        if (r5 == null) goto L19;
        ImMessageDBBean r9 = r5.a;
        if (r9 == null) goto L19;
        Long r10 = Long.valueOf(r9.getPushid());
    L20:
        com.yy.yylite.commonbase.hiido.a r11 = r8.p("push_id", String.valueOf(r10));
        if (r5 == null) goto L25;
        ImMessageDBBean r12 = r5.a;
        if (r12 == null) goto L25;
        Long r13 = Long.valueOf(r12.getUid());
    L26:
        com.yy.yylite.commonbase.hiido.a r14 = r11.p("from_uid", String.valueOf(r13));
        if (r5 == null) goto L31;
        ImMessageDBBean r15 = r5.a;
        if (r15 == null) goto L31;
        Integer r16 = Integer.valueOf(r15.getSource());
    L32:
        com.yy.yylite.commonbase.hiido.a r17 = r14.p("message_source", String.valueOf(r16));
        if (r5 == null) goto L37;
        ImMessageDBBean r18 = r5.a;
        if (r18 == null) goto L37;
        r1 = Long.valueOf(r18.getMsgInnertype());
    L37:
        com.yy.yylite.commonbase.hiido.a r19 = r17.p("msg_inner_type", String.valueOf(r1));
        if (this.b == false) goto L40;
        String r20 = "1";
    L41:
        com.yy.yylite.commonbase.hiido.i.O(r19.p("from_push", r20));
        return;
    L40:
        r20 = "0";
    L31:
        r16 = null;
    L25:
        r13 = null;
    L19:
        r10 = null;
    L13:
        r7 = null;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.im.module.room.refactor.a
    public void C(@Nullable String r1, boolean r2, @Nullable com.yy.im.module.room.callback.a<androidx.core.util.d<String, Boolean>> r3, @Nullable com.yy.im.model.a r4) {
        U(r4);
        if (r1 == null) goto L6;
        com.yy.im.module.room.utils.c.l(r1, r2, r3);
        return;
    }

    @Override // com.yy.im.module.room.refactor.a
    public void E(@Nullable com.yy.im.model.a r7, int r8, @Nullable OfficialGamePushInfo r9) {
        String r10 = null;
        if (r9 == null) goto L5;
        String r0 = r9.jumpUrl;
    L6:
        if (r0 != null) goto L8;
    L11:
        boolean r1 = true;
    L12:
        if (r1 == false) goto L32;
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "11");
        if (r9 == null) goto L16;
        String r3 = r9.gid;
    L17:
        com.yy.yylite.commonbase.hiido.a r4 = r2.p("gid", r3);
        if (r7 == null) goto L22;
        ImMessageDBBean r5 = r7.a;
        if (r5 == null) goto L22;
        Long r6 = Long.valueOf(r5.getUid());
    L23:
        com.yy.yylite.commonbase.hiido.i.O(r4.p("act_uid", String.valueOf(r6)));
        if (r9 == null) goto L28;
        String r11 = r9.jumpUrl;
        if (r11 == null) goto L28;
        com.yy.im.module.room.utils.c.i(r11);
    L28:
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "offical_push_click");
        if (r9 == null) goto L31;
        r10 = r9.gid;
    L31:
        com.yy.yylite.commonbase.hiido.i.O(r12.p("gid", r10).p("push_position", "1"));
    L22:
        r6 = null;
        goto L23
    L16:
        r3 = null;
    L32:
        U(r7);
        return;
    L8:
        if (r0.length() == 0) goto L11;
        r1 = false;
        goto L12
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.im.module.room.refactor.a
    public void L(@Nullable Activity r2, int r3, @Nullable String r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        com.yy.appbase.ui.dialog.d r0 = new com.yy.appbase.ui.dialog.d(r2);
        r0.w(r4);
        r0.y(r3);
        new com.yy.framework.core.ui.dialog.frame.h(r2).x(r0);
    }

    @Override // com.yy.im.module.room.refactor.a
    @NotNull
    public List<com.yy.hiyo.im.base.data.c> b() {
        List<com.yy.hiyo.im.base.data.c> r0 = this.a.Th();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new ArrayList();
    }

    @Override // com.yy.im.module.room.refactor.a
    public void m(@Nullable com.yy.im.model.a r2, @Nullable View r3) {
        if (r2 == null) goto L7;
        if (r3 == null) goto L8;
        this.a.Io(r3, r2);
        return;
    L8:
        return;
    }

    @Override // com.yy.im.module.room.refactor.a
    public void o(@Nullable View r3, @Nullable com.yy.im.model.a r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        int r5 = r4.a.getMsgType();
        if (r5 != 38) goto L7;
        this.a.Aj(Long.valueOf(r4.a.getToUserId()));
    L23:
        U(r4);
        ImMessageDBBean r6 = r4.a;
        Intrinsics.checkNotNullExpressionValue(r6, "item.message");
        T(r6);
        return;
    L7:
        if (r5 != 39) goto L9;
        int r7 = r4.a.getBindType();
        if (r7 != 0) goto L15;
        this.a.Gq();
        goto L23
    L15:
        if (r7 != 1) goto L17;
        this.a.Sr();
        goto L23
    L17:
        if (r7 != 2) goto L23;
        this.a.t9();
        goto L23
    L9:
        if (r5 != 44) goto L23;
        this.a.vk(r4.a.getReserve1());
        goto L23
    }

    @Override // com.yy.im.module.room.refactor.a
    public void r(@Nullable View r3, @Nullable com.yy.im.model.a r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.a.getContentType() != 2) goto L7;
        this.a.bz(r3, r4);
    L7:
        U(r4);
    }

    @Override // com.yy.im.module.room.refactor.a
    public boolean t(@Nullable com.yy.im.model.a r12) {
        if (r12 != null) goto L5;
        return false;
    L5:
        U(r12);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024017").p("function_id", "official_click"));
        int r1 = r12.a.getMsgType();
        if (r1 != 1) goto L8;
        this.a.Fq(r12.a.getJumpUrl(), "");
    L26:
        return false;
    L8:
        if (r1 != 15) goto L10;
        String r13 = r12.a.getReserve1();
        this.a.c5(r13);
        goto L26
    L10:
        if (r1 != 21) goto L12;
        String r14 = r12.a.getJumpUrl();
        if (TextUtils.isEmpty(r14) == true) goto L23;
        Intrinsics.checkNotNullExpressionValue(r14, "recordData");
        String[] r15 = (String[]) new Regex(",").split(r14, 0).toArray(new String[0]);
        if (r15.length != 3) goto L23;
        String r2 = r15[0];
        String r3 = r15[1];
        String r16 = r15[2];
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028337").p("function_id", "ent_click").p("ent_id", "3").p("topic_id", r2).p("topic_type", r3).p("record_id", r16));
    L23:
        this.a.kv();
        goto L26
    L12:
        if (r1 != 49) goto L14;
        EnterParam r4 = EnterParam.obtain(r12.a.getChannelId(), 39);
        r4.setExtra("key_guide_game_id", r12.a.getGameId());
        r4.entryInfo = new EntryInfo(FirstEntType.IM, "2", null, 4, null);
        v.r().d(com.yy.appbase.a.d.U, 1, -1, r4);
        goto L26
    L14:
        if (r1 != 97) goto L26;
        this.a.Fq(r12.a.getJumpUrl(), "");
        com.yy.im.module.room.utils.f r5 = com.yy.im.module.room.utils.f.a;
        String r6 = r12.a.getJumpUrl();
        Intrinsics.checkNotNullExpressionValue(r6, "item.message.jumpUrl");
        r5.c("IM_message_click", r6, Intrinsics.c("1", r12.a.getReserve5()));
        goto L26
    }

    @Override // com.yy.im.module.room.refactor.a
    public void y(@Nullable SocialMediaInfo r3, @Nullable com.yy.im.model.a r4) {
        if (r3 == null) goto L8;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        d0 r1 = (d0) r0.U(d0.class);
        if (r1 == null) goto L8;
        r1.q9(r3);
    L8:
        U(r4);
    }
}
