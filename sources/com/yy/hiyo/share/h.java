package com.yy.hiyo.share;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import com.yy.appbase.unifyconfig.config.ShareConfig;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.base.PostDefine$PublishType;
import com.yy.hiyo.bbs.base.bean.f0;
import com.yy.hiyo.bbs.base.bean.j0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.r0;
import com.yy.hiyo.bbs.base.x;
import com.yy.hiyo.bbs.h1;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public class h {
    private Context a;
    private final com.yy.framework.core.t b;

    class a implements com.yy.socialplatformbase.callback.k {
        final /* synthetic */ com.yy.hiyo.share.base.g a;
        final /* synthetic */ h b;

        a(h r1, com.yy.hiyo.share.base.g r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.socialplatformbase.callback.k
        public void a(ShareData r4) {
            com.yy.hiyo.share.base.g r5 = this.a;
            if (r5 == null) goto L6;
            r5.a(new com.yy.hiyo.share.base.g.a(1, "success"));
            return;
        }

        @Override // com.yy.socialplatformbase.callback.k
        public void b(ShareData r3, Exception r4) {
            com.yy.hiyo.share.base.g r5 = this.a;
            if (r5 != null) goto L5;
            return;
        L5:
            if (r4 != null) goto L7;
            String r6 = "unknown fail";
        L8:
            r5.a(new com.yy.hiyo.share.base.g.a(0, r6));
            return;
        L7:
            r6 = r4.toString();
            goto L8
        }

        @Override // com.yy.socialplatformbase.callback.k
        public void c(ShareData r4) {
            com.yy.hiyo.share.base.g r5 = this.a;
            if (r5 == null) goto L6;
            r5.a(new com.yy.hiyo.share.base.g.a(2, "cancel"));
            return;
        }
    }

    class b implements com.yy.hiyo.share.base.b {
        final /* synthetic */ ShareData a;
        final /* synthetic */ com.yy.socialplatformbase.a b;
        final /* synthetic */ com.yy.socialplatformbase.callback.k c;
        final /* synthetic */ h d;

        b(h r1, ShareData r2, com.yy.socialplatformbase.a r3, com.yy.socialplatformbase.callback.k r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.share.base.b
        public void onFail(String r4) {
            h.d(this.d, this.b, this.a, this.c);
        }

        @Override // com.yy.hiyo.share.base.b
        public void onSuccess(String r3, String r4) {
            ShareData r5 = ShareData.builder(this.a).e(r4).b();
            h.d(this.d, this.b, r5, this.c);
        }
    }

    class c implements com.yy.hiyo.share.base.b {
        final /* synthetic */ ShareData a;
        final /* synthetic */ com.yy.base.callback.a b;
        final /* synthetic */ h c;

        c(h r1, ShareData r2, com.yy.base.callback.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.share.base.b
        public void onFail(String r2) {
            this.b.onResponse(this.a);
        }

        @Override // com.yy.hiyo.share.base.b
        public void onSuccess(String r1, String r2) {
            ShareData r3 = ShareData.builder(this.a).e(r2).b();
            this.b.onResponse(r3);
        }
    }

    public h(Context r2) {
        this.b = new f(this);
        this.a = r2;
    }

    public static /* synthetic */ void a(h r0, y r1) {
        r0.m(r1);
    }

    public static /* synthetic */ void b(com.yy.socialplatformbase.a r0, com.yy.socialplatformbase.callback.k r1, ShareData r2) {
        n(r0, r1, r2);
    }

    public static /* synthetic */ void c(h r0, com.yy.hiyo.share.base.g r1, ShareData r2) {
        r0.o(r1, r2);
    }

    static /* synthetic */ void d(h r0, com.yy.socialplatformbase.a r1, ShareData r2, com.yy.socialplatformbase.callback.k r3) {
        r0.q(r1, r2, r3);
    }

    private void e(Context r4, String r5) {
        ToastUtils.q(r4, p1.p(x0.k(R.string.app_uninstall_ips), new Object[]{r5}), 0);
    }

    private void h(ShareData r3, com.yy.base.callback.a<ShareData> r4) {
        if (r3.getImgPath() != null) goto L5;
    L9:
        r4.onResponse(r3);
        return;
    L5:
        if (r3.getImgPath().startsWith("http") == false) goto L9;
        if (r3.getType() != 1) goto L9;
        com.yy.hiyo.share.download.request.b r5 = com.yy.hiyo.share.download.request.b.e().d(r3.getImgPath()).b(new c(this, r3, r4)).a();
        com.yy.hiyo.share.download.b.e().d(r5);
    }

    private int k(int r6) {
        if (r6 == 1) goto L19;
        if (r6 == 2) goto L18;
        if (r6 == 3) goto L17;
        if (r6 != 5) goto L8;
    L14:
        return 5;
    L8:
        if (r6 == 6) goto L14;
        if (r6 == 7) goto L16;
        if (r6 != 9) goto L13;
        return 8;
    L13:
        if (r6 != 11) goto L14;
        return 9;
    L16:
        return 14;
    L17:
        return 3;
    L18:
        return 2;
    L19:
        return 1;
    }

    private /* synthetic */ void m(y r3) {
        h1 r4 = (h1) r3.b;
        if (r4.a() == 30) goto L5;
        return;
    L5:
        if (r4.c() != 2) goto L14;
        BasePostInfo r5 = r4.b();
        if (r5 == null) goto L11;
        String r6 = r5.getShareChannelId();
        if (TextUtils.isEmpty(r6) == true) goto L11;
        d1.x("key_share_room_timestamp_" + r6, System.currentTimeMillis());
    L11:
        ToastUtils.l(this.a, R.string.title_bbs_share_success);
        return;
    }

    private static /* synthetic */ void n(com.yy.socialplatformbase.a r0, com.yy.socialplatformbase.callback.k r1, ShareData r2) {
        r0.A(r2, r1);
    }

    private /* synthetic */ void o(com.yy.hiyo.share.base.g r1, ShareData r2) {
        t(r2, r1);
    }

    private void q(final com.yy.socialplatformbase.a r3, ShareData r4, final com.yy.socialplatformbase.callback.k r5) {
        if (r3.e() == 5) goto L5;
    L7:
        r3.A(r4, r5);
        return;
    L5:
        if (r4.getTo() != 1) goto L7;
        h(r4, new g(r3, r5));
    }

    public boolean f(int r4) {
        if (r4 != (-1)) goto L6;
        return false;
    L6:
        if (r4 != 10) goto L9;
        return true;
    L9:
        if (r4 == 6) goto L11;
        com.yy.socialplatformbase.a r5 = com.yy.socialplatformbase.c.c().d(k(r4));
        if (r5 != null) goto L17;
        return false;
    L17:
        return r5.m();
    L11:
        if (com.yy.socialplatformbase.c.a(this.a, "com.facebook.orca") == false) goto L13;
        return true;
    L13:
        return false;
    }

    public void g(int r1, ShareData r2, com.yy.hiyo.share.base.g r3) {
        s(r1, r2, r3);
    }

    @Nullable
    public ShareConfig.ShareConfigData i() {
        return j(SystemUtils.f());
    }

    @Nullable
    public ShareConfig.ShareConfigData j(@NonNull String r3) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SHARE_CONFIG);
        if (r0 != null) goto L5;
        return null;
    L5:
        if ((r0 instanceof ShareConfig) == true) goto L7;
        return null;
    L7:
        if (p1.G(r3) == true) goto L9;
        return null;
    L9:
        return ((ShareConfig) r0).a(r3);
    }

    public Map<String, String> l(String r2) {
        ShareConfig.ShareConfigData r0 = i();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getExtByKey(r2);
    }

    public boolean p(int r4) {
        boolean r0 = false;
        if (r4 != (-1)) goto L6;
        return false;
    L6:
        if (r4 != 10) goto L8;
    L33:
        return true;
    L8:
        if (r4 == 5) goto L33;
        if (r4 == 9) goto L33;
        if (r4 == 13) goto L33;
        if (r4 == 16) goto L33;
        if (r4 == 19) goto L33;
        if (r4 == 18) goto L33;
        if (r4 == 6) goto L23;
        com.yy.socialplatformbase.a r5 = com.yy.socialplatformbase.c.c().d(k(r4));
        if (r5 == null) goto L32;
        r0 = r5.m();
        if (r0 == true) goto L32;
        e(this.a, r5.f());
    L32:
        return r0;
    L23:
        if (com.yy.socialplatformbase.c.a(this.a, "com.facebook.orca") == false) goto L25;
        return true;
    L25:
        e(this.a, x0.k(R.string.share_platform_messenger));
        return false;
    }

    public void r(int r2, ShareData r3) {
        s(r2, r3, null);
    }

    public void s(int r13, ShareData r14, final com.yy.hiyo.share.base.g r15) {
        if (r13 != 10) goto L8;
        com.yy.base.utils.h.a(r14.getText());
        ToastUtils.q(this.a, x0.k(R.string.tips_copylink_ok), 0);
        if (r15 == null) goto L103;
        r15.a(new com.yy.hiyo.share.base.g.a(1, "success"));
        return;
    L103:
        return;
    L8:
        if (r13 != 0) goto L12;
        h(r14, new e(this, r15));
        return;
    L12:
        if (r13 != 13) goto L16;
        Message r16 = Message.obtain();
        r16.what = com.yy.framework.core.d.MSG_SHARE_SELECT_PAGE;
        r16.obj = r15;
        Bundle r17 = new Bundle();
        r17.putParcelable("share_data", r14);
        r16.setData(r17);
        com.yy.framework.core.v.r().v(r16);
        return;
    L16:
        if (r13 != 18) goto L20;
        Message r18 = Message.obtain();
        r18.what = com.yy.framework.core.d.MSG_SHARE_FRIEND_PAGE;
        r18.obj = r15;
        Bundle r19 = new Bundle();
        r19.putParcelable("share_data", r14);
        r18.setData(r19);
        com.yy.framework.core.v.r().v(r18);
        return;
    L20:
        if (r13 != 19) goto L24;
        x r110 = new x(r14, r15);
        Message r111 = Message.obtain();
        r111.what = com.yy.framework.core.d.MSG_SHARE_NEARBY_PAGE;
        r111.obj = r110;
        com.yy.framework.core.v.r().v(r111);
        return;
    L24:
        if (r13 != 16) goto L28;
        Message r112 = Message.obtain();
        r112.what = com.yy.framework.core.d.MSG_SHARE_NATIVE_DIRECTLY;
        r112.obj = r15;
        Bundle r113 = new Bundle();
        r113.putParcelable("share_data", r14);
        r112.setData(r113);
        com.yy.framework.core.v.r().v(r112);
        return;
    L28:
        if (r13 != 14) goto L32;
        Message r114 = Message.obtain();
        r114.what = t.d;
        r114.obj = r14;
        com.yy.framework.core.v.r().v(r114);
        return;
    L32:
        if (r13 != 17) goto L62;
        r0 r115 = null;
        HagoShareData r116 = r14.getHagoShareData();
        if (r116 == null) goto L59;
        String r117 = r116.getId();
        String r5 = r116.getPluginId();
        if (r117 == null) goto L57;
        if (r5 == null) goto L57;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_post_share_click").p("room_id", r117).p("gid", r5));
        long r2 = d1.n("key_share_room_timestamp_" + r117, 0);
        com.yy.hiyo.bbs.base.service.b r118 = (com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class);
        if (r118 == null) goto L44;
        com.yy.hiyo.bbs.base.bean.b r119 = r118.w1().f();
        if (r119 == null) goto L44;
        long r8 = r119.b() / 60;
    L46:
        if ((r2 + ((60 * r8) * 1000)) < System.currentTimeMillis()) goto L50;
        ToastUtils.q(this.a, x0.l(R.string.share_room_to_post_to_frequent_try_after_one_hour, new Object[]{Long.valueOf(r8)}), 0);
        return;
    L50:
        if ("radio".equals(r5) == false) goto L56;
        String r3 = r116.getId();
        Objects.requireNonNull(r3);
        String r4 = r116.getChannelName();
        long r6 = r116.getChannelOwnerId();
        if (r116.getImage() != null) goto L54;
        String r120 = "";
    L55:
        r115 = new f0(r3, r4, r5, r6, r120);
        goto L59
    L54:
        r120 = r116.getImage();
        goto L55
    L56:
        String r7 = r116.getId();
        Objects.requireNonNull(r7);
        r115 = new j0(r7, r116.getChannelName(), r5, r116.getChannelMemberList(), r116.getChannelMemberSize());
    L44:
        r8 = 60;
    L57:
        com.yy.base.logger.m.l("ShareDelegate", "cid or gid is null", new Object[0]);
        return;
    L59:
        Message r121 = Message.obtain();
        HashMap r122 = new HashMap();
        r122.put("types", Collections.singletonList(PostDefine$PublishType.TEXT));
        r122.put("roomPostBean", r115);
        r121.what = com.yy.appbase.a.v;
        r121.arg1 = 30;
        r121.obj = r122;
        com.yy.framework.core.v.r().v(r121);
        z.i().p(a1.a.m(), this.b);
        return;
    L62:
        if (r13 == 6) goto L64;
    L72:
        com.yy.socialplatformbase.a r9 = com.yy.socialplatformbase.c.c().d(k(r13));
        if (r13 != 9) goto L75;
    L90:
        a r123 = new a(this, r15);
        if (r14.isSystemShare == true) goto L93;
    L101:
        q(r9, r14, r123);
        return;
    L93:
        if (r14.getType() != 1) goto L101;
        if (TextUtils.isEmpty(r14.getImgPath()) == true) goto L101;
        if (r14.getImgPath() == null) goto L101;
        if (r14.getImgPath().startsWith("http") == false) goto L101;
        com.yy.hiyo.share.download.b.e().d(com.yy.hiyo.share.download.request.b.e().d(r14.getImgPath()).b(new b(this, r14, r9, r123)).a());
        return;
    L75:
        if (r13 == 5) goto L90;
        if (r13 == 6) goto L90;
        if (r9 != null) goto L79;
    L80:
        if (r9 != null) goto L85;
        com.yy.hiyo.share.c r124 = com.yy.hiyo.share.c.f(r13);
        if (r124.c() <= 0) goto L84;
        String r125 = x0.k(r124.c());
    L86:
        e(this.a, r125);
        com.yy.appbase.hagoactivity.a.a(false);
        if (r15 == null) goto L105;
        r15.a(new com.yy.hiyo.share.base.g.a(3, "uninstall"));
        return;
    L105:
        return;
    L84:
        r125 = ChangedBindAccount.PayPlatform.UNKNOWN;
        goto L86
    L85:
        r125 = r9.f();
        goto L86
    L79:
        if (r9.m() == true) goto L90;
    L64:
        if (com.yy.socialplatformbase.c.a(this.a, "com.facebook.orca") == true) goto L70;
        e(this.a, x0.k(R.string.share_platform_messenger));
        com.yy.appbase.hagoactivity.a.a(false);
        if (r15 == null) goto L104;
        r15.a(new com.yy.hiyo.share.base.g.a(3, "uninstall"));
        return;
    L104:
        return;
    L70:
        if (r14.getTo() == 1) goto L72;
        r14 = ShareData.builder(r14).j(1).b();
        goto L72
    }

    public void t(ShareData r10, com.yy.hiyo.share.base.g r11) {
        if (r10 != null) goto L7;
        if (r11 == null) goto L44;
        r11.a(new com.yy.hiyo.share.base.g.a(0, "shareData is null"));
        return;
    L44:
        return;
    L7:
        Intent r1 = new Intent();
        r1.setAction("android.intent.action.SEND");
        if (TextUtils.isEmpty(r10.getImgPath()) == true) goto L10;
    L42:
    L26:
        e = move-exception;
        com.yy.base.logger.m.l("ShareDelegate", "generate uri exception：" + e.toString(), new Object[0]);
    L11:
        r1.putExtra("android.intent.extra.TEXT", r10.getText());
        r1.setType("text/*");
    L40:
        Intent r12 = Intent.createChooser(r1, x0.k(R.string.share_chooser_title));     // Catch: Exception -> L35
        r1.setFlags(268435457);     // Catch: Exception -> L35
        if (r1.resolveActivity(this.a.getPackageManager()) == null) goto L32;
        this.a.startActivity(r12);     // Catch: Exception -> L35
    L32:
        if (r11 == null) goto L45;
        r11.a(new com.yy.hiyo.share.base.g.a(1, "share to Other success"));     // Catch: Exception -> L35
        return;
    L45:
        return;
    L35:
        e = move-exception;
        com.yy.base.logger.m.l("ShareDelegate", "shareOthers exception：" + e.toString(), new Object[0]);
        if (r11 == null) goto L46;
        r11.a(new com.yy.hiyo.share.base.g.a(0, e.toString()));
        return;
    L46:
        return;
    L13:
        if (r10.getType() == 3) goto L15;
    L17:
        File r2 = new File(r10.getImgPath());     // Catch: Exception -> L26
    L19:
        if (Build.VERSION.SDK_INT < 24) goto L23;
        Uri r6 = FileProvider.f(this.a, "com.live.party.fileprovider", r2);     // Catch: Exception -> L26
        com.yy.hiyo.share.base.c r7 = (com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class);     // Catch: Exception -> L26
        if (r7 == null) goto L24;
        r7.HM(r6.toString(), r2.getAbsolutePath());     // Catch: Exception -> L26
    L24:
        r1.putExtra("android.intent.extra.TEXT", r10.getText());     // Catch: Exception -> L26
        r1.putExtra("android.intent.extra.STREAM", r6);     // Catch: Exception -> L26
        r1.setType("image/*");     // Catch: Exception -> L26
        goto L40
    L23:
        r6 = Uri.fromFile(r2);     // Catch: Exception -> L26
        goto L24
    L15:
        if (TextUtils.isEmpty(r10.getVideoPath()) == true) goto L17;
        r2 = new File(r10.getVideoPath());     // Catch: Exception -> L26
        goto L19
    L10:
        if (TextUtils.isEmpty(r10.getVideoPath()) == false) goto L42;
        goto L11
    }

    public void u(com.yy.hiyo.share.base.bean.c r3, ShareData r4, com.yy.hiyo.share.base.g r5) {
        ShowShareNativeDialogHelper.a.a(this.a, r3, r4, r5);
    }

    public void v(int r3, String r4, String r5, String r6, String r7) {
        com.yy.appbase.hagoactivity.a.a(true);
        ShareData.b r1 = ShareData.builder();
        r1.i(r4);
        r1.c(r7);
        r1.e(r6);
        r1.h(r5);
        if (r3 != 1) goto L5;
        r1.g(true);
        r(2, r1.b());
        return;
    L5:
        if (r3 != 3) goto L7;
        r1.k(2);
        r1.j(2);
        r(5, r1.b());
        return;
    L7:
        if (r3 == 4) goto L11;
        if (r3 != 5) goto L18;
        r1.j(1);
        r1.k(2);
        r(6, r1.b());
        return;
    L18:
        return;
    L11:
        r1.g(true);
        r1.j(1);
        r1.k(0);
        r(1, r1.b());
    }
}
