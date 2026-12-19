package com.yy.hiyo.channel.cbase;

import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.yy.appbase.deeplink.InnerDLSource;
import com.yy.appbase.service.i0;
import com.yy.base.env.l;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.m;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class h extends com.yy.framework.core.k implements t {

    public static final class a implements EnterParam.d {
        final /* synthetic */ h a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;
        final /* synthetic */ long d;
        final /* synthetic */ boolean e;
        final /* synthetic */ boolean f;
        final /* synthetic */ boolean g;
        final /* synthetic */ String h;
        final /* synthetic */ String i;

        a(h r1, String r2, boolean r3, long r4, boolean r6, boolean r7, boolean r8, String r9, String r10) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r9;
            this.i = r10;
        }

        @Override // com.yy.hiyo.channel.base.EnterParam.d
        public void onError(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "errorInfo");
        }

        @Override // com.yy.hiyo.channel.base.EnterParam.d
        public void onSuccess() {
            h.tO(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ h a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;
        final /* synthetic */ long d;
        final /* synthetic */ boolean f;
        final /* synthetic */ boolean g;
        final /* synthetic */ boolean h;
        final /* synthetic */ String i;
        final /* synthetic */ String j;

        public b(h r1, String r2, boolean r3, long r4, boolean r6, boolean r7, boolean r8, String r9, String r10) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
            this.j = r10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            h.vO(this.a, this.b, this.c, this.d, this.f);
            h.wO(this.a, this.g);
            h.uO(this.a, this.h);
            h.yO(this.a, this.i);
            h.xO(this.a, this.j);
        }
    }

    public h(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void BO(String r13, boolean r14, long r15, boolean r17, boolean r18, boolean r19, String r20, String r21) {
        u.X(new b(this, r13, r14, r15, r17, r18, r19, r21, r20), 300);
    }

    private final void CO(boolean r1) {
        if (r1 == true) goto L4;
        return;
    L4:
        GO("openActPanel");
    }

    private final void DO(String r3, boolean r4, long r5, boolean r7) {
        if (r7 == false) goto L4;
    L5:
        Message r8 = new Message();
        if (l.v0() == false) goto L8;
        int r0 = com.yy.hiyo.voice.base.roomvoice.g.j;
    L9:
        r8.what = r0;
        ShowGiftPanelParam r1 = new ShowGiftPanelParam(12);
        r1.setPropId(p1.N(r3));
        r1.setSelectPropPacketTab(r4);
        if (r5 <= 0) goto L12;
        r1.setSelectedUid(r.r(new Long[]{Long.valueOf(r5)}));
    L12:
        r8.obj = r1;
        v.r().w(r8, 1000);
        return;
    L8:
        r0 = com.yy.hiyo.channel.b.y;
        goto L9
    L4:
        if (TextUtils.isEmpty(r3) == false) goto L5;
    }

    private final void EO(boolean r1) {
        if (r1 == true) goto L4;
        return;
    L4:
        GO("openInputDialog");
    }

    private final void FO(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        ((i0) getServiceManager().U(i0.class)).nO(r3);
        return;
    }

    private final void GO(String r5) {
        if (r5 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        v.r().h(com.yy.hiyo.channel.b.f924J, r5, 1000);
        return;
    L4:
        if (r5.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    public static final /* synthetic */ void tO(h r0, String r1, boolean r2, long r3, boolean r5, boolean r6, boolean r7, String r8, String r9) {
        r0.BO(r1, r2, r3, r5, r6, r7, r8, r9);
    }

    public static final /* synthetic */ void uO(h r0, boolean r1) {
        r0.CO(r1);
    }

    public static final /* synthetic */ void vO(h r0, String r1, boolean r2, long r3, boolean r5) {
        r0.DO(r1, r2, r3, r5);
    }

    public static final /* synthetic */ void wO(h r0, boolean r1) {
        r0.EO(r1);
    }

    public static final /* synthetic */ void xO(h r0, String r1) {
        r0.FO(r1);
    }

    public static final /* synthetic */ void yO(h r0, String r1) {
        r0.GO(r1);
    }

    public final void AO(@Nullable Bundle r82) {
        if (r82 != null) goto L5;
        return;
    L5:
        int r3 = r82.getInt("category", 0);
        long r7 = r82.getLong("tabId", 0);
        long r10 = r82.getLong("secondTabId", 0);
        long r13 = r82.getLong("dressId", 0);
        boolean r16 = r82.getBoolean("isMeTab", false);
        boolean r6 = r82.getBoolean("isAllTab", false);
        boolean r20 = r82.getBoolean("openDress", false);
        boolean r22 = r82.getBoolean("isWear", false);
        if (r82.getLong("ownerUid", 0) != com.yy.appbase.account.b.n()) goto L8;
        r16 = true;
    L8:
        int r26 = r82.getInt("source", 0);
        String r15 = r82.getString("actId", "");
        String r17 = r82.getString("suitList", "");
        String r2 = r82.getString("roomId");
        String r8 = r82.getString("room_token");
        String r18 = r82.getString("prop_id");
        boolean r9 = r82.getBoolean("priority_packet", false);
        long r19 = r82.getLong("selectedUid", 0);
        boolean r11 = r82.getBoolean("openInputDialog", false);
        boolean r14 = r82.getBoolean("openActPanel", false);
        boolean r12 = r82.getBoolean("openGiftPanel", false);
        String r110 = r82.getString("expandParam");
        String r4 = r82.getString("activity_id");
        String r21 = r82.getString("activity_extend");
        String r23 = r82.getString("extend");
        Uri r1 = (Uri) r82.getParcelable("uri");
        boolean r5 = r82.getBoolean("isBackToList", true);
        String r24 = r82.getString("backRoomId");
        Boolean r36 = null;
        if (r1 == null) goto L11;
        boolean r25 = false;
        Boolean r27 = Boolean.valueOf(r1.getBooleanQueryParameter("fromH5", false));
    L13:
        if (r1 == null) goto L15;
        Boolean r28 = Boolean.valueOf(r1.getBooleanQueryParameter("fromPush", r25));
    L16:
        Boolean r60 = r28;
        if (r1 == null) goto L19;
        r36 = Boolean.valueOf(r1.getBooleanQueryParameter("fromBuy", r25));
    L19:
        Boolean r29 = r36;
        String r30 = r82.getString("ddl_source");
        String r31 = r82.getString("in_ddl_source");
        Boolean r63 = r27;
        String r32 = r82.getString("dl_param_1", "-1");
        String r33 = r82.getString("dl_param_2", "-1");
        String r111 = r82.getString("activity_id");
        String r66 = "-1";
        String r34 = r82.getString("invitationCode");
        String r35 = r82.getString("back_handle_uri");
        String r37 = r82.getString("webPage");
        String r112 = r82.getString("firstEntType");
        String r113 = r82.getString("secondEntType");
        String r114 = r82.getString("thirdEntType");
        int r74 = r82.getInt("back_channel_list_while_interact");
        com.yy.base.logger.m.l("EnterChannelService", "enterVoiceRoom roomId: %s, deepLinkUri: %s, activityId: %s, activityExtend: %s, back handle uri: %s, webUrl:%s", new Object[]{r2, r1, r4, r21, r35, r37});
        if (r1 == null) goto L30;
        int r38 = p1.W(r1.getQueryParameter("channel_entry"), -1);
        if (r38 != (-1)) goto L25;
        r38 = 0;
    L25:
        int r0 = r82.getInt("channel_entry", r38);
        String r39 = r1.getQueryParameter("source");
        long r310 = p1.X(r1.getQueryParameter("uid"));
        if (r1.getBooleanQueryParameter("fromShare", false) == false) goto L29;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_share_enterroom").p("target_share", r39).p("second_room_type", r1.getQueryParameter("second_room_type")));
    L29:
        int r40 = r0;
        String r41 = r39;
        long r42 = r310;
    L31:
        a r115 = new a(this, r18, r9, r19, r12, r11, r14, r37, r110);
        if (TextUtils.isEmpty(r2) == false) goto L35;
        BO(r18, r9, r19, r12, r11, r14, r37, r110);
        return;
    L35:
        long r79 = r42;
        com.yy.hiyo.channel.base.service.j r43 = ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).T0();
        if (r43 != null) goto L38;
    L40:
        FirstEntType r44 = FirstEntType.UNKNOWN;
        if (TextUtils.isEmpty(r31) == false) goto L43;
        String r45 = r112;
        if (r40 != 154) goto L149;
        r44 = FirstEntType.IM;
        String r46 = "2";
        String r47 = "1";
    L236:
        if (r2 != null) goto L238;
        r2 = "";
    L238:
        EnterParam r48 = EnterParam.of(r2).Z(r40).a0(new EntryInfo(r44, r46, r47)).W(r115).e0(r5).q0(r8).o0("deep_link", r1).o0("game_extend", r23).o0("activeId", r111).o0("invitationCode", r34).o0("category", Integer.valueOf(r3)).o0("tabId", Long.valueOf(r7)).o0("dressId", Long.valueOf(r13)).o0("secondTabId", Long.valueOf(r10)).o0("isMeTab", Boolean.valueOf(r16)).o0("isAllTab", Boolean.valueOf(r6)).o0("openDress", Boolean.valueOf(r20)).o0("isWear", Boolean.valueOf(r22)).o0("source", Integer.valueOf(r26)).o0("actId", r15).o0("suitList", r17).o0("back_channel_list_while_interact", Integer.valueOf(r74)).h0(r41).S(r4).T(r21).U(r24).o0("back_handle_uri", r35).V();
        if (r40 != 125) goto L241;
    L243:
        r48.matchedUid = r79;
    L244:
        zd(r48);
        return;
    L241:
        if (r40 == 126) goto L243;
    L149:
        if (r40 != 126) goto L151;
        r44 = FirstEntType.H5;
        r46 = "1";
        r47 = r33;
        goto L236
    L151:
        Boolean r49 = Boolean.TRUE;
        if (Intrinsics.c(r63, r49) == false) goto L179;
        if (r45 != null) goto L155;
    L158:
        boolean r50 = true;
    L159:
        if (r50 == true) goto L67;
        if (r113 != null) goto L163;
    L166:
        boolean r51 = true;
    L167:
        if (r51 == true) goto L170;
        r66 = r113;
    L170:
        if (r114 != null) goto L172;
    L175:
        boolean r210 = true;
    L176:
        if (r210 == true) goto L115;
    L116:
        String r52 = r114;
    L117:
        FirstEntType.a r53 = FirstEntType.Companion;
    L88:
        FirstEntType r54 = r53.a(p1.W(r45, -1));
    L68:
        r47 = r52;
        r44 = r54;
        r46 = r66;
    L115:
        r52 = r33;
        goto L117
    L172:
        if (kotlin.text.h.C(r114) == true) goto L175;
        r210 = false;
        goto L176
    L163:
        if (kotlin.text.h.C(r113) == true) goto L166;
        r51 = false;
    L67:
        r52 = r1.toString();
        r54 = FirstEntType.H5;
        goto L68
    L155:
        if (kotlin.text.h.C(r45) == true) goto L158;
        r50 = false;
        goto L159
    L179:
        if (Intrinsics.c(r60, r49) == false) goto L206;
        if (r45 != null) goto L182;
    L185:
        boolean r55 = true;
    L186:
        if (r55 == true) goto L98;
        if (r113 != null) goto L190;
    L193:
        boolean r56 = true;
    L194:
        if (r56 == true) goto L197;
        r66 = r113;
    L197:
        if (r114 != null) goto L199;
    L202:
        boolean r211 = true;
    L203:
        if (r211 == false) goto L116;
    L199:
        if (kotlin.text.h.C(r114) == true) goto L202;
        r211 = false;
        goto L203
    L190:
        if (kotlin.text.h.C(r113) == true) goto L193;
        r56 = false;
    L98:
        r52 = r1.toString();
        r54 = FirstEntType.PUSH;
        goto L68
    L182:
        if (kotlin.text.h.C(r45) == true) goto L185;
        r55 = false;
        goto L186
    L206:
        if (Intrinsics.c(r29, r49) == false) goto L233;
        if (r45 != null) goto L209;
    L212:
        boolean r57 = true;
    L213:
        if (r57 == true) goto L127;
        if (r113 != null) goto L217;
    L220:
        boolean r58 = true;
    L221:
        if (r58 == true) goto L224;
        r66 = r113;
    L224:
        if (r114 != null) goto L226;
    L229:
        boolean r212 = true;
    L230:
        if (r212 == false) goto L116;
    L226:
        if (kotlin.text.h.C(r114) == true) goto L229;
        r212 = false;
        goto L230
    L217:
        if (kotlin.text.h.C(r113) == true) goto L220;
        r58 = false;
    L127:
        r52 = r1.toString();
        r54 = FirstEntType.BUY;
        goto L68
    L209:
        if (kotlin.text.h.C(r45) == true) goto L212;
        r57 = false;
        goto L213
    L233:
        if (TextUtils.isEmpty(String.valueOf(r1)) == false) goto L235;
    L234:
        r46 = r66;
        r47 = r46;
        goto L236
    L235:
        r44 = FirstEntType.DDL;
        r47 = String.valueOf(r1);
        r46 = r30;
        goto L236
    L43:
        if (kotlin.text.h.z(InnerDLSource.MID_FROM_DIALOG.getValue(), r31, true) == false) goto L46;
        r44 = FirstEntType.SUB_WINDOW;
        r46 = "3";
        r47 = r32;
        goto L236
    L46:
        if (kotlin.text.h.z(InnerDLSource.BOTTOM_FROM_DIALOG.getValue(), r31, true) == false) goto L49;
        r44 = FirstEntType.SUB_WINDOW;
        r46 = "2";
        r47 = "3";
        goto L236
    L49:
        if (kotlin.text.h.z(InnerDLSource.TODAY_TAB.getValue(), r31, true) == false) goto L53;
        r44 = FirstEntType.TODAY_TAB;
    L51:
        r46 = r32;
        r47 = r66;
        goto L236
    L53:
        if (kotlin.text.h.z(InnerDLSource.GAME_TAB.getValue(), r31, true) == false) goto L56;
        r44 = FirstEntType.GAME_TAB;
        goto L51
    L56:
        if (kotlin.text.h.z(InnerDLSource.GAME.getValue(), r31, true) == false) goto L58;
        r44 = FirstEntType.GAME;
        goto L51
    L58:
        Boolean r59 = Boolean.TRUE;
        if (Intrinsics.c(r63, r59) == false) goto L89;
        if (r112 != null) goto L62;
    L65:
        boolean r61 = true;
    L66:
        if (r61 == true) goto L67;
        if (r113 != null) goto L71;
    L74:
        boolean r62 = true;
    L75:
        if (r62 == true) goto L78;
        r66 = r113;
    L78:
        if (r114 != null) goto L80;
    L83:
        boolean r213 = true;
    L84:
        if (r213 == false) goto L86;
        r52 = r33;
    L87:
        r53 = FirstEntType.Companion;
        r45 = r112;
        goto L88
    L86:
        r52 = r114;
        goto L87
    L80:
        if (kotlin.text.h.C(r114) == true) goto L83;
        r213 = false;
        goto L84
    L71:
        if (kotlin.text.h.C(r113) == true) goto L74;
        r62 = false;
        goto L75
    L62:
        if (kotlin.text.h.C(r112) == true) goto L65;
        r61 = false;
        goto L66
    L89:
        r45 = r112;
        if (Intrinsics.c(r60, r59) == false) goto L119;
        if (r45 != null) goto L93;
    L96:
        boolean r64 = true;
    L97:
        if (r64 == true) goto L98;
        if (r113 != null) goto L101;
    L104:
        boolean r65 = true;
    L105:
        if (r65 == true) goto L108;
        r66 = r113;
    L108:
        if (r114 != null) goto L110;
    L113:
        boolean r214 = true;
    L114:
        if (r214 == false) goto L116;
    L110:
        if (kotlin.text.h.C(r114) == true) goto L113;
        r214 = false;
        goto L114
    L101:
        if (kotlin.text.h.C(r113) == true) goto L104;
        r65 = false;
        goto L105
    L93:
        if (kotlin.text.h.C(r45) == true) goto L96;
        r64 = false;
        goto L97
    L119:
        if (Intrinsics.c(r29, r59) == false) goto L234;
        if (r45 != null) goto L122;
    L125:
        boolean r67 = true;
    L126:
        if (r67 == true) goto L127;
        if (r113 != null) goto L130;
    L133:
        boolean r68 = true;
    L134:
        if (r68 == true) goto L137;
        r66 = r113;
    L137:
        if (r114 != null) goto L139;
    L142:
        boolean r215 = true;
    L143:
        if (r215 == false) goto L116;
    L139:
        if (kotlin.text.h.C(r114) == true) goto L142;
        r215 = false;
        goto L143
    L130:
        if (kotlin.text.h.C(r113) == true) goto L133;
        r68 = false;
        goto L134
    L122:
        if (kotlin.text.h.C(r45) == true) goto L125;
        r67 = false;
        goto L126
    L38:
        if (Intrinsics.c(r2, r43.e()) == false) goto L40;
        BO(r18, r9, r19, r12, r11, r14, r37, r110);
        goto L40
    L30:
        r4 = r4;
        r41 = "0";
        r40 = 0;
        r42 = 0;
        goto L31
    L15:
        r28 = null;
        goto L16
    L11:
        r25 = false;
        r27 = null;
        goto L13
    }

    @Override // com.yy.hiyo.channel.base.t
    public void JG(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.g;
        r0.obj = r3;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.channel.base.t
    public void P() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.g;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.channel.base.t
    public void ke(@NotNull com.yy.appbase.callback.c r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.g;
        r0.obj = r3;
        v.r().v(r0);
    }

    public final void zO(@Nullable GameInfo r14, @Nullable Bundle r15) {
        if (com.yy.appbase.util.v.c("channel_deeplink_enter", 500) == true) goto L5;
        return;
    L5:
        FirstEntType r0 = FirstEntType.UNKNOWN;
        com.yy.base.logger.m.l("enterRoomGameNoMatchFromLink", "enter", new Object[0]);
        String r2 = "2";
        String r5 = "-1";
        if (r15 == null) goto L61;
        String r6 = r15.getString("ddl_source");
        String r7 = r15.getString("in_ddl_source");
        String r8 = r15.getString("dl_param_1", "-1");
        r15.getString("dl_param_2", "-1");
        Uri r16 = (Uri) r15.getParcelable("uri");
        if (r16 == null) goto L10;
        Boolean r9 = Boolean.valueOf(r16.getBooleanQueryParameter("fromH5", false));
    L11:
        if (r16 == null) goto L13;
        Boolean r10 = Boolean.valueOf(r16.getBooleanQueryParameter("fromPush", false));
    L14:
        if (r16 == null) goto L16;
        Boolean r1 = Boolean.valueOf(r16.getBooleanQueryParameter("fromBuy", false));
    L18:
        if (TextUtils.isEmpty(r7) == false) goto L20;
        Boolean r3 = Boolean.TRUE;
        if (Intrinsics.c(r9, r3) == false) goto L52;
    L49:
        r0 = FirstEntType.H5;
    L50:
        r5 = r16.toString();
        r2 = "-1";
    L63:
        if (r14 == null) goto L65;
        EnterParam.b r17 = EnterParam.of(r14.getGid(), r14.getRoomTemplate(), r14.getModulerVer()).Z(5);
        EntryInfo r18 = new EntryInfo(r0, r2, r5);
    L66:
        EnterParam r19 = r17.a0(r18).e0(true).V();
        Message r110 = Message.obtain();
        r110.what = com.yy.appbase.a.d.f;
        r110.obj = r19;
        sendMessage(r110);
        return;
    L65:
        r17 = EnterParam.of(null, -1, null).Z(5);
        r18 = new EntryInfo(r0, r2, r5);
        goto L66
    L52:
        if (Intrinsics.c(r10, r3) == false) goto L55;
    L53:
        r0 = FirstEntType.PUSH;
        goto L50
    L55:
        if (Intrinsics.c(r1, r3) == false) goto L58;
    L56:
        r0 = FirstEntType.BUY;
        goto L50
    L58:
        if (TextUtils.isEmpty(String.valueOf(r16)) == true) goto L61;
    L60:
        r0 = FirstEntType.DDL;
        r5 = String.valueOf(r16);
        r2 = r6;
        goto L63
    L20:
        if (kotlin.text.h.z(InnerDLSource.MID_FROM_DIALOG.getValue(), r7, true) == false) goto L23;
        r0 = FirstEntType.SUB_WINDOW;
        r2 = "3";
        r5 = r8;
        goto L63
    L23:
        if (kotlin.text.h.z(InnerDLSource.BOTTOM_FROM_DIALOG.getValue(), r7, true) == false) goto L26;
        r0 = FirstEntType.SUB_WINDOW;
        r5 = "2";
        goto L63
    L26:
        if (kotlin.text.h.z(InnerDLSource.TODAY_TAB.getValue(), r7, true) == false) goto L30;
        r0 = FirstEntType.TODAY_TAB;
    L28:
        r2 = r8;
        goto L63
    L30:
        if (kotlin.text.h.z(InnerDLSource.GAME_TAB.getValue(), r7, true) == false) goto L33;
        r0 = FirstEntType.GAME_TAB;
        goto L28
    L33:
        if (kotlin.text.h.z(InnerDLSource.GAME.getValue(), r7, true) == false) goto L35;
        r0 = FirstEntType.GAME;
        goto L28
    L35:
        Boolean r4 = Boolean.TRUE;
        if (Intrinsics.c(r9, r4) == true) goto L49;
        if (Intrinsics.c(r10, r4) == true) goto L53;
        if (Intrinsics.c(r1, r4) == true) goto L56;
        if (TextUtils.isEmpty(String.valueOf(r16)) == false) goto L60;
    L16:
        r1 = null;
        goto L18
    L13:
        r10 = null;
        goto L14
    L10:
        r9 = null;
    L61:
        r2 = "-1";
        goto L63
    }

    @Override // com.yy.hiyo.channel.base.t
    public void zd(@Nullable EnterParam r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r3;
        v.r().v(r0);
    }
}
