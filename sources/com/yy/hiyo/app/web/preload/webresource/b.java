package com.yy.hiyo.app.web.preload.webresource;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.base.utils.filestorage.d;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiyo.app.web.preload.c;
import com.yy.hiyo.app.web.preload.config.ProjectConfigItem;
import com.yy.hiyo.game.base.config.WebPreloadConfig;
import com.yy.webservice.StatParams;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private a a;

    public interface a {
        ProjectConfigItem tg(String r1);
    }

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.webresource.b$b, reason: collision with other inner class name */
    public static class C1061b {
        public WebResourceResponse a;
        public ProjectConfigItem b;

        public C1061b() {
        }
    }

    public b(a r1) {
        this.a = r1;
    }

    private static String a(String r4) {
        String r0 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(r4));
        if (p1.E(r0) == true) goto L5;
        return r0;
    L5:
        if (r4.endsWith(".js") == false) goto L9;
        return "application/javascript";
    L9:
        if (r4.endsWith(".html") == false) goto L13;
        return "text/html";
    L13:
        if (r4.endsWith(".css") == false) goto L17;
        return "text/css";
    L17:
        if (r4.endsWith(".json") == false) goto L20;
        return "application/json";
    L20:
        String r1 = w1.K(r4);
        String r2 = d.g(r1);
        if (g.e() == false) goto L30;
        if (com.yy.base.g.f == false) goto L30;
        if (p1.E(r2) == false) goto L30;
        if (p1.G(r1) == false) goto L30;
        m.d("Web_Preload_ResourceManager", "resPath file MimeType is Empty, extTwo:%s, mimeType:%s, filePath:%s", new Object[]{r1, r2, r4});
    L30:
        return r2;
    }

    private String b(String r2, String r3) {
        if (r2.startsWith(r3) == true) goto L5;
        return null;
    L5:
        return r2.substring(r3.length());
    }

    private WebResourceResponse c(String r8, ProjectConfigItem r9) {
        if (r9 != null) goto L4;
        return null;
    L4:
        if (p1.E(r8) == false) goto L6;
        return null;
    L6:
        if (p1.E(r9.zipMd5) == true) goto L34;
        File r0 = new File(com.yy.hiyo.app.web.preload.a.h().getAbsolutePath(), r9.zipMd5);
        if (r9.renderMode != 1) goto L18;
        if (r8.endsWith(".html") == false) goto L18;
        if (d1.g("webprerender", true) == false) goto L18;
        String r3 = r9.getPreRenderLanguage(SystemUtils.f());
        if (p1.E(r3) == true) goto L18;
        if (g() == false) goto L18;
        String r1 = r8.substring(0, r8.length() - 4) + r3 + ".html";
        WebResourceResponse r4 = d(r1, r9.zipMd5, r0);
        if (r4 == null) goto L29;
        if (l.E() == false) goto L27;
        m.l("Web_Preload_ResourceManager", "命中预渲染模式：加载%s换成加载%s成功!", new Object[]{r8, r1});
    L27:
        return r4;
    L29:
        if (l.E() == false) goto L18;
        m.l("Web_Preload_ResourceManager", "命中预渲染模式：加载%s换成加载%s失败!", new Object[]{r8, r1});
    L18:
        return d(r8, r9.zipMd5, r0);
    L34:
        return null;
    }

    private WebResourceResponse d(String r3, String r4, File r5) {
        if (com.yy.hiyo.app.web.preload.a.j(r4, r3) == false) goto L7;
        boolean r6 = com.yy.base.g.a;
        return null;
    L7:
        return f(r3, r4, r5, new File(r5.getAbsolutePath(), r3));
    }

    private WebResourceResponse f(String r5, String r6, File r7, File r8) {
        if (r8 != null) goto L6;
        return null;
    L6:
        if (r8.exists() == true) goto L12;
        if (c.a() == false) goto L10;
        m.l("Web_Preload_ResourceManager", "res file not exist!", new Object[0]);
    L10:
        return null;
    L12:
        if (com.yy.hiyo.app.web.preload.a.m(r6, r7, r8, r5) == false) goto L14;
        String r9 = a(r8.getAbsolutePath());
        return new WebResourceResponse(r9, "utf-8", new FileInputStream(r8));
    L20:
        e = move-exception;
        m.e("Web_Preload_ResourceManager", e);
        return null;
    L14:
        if (c.a() == false) goto L16;
        m.l("Web_Preload_ResourceManager", "res file size is not right!", new Object[0]);
    L16:
        return null;
    }

    private void h(String r5, boolean r6, @Nullable WebEnvSettings r7) {
        if (c1.d() == false) goto L12;
        HashMap r0 = new HashMap(1);
        if (r7 != null) goto L7;
    L9:
        String r8 = "0";
    L10:
        r0.put("is_from_deeplink", r8);
        i.J("hyWebCacheHit/" + r5, 0, String.valueOf(!r6 ? 1 : 0), r0);
        return;
    L7:
        if (r7.isFromDeepLink == false) goto L9;
        r8 = "1";
        goto L10
    }

    public C1061b e(Uri r11, IWebBusinessHandler r12) {
        String r13 = r11.toString();
        WebEnvSettings r1 = null;
        if (p1.E(r13) == false) goto L5;
        return null;
    L5:
        String[] r14 = r13.split("\\?", 2);
        boolean r3 = false;
        if (r14 != null) goto L8;
    L74:
        m.d("Web_Preload_ResourceManager", "url fomat error1", new Object[0]);
        return null;
    L8:
        if (r14.length <= 0) goto L74;
        String[] r15 = r14[0].split("#", 2);
        if (r15 != null) goto L13;
    L72:
        m.d("Web_Preload_ResourceManager", "url fomat error1.2", new Object[0]);
        return null;
    L13:
        if (r15.length <= 0) goto L72;
        String r16 = r15[0];
        com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.WEB_PRELOAD_CONFIG);
        if ((r4 instanceof WebPreloadConfig) == false) goto L23;
        Iterator<String> r5 = ((WebPreloadConfig) r4).getPreloadConfig().iterator();
        String r6 = null;
    L19:
        if (r5.hasNext() == false) goto L24;
        String r7 = r5.next();
        if (r6 != null) goto L24;
        r6 = b(r16, r7);
    L24:
        if (r6 == null) goto L26;
        String[] r8 = r6.split("/", 2);
        if (r8 != null) goto L32;
    L70:
        m.d("Web_Preload_ResourceManager", "url fomat error2", new Object[0]);
        return null;
    L32:
        if (r8.length != 2) goto L70;
        String r9 = r8[0];
        String r10 = r8[1];
        if (this.a != null) goto L37;
        return null;
    L37:
        if (c.a() == false) goto L39;
        m.l("Web_Preload_ResourceManager", "url in whitelist %s!", new Object[]{r16});
    L39:
        C1061b r17 = new C1061b();
        ProjectConfigItem r18 = this.a.tg(r9);
        r17.b = r18;
        WebResourceResponse r19 = c(r10, r18);
        r17.a = r19;
        if (r10 != null) goto L42;
    L68:
        return r17;
    L42:
        if (r10.endsWith(".html") == false) goto L68;
        if (p1.E(r9) == true) goto L68;
        if (c.a() == false) goto L52;
        Object[] r2 = new Object[2];
        r2[0] = r16;
        if (r19 == null) goto L50;
        boolean r110 = true;
    L51:
        r2[1] = String.valueOf(r110);
        m.l("Web_Preload_ResourceManager", "onProjectHitCache report item %s, hit %s!", r2);
        goto L52
    L50:
        r110 = false;
    L52:
        if (r12 == null) goto L55;
        r1 = r12.getWebEnvSettings();
    L55:
        if (r19 == null) goto L57;
        r3 = true;
    L57:
        h(r9, r3, r1);
        if (r17.a == null) goto L68;
        if (r1 == null) goto L68;
        StatParams r111 = r1.statParams;
        if (r111.localZipCacheHit == true) goto L67;
        ProjectConfigItem r112 = r17.b;
        if (r112 == null) goto L65;
        String r113 = r112.zipMd5;
    L66:
        r111.localZipMd5 = r113;
        goto L67
    L65:
        r113 = "";
    L67:
        r111.localZipCacheHit = true;
        goto L68
    L26:
        if (c.a() == false) goto L28;
        m.l("Web_Preload_ResourceManager", "url not in whitelist!", new Object[0]);
    L28:
        return null;
    L23:
        r6 = null;
        goto L24
    }

    public boolean g() {
        return false;
    }
}
