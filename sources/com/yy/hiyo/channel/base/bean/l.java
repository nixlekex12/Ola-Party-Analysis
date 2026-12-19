package com.yy.hiyo.channel.base.bean;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class l extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final BssCode c = null;

    @NotNull
    private ChannelCommonConfig a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            ChannelCommonConfig r0 = e();
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.getAutoLeave3dparty();
        }

        public final long b() {
            ChannelCommonConfig r0 = e();
            if (r0 != null) goto L7;
            return 500;
        L7:
            return r0.getCaptureVolumeInterval();
        }

        public final boolean c() {
            ChannelCommonConfig r0 = e();
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.getDefaultCreateFamilyNeedApproval();
        }

        @NotNull
        public final BssCode d() {
            return l.a();
        }

        @Nullable
        public final ChannelCommonConfig e() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(d());
            if ((r0 instanceof l) == true) goto L7;
            return null;
        L7:
            return ((l) r0).c();
        }

        public final long f() {
            ChannelCommonConfig r0 = e();
            if (r0 != null) goto L7;
            return 300;
        L7:
            return r0.getFinalPresenterDelayTime();
        }

        public final boolean g() {
            ChannelCommonConfig r0 = e();
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.getEnableLazyLoadCalculatorView();
        }

        public final boolean h() {
            ChannelCommonConfig r0 = e();
            if (r0 != null) goto L7;
            return true;
        L7:
            return r0.getEnableAecQualityFirst();
        }

        public final boolean i() {
            ChannelCommonConfig r0 = e();
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.getEnableAgc();
        }

        public final long j() {
            ChannelCommonConfig r0 = e();
            if (r0 != null) goto L7;
            return 400;
        L7:
            return r0.getMinEntryChannelIntervalLimit();
        }

        public final long k() {
            ChannelCommonConfig r0 = e();
            if (r0 != null) goto L7;
            return 500;
        L7:
            return r0.getPlayVolumeInterval();
        }

        public final long l() {
            ChannelCommonConfig r0 = e();
            if (r0 != null) goto L7;
            return 3000;
        L7:
            return r0.getValidEntryChannelIntervalLimit();
        }
    }

    static {
        b = new a(null);
        c = BssCode.CHANNEL_COMMON;
    }

    public l() {
        this.a = new ChannelCommonConfig();
    }

    public static final /* synthetic */ BssCode a() {
        return c;
    }

    @Nullable
    public final SceneAudioConfig b(int r4) {
        ArrayList<PluginAudioConfig> r0 = this.a.getPluginAudioConfigList();
        if (r0 == null) goto L12;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L12;
        PluginAudioConfig r2 = (PluginAudioConfig) r1.next();
        if (r2.getPluginmode() != r4) goto L6;
        return r2.getConfig();
    L12:
        return this.a.getDefalutPluginAudioConfig();
    }

    @NotNull
    public final ChannelCommonConfig c() {
        return this.a;
    }

    public final float d(int r4) {
        Iterator<T> r0 = this.a.getPluginDrawerTouchPercentList().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        PluginDrawerTouchPercent r1 = (PluginDrawerTouchPercent) r0.next();
        if (r1.getPluginmode() != r4) goto L4;
        return r1.getPercent();
    L10:
        return this.a.getDefalutDrawerTouchPercent();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return c;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        if (r2 == null) goto L7;
        ChannelCommonConfig r3 = (ChannelCommonConfig) com.yy.base.utils.json.a.j(r2, ChannelCommonConfig.class);
        if (r3 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r3, "parseJsonObject(it, Chan…CommonConfig::class.java)");
        this.a = r3;
        return;
    L8:
        return;
    }
}
