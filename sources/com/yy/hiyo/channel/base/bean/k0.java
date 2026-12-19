package com.yy.hiyo.channel.base.bean;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private IMConfigData a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.IM_COMMON_CONFIG);
            if ((r0 instanceof k0) == false) goto L8;
            IMConfigData r1 = ((k0) r0).a();
            if (r1 != null) goto L7;
            return true;
        L7:
            return r1.getShareSmallCallNeedPush();
        L8:
            return true;
        }
    }

    static {
        b = new a(null);
    }

    public k0() {
    }

    @Nullable
    public final IMConfigData a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.IM_COMMON_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 == null) goto L7;
        IMConfigData r4 = (IMConfigData) com.yy.base.utils.json.a.j(r3, IMConfigData.class);
        if (r4 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r4, "parseJsonObject(it, IMConfigData::class.java)");
        this.a = r4;
        com.yy.base.logger.m.l("GiftSvgaIntervalConfig", "parseConfig", new Object[0]);
        return;
    L8:
        return;
    }
}
