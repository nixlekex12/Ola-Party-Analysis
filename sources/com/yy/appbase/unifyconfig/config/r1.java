package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class r1 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private s1 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_PARTY_3D_PLUGIN_SWITCH_CONFIG);
            if ((r0 instanceof r1) == false) goto L8;
            s1 r1 = r1.a((r1) r0);
            if (r1 != null) goto L7;
            return false;
        L7:
            return r1.a();
        L8:
            return false;
        }

        public final boolean b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_PARTY_3D_PLUGIN_SWITCH_CONFIG);
            if ((r0 instanceof r1) == false) goto L8;
            s1 r1 = r1.a((r1) r0);
            if (r1 != null) goto L7;
            return true;
        L7:
            return r1.b();
        L8:
            return true;
        }

        public final long c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_PARTY_3D_PLUGIN_SWITCH_CONFIG);
            if ((r0 instanceof r1) == false) goto L8;
            s1 r1 = r1.a((r1) r0);
            if (r1 != null) goto L7;
            return 0;
        L7:
            return r1.d();
        L8:
            return 0;
        }

        @JvmStatic
        public final boolean d() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_PARTY_3D_PLUGIN_SWITCH_CONFIG);
            if ((r0 instanceof r1) == false) goto L8;
            s1 r1 = r1.a((r1) r0);
            if (r1 != null) goto L7;
            return false;
        L7:
            return r1.c();
        L8:
            return false;
        }
    }

    static {
        b = new a(null);
    }

    public r1() {
    }

    public static final /* synthetic */ s1 a(r1 r0) {
        return r0.a;
    }

    private final void b(String r5) {
        this.a = (s1) com.yy.base.utils.json.a.j(r5, s1.class);     // Catch: Exception -> L12
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("ChannelParty3dPluginSwitchConfig", "ChannelParty3dPluginSwitchConfig " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L6:
        Object[] r3 = new Object[1];     // Catch: Exception -> L12
        if (r5 == null) goto L9;
        Integer r6 = Integer.valueOf(r5.length());     // Catch: Exception -> L12
    L10:
        r3[0] = r6;     // Catch: Exception -> L12
        com.yy.base.logger.m.l("ChannelParty3dPluginSwitchConfig", "ChannelParty3dPluginSwitchConfig:%d", r3);     // Catch: Exception -> L12
        return;
    L9:
        r6 = null;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("ChannelParty3dPluginSwitchConfig", "parseConfig error, " + e, new Object[0]);
    }

    @JvmStatic
    public static final boolean c() {
        return b.d();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_PARTY_3D_PLUGIN_SWITCH_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        com.yy.base.logger.m.l("ChannelParty3dPluginSwitchConfig", "parseConfig configs null", new Object[0]);
        return;
    L12:
        b(r3);
        return;
    L5:
        if (kotlin.text.h.C(r3) == true) goto L8;
        r1 = false;
        goto L9
    }
}
