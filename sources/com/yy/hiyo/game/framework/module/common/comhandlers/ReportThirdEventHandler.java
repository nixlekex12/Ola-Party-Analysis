package com.yy.hiyo.game.framework.module.common.comhandlers;

import androidx.annotation.Keep;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ReportThirdEventHandler implements IGameCallAppHandler {

    @Keep
    private static final class Param {

        @NotNull
        private final String eventId;

        @NotNull
        private final Map<String, Object> map;
        private final int platform;

        public Param() {
            this.eventId = "";
            this.map = new LinkedHashMap();
        }

        @NotNull
        public final String getEventId() {
            return this.eventId;
        }

        @NotNull
        public final Map<String, Object> getMap() {
            return this.map;
        }

        public final int getPlatform() {
            return this.platform;
        }
    }

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ ReportThirdEventHandler a;
        final /* synthetic */ Object b;

        public a(ReportThirdEventHandler r1, Object r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ReportThirdEventHandler.a(this.a, (String) this.b);
        }
    }

    public ReportThirdEventHandler() {
    }

    public static final /* synthetic */ void a(ReportThirdEventHandler r0, String r1) {
        r0.b(r1);
    }

    private final void b(String r5) {
        Param r0 = (Param) com.yy.base.utils.json.a.j(r5, Param.class);
        if (r0 != null) goto L7;
        com.yy.base.logger.m.d("ReportThirdEventHandler", "report json is empty", new Object[0]);
        return;
    L7:
        if (kotlin.text.h.C(r0.getEventId()) == false) goto L10;
        com.yy.base.logger.m.d("ReportThirdEventHandler", "report json eventId is empty, json: " + r5, new Object[0]);
        return;
    L10:
        int r6 = r0.getPlatform();
        if (r6 != 1) goto L13;
        ThirdTrackEvent.Platform r7 = ThirdTrackEvent.Platform.FIREBASE;
    L17:
        com.yy.appbase.thirdreport.h.a.g(r7, new ThirdTrackEvent(r0.getEventId(), r0.getMap()));
        return;
    L13:
        if (r6 == 2) goto L15;
        r7 = ThirdTrackEvent.Platform.All;
        goto L17
    L15:
        r7 = ThirdTrackEvent.Platform.AF;
        goto L17
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == true) goto L5;
        return;
    L5:
        if (com.yy.base.taskexecutor.u.O() == false) goto L7;
        com.yy.base.taskexecutor.u.S(new a(this, r2));
        return;
    L7:
        a(this, (String) r2);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.reportThirdEvent;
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
        return "hg.reportThirdEvent";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
