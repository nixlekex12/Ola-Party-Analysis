package com.yy.hiyo.channel.plugins.multivideo;

import android.os.Build;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.s7;
import com.yy.appbase.unifyconfig.config.t7;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.multivideo.business.seat.MultiVideoSeatPresenter;
import com.yy.mediaservice.d0;
import com.yy.mediaservice.rtc.bean.PreviewMode;
import com.yy.mediaservice.rtc.bean.PreviewQuality;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MultiVideoStreamingPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final b h;
    private boolean i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.mediaservice.rtc.callback.f {
        final /* synthetic */ MultiVideoStreamingPresenter a;

        b(MultiVideoStreamingPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void P() {
            super.P();
            MultiVideoSeatPresenter r1 = (MultiVideoSeatPresenter) this.a.getPresenter(MultiVideoSeatPresenter.class);
            boolean r2 = true;
            if (r1 != null) goto L5;
        L7:
            r2 = false;
        L8:
            if (r2 == true) goto L12;
            int r0 = com.yy.hiyo.voice.base.channelvoice.c.a.a().getInt("mask_id", -1);
            if (r0 == (-1)) goto L16;
            com.hgrouter.service.b r3 = ServiceManagerProxy.getService(com.yy.hiyo.videoeffect.orangefilter.a.class);
            Intrinsics.checkNotNullExpressionValue(r3, "getService(IOrangeFilterService::class.java)");
            com.yy.hiyo.videoeffect.orangefilter.a.C2430a.a((com.yy.hiyo.videoeffect.orangefilter.a) r3, r0, null, 2, null);
        L16:
            com.yy.mediaservice.room.a r4 = this.a.getChannel().D3().N8();
            if (r4 == null) goto L20;
            r4.k0(this);
            return;
        L20:
            return;
        L12:
            MultiVideoSeatPresenter r5 = (MultiVideoSeatPresenter) this.a.getPresenter(MultiVideoSeatPresenter.class);
            if (r5 == null) goto L16;
            r5.wh(false);
            goto L16
        L5:
            if (r1.mh() != true) goto L7;
            goto L7
        }
    }

    static {
        j = new a(null);
    }

    public MultiVideoStreamingPresenter() {
        this.h = new b(this);
    }

    private final boolean jf() {
        com.yy.base.logger.m.l("MultiVideoStreamingPresenter", "getEnableBuffer:" + Build.MODEL, new Object[0]);
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.MULTIVIDEO_ENABLE_BUFFER_DEVICES_CONFIG);
        if ((r0 instanceof s7) == false) goto L28;
        s7 r1 = (s7) r0;
        t7 r2 = r1.b();
        if (r2 != null) goto L7;
    L9:
        boolean r3 = false;
    L10:
        if (r3 == false) goto L12;
        return false;
    L12:
        t7 r4 = r1.b();
        if (r4 == null) goto L22;
        List<String> r5 = r4.a();
        if (r5 == null) goto L22;
        Iterator<T> r6 = r5.iterator();
    L18:
        if (r6.hasNext() == false) goto L22;
        String r7 = ((String) r6.next()).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toLowerCase()");
        String r8 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r8, "MODEL");
        String r9 = r8.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase()");
        if (r7.equals(r9) == false) goto L18;
        return true;
    L22:
        Iterator<T> r10 = s7.b.a().iterator();
    L24:
        if (r10.hasNext() == false) goto L28;
        String r11 = ((String) r10.next()).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r11, "this as java.lang.String).toLowerCase()");
        String r12 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(r12, "MODEL");
        String r13 = r12.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r13, "this as java.lang.String).toLowerCase()");
        if (r11.equals(r13) == false) goto L24;
        return true;
    L7:
        if (r2.b() == true) goto L9;
        r3 = true;
    L28:
        return false;
    }

    public final void kf(@NotNull ViewGroup r5, @NotNull PreviewQuality r6) {
        Intrinsics.checkNotNullParameter(r5, "previewView");
        Intrinsics.checkNotNullParameter(r6, "quality");
        com.yy.base.logger.m.l("MultiVideoStreamingPresenter", "startLive quality[" + r6 + "] streaming[" + this.i + "] " + r5, new Object[0]);
        if (this.i == false) goto L6;
        return;
    L6:
        if (jf() == false) goto L10;
        JSONObject r0 = com.yy.base.utils.json.a.e().put("enableVideoPublishBufferProcess", true);
        com.yy.mediaservice.room.a r2 = getChannel().D3().N8();
        if (r2 == null) goto L10;
        String r1 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObject.toString()");
        r2.setParameters(r1);
    L10:
        com.yy.mediaservice.room.a r3 = getChannel().D3().N8();
        if (r3 == null) goto L13;
        r3.S(this.h);
    L13:
        this.i = true;
        ((d0) ServiceManagerProxy.getService(d0.class)).TE(r5, new com.yy.mediaservice.rtc.bean.b.a(e()).e(PreviewMode.MULTI_CONNECT).f(true).d(true).g(r6).a());
    }

    public final void lf(@NotNull PreviewQuality r4) {
        Intrinsics.checkNotNullParameter(r4, "quality");
        com.yy.base.logger.m.l("MultiVideoStreamingPresenter", "updateQuality " + r4, new Object[0]);
        ((d0) ServiceManagerProxy.getService(d0.class)).NB(r4);
    }

    public final void stopLive() {
        com.yy.base.logger.m.l("MultiVideoStreamingPresenter", "stopLive", new Object[0]);
        this.i = false;
        ((d0) ServiceManagerProxy.getService(d0.class)).ON();
        if (jf() == false) goto L8;
        JSONObject r1 = com.yy.base.utils.json.a.e().put("enableVideoPublishBufferProcess", false);
        com.hgrouter.service.b r2 = ServiceManagerProxy.getService(com.yy.mediaservice.x.class);
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IMediaComponent::class.java)");
        com.yy.mediaservice.room.a r0 = com.yy.mediaservice.x.a.a((com.yy.mediaservice.x) r2, e(), false, 2, null);
        if (r0 == null) goto L9;
        String r3 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "jsonObject.toString()");
        r0.setParameters(r3);
        return;
    L9:
        return;
    }
}
