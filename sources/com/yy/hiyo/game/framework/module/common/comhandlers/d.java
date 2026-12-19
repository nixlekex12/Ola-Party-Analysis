package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.app.Activity;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.framework.core.player.u a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Object a;
        final /* synthetic */ d b;

        public a(Object r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if ((this.a instanceof String) == false) goto L24;
            JSONObject r0 = new JSONObject((String) this.a);
            int r1 = r0.getInt("type");
            int r2 = r0.getInt("showTime");
            String r3 = r0.getString("toastContent");
            if (com.yy.base.taskexecutor.u.O() == false) goto L22;
            int r4 = 0;
            if (r1 == 0) goto L17;
            if (r1 != 1) goto L10;
            if (r2 == 0) goto L16;
            r4 = 1;
        L16:
            com.yy.appbase.ui.toast.h.c(r3, r4);
            return;
        L10:
            if (r1 != 2) goto L28;
            com.yy.framework.core.v.r().e(com.yy.framework.core.d.SHOW_CENTER_TOAST, r3);
            return;
        L28:
            return;
        L17:
            Activity r5 = this.b.a().getContext();
            if (r2 == 0) goto L21;
            r4 = 1;
        L21:
            ToastUtils.q(r5, r3, r4);
            return;
        L22:
            com.yy.base.taskexecutor.u.W(new b(r1, this.b, r3, r2));
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ d b;
        final /* synthetic */ String c;
        final /* synthetic */ int d;

        public b(int r1, d r2, String r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int r0 = this.a;
            int r1 = 0;
            if (r0 == 0) goto L14;
            if (r0 != 1) goto L6;
            String r2 = this.c;
            if (this.d == 0) goto L13;
            r1 = 1;
        L13:
            com.yy.appbase.ui.toast.h.c(r2, r1);
            return;
        L6:
            if (r0 != 2) goto L22;
            com.yy.framework.core.v.r().e(com.yy.framework.core.d.SHOW_CENTER_TOAST, this.c);
            return;
        L22:
            return;
        L14:
            Activity r3 = this.b.a().getContext();
            String r4 = this.c;
            if (this.d == 0) goto L18;
            r1 = 1;
        L18:
            ToastUtils.q(r3, r4, r1);
        }
    }

    public d(@NotNull com.yy.hiyo.game.framework.core.player.u r2) {
        Intrinsics.checkNotNullParameter(r2, "mCallback");
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.game.framework.core.player.u a() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        if (com.yy.base.taskexecutor.u.O() == false) goto L6;
        com.yy.base.taskexecutor.u.S(new a(r4, this));
        return;
    L6:
        if ((r4 instanceof String) == false) goto L28;
        JSONObject r6 = new JSONObject((String) r4);
        int r7 = r6.getInt("type");
        int r0 = r6.getInt("showTime");
        String r8 = r6.getString("toastContent");
        if (com.yy.base.taskexecutor.u.O() == false) goto L25;
        int r1 = 0;
        if (r7 == 0) goto L20;
        if (r7 != 1) goto L13;
        if (r0 == 0) goto L19;
        r1 = 1;
    L19:
        com.yy.appbase.ui.toast.h.c(r8, r1);
        return;
    L13:
        if (r7 != 2) goto L32;
        com.yy.framework.core.v.r().e(com.yy.framework.core.d.SHOW_CENTER_TOAST, r8);
        return;
    L32:
        return;
    L20:
        Activity r9 = a().getContext();
        if (r0 == 0) goto L24;
        r1 = 1;
    L24:
        ToastUtils.q(r9, r8, r1);
        return;
    L25:
        com.yy.base.taskexecutor.u.W(new b(r7, this, r8, r0));
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.showToast;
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
        return "hg.showToast";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
