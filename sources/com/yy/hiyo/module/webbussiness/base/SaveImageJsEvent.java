package com.yy.hiyo.module.webbussiness.base;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hiyo.grace.r1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.HttpUtil;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.io.File;

/* JADX INFO: loaded from: classes8.dex */
public class SaveImageJsEvent implements JsEvent {

    @DontProguardClass
    static class SaveImageParam {
        boolean deleteTmp;
        String imageBase64;
        String md5;
        String name;
        String url;
        boolean useDCIM;

        SaveImageParam() {
            this.md5 = "";
            this.deleteTmp = true;
        }
    }

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ SaveImageJsEvent c;

        /* JADX INFO: renamed from: com.yy.hiyo.module.webbussiness.base.SaveImageJsEvent$a$a, reason: collision with other inner class name */
        class C2162a extends com.yy.appbase.permission.helper.j {
            final /* synthetic */ a a;

            /* JADX INFO: renamed from: com.yy.hiyo.module.webbussiness.base.SaveImageJsEvent$a$a$a, reason: collision with other inner class name */
            class RunnableC2163a implements Runnable {
                final /* synthetic */ C2162a a;

                RunnableC2163a(C2162a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a r0 = this.a.a;
                    r0.c.b(r0.a, r0.b);
                }
            }

            C2162a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.permission.helper.j, com.yy.appbase.permission.helper.a
            public void a(@NonNull String[] r2) {
                BaseJsParam r3 = BaseJsParam.errorParam(-1, "had no permission");
                IJsEventCallback r0 = this.a.b;
                if (r0 == null) goto L6;
                r0.callJs(r3);
                return;
            }

            @Override // com.yy.appbase.permission.helper.a
            public void b(@NonNull String[] r1) {
                com.yy.base.taskexecutor.u.q(new RunnableC2163a(this));
            }
        }

