package com.yy.hiyo.camera.camera;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import com.huawei.hms.utils.FileUtil;
import com.live.party.R;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.image.compress.Luban;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.b1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.MimeType;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class d extends com.yy.framework.core.k {
    private int a;
    private int b;
    private String c;
    private boolean d;
    private int f;
    private int g;
    private float h;
    private AlbumConfig i;
    public String j;
    private com.yy.hiyo.camera.camera.e k;
    private q.d l;
    private q.e m;
    private com.yy.appbase.ui.dialog.f0 n;

    class a implements Runnable {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.hP();
        }
    }

    class b implements Runnable {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.gP();
        }
    }

    class c implements h0 {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            if (d.vO(this.a) == null) goto L6;
            d.vO(this.a).u();
            com.yy.base.logger.m.l("CameraController", "low quality dialog, click ok", new Object[0]);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026515").p("function_id", "continue_upload"));
            return;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.base.logger.m.l("CameraController", "low quality dialog, click cancel", new Object[0]);
            this.a.t();
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026515").p("function_id", "cancle_upload"));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.camera.camera.d$d, reason: collision with other inner class name */
    class C1199d implements com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.InterfaceC1194b {
        final /* synthetic */ String a;
        final /* synthetic */ d b;

        C1199d(d r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c
        public void g0(List<String> r4) {
            Message r0 = Message.obtain();
            r0.what = com.yy.framework.core.d.ALBUM_SELECTED_COUNT;
            r0.obj = r4;
            r0.arg1 = r4.size();
            this.b.sendMessage(r0);
            if (r4.size() <= 0) goto L5;
            d.wO(this.b, (String[]) r4.toArray(new String[r4.size()]), -1);
        L5:
            ((com.yy.appbase.service.w) this.b.getServiceManager().U(com.yy.appbase.service.w.class)).JF(r4.size(), this.a);
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.InterfaceC1194b
        public com.yy.yylite.commonbase.hiido.a ga() {
            if (this.b.getServiceManager().U(com.yy.appbase.service.w.class) != null) goto L7;
            return com.yy.yylite.commonbase.hiido.a.o();
        L7:
            return ((com.yy.appbase.service.w) this.b.getServiceManager().U(com.yy.appbase.service.w.class)).xH().p("picture_send_enter", this.a);
        }
    }

    class e extends com.yy.appbase.permission.helper.j {
        final /* synthetic */ AlbumConfig a;
        final /* synthetic */ com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c b;
        final /* synthetic */ d c;

        class a implements com.yy.appbase.permission.helper.a {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.permission.helper.a
            public void a(@NonNull String[] r3) {
                ToastUtils.q(d.yO(this.a.c), x0.k(R.string.permission_record_audio_access_instructions), 0);
                com.yy.base.logger.m.w("CameraController", " audio onPermissionDenied is fail", new Object[0]);
            }

            @Override // com.yy.appbase.permission.helper.a
            public void b(@NonNull String[] r3) {
                e r4 = this.a;
                d.xO(r4.c, r4.a, r4.b);
            }
        }

        e(d r1, AlbumConfig r2, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.permission.helper.j, com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r3) {
            ToastUtils.q(d.zO(this.c), x0.k(R.string.toast_no_camera_permission), 0);
            com.yy.base.logger.m.w("CameraController", " store camera onPermissionDenied is fail", new Object[0]);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r2) {
            com.yy.appbase.permission.helper.e.J(this.c.getActivity(), new a(this));
        }
    }

    class f implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ File b;
        final /* synthetic */ Bundle c;
        final /* synthetic */ d d;

        class a implements Runnable {
            final /* synthetic */ Message a;
            final /* synthetic */ f b;

            a(f r1, Message r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.d.sendMessageSync(this.a);
                this.b.d.TO();
                this.b.d.t();
            }
        }

        f(d r1, String r2, File r3, Bundle r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            w1.u(Uri.parse(this.a), this.b.getPath());
            this.c.putString("key_image_path", this.b.getAbsolutePath());
            Message r0 = Message.obtain();
            this.c.putInt("key_request_code", d.AO(this.d));
            this.c.putInt("key_result", 1);
            r0.what = com.yy.framework.core.f.b;
            r0.setData(this.c);
            com.yy.base.taskexecutor.u.W(new a(this, r0));
        }
    }

    class g implements Runnable {
        final /* synthetic */ d a;

        g(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.t();
        }
    }

    class h implements com.yy.base.image.compress.h {
        final /* synthetic */ com.yy.base.image.compress.h a;
        final /* synthetic */ d b;

        h(d r1, com.yy.base.image.compress.h r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.base.image.compress.h
        public void a(File r6) {
            if (x1.z(r6) == true) goto L6;
            d.BO(this.b, "compress onSelected, but file don`t image, fail");
            com.yy.base.featurelog.d.b(this.b.j, "compress onSelected, but file don`t image, fail", new Object[0]);
            com.yy.base.logger.m.d("CameraController", "compress failed", new Object[0]);
            w1.B(r6);
            return;
        L6:
            d.BO(this.b, "compress onSelected");
            com.yy.base.featurelog.d.b(this.b.j, "compress onSelected", new Object[0]);
            com.yy.base.logger.m.l("CameraController", "compress success", new Object[0]);
            com.yy.base.image.compress.h r0 = this.a;
            if (r0 == null) goto L10;
            r0.a(r6);
            return;
        }

        @Override // com.yy.base.image.compress.h
        public void b(CopyOnWriteArrayList<com.yy.base.image.compress.a> r2) {
            com.yy.base.image.compress.h r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }

        @Override // com.yy.base.image.compress.h
        public void onError(Throwable r5) {
            d.BO(this.b, "compress onError due = " + r5);
            com.yy.base.featurelog.d.b(this.b.j, "compress onError due = " + r5, new Object[0]);
            com.yy.base.logger.m.d("CameraController", "compress error : " + r5.toString(), new Object[0]);
            this.b.sendMessage(com.yy.framework.core.d.MSG_CHECK_STORAGE);
            com.yy.base.image.compress.h r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r5);
            return;
        }

        @Override // com.yy.base.image.compress.h
        public void onStart() {
            d.BO(this.b, "compress onStart");
            com.yy.base.featurelog.d.b(this.b.j, "compress onStart", new Object[0]);
            com.yy.base.logger.m.l("CameraController", "compress started", new Object[0]);
            com.yy.base.image.compress.h r0 = this.a;
            if (r0 == null) goto L6;
            r0.onStart();
            return;
        }
    }

    class i implements com.yy.base.image.compress.h {
        final /* synthetic */ com.yy.base.image.compress.h a;
        final /* synthetic */ d b;

        i(d r1, com.yy.base.image.compress.h r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.base.image.compress.h
        public void a(File r3) {
            d.CO(this.b, r3, this.a);
        }

        @Override // com.yy.base.image.compress.h
        public void b(CopyOnWriteArrayList<com.yy.base.image.compress.a> r2) {
            this.b.fP(r2);
        }

        @Override // com.yy.base.image.compress.h
        public void onError(Throwable r4) {
            d.BO(this.b, "compressBatch onError due = " + r4);
            com.yy.base.featurelog.d.b(this.b.j, "compressBatch onError due = " + r4, new Object[0]);
            this.b.sendMessage(com.yy.framework.core.d.MSG_CHECK_STORAGE);
            this.b.hP();
            com.yy.base.image.compress.h r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r4);
            return;
        }

        @Override // com.yy.base.image.compress.h
        public void onStart() {
            d.BO(this.b, "compressBatch onStart");
            com.yy.base.featurelog.d.b(this.b.j, "compressBatch onStart", new Object[0]);
            com.yy.base.image.compress.h r0 = this.a;
            if (r0 == null) goto L6;
            r0.onStart();
            return;
        }
    }

    class j implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ Intent c;
        final /* synthetic */ d d;

        j(d r1, int r2, int r3, Intent r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.DO(this.d, this.a, this.b, this.c);
        }
    }

    class k implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String[] b;
        final /* synthetic */ int c;
        final /* synthetic */ d d;

        k(d r1, String r2, String[] r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.EO(this.d) == null) goto L5;
            d.EO(this.d).a(this.a);
        L5:
            d.wO(this.d, this.b, this.c);
        }
    }

    public d(com.yy.framework.core.m r8, int r9, int r10, int r11, float r12, int r13, String r14, AlbumConfig r15) {
        super(r8);
        this.j = "FTAddAvatarProfile";
        this.n = new com.yy.appbase.ui.dialog.f0(x0.k(R.string.low_quality_photo_upload), x0.k(R.string.btn_no), x0.k(R.string.str_upload), true, false, new c(this));
        if (p1.E(r14) == true) goto L5;
        this.j = r14;
    L5:
        this.a = r11;
        this.b = r10;
        this.f = r9;
        this.g = r13;
        this.i = r15;
        this.h = r12;
        NO();
    }

    static /* synthetic */ int AO(d r0) {
        return r0.f;
    }

    static /* synthetic */ void BO(d r0, String r1) {
        r0.FO(r1);
    }

    static /* synthetic */ void CO(d r0, File r1, com.yy.base.image.compress.h r2) {
        r0.cP(r1, r2);
    }

    static /* synthetic */ void DO(d r0, int r1, int r2, Intent r3) {
        r0.XO(r1, r2, r3);
    }

    static /* synthetic */ q.d EO(d r0) {
        return r0.l;
    }

    private void FO(String r4) {
        String r0 = this.j;
        r0.hashCode();
        byte r2 = -1;
        switch(r0.hashCode()) {
            case -1692161695: goto L14;
            case -1027118856: goto L10;
            case -904704035: goto L6;
            default: goto L17;
        };
    L17:
        switch(r2) {
            case 0: goto L21;
            case 1: goto L20;
            case 2: goto L19;
            default: goto L25;
        };
    L19:
        com.yy.base.featurelog.c.k(r4);
        return;
    L20:
        com.yy.base.featurelog.c.l(r4);
        return;
    L21:
        com.yy.base.featurelog.c.m(r4);
        return;
    L25:
        return;
    L6:
        if (r0.equals("FTAddAvatarProfile") == false) goto L17;
        r2 = 2;
        goto L17
    L10:
        if (r0.equals("FTEditAvatarProfile") == false) goto L17;
        r2 = 1;
        goto L17
    L14:
        if (r0.equals("FTModifyProfile") == false) goto L17;
        r2 = 0;
        goto L17
    }

    private void HO(AlbumConfig r3, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r4) {
        com.yy.appbase.permission.helper.e.L(getActivity(), null, new e(this, r3, r4));
    }

    private Uri PO(@NonNull File r3) {
        if (Build.VERSION.SDK_INT < 24) goto L9;
        return FileProvider.f(this.mContext, "com.live.party.fileprovider", r3);
    L6:
        e = move-exception;
        com.yy.base.logger.m.e("CameraController", e);
    L9:
        return Uri.fromFile(r3);
    }

    private void QO(String[] r2, int r3) {
        com.yy.hiyo.camera.camera.e r0 = this.k;
        if (r0 == null) goto L5;
        r0.m(r2, r3);
        return;
    L5:
        JO(r2, null);
    }

    private void RO(String[] r3, int r4) {
        int r0 = this.i.styleType;
        if (r0 == 2) goto L9;
        if (r0 == 3) goto L9;
        if (r0 == 4) goto L9;
    L13:
        QO(r3, r4);
        return;
    L9:
        if (r3.length != 1) goto L13;
        if (pP(r3[0]) == true) goto L13;
        SO(r3, r4);
    }

    private void SO(String[] r3, int r4) {
        if (r3.length != 1) goto L6;
        Bundle r5 = new Bundle();
        r5.putString("key_image_path", r3[0]);
        iP(r5, true);
        return;
    }

    private static /* synthetic */ boolean UO(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L7:
        return false;
    L5:
        if (r1.toLowerCase().endsWith(".gif") == true) goto L7;
        return true;
    }

    private static /* synthetic */ boolean VO(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L7:
        return false;
    L5:
        if (r1.toLowerCase().endsWith(".gif") == true) goto L7;
        return true;
    }

    private void XO(int r8, int r9, Intent r10) {
        String r0 = "onActivityResult requestCode " + r8 + "  resultCode = " + r9;
        FO(r0);
        com.yy.base.featurelog.d.b(this.j, r0, new Object[0]);
        String[] r1 = null;
        if (r9 == (-1)) goto L5;
        if (r9 != 0) goto L61;
        Runnable r11 = new b(this);
    L58:
        com.yy.base.taskexecutor.u.W(r11);
    L61:
        String r12 = "onActivityResult paths = " + r1;
        FO(r12);
        com.yy.base.featurelog.d.b(this.j, r12, new Object[0]);
        return;
    L5:
        if (r8 != 240) goto L14;
        if (r10 == null) goto L8;
        ArrayList<String> r13 = r10.getStringArrayListExtra("result_params_selected_paths");
        r1 = new String[r13.size()];
        r13.toArray(r1);
    L8:
        StringBuilder r14 = new StringBuilder();
        r14.append("onActivityResult PhotoPickConst.Method.GALLERY_MULTI paths size = ");
        if (r1 == null) goto L11;
        int r15 = r1.length;
    L12:
        r14.append(r15);
        String r16 = r14.toString();
        FO(r16);
        com.yy.base.featurelog.d.b(this.j, r16, new Object[0]);
    L50:
        if (r1 != null) goto L52;
    L54:
        if (r1 != null) goto L56;
        String r17 = "onActivityResult sendResultFailed paths = " + r1;
        FO(r17);
        com.yy.base.featurelog.d.b(this.j, r17, new Object[0]);
    L57:
        r11 = new a(this);
        goto L58
    L56:
        FO("onActivityResult sendResultFailed paths is not image");
        com.yy.base.featurelog.d.b(this.j, "onActivityResult sendResultFailed paths is not image", new Object[0]);
        goto L57
    L52:
        if (r1.length <= 0) goto L54;
        String r18 = "onActivityResult paths length = " + r1.length;
        FO(r18);
        com.yy.base.featurelog.d.b(this.j, r18, new Object[0]);
        String r19 = r1[0];
        String r110 = "onActivityResult onReceived paths[0] = " + r19;
        FO(r110);
        com.yy.base.featurelog.d.b(this.j, r110, new Object[0]);
        com.yy.base.taskexecutor.u.W(new k(this, r19, r1, r8));
        goto L61
    L11:
        r15 = 0;
        goto L12
    L14:
        if (r8 != 1) goto L19;
        File r2 = w1.b0(getCurrentWindow().getContext(), this.c);
        String r3 = r2.getPath();
        String r4 = "onActivityResult CAMERA file path = " + r3;
        FO(r4);
        com.yy.base.featurelog.d.b(this.j, r4, new Object[0]);
        if (x1.z(r2) == false) goto L33;
        com.yy.base.featurelog.d.b(this.j, "onActivityResult CAMERA file is Image = true", new Object[0]);
        r1 = new String[]{r3};
    L22:
        boolean r5 = true;
    L34:
        if (r5 == true) goto L50;
        if (r10 == null) goto L50;
        Uri r111 = r10.getData();
        StringBuilder r6 = new StringBuilder();
        r6.append("onActivityResult data.getData() uri = ");
        r6.append(r111);
        r6.append("  uri.getPath() = ");
        String r7 = "uri is null";
        if (r111 == null) goto L39;
        String r20 = r111.getPath();
    L40:
        r6.append(r20);
        r6.append("  uri.toString() = ");
        if (r111 == null) goto L43;
        String r21 = r111.toString();
    L44:
        r6.append(r21);
        r6.append(" uri.getScheme()");
        if (r111 == null) goto L47;
        r7 = r111.getScheme();
    L47:
        r6.append(r7);
        String r22 = r6.toString();
        FO(r22);
        com.yy.base.featurelog.d.b(this.j, r22, new Object[0]);
        r1 = new String[]{w1.Q(getCurrentWindow().getContext(), r111)};
        String r23 = "onActivityResult data.getData() paths = " + r1[0];
        FO(r23);
        com.yy.base.featurelog.d.b(this.j, r23, new Object[0]);
        if (p1.E(r1[0]) == false) goto L50;
        d1.w("hago_photo_location", 1);
        nP(r111);
        goto L50
    L43:
        r21 = "uri is null";
        goto L44
    L39:
        r20 = "uri is null";
    L33:
        r5 = false;
        goto L34
    L19:
        if (r8 != 3) goto L24;
        String[] r24 = {r10.getStringExtra("key_image_path")};
    L21:
        r1 = r24;
        goto L22
    L24:
        if (r8 == 2) goto L28;
        if (r8 != 4) goto L33;
    L28:
        if (b1.c() == false) goto L33;
        Uri r25 = r10.getData();
        if (w1.e0(r25.toString()) == true) goto L32;
        return;
    L32:
        r24 = new String[]{w1.U(r25)};
        goto L21
    }

    private void ZO(AlbumConfig r17, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r18) {
        HashMap r1 = new HashMap();
        int r2 = r17.mFocusMediaTab;
        if (r2 != 1) goto L5;
        long r3 = 2;
    L12:
        int r12 = r17.mMediaMode;
        long r14 = 13;
        if (r12 != 12) goto L15;
        long r5 = 3;
    L31:
        if (r17.toolMap.size() > 0) goto L33;
    L47:
        r1.put("extra_record_mode", Long.valueOf(r3));
        r1.put("extra_enable_mode", Long.valueOf(r5));
        r1.put("extra_album_argument", r17);
        r1.put("extra_album_onselect_callback", r18);
        com.yy.framework.core.v.r().e(com.yy.appbase.a.G, r1);
        return;
    L33:
        if (r17.toolMap.containsKey("onlyVideo") == false) goto L40;
        String r7 = r17.toolMap.get("onlyVideo").toString();
        if ("1".equalsIgnoreCase(r7) == false) goto L38;
        r17.mMediaMode = 5;
        r17.type = 3;
    L42:
        if (r17.toolMap.containsKey("onlyOneTab") == true) goto L44;
    L46:
        r5 = r14;
        goto L47
    L44:
        if (Boolean.valueOf(r17.toolMap.get("onlyOneTab").toString()).booleanValue() == false) goto L46;
        r5 = r3;
        goto L47
    L38:
        if ("2".equalsIgnoreCase(r7) == false) goto L40;
        r14 = 12;
    L40:
        r14 = r5;
        goto L42
    L15:
        if (r12 != 5) goto L18;
        r5 = 13;
        goto L31
    L18:
        if (r12 != 9) goto L21;
        r5 = 4;
        goto L31
    L21:
        if (r12 != 10) goto L24;
        r5 = 8;
        goto L31
    L24:
        if (r12 != 11) goto L27;
        r5 = 2;
        goto L31
    L27:
        if (r12 != 16) goto L29;
        r5 = 14;
        goto L31
    L29:
        r5 = 15;
        goto L31
    L5:
        if (r2 != 2) goto L7;
        r3 = 4;
        goto L12
    L7:
        if (r2 == 8) goto L9;
        r3 = 1;
        goto L12
    L9:
        r3 = 8;
        goto L12
    }

    private void aP() {
        com.yy.base.featurelog.d.b(this.j, "select system photo", new Object[0]);
        FO("select system photo");
        this.d = false;
        Intent r0 = new Intent();
        r0.setType("video/*");
        r0.setAction("android.intent.action.PICK");
        ((Activity) getCurrentWindow().getContext()).startActivityForResult(r0, 4);     // Catch: Exception -> L5
    L7:
        com.yy.base.logger.m.l("CameraController", "select system video method: video album", new Object[0]);
        FO("select system video method: video album");
        com.yy.base.featurelog.d.b(this.j, "select system video method: video album", new Object[0]);
        return;
    L5:
        e = move-exception;
        com.yy.base.featurelog.d.a(this.j, "select system vidwo fail " + e, new Object[0]);
        goto L7
    }

    private void bP() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.HAGO_ALBUM_BLACK_LIST);
        if ((r0 instanceof com.yy.appbase.unifyconfig.config.album.a) == false) goto L5;
        boolean r1 = ((com.yy.appbase.unifyconfig.config.album.a) r0).c();
    L6:
        int r2 = d1.l("hago_photo_switch", 1);
        boolean r4 = false;
        if (d1.l("hago_photo_location", 0) != 1) goto L9;
        r4 = true;
    L9:
        if (r1 == false) goto L34;
        if (r2 != 0) goto L12;
        if (r4 == false) goto L12;
    L13:
        int r3 = this.g;
        if (r3 == 5) goto L19;
        if (r3 == 6) goto L19;
        if (r3 == 7) goto L19;
        if (r3 != 10) goto L34;
    L19:
        if (r3 != 6) goto L21;
        String r5 = "1";
    L26:
        C1199d r6 = new C1199d(this, r5);
        int r7 = this.g;
        if (r7 != 7) goto L30;
        AlbumConfig r8 = this.i;
    L29:
        HO(r8, r6);
        return;
    L30:
        if (r7 != 6) goto L33;
        r8 = this.i;
        if (r8.mMediaMode != 4) goto L29;
    L33:
        dP(r6);
        return;
    L21:
        if (r3 != 5) goto L23;
        r5 = "2";
        goto L26
    L23:
        if (r3 != 7) goto L25;
        r5 = "3";
        goto L26
    L25:
        r5 = "0";
    L12:
        if (1 == r2) goto L13;
    L34:
        eP();
        return;
    L5:
        r1 = true;
        goto L6
    }

    private void cP(File r5, com.yy.base.image.compress.h r6) {
        if (x1.z(r5) == true) goto L6;
        FO("compressBatch onSelected, but file don`t image, fail");
        com.yy.base.featurelog.d.b(this.j, "compressBatch onSelected, but file don`t image, fail", new Object[0]);
        return;
    L6:
        FO("compressBatch onSelected");
        com.yy.base.featurelog.d.b(this.j, "compressBatch onSuccess", new Object[0]);
        Bundle r0 = new Bundle();
        r0.putString("key_image_path", r5.getAbsolutePath());
        iP(r0, false);
        if (r6 == null) goto L10;
        r6.a(r5);
        return;
    }

    private void dP(com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r4) {
        int r0 = this.i.type;
        if (r0 != 1) goto L6;
        Set<MimeType> r1 = MimeType.ofAll();
    L18:
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.s(getEnvironment().getActivity()).u(r1).z(4).t(this.i.maxCount).v(this.i.originalMaxSize).q(true).x(this.i.styleType).w(this.i.mMediaMode).r(this.g).y(this.i.singleSelectMode).p(this.i).m(r4);
        return;
    L6:
        if (r0 != 6) goto L9;
        r1 = MimeType.ofExclusiveGif();
        goto L18
    L9:
        if (r0 != 5) goto L12;
        r1 = MimeType.ofImageExclusiveGif();
        goto L18
    L12:
        if (r0 != 3) goto L15;
        r1 = MimeType.ofVideo();
        goto L18
    L15:
        if (r0 != 7) goto L17;
        r1 = MimeType.ofPngAndJpeg();
        goto L18
    L17:
        r1 = MimeType.ofImage();
        goto L18
    }

    private void eP() {
        com.yy.base.featurelog.d.b(this.j, "select system photo", new Object[0]);
        FO("select system photo");
        this.d = false;
        Intent r0 = new Intent();
        r0.setType("image/*");
        r0.setAction("android.intent.action.PICK");
        ((Activity) getCurrentWindow().getContext()).startActivityForResult(r0, 2);     // Catch: Exception -> L5
    L10:
        com.yy.base.logger.m.l("CameraController", "select system photo method: gallery", new Object[0]);
        FO("select system photo method: gallery");
        com.yy.base.featurelog.d.b(this.j, "select system photo method: gallery", new Object[0]);
        return;
    L5:
        e = move-exception;
        com.yy.base.featurelog.d.a(this.j, "select system photo fail " + e, new Object[0]);
        com.yy.base.logger.m.c(this, "selectPhoto fail, %s", e, new Object[0]);
        Intent r5 = new Intent();
        r5.setType("image/*");
        r5.setAction("android.intent.action.GET_CONTENT");
        ((Activity) getCurrentWindow().getContext()).startActivityForResult(r0, 2);     // Catch: Exception -> L9
    L9:
        com.yy.base.featurelog.d.a(this.j, "select system photo retry fail " + e, new Object[0]);
        com.yy.base.logger.m.c(this, "selectPhoto retry fail, %s", e, new Object[0]);
        goto L10
    }

    private void nP(Uri r6) {
        String r0 = "uri null";
        if (r6 == null) goto L5;
        String r1 = r6.getPath();
    L6:
        if (r6 == null) goto L8;
        String r2 = r6.toString();
    L9:
        if (r6 == null) goto L11;
        r0 = r6.getScheme();
    L11:
        StatisContent r7 = new StatisContent();
        r7.h("act", "hagoperf");
        r7.h("sfield", r1);
        r7.h("sfieldtwo", r2);
        r7.h("sfieldthree", r0);
        r7.h("perftype", "selectphoto");
        com.yy.yylite.commonbase.hiido.i.M(r7);
        return;
    L8:
        r2 = "uri null";
        goto L9
    L5:
        r1 = "uri null";
        goto L6
    }

    private void oP() {
        com.yy.base.featurelog.d.b(this.j, "invoke system take photo", new Object[0]);
        FO("invoke system take photo");
        this.d = true;
        Intent r3 = new Intent("android.media.action.IMAGE_CAPTURE");
        this.c = com.yy.appbase.account.b.n() + "_" + System.currentTimeMillis() + ".jpg";
        File r4 = w1.b0(getCurrentWindow().getContext(), this.c);
        r4.delete();
        r3.putExtra("output", PO(r4));
        ((Activity) getCurrentWindow().getContext()).startActivityForResult(r3, 1);     // Catch: Exception -> L5
    L7:
        com.yy.base.logger.m.l("CameraController", "pick photo method: take photo", new Object[0]);
        FO("invoke system take photo  method: take photo");
        com.yy.base.featurelog.d.b(this.j, "invoke system take photo  method: take photo", new Object[0]);
        return;
    L5:
        e = move-exception;
        com.yy.base.featurelog.d.b(this.j, "invoke system take photo fail " + e, new Object[0]);
        com.yy.base.logger.m.c("CameraController", "takePotoFromCamera fail, %s", e, new Object[0]);
        goto L7
    }

    public static /* synthetic */ boolean tO(String r0) {
        return UO(r0);
    }

    public static /* synthetic */ boolean uO(String r0) {
        return VO(r0);
    }

    static /* synthetic */ com.yy.hiyo.camera.camera.e vO(d r0) {
        return r0.k;
    }

    static /* synthetic */ void wO(d r0, String[] r1, int r2) {
        r0.RO(r1, r2);
    }

    static /* synthetic */ void xO(d r0, AlbumConfig r1, com.yy.hiyo.camera.base.ablum_select.mulitablumselect.b.c r2) {
        r0.ZO(r1, r2);
    }

    static /* synthetic */ Context yO(d r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context zO(d r0) {
        return r0.mContext;
    }

    public void GO(String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L6;
        return;
    L6:
        if (this.b != 4) goto L11;
        com.yy.hiyo.camera.camera.e r8 = this.k;
        if (r8 == null) goto L32;
        r8.u();
        return;
    L32:
        return;
    L11:
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inJustDecodeBounds = true;
        x1.e(r7, r0);
        int r1 = r0.outHeight;
        int r2 = r0.outWidth;
        if (r1 < r2) goto L15;
        r1 = r2;
    L15:
        int r3 = this.g;
        if (r3 != 3) goto L18;
    L28:
        com.yy.hiyo.camera.camera.e r9 = this.k;
        if (r9 == null) goto L35;
    L30:
        r9.u();
        return;
    L35:
        return;
    L18:
        if (r3 == 5) goto L28;
        if (w1.M(r7) >= FileUtil.LOCAL_REPORT_FILE_MAX_SIZE) goto L22;
    L27:
        com.yy.base.logger.m.l("CameraController", "show low quality dialog", new Object[0]);
        this.mDialogLinkManager.x(this.n);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026515").p("function_id", "show"));
        return;
    L22:
        if (r1 < 300) goto L27;
        r9 = this.k;
        if (r9 != null) goto L30;
    }

    public void IO(String r7, com.yy.base.image.compress.h r8) {
        com.yy.base.featurelog.d.b(this.j, "compress patch = " + r7, new Object[0]);
        if (TextUtils.isEmpty(r7) == false) goto L5;
    L12:
        com.yy.base.logger.m.l("CameraController", "path is null or is not image", new Object[0]);
        sendMessage(com.yy.framework.core.d.MSG_CHECK_STORAGE);
        return;
    L5:
        if (pP(r7) == false) goto L12;
        if (TextUtils.isEmpty(w1.L(r7)) == false) goto L10;
        File r0 = w1.b0(this.mContext, com.yy.appbase.account.b.n() + "_" + System.currentTimeMillis() + ".jpg");
        w1.t(r7, r0.getAbsolutePath());
        r7 = r0.getPath();
    L10:
        String r1 = w1.b0(this.mContext, "").getPath();
        com.yy.base.featurelog.d.b(this.j, "compress target path = " + r1, new Object[0]);
        com.yy.base.logger.m.l("CameraController", "compress target path: " + r1, new Object[0]);
        Luban.q(this.mContext).p(r7).s(r1).k(new com.yy.hiyo.camera.camera.b()).r(new h(this, r8)).m();
    }

    public void JO(String[] r9, com.yy.base.image.compress.h r10) {
        int r0 = r9.length;
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L13;
        String r4 = r9[r2];
        com.yy.base.featurelog.d.b(this.j, "compressBatch patch = " + r4, new Object[0]);
        if (TextUtils.isEmpty(r4) == true) goto L11;
        if (pP(r4) == false) goto L11;
        r2 = r2 + 1;
    L11:
        com.yy.base.logger.m.l("CameraController", "compressBatch, path is null or is not image", new Object[0]);
        sendMessage(com.yy.framework.core.d.MSG_CHECK_STORAGE);
        return;
    L13:
        StringBuilder r3 = new StringBuilder();
        r3.append(w1.d0());
        String r5 = File.separator;
        r3.append(r5);
        r3.append(com.yy.appbase.account.b.n());
        r3.append(r5);
        r3.append("image");
        File r6 = new File(r3.toString());
        if (r6.exists() == true) goto L16;
        r6.mkdirs();
    L16:
        com.yy.base.featurelog.d.b(this.j, "compressBatch target path = " + r6, new Object[0]);
        Luban.q(this.mContext).q(Arrays.asList(r9)).s(r6.getAbsolutePath()).k(new com.yy.hiyo.camera.camera.c()).r(new i(this, r10)).m();     // Catch: Exception -> L19
        return;
    L19:
        e = move-exception;
        com.yy.base.logger.m.c("CameraController", "compressBatch, Luban compress error:%s", e, new Object[0]);
        int r7 = r9.length;
    L21:
        if (r1 >= r7) goto L30;
        cP(new File(r9[r1]), r10);
        r1 = r1 + 1;
        goto L21
    }

    public float KO() {
        return this.h;
    }

    public boolean LO() {
        return this.d;
    }

    public int MO() {
        return this.b;
    }

    public void NO() {
        int r0 = this.b;
        if (r0 != 1) goto L5;
        oP();
        return;
    L5:
        if (r0 != 2) goto L7;
        bP();
        return;
    L7:
        if (r0 != 4) goto L15;
        aP();
        return;
    }

    public int OO() {
        return this.a;
    }

    public void TO() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public void WO(int r2, int r3, Intent r4) {
        com.yy.base.taskexecutor.u.q(new j(this, r2, r3, r4));
    }

    public void YO() {
        sendMessageSync(com.yy.framework.core.f.d);
        com.yy.base.taskexecutor.u.X(new g(this), 800);
    }

    public void fP(CopyOnWriteArrayList<com.yy.base.image.compress.a> r3) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.f.e;
        r0.obj = r3;
        sendMessageSync(r0);
    }

    public void gP() {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putInt("key_request_code", this.f);
        r1.putInt("key_result", 3);
        r0.what = com.yy.framework.core.f.b;
        r0.setData(r1);
        sendMessageSync(r0);
        t();
    }

    public void hP() {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putInt("key_request_code", this.f);
        r1.putInt("key_result", 2);
        r0.what = com.yy.framework.core.f.b;
        r0.setData(r1);
        sendMessageSync(r0);
        t();
    }

    public void iP(Bundle r6, boolean r7) {
        String r0 = r6.getString("key_image_path");
        if (b1.c() == true) goto L5;
    L11:
        Message r8 = Message.obtain();
        r6.putInt("key_request_code", this.f);
        r6.putInt("key_result", 1);
        r8.what = com.yy.framework.core.f.b;
        r8.setData(r6);
        sendMessageSync(r8);
        t();
        return;
    L5:
        if (w1.e0(r0) == false) goto L11;
        Context r1 = this.mContext;
        StringBuilder r2 = new StringBuilder();
        r2.append(com.yy.appbase.account.b.n());
        r2.append("_");
        r2.append(System.currentTimeMillis());
        if (r7 == false) goto L9;
        String r9 = ".mp4";
    L10:
        r2.append(r9);
        File r10 = w1.b0(r1, r2.toString());
        mP();
        com.yy.base.taskexecutor.u.q(new f(this, r0, r10, r6));
        return;
    L9:
        r9 = ".jpg";
        goto L10
    }

    public void jP(q.d r1) {
        this.l = r1;
    }

    public int kD() {
        return this.g;
    }

    public void kP(q.e r1) {
        this.m = r1;
    }

    public void lP(com.yy.hiyo.camera.camera.e r1) {
        this.k = r1;
    }

    public void mP() {
        if (this.mDialogLinkManager != null) goto L5;
        this.mDialogLinkManager = new com.yy.framework.core.ui.dialog.frame.h(this.mContext);
    L5:
        this.mDialogLinkManager.x(new m0(x0.k(R.string.str_tips_processing), true, false, null));
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        com.yy.base.logger.m.l("CameraController", "onWindowBackKeyEvent", new Object[0]);
        com.yy.hiyo.camera.camera.e r0 = this.k;
        if (r0 == null) goto L7;
        r0.p();
        return true;
    L7:
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        q.e r0 = this.m;
        if (r0 == null) goto L5;
        r0.b(r2);
    L5:
        this.k = null;
    }

    public boolean pP(String r3) {
        return qP(new String[]{r3});
    }

    public boolean qP(String[] r4) {
        int r1 = 0;
    L4:
        if (r1 >= r4.length) goto L9;
        if (x1.A(r4[r1]) == false) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    public void t() {
        sendMessageSync(com.yy.framework.core.f.a);
    }
}
