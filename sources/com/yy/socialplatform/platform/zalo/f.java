package com.yy.socialplatform.platform.zalo;

import android.content.Context;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.socialplatformbase.ShareClient;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.callback.k;
import com.yy.socialplatformbase.data.LoginErrorResult;
import com.yy.socialplatformbase.data.ShareData;
import com.zing.zalo.zalosdk.oauth.FeedData;
import com.zing.zalo.zalosdk.oauth.OpenAPIService;
import com.zing.zalo.zalosdk.oauth.ShareVia;
import com.zing.zalo.zalosdk.oauth.ZaloPluginCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class f {
    private com.yy.socialplatform.platform.zalo.c a;
    private Context b;

    class a implements i {
        final /* synthetic */ ShareData a;
        final /* synthetic */ k b;
        final /* synthetic */ f c;

        a(f r1, ShareData r2, k r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void a(@NotNull LoginErrorResult r4) {
            k r5 = this.b;
            if (r5 == null) goto L6;
            r5.b(this.a, new RuntimeException("Token is invalid!"));
            return;
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void b(@NotNull com.yy.socialplatformbase.data.c r3) {
            f.a(this.c, this.a, this.b);
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void onCancel() {
            k r0 = this.b;
            if (r0 == null) goto L6;
            r0.c(this.a);
            return;
        }
    }

    class b implements ZaloPluginCallback {
        final /* synthetic */ k a;
        final /* synthetic */ ShareData b;
        final /* synthetic */ f c;

        b(f r1, k r2, ShareData r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.zing.zalo.zalosdk.oauth.ZaloPluginCallback
        public void onResult(boolean r2, int r3, String r4, String r5) {
            m.l("ZaloShareManager", "shareToDynamics isSuccess: " + r2 + " errorCode: " + r3 + " msg: " + r4, new Object[0]);
            if (r2 == false) goto L5;
            ToastUtils.q(f.b(this.c), x0.k(R.string.tips_share_success), 0);
        L5:
            k r6 = this.a;
            if (r6 == null) goto L11;
            if (r2 == false) goto L9;
            r6.a(this.b);
            return;
        L9:
            r6.c(this.b);
            return;
        }
    }

    class c implements ZaloPluginCallback {
        final /* synthetic */ k a;
        final /* synthetic */ ShareData b;
        final /* synthetic */ f c;

        c(f r1, k r2, ShareData r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.zing.zalo.zalosdk.oauth.ZaloPluginCallback
        public void onResult(boolean r2, int r3, String r4, String r5) {
            m.l("ZaloShareManager", "shareToFriends isSuccess: " + r2 + " errorCode: " + r3 + " msg: " + r4, new Object[0]);
            if (r2 == false) goto L5;
            ToastUtils.q(f.b(this.c), x0.k(R.string.tips_share_success), 0);
        L5:
            k r6 = this.a;
            if (r6 == null) goto L11;
            if (r2 == false) goto L9;
            r6.a(this.b);
            return;
        L9:
            r6.c(this.b);
            return;
        }
    }

    public f(Context r1, com.yy.socialplatform.platform.zalo.c r2) {
        this.b = r1;
        this.a = r2;
        OpenAPIService.getInstance().setShareZaloUsing(ShareVia.AppThenWeb);
    }

    static /* synthetic */ void a(f r0, ShareData r1, k r2) {
        r0.c(r1, r2);
    }

    static /* synthetic */ Context b(f r0) {
        return r0.b;
    }

    private void c(ShareData r3, k r4) {
        if (r3 != null) goto L6;
        m.d("ZaloShareManager", "share zalo data is null", new Object[0]);
        return;
    L6:
        if (r3.isSystemShare == false) goto L12;
        ShareClient.instance.startSystemShare(this.b, r3);
        if (r4 == null) goto L18;
        r4.a(r3);
        return;
    L18:
        return;
    L12:
        if (r3.getTo() != 2) goto L15;
        e(r3, r4);
        return;
    L15:
        if (r3.getTo() != 1) goto L20;
        f(r3, r4);
        return;
    }

    private void e(ShareData r5, k r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        FeedData r0 = new FeedData();
        r0.setMsg(r5.getText());
        r0.setLink(r5.getGotoUrl());
        r0.setLinkTitle(r5.getTitle());
        if (TextUtils.isEmpty(r5.getImgPath()) == false) goto L7;
    L9:
        OpenAPIService.getInstance().shareFeed(this.b, r0, new b(this, r6, r5));
        return;
    L7:
        if (r5.getImgPath().startsWith("http") == false) goto L9;
        r0.setLinkThumb(new String[]{r5.getImgPath()});
        goto L9
    }

    private void f(ShareData r5, k r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        FeedData r0 = new FeedData();
        r0.setMsg(r5.getText());
        r0.setLink(r5.getGotoUrl());
        r0.setLinkTitle(r5.getTitle());
        if (TextUtils.isEmpty(r5.getImgPath()) == false) goto L7;
    L9:
        OpenAPIService.getInstance().shareMessage(this.b, r0, new c(this, r6, r5));
        return;
    L7:
        if (r5.getImgPath().startsWith("http") == false) goto L9;
        r0.setLinkThumb(new String[]{r5.getImgPath()});
        goto L9
    }

    public void d(ShareData r3, k r4) {
        com.yy.socialplatform.platform.zalo.c r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        c(r3, r4);
        return;
    L5:
        if (r0.b() == true) goto L7;
        this.a.a(new a(this, r3, r4));
    }
}