        a(SaveImageJsEvent r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.permission.helper.e.e(com.yy.base.startup.a.g().c(), new C2162a(this));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.d("SaveImageJsEvent", "savaImage error:" + e.getMessage(), new Object[0]);
        }
    }

    class b implements com.hiyo.grace.components.converter.file.a {
        final /* synthetic */ SaveImageParam a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ SaveImageJsEvent d;

        b(SaveImageJsEvent r1, SaveImageParam r2, String r3, IJsEventCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public static /* synthetic */ void c(SaveImageParam r0, String r1) {
            d(r0, r1);
        }

        private static /* synthetic */ void d(SaveImageParam r0, String r1) {
            if (r0.deleteTmp == false) goto L6;
            w1.D(r1);
            return;
        }

        @Override // com.hiyo.grace.components.converter.file.a
        public boolean a() {
            return false;
        }

        @Override // com.hiyo.grace.components.converter.file.a
        public void b(long r1, long r3) {
        }

        @Override // com.hiyo.grace.h
        public void onFailure(com.hiyo.grace.g<File> r7, Throwable r8) {
            com.yy.base.logger.m.d("SaveImageJsEvent", "downloadRes url: %s, path: %s", new Object[]{this.a.url, this.b, r8});
            com.yy.base.featurelog.d.a("FTQuicFileDownload", "downloadRes url: %s, path: %s", new Object[]{this.a.url, this.b, r8});
            if (this.c == null) goto L6;
            this.c.callJs(BaseJsParam.errorParam(0, "" + r8.toString()));
            return;
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<File> r5, r1<File> r6) {
            com.yy.base.logger.m.l("SaveImageJsEvent", "download dynamic resource success url: %s, path: %s", new Object[]{this.a.url, this.b});
            com.yy.base.featurelog.d.b("FTQuicFileDownload", "download dynamic resource success url: %s, path: %s", new Object[]{this.a.url, this.b});
            com.yy.base.imageloader.q.e(this.b);
            BaseJsParam.DataBuilder r7 = BaseJsParam.builder();
            r7.put(RemoteMessageConst.Notification.URL, this.a.url);
            r7.put("img_path", this.b);
            IJsEventCallback r8 = this.c;
            if (r8 == null) goto L5;
            r8.callJs(r7.build());
        L5:
            final SaveImageParam r9 = this.a;
            final String r10 = this.b;
            com.yy.base.taskexecutor.u.q(new v0(r9, r10));
        }
    }

    public SaveImageJsEvent() {
    }

    private void a(@Nullable IJsEventCallback r4, SaveImageParam r5, String r6) {
        String r7 = r6 + File.separator + r5.name;
        HttpUtil.downloadFile(r5.url, r7, r5.md5, new b(this, r5, r7, r4));
    }

    private void c(@Nullable IJsEventCallback r5, SaveImageParam r6, String r7) {
        String r8 = com.yy.base.utils.e.c(r6.imageBase64, r7, r6.name);
        com.yy.base.logger.m.l("SaveImageJsEvent", "saveLocalImage imagePath: %s", new Object[]{r8});
        if (TextUtils.isEmpty(r8) == false) goto L6;
        if (r5 == null) goto L13;
        r5.callJs(BaseJsParam.errorParam(0, "save failed"));
        return;
    L13:
        return;
    L6:
        com.yy.base.imageloader.q.e(r8);
        BaseJsParam.DataBuilder r0 = BaseJsParam.builder();
        r0.put("img_path", r8);
        if (r5 == null) goto L10;
        r5.callJs(r0.build());
    L10:
        if (r6.deleteTmp == false) goto L15;
        w1.D(r8);
        return;
    }

    public void b(@NonNull String r7, @Nullable IJsEventCallback r8) {
        SaveImageParam r1 = (SaveImageParam) com.yy.base.utils.json.a.j(r7, SaveImageParam.class);     // Catch: Exception -> L37
        if (r1 != null) goto L11;
        BaseJsParam r9 = BaseJsParam.errorParam(0, "paramJson is not right");     // Catch: Exception -> L37
        if (r8 == null) goto L42;
        r8.callJs(r9);     // Catch: Exception -> L37
        return;
    L42:
        return;
    L11:
        if (p1.E(r1.url) == false) goto L18;
        if (p1.E(r1.imageBase64) == false) goto L18;
        com.yy.base.logger.m.d("SaveImageJsEvent", "savaImage illegal param: %s", new Object[]{r7});     // Catch: Exception -> L37
        BaseJsParam r2 = BaseJsParam.errorParam(0, "url or imageBase64 is not right");     // Catch: Exception -> L37
        if (r8 == null) goto L18;
        r8.callJs(r2);     // Catch: Exception -> L37
    L18:
        if (p1.E(r1.name) == false) goto L23;
        com.yy.base.logger.m.d("SaveImageJsEvent", "savaImage illegal param: %s", new Object[]{r7});     // Catch: Exception -> L37
        BaseJsParam r10 = BaseJsParam.errorParam(0, "name is not right");     // Catch: Exception -> L37
        if (r8 == null) goto L23;
        r8.callJs(r10);     // Catch: Exception -> L37
    L23:
        if (r1.useDCIM == true) goto L25;
        String r11 = w1.d0();     // Catch: Exception -> L37
    L31:
        if (TextUtils.isEmpty(r1.url) == true) goto L34;
        a(r8, r1, r11);     // Catch: Exception -> L37
        return;
    L34:
        if (TextUtils.isEmpty(r1.imageBase64) == true) goto L44;
        c(r8, r1, r11);     // Catch: Exception -> L37
        return;
    L44:
        return;
    L25:
        if (Build.BRAND.equals("Xiaomi") == false) goto L28;
        StringBuilder r12 = new StringBuilder();     // Catch: Exception -> L37
        r12.append(Environment.getExternalStorageDirectory().getPath());     // Catch: Exception -> L37
        r12.append("/DCIM/Camera");     // Catch: Exception -> L37
    L27:
        r11 = r12.toString();     // Catch: Exception -> L37
        goto L31
    L28:
        r12 = new StringBuilder();     // Catch: Exception -> L37
        r12.append(Environment.getExternalStorageDirectory().getPath());     // Catch: Exception -> L37
        r12.append("/DCIM");     // Catch: Exception -> L37
    L37:
        e = move-exception;
        if (r8 == null) goto L45;
        r8.callJs(BaseJsParam.errorParam(0, e.toString()));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("SaveImageJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.W(new a(this, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.x;
    }
}
