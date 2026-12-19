package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.push.tips.PushPermissionTipManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.bean.GetRelationBean;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class AddFriendHandler implements IGameCallAppHandler {

    @Nullable
    private IComGameCallAppCallBack a;

    public AddFriendHandler() {
    }

    private final void a() {
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("add_friend"));
        PushPermissionTipManager.h(PushPermissionTipManager.Source.ADD_FRIEND, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r9, @NotNull final IComGameCallAppCallBack r10) {
        Intrinsics.checkNotNullParameter(r10, "callback");
        this.a = r10;
        if ((r9 instanceof String) == false) goto L11;
        final long r6 = ((GetRelationBean) new com.google.gson.e().l((String) r9, GetRelationBean.class)).getUid();
        com.yy.appbase.service.c0 r11 = ServiceManagerProxy.d();
        if (r11 == null) goto L9;
        com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) r11.U(com.yy.hiyo.relation.base.a.class);
        if (r0 == null) goto L9;
        r0.Bd(r6, EPath.PATH_OLD_FRIENDS.getValue(), new AnonymousClass1(r6, r10), new AnonymousClass2(r6, r10));
    L9:
        a();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "5").p("act_uid", String.valueOf(r6)));
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("Add_Friend_Request"));
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.addFriend;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.addFriendCallBack;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.addFriend";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.addFriend.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
