package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.util.Pair;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.GameMsgBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import ikxd.msg.MsgInnerType;
import ikxd.msg.PushPayloadType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class j1 implements IGameCallAppHandler {

    @NotNull
    private final String a;

    public j1() {
        this.a = "SendGameInviteMsgHandler";
    }

    public static /* synthetic */ void a(GameMsgBean r0, String r1, Ref$ObjectRef r2, JSONObject r3, UserInfoKS r4, String r5) {
        j(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void b(String r0, j1 r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void c(j1 r0, GameMsgBean r1) {
        i(r0, r1);
    }

    private final void d(GameMsgBean r7, JSONObject r8, GameInfo r9, String r10) {
        String r0 = r7.getDescription();
        boolean r1 = false;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        String r3 = "";
        if (r2 == false) goto L15;
        Object[] r4 = new Object[1];
        String r5 = r9.getGname();
        if (r5 != null) goto L14;
        r5 = "";
    L14:
        r4[0] = r5;
        String r6 = com.yy.base.utils.x0.l(R.string.title_share_play_game_together, r4);
    L16:
        String r11 = r7.getImage();
        if (r11 != null) goto L19;
    L20:
        r1 = true;
    L21:
        if (r1 == false) goto L25;
        String r12 = r9.getIconUrl();
        if (r12 != null) goto L26;
        r12 = "";
    L26:
        boolean r13 = r7.isShowButton();
        String r14 = r7.getBtnText();
        if (r14 == null) goto L30;
        r3 = r14;
    L30:
        r8.put("inviteTitle", r10);
        r8.put("inviteContent", r6);
        r8.put("inviteImage", r12);
        r8.put("showButton", r13);
        r8.put("inviteBtnText", r3);
        return;
    L25:
        r12 = r7.getImage();
        goto L26
    L19:
        if (r11.length() != 0) goto L21;
    L15:
        r6 = r7.getDescription();
        goto L16
    L5:
        if (r0.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private final String e(String r4, String r5) {
        JSONObject r1 = com.yy.base.utils.json.a.e();
        JSONObject r2 = com.yy.base.utils.json.a.e();
        r1.put("txt", r4);     // Catch: JSONException -> L5
        r2.put("txt", r4);     // Catch: JSONException -> L5
        r1.put("imjump", r2);     // Catch: JSONException -> L5
        r1.put("payload", r5);     // Catch: JSONException -> L5
    L7:
        String r6 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "msgJson.toString()");
        return r6;
    L5:
        e = move-exception;
        com.yy.base.logger.m.l(this.a, "initImMsgContent=%s", new Object[]{e.toString()});
        goto L7
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.String] */
    private final void f(final GameMsgBean r18) {
        if (r18 != null) goto L5;
        return;
    L5:
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L8;
        com.yy.appbase.service.g0 r7 = (com.yy.appbase.service.g0) r6.U(com.yy.appbase.service.g0.class);
    L9:
        if (r7 != null) goto L11;
        return;
    L11:
        UserInfoKS r8 = r7.u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r8, "userInfoService.getUserInfo(AccountUtil.getUid())");
        if (r8.ver > 0) goto L14;
        return;
    L14:
        com.yy.hiyo.game.service.i r9 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class);
        if (r9 == null) goto L17;
        GameInfo r10 = r9.getGameInfoByGid(r18.getGameId());
    L18:
        final String r11 = com.yy.hiyo.game.framework.utils.d.c(com.yy.appbase.account.b.n(), r18.getToUserId());
        JSONObject r12 = com.yy.base.utils.json.a.e();
        final JSONObject r13 = com.yy.base.utils.json.a.e();
        if (CommonExtensionsKt.k(r18.getContent()) == false) goto L21;
        String r14 = r18.getContent();
    L28:
        final Ref$ObjectRef r15 = new Ref$ObjectRef();
        r15.element = "";
        r12.put("gameId", r18.getGameId());     // Catch: Exception -> L39
        r12.put(RemoteMessageConst.Notification.CONTENT, r14);     // Catch: Exception -> L39
        UserInfoKS r16 = r8;
        r12.put("toUserId", r18.getToUserId());     // Catch: Exception -> L37
        r12.put("fromUserId", com.yy.appbase.account.b.n());     // Catch: Exception -> L37
        r12.put("roomId", r18.getRoomId());     // Catch: Exception -> L37
        r12.put("infoPayload", r18.getInfoPayload());     // Catch: Exception -> L37
        r12.put("isShow", true);     // Catch: Exception -> L37
        if (r10 == null) goto L35;
        Intrinsics.checkNotNullExpressionValue(r12, "payloadJson");     // Catch: Exception -> L37
        Intrinsics.checkNotNullExpressionValue(r14, "text");     // Catch: Exception -> L37
        d(r18, r12, r10, r14);     // Catch: Exception -> L37
    L35:
        r13.put("fromUserId", com.yy.appbase.account.b.n());     // Catch: Exception -> L37
        r13.put("msgType", 1);     // Catch: Exception -> L37
        r13.put("type", PushPayloadType.kPushPayloadIm.getValue());     // Catch: Exception -> L37
        r13.put("gameId", r18.getGameId());     // Catch: Exception -> L37
        r13.put(RemoteMessageConst.Notification.CONTENT, r14);     // Catch: Exception -> L37
        r13.put("toUserId", r18.getToUserId());     // Catch: Exception -> L37
        r13.put("fromUserId", com.yy.appbase.account.b.n());     // Catch: Exception -> L37
        r13.put("roomId", r18.getRoomId());     // Catch: Exception -> L37
        Intrinsics.checkNotNullExpressionValue(r14, "text");     // Catch: Exception -> L37
        String r0 = r12.toString();     // Catch: Exception -> L37
        Intrinsics.checkNotNullExpressionValue(r0, "payloadJson.toString()");     // Catch: Exception -> L37
        r15.element = e(r14, r0);     // Catch: Exception -> L37
        com.yy.base.logger.m.l(this.a, "sendImMsg payloadJson=%s", new Object[]{r12.toString()});     // Catch: Exception -> L37
    L42:
        final UserInfoKS r17 = r16;
        final String r19 = r14;
        com.yy.base.taskexecutor.u.q(new i1(r18, r11, r15, r13, r17, r19));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "start_game_invite_click").p("gid", r18.getGameId()).p("invite_source", "3").p("invite_type", "2"));
        return;
    L37:
        e = e;
    L41:
        com.yy.base.logger.m.l(this.a, e.toString(), new Object[0]);
    L39:
        e = e;
        r16 = r8;
        goto L41
    L21:
        Object[] r110 = new Object[1];
        if (r10 == null) goto L24;
        String r111 = r10.getGname();
    L25:
        if (r111 != null) goto L27;
        r111 = "";
    L27:
        r110[0] = r111;
        r14 = com.yy.base.utils.x0.l(R.string.title_share_invite_play_game, r110);
        goto L28
    L24:
        r111 = null;
        goto L25
    L17:
        r10 = null;
        goto L18
    L8:
        r7 = null;
        goto L9
    }

    private final void g(final String r4) {
        com.yy.base.logger.m.l(this.a, "sendImMsg reqJson=%s", new Object[]{r4});
        com.yy.base.taskexecutor.u.q(new g1(r4, this));
    }

    private static final void h(String r3, final j1 r4) {
        Intrinsics.checkNotNullParameter(r3, "$reqJson");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        final GameMsgBean r5 = (GameMsgBean) com.yy.base.utils.json.a.j(r3, GameMsgBean.class);
        if (r5 == null) goto L5;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "6").p("gid", r5.getGameId()).p("act_uid", String.valueOf(r5.getToUserId())));
    L5:
        com.yy.base.taskexecutor.u.W(new h1(r4, r5));
    }

    private static final void i(j1 r1, GameMsgBean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void j(GameMsgBean r10, String r11, Ref$ObjectRef r12, JSONObject r13, UserInfoKS r14, String r15) {
        Intrinsics.checkNotNullParameter(r12, "$content");
        Intrinsics.checkNotNullParameter(r14, "$myUserInfo");
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r16 = com.yy.hiyo.im.n.a.t(r10.getToUserId(), MsgInnerType.kMsgInnerIMJump.getValue(), r11, (String) r12.element, r13.toString(), com.yy.appbase.util.x.a(r14.nick, 7) + r15);
        if (ServiceManagerProxy.d() == null) goto L12;
        com.yy.appbase.service.c0 r17 = ServiceManagerProxy.d();
        if (r17 == null) goto L13;
        com.yy.hiyo.im.r r18 = (com.yy.hiyo.im.r) r17.U(com.yy.hiyo.im.r.class);
        if (r18 == null) goto L14;
        com.yy.hiyo.im.l r19 = r18.wx();
        if (r19 == null) goto L15;
        r19.c((com.yy.hiyo.im.base.m) r16.first, (ImMessageDBBean) r16.second, null);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        g((String) r2);
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.sendImMsg;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.sendMsgInGame";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
