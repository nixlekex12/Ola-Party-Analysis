package com.yy.hiyo.game.framework.msg.gamemsgproxy.gameutilservice;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bumptech.glide.load.DataSource;
import com.yy.appbase.data.GameSaveDataDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.appbase.service.o;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.framework.msg.gamemsgproxy.i;
import downloader.e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class a extends com.yy.hiyo.game.framework.msg.gamemsgproxy.proxy.a {

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.msg.gamemsgproxy.gameutilservice.a$a, reason: collision with other inner class name */
    class RunnableC1855a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ a d;

        RunnableC1855a(a r1, String r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.appbase.account.b.n() > 0) goto L6;
            m.l("LuaGameUtilController", "gameSaveDataToLocal fail,user not login,context:%s, key:%s, value:%s", new Object[]{this.a, this.b, this.c});
            this.d.yO(this.a, this.b, false);
            return;
        L6:
            o r0 = (o) this.d.getServiceManager().U(o.class);
            if (r0 != null) goto L10;
            m.l("LuaGameUtilController", "gameSaveDataToLocal fail,db null,context:%s, key:%s, value:%s", new Object[]{this.a, this.b, this.c});
            this.d.yO(this.a, this.b, false);
            return;
        L10:
            j r1 = r0.Pk(GameSaveDataDBBean.class);
            if (r1 != null) goto L14;
            m.l("LuaGameUtilController", "gameSaveDataToLocal fail,mybox null,context:%s, key:%s, value:%s", new Object[]{this.a, this.b, this.c});
            this.d.yO(this.a, this.b, false);
            return;
        L14:
            GameSaveDataDBBean r2 = new GameSaveDataDBBean();
            r2.setContext(this.a);
            r2.setKey(this.b);
            r2.setTs(System.currentTimeMillis());
            r2.setValue(this.c);
            r1.u(r2);
            this.d.yO(this.a, this.b, true);
            m.l("LuaGameUtilController", "gameSaveDataToLocal context:%s, key:%s, data:%s", new Object[]{this.a, this.b, this.c});
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.msg.gamemsgproxy.gameutilservice.a$b$a, reason: collision with other inner class name */
        class C1856a implements j.l {
            final /* synthetic */ b a;

            C1856a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.data.j.l
            public void a(ArrayList r5) {
                m.l("LuaGameUtilController", "datas:" + r5, new Object[0]);
                if (r5 != null) goto L5;
            L15:
                b r6 = this.a;
                r6.c.xO(r6.a, r6.b, "", false);
                return;
            L5:
                if (r5.isEmpty() == true) goto L15;
                Iterator r7 = r5.iterator();
            L8:
                if (r7.hasNext() == false) goto L15;
                GameSaveDataDBBean r0 = (GameSaveDataDBBean) r7.next();
                if (r0 == null) goto L8;
                if (this.a.b.equals(r0.getKey()) == false) goto L8;
                b r8 = this.a;
                r8.c.xO(r8.a, r8.b, com.yy.base.utils.json.a.o(r0), true);
            }
        }

        b(a r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.appbase.account.b.n() > 0) goto L6;
            m.l("LuaGameUtilController", "gameLoadDataFromLocal fail,user not login,context:%s, key:%s", new Object[]{this.a, this.b});
            this.c.xO(this.a, this.b, "", false);
            return;
        L6:
            o r0 = (o) this.c.getServiceManager().U(o.class);
            if (r0 != null) goto L10;
            m.l("LuaGameUtilController", "gameLoadDataFromLocal fail,db null,context:%s, key:%s, value:%s", new Object[]{this.a, this.b});
            this.c.xO(this.a, this.b, "", false);
            return;
        L10:
            j r1 = r0.Pk(GameSaveDataDBBean.class);
            if (r1 != null) goto L14;
            m.l("LuaGameUtilController", "gameLoadDataFromLocal fail,mybox null,context:%s, key:%s, value:%s", new Object[]{this.a, this.b});
            return;
        L14:
            r1.F(new C1856a(this));
        }
    }

    class c implements e {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ a d;

        c(a r1, String r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(downloader.c r1) {
        }

        @Override // downloader.e
        public void c(downloader.c r11, long r12, long r14) {
            m.l("LuaGameUtilController", "gameDownloadFile, onProgressChange: totalSize:%d, curSize:%s", new Object[]{Long.valueOf(r12), Long.valueOf(r14)});
            this.d.vO(this.a, this.b, this.c, r14, r12);
        }

        @Override // downloader.e
        public void d(downloader.c r5, int r6, String r7) {
            this.d.uO(this.a, this.b, this.c, false);
            m.l("LuaGameUtilController", "gameDownloadFile, url:%s, errorType:%d, errorInfo:%s", new Object[]{this.b, Integer.valueOf(r6), r7});
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(downloader.c r5) {
            this.d.uO(this.a, this.b, this.c, true);
            m.l("LuaGameUtilController", "gameDownloadFile complete, context:%s, url:%s, toFilePath:%s", new Object[]{this.a, this.b, this.c});
        }
    }

    class d implements g.d {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.msg.gamemsgproxy.gameutilservice.a$d$a, reason: collision with other inner class name */
        class RunnableC1857a implements Runnable {
            final /* synthetic */ Bitmap a;
            final /* synthetic */ d b;

            RunnableC1857a(d r1, Bitmap r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Bitmap r0 = this.a;
                if (r0 != null) goto L5;
            L11:
                d r1 = this.b;
                r1.c.wO(r1.a, r1.b, null);
                return;
            L5:
                if (r0.isRecycled() == true) goto L11;
                byte[] r2 = this.b.c.zO(this.a);
                if (r2 == null) goto L11;
                d r3 = this.b;
                r3.c.wO(r3.a, r3.b, r2);
            }
        }

        d(a r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r4) {
            m.c("LuaGameUtilController", "getImageData failed :%s", r4, new Object[0]);
            this.c.wO(this.a, this.b, null);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r2) {
            u.q(new RunnableC1857a(this, r2));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    public a(com.yy.framework.core.m r1, com.yy.hiyo.game.framework.msg.gamemsgproxy.b r2) {
        super(r1, r2);
        z.i().p(com.yy.framework.core.e.i, this);
    }

    public void AO(String r8, String r9, String r10, int r11) {
        if (p1.E(r9) == false) goto L5;
    L13:
        m.l("LuaGameUtilController", "gameDownloadFile err,context:%s, fileUrl:%s, toFilePath:%s", new Object[]{r8, r9, r10});
        uO(r8, r9, r10, false);
        return;
    L5:
        if (p1.E(r10) == true) goto L13;
        int r0 = r10.lastIndexOf("/");
        if (r0 >= 0) goto L11;
        m.l("LuaGameUtilController", "toFilePath not valid,path:%s", new Object[]{r10});
        uO(r8, r9, r10, false);
        return;
    L11:
        int r1 = r0 + 1;
        String r6 = r10.substring(0, r1);
        String r2 = r10.substring(r1);
        m.l("LuaGameUtilController", "gameDownloadFile, context:%s, url:%s, toFilePath:%s", new Object[]{r8, r9, r10});
        downloader.c.a r3 = new downloader.c.a(r9, r6, r2);
        r3.m(true);
        r3.n(DownloadBussinessGroup.c);
        r3.j(r11);
        r3.f(new c(this, r8, r9, r10));
        r3.a().k();
    }

    public void BO(String r5, String r6) {
        if (p1.E(r6) == false) goto L6;
        m.l("LuaGameUtilController", "gameSaveDataToLocal fail,key is empty", new Object[0]);
        xO(r5, r6, "", false);
        return;
    L6:
        u.q(new b(this, r5, r6));
    }

    public void CO(String r2, String r3, String r4) {
        if (p1.E(r3) == false) goto L6;
        m.l("LuaGameUtilController", "gameSaveDataToLocal fail,key is empty", new Object[0]);
        return;
    L6:
        u.q(new RunnableC1855a(this, r2, r3, r4));
    }

    public void DO(String r4, String r5, int r6, int r7) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        m.l("LuaGameUtilController", "getImageData fail,img url is empty", new Object[0]);
        return;
    L6:
        g.H(this.mContext, r5 + x1.v(r6, r7, false), new d(this, r4, r5));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r1) {
        super.notify(r1);
        int r2 = r1.a;
        int r3 = com.yy.framework.core.e.b;
    }

    public void uO(String r3, String r4, String r5, boolean r6) {
        HashMap r0 = new HashMap();
        r0.put("context", r3);
        r0.put("fileUrl", r4);
        r0.put("localFilePath", r5);
        r0.put("success", Boolean.valueOf(r6));
        tO().c("appDownloadFileCallback", r0, i.a);
    }

    public void vO(String r3, String r4, String r5, long r6, long r8) {
        com.google.gson.m r0 = new com.google.gson.m();
        r0.o("context", r3);
        r0.o("fileUrl", r4);
        r0.o("localFilePath", r5);
        r0.n("currentSize", Long.valueOf(r6));
        r0.n("totalSize", Long.valueOf(r8));
        HashMap r7 = new HashMap();
        r7.put("0", r0.toString());
        tO().c("appDownloadFileProgressCallback", r7, i.a);
    }

    public void wO(String r3, String r4, byte[] r5) {
        HashMap r0 = new HashMap();
        r0.put("context", r3);
        r0.put("imageUrl", r4);
        r0.put("imageData", r5);
        tO().c("appGetImageDataCallback", r0, i.a);
    }

    public void xO(String r3, String r4, String r5, boolean r6) {
        HashMap r0 = new HashMap();
        r0.put("context", r3);
        r0.put("loadedKey", r4);
        r0.put("jsonData", r5);
        r0.put("success", Boolean.valueOf(r6));
        tO().c("appLoadDataCallback", r0, i.a);
    }

    public void yO(String r3, String r4, boolean r5) {
        HashMap r0 = new HashMap();
        r0.put("context", r3);
        r0.put("savedKey", r4);
        r0.put("success", Boolean.valueOf(r5));
        tO().c("appSaveLocalDataCallback", r0, i.a);
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0066: MOVE (r2 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:25:0x0066 */
    public byte[] zO(Bitmap r9) {
        ByteArrayOutputStream r2 = null;
        if (r9 != null) goto L37;
    L32:
        return null;
    L37:
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();     // Catch: Throwable -> L14 IOException -> L16
        r9.compress(Bitmap.CompressFormat.PNG, 100, r5);     // Catch: IOException -> L12 Throwable -> L24
        r5.flush();     // Catch: IOException -> L12 Throwable -> L24
        r5.close();     // Catch: IOException -> L12 Throwable -> L24
        byte[] r10 = r5.toByteArray();     // Catch: IOException -> L12 Throwable -> L24
        r5.flush();     // Catch: IOException -> L9
        r5.close();     // Catch: IOException -> L9
    L11:
        return r10;
    L9:
        e = move-exception;
        e.printStackTrace();
        m.d("LuaGameUtilController", "bitmapToArr finally err:%s", new Object[]{e.getMessage()});
    L12:
        e = e;
    L18:
        e.printStackTrace();     // Catch: Throwable -> L24
        m.d("LuaGameUtilController", "bitmapToArr err:%s", new Object[]{e.getMessage()});     // Catch: Throwable -> L24
        if (r5 == null) goto L32;
        r5.flush();     // Catch: IOException -> L22
        r5.close();     // Catch: IOException -> L22
    L22:
        e = move-exception;
        e.printStackTrace();
        m.d("LuaGameUtilController", "bitmapToArr finally err:%s", new Object[]{e.getMessage()});
        goto L32
    L24:
        th = th;
        r2 = r5;
    L26:
        if (r2 != null) goto L40;
    L31:
        throw th;
    L40:
        r2.flush();     // Catch: IOException -> L29
        r2.close();     // Catch: IOException -> L29
    L29:
        e = move-exception;
        e.printStackTrace();
        m.d("LuaGameUtilController", "bitmapToArr finally err:%s", new Object[]{e.getMessage()});
    L16:
        e = e;
        r5 = null;
    L14:
        th = th;
        goto L26
    }
}
