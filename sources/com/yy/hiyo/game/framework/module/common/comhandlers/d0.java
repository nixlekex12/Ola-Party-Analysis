package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.os.Build;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 implements IGameCallAppHandler {
    public d0() {
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        JSONObject r6 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L5
        r6.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, com.yy.base.g.a());     // Catch: Exception -> L5
        r6.put("cpuName", com.yy.base.utils.u.g());     // Catch: Exception -> L5
        r6.put("cpuCoreCount", com.yy.base.utils.u.f());     // Catch: Exception -> L5
        r6.put("cpuArch", com.yy.base.utils.u.e());     // Catch: Exception -> L5
        r6.put("cpuMinFreq", com.yy.base.utils.u.p());     // Catch: Exception -> L5
        r6.put("cpuMaxFreq", com.yy.base.utils.u.o());     // Catch: Exception -> L5
        r6.put("totalMemory", com.yy.base.utils.xml.a.c());     // Catch: Exception -> L5
        r6.put("model", Build.MODEL);     // Catch: Exception -> L5
        r6.put("manufacturer", Build.MANUFACTURER);     // Catch: Exception -> L5
        r5.callGame(r6.toString());     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("GetHardwareHandler", "Exception", new Object[0]);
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
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.getHardwareMsg";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.getHardwareMsg.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
