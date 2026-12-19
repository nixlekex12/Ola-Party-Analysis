package com.yy.hiyo.share.dataprovider;

import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ShareConfig;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class b extends ShareDataProvider {
    private static final String g = null;
    private static final String h = null;
    private static final String i = null;

    class a implements com.yy.hiyo.share.base.b {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
        final /* synthetic */ b b;

        a(b r1, com.yy.hiyo.share.base.dataprovider.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.share.base.b
        public void onFail(String r2) {
            this.a.a(null);
        }

        @Override // com.yy.hiyo.share.base.b
        public void onSuccess(String r1, String r2) {
            this.a.a(r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.share.dataprovider.b$b, reason: collision with other inner class name */
    class C2316b implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
        final /* synthetic */ b b;

        C2316b(b r1, com.yy.hiyo.share.base.dataprovider.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r2) {
            this.a.a(r2);
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r2) {
            this.a.a(null);
        }
    }

    static {
        g = UriProvider.g + "/m/download.html";
        h = x0.k(R.string.share_default_title);
        i = x0.k(R.string.share_default_content);
    }

    public b() {
    }

    public static /* synthetic */ void M(com.yy.hiyo.share.download.request.a r0) {
        O(r0);
    }

    private ShareConfig.ShareConfigData N() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SHARE_CONFIG);
        if (r0 != null) goto L5;
        return null;
    L5:
        if ((r0 instanceof ShareConfig) == true) goto L7;
        return null;
    L7:
        return ((ShareConfig) r0).a(SystemUtils.f());
    }

    private static /* synthetic */ void O(com.yy.hiyo.share.download.request.a r1) {
        com.yy.hiyo.share.download.b.e().d(r1);
    }

    @Override // com.yy.hiyo.share.dataprovider.ShareDataProvider
    protected void u(com.yy.hiyo.share.base.dataprovider.a<String> r4) {
        ShareConfig.ShareConfigData r0 = N();
        if (r0 != null) goto L5;
    L7:
        DyResLoader.a.c(com.yy.hiyo.share.a.a, new C2316b(this, r4));
        return;
    L5:
        if (r.e(r0.getImageUrl()) == true) goto L7;
        String r1 = r0.getImageUrl();
        final com.yy.hiyo.share.download.request.b r5 = com.yy.hiyo.share.download.request.b.e().d(r1).b(new a(this, r4)).a();
        u.q(new com.yy.hiyo.share.dataprovider.a(r5));
    }

    @Override // com.yy.hiyo.share.dataprovider.ShareDataProvider
    protected void v(com.yy.hiyo.share.base.dataprovider.a<String> r4) {
        String r0 = i;
        ShareConfig.ShareConfigData r1 = N();
        if (r1 != null) goto L5;
    L7:
        r4.a(r0);
        return;
    L5:
        if (r.e(r1.getContent()) == true) goto L7;
        r0 = r1.getContent();
        goto L7
    }

    @Override // com.yy.hiyo.share.dataprovider.ShareDataProvider
    protected void w(com.yy.hiyo.share.base.dataprovider.a<String> r2) {
        r2.a(h);
    }

    @Override // com.yy.hiyo.share.dataprovider.ShareDataProvider
    protected void x(com.yy.hiyo.share.base.dataprovider.a<String> r4) {
        String r0 = g;
        ShareConfig.ShareConfigData r1 = N();
        if (r1 != null) goto L5;
    L7:
        r4.a(r0);
        return;
    L5:
        if (r.e(r1.getDownloadUrl()) == true) goto L7;
        r0 = r1.getDownloadUrl();
        goto L7
    }
}
