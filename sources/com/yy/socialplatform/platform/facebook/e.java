package com.yy.socialplatform.platform.facebook;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.facebook.FacebookException;
import com.facebook.l;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import com.facebook.share.widget.ShareDialog;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.socialplatformbase.ShareClient;
import com.yy.socialplatformbase.callback.k;
import com.yy.socialplatformbase.data.LoginErrorResult;
import com.yy.socialplatformbase.data.ShareData;
import java.io.File;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class e extends com.yy.socialplatform.platform.facebook.a {
    private ShareDialog c;
    private com.facebook.i d;

    class a implements com.yy.socialplatformbase.callback.i {
        final /* synthetic */ ShareData a;
        final /* synthetic */ k b;
        final /* synthetic */ e c;

        a(e r1, ShareData r2, k r3) {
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
            e.e(this.c, this.a, this.b);
        }

        @Override // com.yy.socialplatformbase.callback.i
        public void onCancel() {
            k r0 = this.b;
            if (r0 == null) goto L6;
            r0.c(this.a);
            return;
        }
    }

    class b implements l<com.facebook.share.a> {
        final /* synthetic */ k a;
        final /* synthetic */ ShareData b;
        final /* synthetic */ e c;

        b(e r1, k r2, ShareData r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.facebook.l
        public void a(FacebookException r3) {
            k r0 = this.a;
            if (r0 == null) goto L5;
            r0.b(this.b, r3);
        L5:
            m.e("FacebookShareManager", r3);
        }

        public void b(com.facebook.share.a r3) {
            k r4 = this.a;
            if (r4 == null) goto L5;
            r4.a(this.b);
        L5:
            ToastUtils.q(this.c.a, x0.k(R.string.tips_share_success), 0);
        }

        @Override // com.facebook.l
        public void onCancel() {
            k r0 = this.a;
            if (r0 == null) goto L6;
            r0.c(this.b);
            return;
        }

        @Override // com.facebook.l
        public /* bridge */ /* synthetic */ void onSuccess(com.facebook.share.a r1) {
            b(r1);
        }
    }

    e(Context r1, i r2) {
        super(r1, r2);
        h.a();
        this.d = com.facebook.i.b.a();
    }

    static /* synthetic */ void e(e r0, ShareData r1, k r2) {
        r0.f(r1, r2);
    }

    private void f(ShareData r3, k r4) {
        if (r3 != null) goto L6;
        m.d("FacebookShareManager", "share facebook data is null", new Object[0]);
        return;
    L6:
        if (r3.isSystemShare == false) goto L12;
        ShareClient.instance.startSystemShare(this.a, r3);
        if (r4 == null) goto L16;
        r4.a(r3);
        return;
    L16:
        return;
    L12:
        if (r3.getTo() != 2) goto L14;
        i(r3, r4);
        return;
    L14:
        j(r3, r4);
    }

    private void i(ShareData r5, k r6) {
        if (ShareDialog.s(ShareLinkContent.class) == true) goto L5;
        return;
    L5:
        if (p1.E(r5.getGotoUrl()) == true) goto L7;
    L11:
        this.c = new ShareDialog((Activity) this.a);
        if (r6 == null) goto L14;
        r6.a(r5);
    L14:
        this.c.k(this.d, new b(this, r6, r5), 1200);
        if (r5.getTo() == 2) goto L17;
        return;
    L17:
        if (r5.getType() != 3) goto L23;
        File r7 = new File(r5.getVideoPath());
        if (Build.VERSION.SDK_INT < 24) goto L21;
        Uri r8 = FileProvider.f(com.yy.base.g.b, com.yy.base.g.b.getPackageName() + ".fileprovider", r7);
    L22:
        Parcelable r9 = new ShareVideoContent.a().s(new ShareVideo.a().h(r8).d()).n();
    L24:
        this.c.o(r9);
        return;
    L21:
        r8 = Uri.fromFile(r7);
        goto L22
    L23:
        r9 = new ShareLinkContent.a().h(Uri.parse(r5.getGotoUrl())).n();
        goto L24
    L7:
        if (r5.getTo() != 2) goto L11;
        if (r6 == null) goto L26;
        r6.b(r5, new RuntimeException("data invalid:gotourl must not empty!"));
        return;
    }

    private void j(ShareData r10, k r11) {
        Intent r0 = new Intent();
        r0.setAction("android.intent.action.SEND");
        if (TextUtils.isEmpty(r10.getImgPath()) == false) goto L27;
    L4:
        r0.putExtra("android.intent.extra.TEXT", r10.getText());
        r0.setType("text/*");
    L25:
        Intent r1 = Intent.createChooser(r0, x0.k(R.string.share_chooser_title));     // Catch: Exception -> L20
        r0.setFlags(268435457);     // Catch: Exception -> L20
        if (r0.resolveActivity(this.a.getPackageManager()) == null) goto L17;
        this.a.startActivity(r1);     // Catch: Exception -> L20
    L17:
        if (r11 == null) goto L29;
        r11.a(r10);     // Catch: Exception -> L20
        return;
    L29:
        return;
    L20:
        e = move-exception;
        m.l("FacebookShareManager", "share to messenger by system  exception：%s", new Object[]{e});
        if (r11 == null) goto L30;
        r11.b(r10, e);
        return;
    L30:
        return;
    L27:
        File r2 = new File(r10.getImgPath());     // Catch: Exception -> L11
        if (Build.VERSION.SDK_INT < 24) goto L8;
        Uri r3 = FileProvider.f(this.a, this.a.getPackageName() + ".fileprovider", r2);     // Catch: Exception -> L11
    L9:
        r0.putExtra("android.intent.extra.TEXT", r10.getText());     // Catch: Exception -> L11
        r0.putExtra("android.intent.extra.STREAM", r3);     // Catch: Exception -> L11
        r0.setType("image/*");     // Catch: Exception -> L11
        goto L25
    L8:
        r3 = Uri.fromFile(r2);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.l("FacebookShareManager", "generate uri exception：" + e.toString(), new Object[0]);
        goto L4
    }

    protected void g(int r2, int r3, Intent r4) {
        this.d.onActivityResult(r2, r3, r4);
    }

    public void h(ShareData r3, k r4) {
        i r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        f(r3, r4);
        return;
    L5:
        if (r0.b() == true) goto L7;
        this.b.a(new a(this, r3, r4));
    }
}
