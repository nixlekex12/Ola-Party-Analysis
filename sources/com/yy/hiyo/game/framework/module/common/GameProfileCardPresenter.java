package com.yy.hiyo.game.framework.module.common;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.service.g0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.core.base.BaseGamePresenter;
import com.yy.hiyo.game.framework.core.base.GameMvpContext;
import com.yy.hiyo.game.framework.module.common.comhandlers.ShowUserInfoDialogHandler;
import com.yy.hiyo.game.service.bean.j;
import com.yy.yylite.commonbase.hiido.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class GameProfileCardPresenter extends BaseGamePresenter {
    protected h i;
    private b j;
    private com.yy.hiyo.game.service.protocol.c k;

    class a extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ GameProfileCardPresenter a;

        a(GameProfileCardPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(j r1, int r2) {
            super.onGameExited(r1, r2);
            this.a.kf();
        }
    }

    public interface b {
        void b(long r1);
    }

    class c implements IGameCallAppHandler {
        ShowUserInfoDialogHandler a;
        final /* synthetic */ GameProfileCardPresenter b;

        public c(GameProfileCardPresenter r1, ShowUserInfoDialogHandler r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public <E> void callApp(E r2, IComGameCallAppCallBack r3) {
            ShowUserInfoDialogHandler r0 = this.a;
            if (r0 == null) goto L6;
            r0.callApp(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEvent() {
            return CocosProxyType.showUserInfoDialog;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEventCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public int getPriority() {
            return -1;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public String getType() {
            return "";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public String getTypeCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public boolean isBypass() {
            return false;
        }
    }

    public GameProfileCardPresenter() {
        this.k = new a(this);
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.k);
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{new ShowUserInfoDialogHandler(getMvpContext()), new c(this, new ShowUserInfoDialogHandler(getMvpContext()))};
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter
    public void hf(@NotNull GameMvpContext r2) {
        super.hf(r2);
        this.i = new h(this.c.getContext());
    }

    public void kf() {
        this.i.a();
    }

    public void lf(b r1) {
        this.j = r1;
    }

    public void mf(long r13) {
        b r0 = this.j;
        if (r0 == null) goto L5;
        r0.b(r13);
        return;
    L5:
        GameInfo r1 = Ze().getGameInfo();
        String r2 = Ze().getPlayerSessionId();
        if (r13 != com.yy.appbase.account.b.n()) goto L9;
        return;
    L9:
        if (r1.getScreenDire() != 2) goto L11;
        int r5 = 0;
    L12:
        ((g0) ef(g0.class)).rK(this.c.getContext(), r5, r13, null, true, 1, com.yy.hiyo.game.service.bean.b.a(Ze()));
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").e("mini_profile_show").p("show_source", "1").p("gid", r1.gid).p("act_id", "" + r13).q(com.yy.hiyo.game.service.bean.b.a(Ze())).p("room_id", r2));
        return;
    L11:
        r5 = 1;
        goto L12
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(@NotNull com.yy.hiyo.mvp.base.h r1) {
        hf((GameMvpContext) r1);
    }
}
