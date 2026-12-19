package com.yy.hiyo.game.base.wrapper;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.service.bean.n;
import com.yy.hiyo.game.service.callback.p;
import com.yy.hiyo.game.service.callback.q;
import com.yy.hiyo.game.service.f;
import com.yy.hiyo.game.service.protocol.a;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class OpenGameWrapper {
    private IGameFuncRegister funcRegister;
    private q iOpenGameFunc;
    private n mContext;
    private a mGameLifeExt;
    private a mGameLifeWrapperInner;
    private final c0 serviceManager;

    public interface IGameFuncRegister {
        void registerGameFunc(q r1);
    }

    public OpenGameWrapper() {
        this(ServiceManagerProxy.d());
    }

    public OpenGameWrapper(c0 r3) {
        this.mGameLifeWrapperInner = new AnonymousClass1(this);
        this.funcRegister = null;
        this.serviceManager = r3;
        if (r3 == null) goto L5;
        return;
    L5:
        if (g.f == true) goto L8;
        m.d("OpenGameWrapper", "service manager can not be null", new Object[0]);
        return;
    L8:
        throw new RuntimeException("service manager can not be null");
    }

    static /* synthetic */ n access$000(OpenGameWrapper r0) {
        return r0.mContext;
    }

    static /* synthetic */ n access$002(OpenGameWrapper r0, n r1) {
        r0.mContext = r1;
        return r1;
    }

    static /* synthetic */ a access$100(OpenGameWrapper r0) {
        return r0.mGameLifeExt;
    }

    static /* synthetic */ q access$202(OpenGameWrapper r0, q r1) {
        r0.iOpenGameFunc = r1;
        return r1;
    }

    public void appCallGameWithType(String r2, Map<String, Object> r3, int r4, int r5) {
        q r0 = this.iOpenGameFunc;
        if (r0 == null) goto L6;
        r0.a(r2, r3, r4, r5);
        return;
    }

    public void callGameWithCallback(String r2, AppNotifyGameDefine r3, IAppCallGameCallback r4) {
        q r0 = this.iOpenGameFunc;
        if (r0 == null) goto L6;
        r0.appCallGameWithCallback(r2, r3, r4);
        return;
    }

    public void exitGame() {
        q r0 = this.iOpenGameFunc;
        if (r0 == null) goto L6;
        r0.r();
        return;
    }

    @Nullable
    public p getMetaBoltProxy() {
        q r0 = this.iOpenGameFunc;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.b();
    }

    public void notifyGameWithOutRegister(String r2, AppNotifyGameDefine r3) {
        q r0 = this.iOpenGameFunc;
        if (r0 == null) goto L6;
        r0.c(r2, r3);
        return;
    }

    public void onDetach() {
        q r1 = this.iOpenGameFunc;
        if (r1 != null) goto L5;
    L7:
        this.iOpenGameFunc = null;
        this.funcRegister = null;
        if (this.serviceManager.U(f.class) == null) goto L11;
        ((f) this.serviceManager.U(f.class)).unRegisterGameLifecycle(this.mGameLifeWrapperInner);
        return;
    L11:
        return;
    L5:
        if (r1.e() == null) goto L7;
        this.iOpenGameFunc.e().onDetach(this.mContext);
        goto L7
    }

    public void onHide() {
        q r0 = this.iOpenGameFunc;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.e() == null) goto L9;
        this.iOpenGameFunc.e().onHide();
        return;
    }

    public void onShow() {
        q r0 = this.iOpenGameFunc;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.e() == null) goto L9;
        this.iOpenGameFunc.e().onShow();
        return;
    }

    public boolean startGame(a r5, n r6) {
        c0 r1 = this.serviceManager;
        if (r1 != null) goto L6;
        return false;
    L6:
        if (r1.U(f.class) == null) goto L8;
        ((f) this.serviceManager.U(f.class)).registerGameLifecycle(this.mGameLifeWrapperInner);
    L8:
        this.mContext = r6;
        this.mGameLifeExt = r5;
        GameInfo r7 = r6.getGameInfo();
        if (this.funcRegister != null) goto L11;
        this.funcRegister = new AnonymousClass2(this);
    L11:
        this.mContext.a = this.funcRegister;
        if (((f) this.serviceManager.U(f.class)).Yx(r7, this.mContext) != 0) goto L14;
        boolean r8 = true;
    L15:
        m.l("OpenGameWrapper", "join game ,game info:%s, success:%b", new Object[]{r7, Boolean.valueOf(r8)});
        return r8;
    L14:
        r8 = false;
        goto L15
    }
}
