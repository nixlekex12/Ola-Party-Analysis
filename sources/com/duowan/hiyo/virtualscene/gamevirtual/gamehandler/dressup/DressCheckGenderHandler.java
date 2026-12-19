package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup;

import androidx.annotation.Keep;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DressCheckGenderHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    @NotNull
    private final String c;
    private boolean d;

    @NotNull
    private final j e;

    @Keep
    private static final class Data {
        private final int gender;

        public Data(int r1) {
            this.gender = r1;
        }

        public final int getGender() {
            return this.gender;
        }
    }

    public DressCheckGenderHandler(@NotNull VirtualSceneMvpContext r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "cid");
        super(r2);
        this.b = r2;
        this.c = r3;
        this.e = k.b(DressCheckGenderHandler$callbackList$2.INSTANCE);
    }

    public static final /* synthetic */ List b(DressCheckGenderHandler r0) {
        return r0.e();
    }

    public static final /* synthetic */ void c(DressCheckGenderHandler r0, boolean r1) {
        r0.d = r1;
    }

    private final void d(IComGameCallAppCallBack r3) {
        e().add(r3);
        if (this.d == false) goto L6;
        m.l("FTDressCheckGenderHandler", "last call is no finish", new Object[0]);
        return;
    L6:
        this.d = true;
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).aD(this.c, new DressCheckGenderHandler$checkGender$1(this));
    }

    private final List<IComGameCallAppCallBack> e() {
        return (List) this.e.getValue();
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "reqJson");
        Intrinsics.checkNotNullParameter(r3, "callback");
        d(r3);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.dressCheckGender";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.dressCheckGender.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
