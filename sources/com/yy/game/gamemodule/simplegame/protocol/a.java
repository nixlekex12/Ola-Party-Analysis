package com.yy.game.gamemodule.simplegame.protocol;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.f;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.framework.core.k;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.proto.r;
import common.ERet;
import common.Header;
import ikxd.pkgame.IKXDPKGameUri;
import ikxd.pkgame.IKXDPkGameProto;
import ikxd.pkgame.PPkGameGameResource;
import ikxd.pkgame.PPkGameSinglePlayerGameReq;
import ikxd.pkgame.PPkGameSinglePlayerGameRes;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a extends k {
    private d a;
    private com.yy.hiyo.proto.callback.d<IKXDPkGameProto> b;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.protocol.a$a, reason: collision with other inner class name */
    class C0913a implements INetRespCallback<Void> {
        final /* synthetic */ a a;

        C0913a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(g r2, Exception r3, int r4) {
            m.c("SimpleGameProtoController", "[reportSingleGameStart]", r3, new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r1, BaseResponseBean<Void> r2, int r3) {
            m.l("SimpleGameProtoController", "[reportSingleGameStart] response: %s", new Object[]{r1});
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ a d;

        b(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        public void m(@Nullable IKXDPkGameProto r3) {
            if (r3 != null) goto L5;
            return;
        L5:
            if (c.a[r3.uri.ordinal()] != 1) goto L9;
            a.tO(this.d, r3.header, r3.single_player_game_res);
            return;
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[IKXDPKGameUri.values().length];
            a = r0;
            r0[IKXDPKGameUri.kUriIKXDPKGameSinglePlayerGameRes.ordinal()] = 1;     // Catch: NoSuchFieldError -> L5
            return;
        }
    }

    private static class d {
        public long a;
        public String b;
        public com.yy.game.gamemodule.simplegame.protocol.callback.a c;

        private d() {
        }

        /* synthetic */ d(C0913a r1) {
            this();
        }

        public void a(int r3, String r4, String r5) {
            com.yy.game.gamemodule.simplegame.protocol.callback.a r0 = this.c;
            if (r0 == null) goto L6;
            r0.Cn(r3, this.b, r4, r5);
            return;
        }
    }

    public a(com.yy.framework.core.m r1) {
        super(r1);
        this.b = new b(this);
    }

    static /* synthetic */ void tO(a r0, Header r1, PPkGameSinglePlayerGameRes r2) {
        r0.wO(r1, r2);
    }

    @NonNull
    private UserInfoKS vO() {
        return ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
    }

    private void wO(Header r8, PPkGameSinglePlayerGameRes r9) {
        if (r8 == null) goto L24;
        if (r9 == null) goto L24;
        m.l("SimpleGameProtoController", "[onGetSingleGameUrl] result: %d, seqId: %d", new Object[]{r8.code, r8.seqid});
        d r2 = this.a;
        if (r2 != null) goto L9;
    L22:
        m.d("SimpleGameProtoController", "[onGetSingleGameUrl] not match req", new Object[0]);
        return;
    L9:
        if (r2.a != r8.seqid.longValue()) goto L22;
        String r4 = "";
        if (r8.code.longValue() != ERet.kRetSuccess.getValue()) goto L20;
        PPkGameGameResource r10 = r9.resource;
        if (r10 != null) goto L15;
        String r0 = "";
    L16:
        if (r10 == null) goto L19;
        r4 = r10.roomId;
    L19:
        String r11 = r4;
        r4 = r0;
    L21:
        this.a.a(r8.code.intValue(), r4, r11);
        this.a = null;
        return;
    L15:
        r0 = r10.url;
        goto L16
    L20:
        r11 = "";
    L24:
        m.d("SimpleGameProtoController", "[onGetSingleGameUrl] wrong res, something null", new Object[0]);
    }

    public void uO() {
        this.a = null;
    }

    public void xO(GameModel r7, String r8) {
        HashMap r0 = new HashMap();
        String r1 = "";
        if (r7 != null) goto L5;
    L11:
        String r2 = "";
    L12:
        r0.put("gameId", r2);
        r0.put("roomId", r8);
        if (r7 != null) goto L15;
        return;
    L15:
        if (r7.getGameInfo() == null) goto L25;
        int r9 = r7.getGameInfo().getGameMode();
        if (r9 != 3) goto L20;
        r1 = "/single/join";
    L22:
        HttpUtil.httpReq(UriProvider.r0() + r1, r0, 2, new C0913a(this));
        return;
    L20:
        if (r9 != 6) goto L22;
        r1 = "/gameRoom/join";
        goto L22
    L25:
        return;
    L5:
        if (r7.getGameInfo() == null) goto L11;
        r2 = r7.getGameInfo().getGid();
        m.l("SimpleGameProtoController", "[reportSingleGameStart] gameId: %s", new Object[]{r2});
        Object r3 = v.r().m(com.yy.hiyo.game.a.C1819a.a, r7);
        if ((r3 instanceof Boolean) == false) goto L12;
        if (((Boolean) r3).booleanValue() == false) goto L12;
        r0.put("isActivity", "true");
        r0.put("activityMethodUri", (String) v.r().m(com.yy.hiyo.game.a.C1819a.b, r7));
        goto L12
    }

    public void yO(String r9, String r10, String r11, String r12, boolean r13, com.yy.game.gamemodule.simplegame.protocol.callback.a r14) {
        m.l("SimpleGameProtoController", "[sendGetSingleGameUrl] gameId: %s", new Object[]{r9});
        if (TextUtils.isEmpty(r9) == true) goto L20;
        UserInfoKS r0 = vO();
        d r3 = new d(null);
        this.a = r3;
        r3.b = r9;
        r3.c = r14;
        if (r0 != null) goto L7;
    L18:
        m.d("SimpleGameProtoController", "[sendGetSingleGameUrl] can not get user info", new Object[0]);
        this.a.a(ERet.kRetErrParameter.getValue(), "", "");
        return;
    L7:
        if (r0.ver <= 0) goto L18;
        PPkGameSinglePlayerGameReq.Builder r4 = new PPkGameSinglePlayerGameReq.Builder().game_id(r9);
        String r5 = r0.nick;
        if (r5 != null) goto L11;
        r5 = "";
    L11:
        PPkGameSinglePlayerGameReq.Builder r6 = r4.nick(r5);
        String r7 = r0.avatar;
        if (r7 != null) goto L14;
        r7 = "";
    L14:
        PPkGameSinglePlayerGameReq.Builder r1 = r6.avatar_url(r7).sex(Long.valueOf(r0.sex));
        if (r10 != null) goto L17;
        r10 = "";
    L17:
        PPkGameSinglePlayerGameReq.Builder r15 = r1.room_id(r10).create_nx(Boolean.valueOf(r13));
        r15.source(r12);
        PPkGameSinglePlayerGameReq r16 = r15.build();
        Header r17 = r.o().l("ikxd_pkgame_d");
        this.a.a = r17.seqid.longValue();
        m.l("SimpleGameProtoController", "[sendGetSingleGameUrl] gameId: %s, seqId: %d", new Object[]{r9, r17.seqid});
        r.o().G(new IKXDPkGameProto.Builder().header(r17).uri(IKXDPKGameUri.kUriIKXDPKGameSinglePlayerGameReq).single_player_game_req(r16).build(), this.b);
        return;
    }
}
