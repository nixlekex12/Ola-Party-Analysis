package com.yy.hiyo.game.framework.module.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.service.callback.j;
import com.yy.hiyo.proto.r;
import ikxd.appweb.AppWeb;
import ikxd.appweb.TransMsgToServerReq;
import ikxd.appweb.TransMsgToWebReq;
import ikxd.appweb.Uri;
import java.util.Collections;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final enum GameJsModel extends Enum<GameJsModel> {
    private static final /* synthetic */ GameJsModel[] $VALUES = null;
    public static final GameJsModel instance = null;
    GameModel mGameModel;
    private ConcurrentLinkedQueue<j> mPKGameListener;
    com.yy.hiyo.proto.callback.f notify;

    class a extends com.yy.hiyo.proto.callback.d<AppWeb> {
        final /* synthetic */ GameJsModel d;

        a(GameJsModel r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((AppWeb) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        public void m(@Nullable AppWeb r1) {
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<AppWeb> {
        final /* synthetic */ GameJsModel d;

        b(GameJsModel r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((AppWeb) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        public void m(@Nullable AppWeb r1) {
        }
    }

    class c implements com.yy.hiyo.proto.callback.f<AppWeb> {
        final /* synthetic */ GameJsModel a;

        c(GameJsModel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull AppWeb r5) {
            m.l("GameJsModel", "IKXD_APPWEB_notify", new Object[0]);
            if (r5.uri != Uri.kUriTransMsgToWebNotify) goto L6;
            m.l("GameJsModel", "kUriTransMsgToWebNotify_have receive", new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "ikxd_appweb_d";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((AppWeb) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        GameJsModel r0 = new GameJsModel("instance", 0);
        instance = r0;
        $VALUES = new GameJsModel[]{r0};
    }

    private GameJsModel(String r1, int r2) {
        super(r1, r2);
        this.mPKGameListener = new ConcurrentLinkedQueue();
        this.notify = new c(this);
    }

    public static GameJsModel valueOf(String r1) {
        return (GameJsModel) Enum.valueOf(GameJsModel.class, r1);
    }

    public static GameJsModel[] values() {
        return (GameJsModel[]) $VALUES.clone();
    }

    public void addPKGameListener(j r2) {
        if (this.mPKGameListener != null) goto L5;
        this.mPKGameListener = new ConcurrentLinkedQueue();
    L5:
        this.mPKGameListener.add(r2);
    }

    public void pkGameSendReq(String r4, String r5) {
        m.l("GameJsModel", "pkGameSendReq type:" + r4 + "--jsonString:" + r5, new Object[0]);
        r.o().G(new AppWeb.Builder().header(r.o().l("ikxd_appweb_d")).uri(Uri.kUriTransMsgToServerReq).trans_msg_to_server_req(new TransMsgToServerReq.Builder().type(r4).context(r5).build()).build(), new a(this));
    }

    public void registerWebMsgNotify(GameModel r2) {
        this.mGameModel = r2;
        r.o().B(this.notify);
    }

    public void transMsgToWebReq(String r5, String r6) {
        GameModel r0 = this.mGameModel;
        if (r0 != null) goto L5;
    L9:
        m.l("GameJsModel", "transMsgToWebReq info=null", new Object[0]);
        return;
    L5:
        if (r0.getOtherInfo() == null) goto L9;
        m.l("GameJsModel", "transMsgToWebReq type" + r5 + "--jsonString" + r6, new Object[0]);
        r.o().G(new AppWeb.Builder().header(r.o().l("ikxd_appweb_d")).uri(Uri.kUriTransMsgToWebReq).trans_msg_to_web_req(new TransMsgToWebReq.Builder().uids(Collections.singletonList(Long.valueOf(this.mGameModel.getOtherInfo().uid))).type(r5).context(r6).build()).build(), new b(this));
    }

    public void unRegisterWebMsgNotify() {
        this.mGameModel = null;
        r.o().S(this.notify);
    }
}
