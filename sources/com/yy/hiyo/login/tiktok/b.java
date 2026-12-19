package com.yy.hiyo.login.tiktok;

import androidx.lifecycle.u;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.appbase.service.TikTokData;
import com.yy.appbase.service.e0;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements e0 {

    @NotNull
    private final TikTokData a;

    @NotNull
    private final u<DeepLinkBundle> b;

    public b() {
        this.a = new TikTokData();
        u<DeepLinkBundle> r0 = new a(this);
        this.b = r0;
        d().initFromSettingFlag();
        m.l("FTLoginTikTok.TikTokService", "init " + d(), new Object[0]);
        DeepLinkService.a.C(r0);
    }

    public static /* synthetic */ void b(b r0, DeepLinkBundle r1) {
        c(r0, r1);
    }

    private static final void c(b r5, DeepLinkBundle r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        m.l("FTLoginTikTok.TikTokService", "deepLink onChanged " + r6 + ", moduleData.isFromDeepLink " + r5.d().isFromDeepLink() + ",has SettingFlags: " + d1.e("tt_is_from_deeplink") + ", mediaSource " + r6.getMediaSource(), new Object[0]);
        if (d1.e("tt_is_from_deeplink") == true) goto L6;
        r5.d().setFromDeepLink(Intrinsics.c("bytedanceglobal_int", r6.getMediaSource()));
        d1.u("tt_is_from_deeplink", r5.d().isFromDeepLink());
        m.l("FTLoginTikTok.TikTokService", "deepLink onChanged, set isFromDeepLink " + r5.d().isFromDeepLink(), new Object[0]);
        return;
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ e M() {
        return d();
    }

    @NotNull
    public TikTokData d() {
        return this.a;
    }
}
