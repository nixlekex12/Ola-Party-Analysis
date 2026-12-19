package com.yy.hiyo.channel.component.invite.pvp;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.hiyo.share.base.dataprovider.ShareDataProvider;
import java.net.URLEncoder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends ShareDataProvider {

    @NotNull
    public static final a h = null;

    @Nullable
    private com.yy.hiyo.channel.base.bean.invite.c g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.share.base.b {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a<String> a;

        b(com.yy.hiyo.share.base.dataprovider.a<String> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.base.b
        public void onFail(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            this.a.a(null);
        }

        @Override // com.yy.hiyo.share.base.b
        public void onSuccess(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r3, "path");
            this.a.a(r3);
        }
    }

    public static final class c implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a<String> a;

        c(com.yy.hiyo.share.base.dataprovider.a<String> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(@NotNull String r1, int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r1, "input");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            this.a.a(r1);
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "input");
            Intrinsics.checkNotNullParameter(r3, "shortUrl");
            this.a.a(r3);
        }
    }

    static {
        h = new a(null);
    }

    public p() {
    }

    public final void O(@NotNull com.yy.hiyo.channel.base.bean.invite.c r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.g = r2;
        M();
        L();
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void u(@NotNull com.yy.hiyo.share.base.dataprovider.a<String> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).Md("https://o-static.ihago.net/hgx/8c29688fd2b296f16e717dcf836899e3/f-b-fen-xiang.png", new b(r3));
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void v(@NotNull com.yy.hiyo.share.base.dataprovider.a<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        r2.a(C().f());
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void w(@NotNull com.yy.hiyo.share.base.dataprovider.a<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        r2.a(x0.k(R.string.pvp_share_title));
    }

    @Override // com.yy.hiyo.share.base.dataprovider.ShareDataProvider
    protected void x(@NotNull com.yy.hiyo.share.base.dataprovider.a<String> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        String r1 = x0.k(R.string.pvp_share_title);
        r1 = URLEncoder.encode(x0.k(R.string.pvp_share_title), "utf-8");     // Catch: Exception -> L5
    L7:
        StringBuilder r0 = new StringBuilder();
        if (UriProvider.M1() == false) goto L10;
        String r2 = "https://www.olaparty.com";
    L11:
        r0.append(r2);
        r0.append("/a/space-dress-pvp/landing.html?image=https://o-static.ihago.net/hgx/8c29688fd2b296f16e717dcf836899e3/f-b-fen-xiang.png&title=");
        r0.append(r1);
        r0.append("&desc=");
        r0.append(r1);
        r0.append("&lang=");
        r0.append(SystemUtils.f());
        ShortUrlUtil.getShortUrl(r0.toString(), new c(r5));
        return;
    L10:
        r2 = "https://test.olaparty.com";
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("PvpShareDataProvider", "buildUrl error: " + e.getStackTrace(), new Object[0]);
        goto L7
    }
}
