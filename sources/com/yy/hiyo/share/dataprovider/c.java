package com.yy.hiyo.share.dataprovider;

import android.graphics.Bitmap;
import android.view.View;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.imageloader.q;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.t1;
import com.yy.base.utils.w1;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.hiyo.share.base.dataprovider.d;
import com.yy.hiyo.share.base.i;
import com.yy.hiyo.share.base.l;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class c extends ShareDataProvider implements d {
    private String g;
    private y h;
    private String i;
    private String j;
    private Map<String, String> k;
    private i l;
    private String m;

    class a implements l {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
        final /* synthetic */ c b;

        /* JADX INFO: renamed from: com.yy.hiyo.share.dataprovider.c$a$a, reason: collision with other inner class name */
        class RunnableC2317a implements Runnable {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            RunnableC2317a(a r1, View r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Bitmap r1 = q.d(this.a, Bitmap.Config.ARGB_8888);     // Catch: Exception -> L8
                String r2 = com.yy.hiyo.share.dir.a.a().c().getAbsolutePath();     // Catch: Exception -> L8
                String r3 = p1.o("%s_%s", new Object[]{c.M(this.b.b), "share_image.jpg"});     // Catch: Exception -> L8
                String r4 = r2 + File.separator + r3;     // Catch: Exception -> L8
                if (w1.l0(r4) == false) goto L6;
                w1.x0(r4);     // Catch: Exception -> L8
            L6:
                this.b.a.a(q.h(r1, r3, r2, Bitmap.CompressFormat.JPEG));     // Catch: Exception -> L8
                return;
            L8:
                e = move-exception;
                m.d("ImageLinkDataProvider", "build image error, " + e.getMessage(), new Object[0]);
                this.b.a.a(null);
            }
        }

        a(c r1, com.yy.hiyo.share.base.dataprovider.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.share.base.l
        public void a(View r2) {
            u.q(new RunnableC2317a(this, r2));
        }
    }

    class b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
        final /* synthetic */ c b;

        b(c r1, com.yy.hiyo.share.base.dataprovider.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r3, int r4, Exception r5) {
            c.N(this.b, null, this.a);
            m.d("ImageLinkDataProvider", "build url upload image fail, code = %d, msg = %s", new Object[]{Integer.valueOf(r4), r5.getMessage()});
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r3) {
            String r4 = r3.mUrl;
            c.N(this.b, r4, this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.share.dataprovider.c$c, reason: collision with other inner class name */
    class C2318c implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ com.yy.hiyo.share.base.dataprovider.a a;
        final /* synthetic */ c b;

        C2318c(c r1, com.yy.hiyo.share.base.dataprovider.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(String r2, int r3, String r4) {
            this.a.a(r2);
            m.d("ImageLinkDataProvider", "gen short url error, code = %d, msg = %s", new Object[]{Integer.valueOf(r3), r4});
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(String r1, String r2) {
            this.a.a(r2);
        }
    }

    public c(String r2, y r3) {
        this.m = "img";
        this.g = r2;
        this.h = r3;
    }

    static /* synthetic */ String M(c r0) {
        return r0.g;
    }

    static /* synthetic */ void N(c r0, String r1, com.yy.hiyo.share.base.dataprovider.a r2) {
        r0.O(r1, r2);
    }

    private void O(String r4, com.yy.hiyo.share.base.dataprovider.a<String> r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.j);
        r0.append("?");
        r0.append(UriProvider.e());
        if (r.e(r4) == true) goto L5;
        r0.append(P(this.m, t1.c(r4)));
    L5:
        Map<String, String> r6 = this.k;
        if (r6 == null) goto L11;
        Iterator<Map.Entry<String, String>> r7 = r6.entrySet().iterator();
    L9:
        if (r7.hasNext() == false) goto L11;
        Map.Entry<String, String> r1 = r7.next();
        r0.append(P(r1.getKey(), r1.getValue()));
    L11:
        ShortUrlUtil.getShortUrl(r0.toString(), new C2318c(this, r5));
    }

    private String P(String r3, String r4) {
        return String.format("&%s=%s", new Object[]{r3, r4});
    }

    @Override // com.yy.hiyo.share.base.dataprovider.d
    public void a(String r1) {
        this.i = r1;
        K();
    }

    @Override // com.yy.hiyo.share.base.dataprovider.d
    public void c(String r2, String r3) {
        if (this.k != null) goto L5;
        this.k = new HashMap();
    L5:
        this.k.put(r2, r3);
        K();
    }

    @Override // com.yy.hiyo.share.base.dataprovider.d
    public void e(i r1) {
        this.l = r1;
        K();
    }

    @Override // com.yy.hiyo.share.base.dataprovider.d
    public void f(String r1) {
        this.j = r1;
        K();
    }

    @Override // com.yy.hiyo.share.dataprovider.ShareDataProvider
    protected void u(com.yy.hiyo.share.base.dataprovider.a<String> r3) {
        i r0 = this.l;
        if (r0 != null) goto L6;
        r3.a(null);
        return;
    L6:
        r0.a(new a(this, r3));
    }

    @Override // com.yy.hiyo.share.dataprovider.ShareDataProvider
    protected void v(com.yy.hiyo.share.base.dataprovider.a<String> r3) {
        if (r.e(this.i) == false) goto L7;
        String r0 = null;
    L5:
        r3.a(r0);
        return;
    L7:
        r0 = this.i + " " + A().f();
        goto L5
    }

    @Override // com.yy.hiyo.share.dataprovider.ShareDataProvider
    protected void x(com.yy.hiyo.share.base.dataprovider.a<String> r6) {
        if (r.e(this.j) == false) goto L6;
        r6.a(null);
        return;
    L6:
        String r0 = A().c();
        if (r.e(r0) == false) goto L9;
    L13:
        r6.a(null);
        return;
    L9:
        if (w1.j0(r0) == false) goto L13;
        if (this.h == null) goto L13;
        this.h.bf(p1.o("%s_%d_%d_%s", new Object[]{this.g, Long.valueOf(com.yy.appbase.account.b.n()), Long.valueOf(System.currentTimeMillis()), "share_image.jpg"}), r0, new b(this, r6));
    }

    @Override // com.yy.hiyo.share.dataprovider.ShareDataProvider
    protected ShareDataProvider.BuildTaskType[] z() {
        return new ShareDataProvider.BuildTaskType[]{ShareDataProvider.BuildTaskType.TASK_IMAGE, ShareDataProvider.BuildTaskType.TASK_URL, ShareDataProvider.BuildTaskType.TASK_TEXT};
    }
}
