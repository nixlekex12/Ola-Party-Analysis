package com.yy.hiyo.sticker;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.ihago.money.api.mask.ExpressionClassify;
import net.ihago.money.api.mask.GetMasksReq;
import net.ihago.money.api.mask.GetMasksRes;
import net.ihago.money.api.mask.MaskGroupInfo;
import net.ihago.money.api.mask.MaskIconInfo;

/* JADX INFO: loaded from: classes9.dex */
public class r implements com.yy.hiyo.sticker.a {
    private com.yy.base.taskexecutor.j a;
    private List<StickerData> b;
    private List<StickerData> c;
    private j d;

    class a implements d {
        final /* synthetic */ com.yy.hiyo.sticker.c a;
        final /* synthetic */ r b;

        a(r r1, com.yy.hiyo.sticker.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.sticker.r.d
        public void a(int r2) {
            this.a.a(r2);
        }

        @Override // com.yy.hiyo.sticker.r.d
        public void b(List<StickerData> r2) {
            r.i(this.b, r2);
            this.a.b(r2);
        }
    }

    class b implements d {
        final /* synthetic */ com.yy.hiyo.sticker.c a;
        final /* synthetic */ r b;

        b(r r1, com.yy.hiyo.sticker.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.sticker.r.d
        public void a(int r2) {
            this.a.a(r2);
        }

        @Override // com.yy.hiyo.sticker.r.d
        public void b(List<StickerData> r2) {
            r.h(this.b, r2);
            this.a.b(r2);
        }
    }

    class c extends com.yy.hiyo.proto.callback.k<GetMasksRes> {
        final /* synthetic */ d g;
        final /* synthetic */ int h;
        final /* synthetic */ r i;

        c(r r1, d r2, int r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        private /* synthetic */ void A(GetMasksRes r2, final d r3) {
            final List r4 = r.f(this.i, r2);
            u.W(new t(r3, r4));
        }

        public static /* synthetic */ void x(c r0, GetMasksRes r1, d r2) {
            r0.A(r1, r2);
        }

        public static /* synthetic */ void y(d r0, List r1) {
            z(r0, r1);
        }

        private static /* synthetic */ void z(d r0, List r1) {
            r0.b(r1);
        }

        public void B(@NonNull final GetMasksRes r1, long r2, String r4) {
            super.w(r1, r2, r4);
            final d r3 = this.g;
            if (r3 == null) goto L6;
            u.q(new s(this, r1, r3));
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            B((GetMasksRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.d("StickerService", "requestStickerData %s Failed! Code:%d, Reason:%s", new Object[]{Integer.valueOf(this.h), Integer.valueOf(r5), r4});
            d r6 = this.g;
            if (r6 == null) goto L6;
            r6.a(r5);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            B((GetMasksRes) r1, r2, r4);
        }
    }

    interface d {
        void a(int r1);

        void b(List<StickerData> r1);
    }

    public r() {
        this.a = u.k();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new j();
    }

    private String Yn() {
        return ((com.yy.hiyo.videorecord.s) ServiceManagerProxy.c().U(com.yy.hiyo.videorecord.s.class)).Yn();
    }

    public static /* synthetic */ void b(String r0, com.yy.hiyo.sticker.b r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void c(r r0, com.yy.hiyo.sticker.c r1) {
        r0.v(r1);
    }

    public static /* synthetic */ void d(r r0, com.yy.hiyo.sticker.c r1) {
        r0.u(r1);
    }

    public static /* synthetic */ void e(r r0, String r1, com.yy.hiyo.sticker.b r2) {
        r0.t(r1, r2);
    }

    static /* synthetic */ List f(r r0, GetMasksRes r1) {
        return r0.x(r1);
    }

    static /* synthetic */ List h(r r0, List r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ List i(r r0, List r1) {
        r0.b = r1;
        return r1;
    }

    private StickerData l(int r4) {
        Iterator<StickerData> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        StickerData r1 = r0.next();
        if (r1.getId() != r4) goto L4;
        return r1;
    L8:
        return null;
    }

    private void n(StickerData r5, com.yy.hiyo.sticker.d r6, String r7) {
        if (r5 == null) goto L9;
        int r0 = r5.getId();
        String r1 = Ik(r0);
        if (TextUtils.isEmpty(r1) == false) goto L6;
    L8:
        this.d.g(r5, r6, r7);
        return;
    L6:
        if (this.d.l(r0, r5.getMd5()) == true) goto L8;
        r6.success(r1);
        return;
    L9:
        r6.a();
    }

    private StickerData p(int r4) {
        Iterator<StickerData> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        StickerData r1 = r0.next();
        if (r1.getId() != r4) goto L4;
        return r1;
    L8:
        return null;
    }

    private String q() {
        return com.yy.base.utils.filestorage.b.l().g("mask" + File.separator + ".zip", true, false, false, 0).getAbsolutePath();
    }

    private static /* synthetic */ void s(String r1, com.yy.hiyo.sticker.b r2) {
        if (TextUtils.isEmpty(r1) == true) goto L5;
        r2.success(r1);
        return;
    L5:
        r2.a();
    }

    private /* synthetic */ void t(String r8, final com.yy.hiyo.sticker.b r9) {
        String r0 = q() + File.separator + w1.P(new File(r8).getName());
        if (new File(r0).exists() == false) goto L5;
    L8:
        final String r10 = null;
        String[] r1 = new File(r0).list();
        int r2 = r1.length;
        int r3 = 0;
    L9:
        if (r3 >= r2) goto L14;
        String r4 = r1[r3];
        if (".ofeffect".equals(w1.L(r4)) == false) goto L13;
        r10 = r0 + File.separator + r4;
    L13:
        r3 = r3 + 1;
        goto L9
    L14:
        u.W(new q(r10, r9));
        return;
    L5:
        if (w1.J0(r8, r0) == true) goto L8;
        w1.u0(r0);
        Objects.requireNonNull(r9);
        u.W(new p(r9));
    }

    private /* synthetic */ void u(com.yy.hiyo.sticker.c r3) {
        y(new b(this, r3), Yn(), 1);
    }

    private /* synthetic */ void v(com.yy.hiyo.sticker.c r3) {
        y(new a(this, r3), Yn(), 4);
    }

    private List<StickerData> x(GetMasksRes r6) {
        ArrayList r0 = new ArrayList();
        List<MaskGroupInfo> r7 = r6.infos;
        if (r7 != null) goto L5;
    L17:
        return r0;
    L5:
        if (r7.isEmpty() == true) goto L17;
        Iterator<MaskGroupInfo> r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L17;
        List<MaskIconInfo> r1 = r8.next().icons;
        if (r1 == null) goto L8;
        if (r1.isEmpty() == true) goto L8;
        Iterator<MaskIconInfo> r2 = r1.iterator();
    L15:
        if (r2.hasNext() == false) goto L8;
        MaskIconInfo r3 = r2.next();
        StickerData r4 = new StickerData();
        r4.setId(r3.id.intValue());
        r4.setMd5(r3.md5);
        r4.setName(r3.name);
        r4.setOperationType(r3.operation_type);
        r4.setTip(r3.tip);
        r4.setUrl(r3.url);
        r4.setThumb(r3.thumb);
        r4.setExpendJson(r3.expand_json);
        r0.add(r4);
        goto L15
    }

    @Override // com.yy.hiyo.sticker.a
    public boolean Cw(int r3) {
        StickerData r0 = p(r3);
        if (r0 == null) goto L7;
        this.d.l(r3, r0.getMd5());
        return false;
    L7:
        return false;
    }

    @Override // com.yy.hiyo.sticker.a
    public String Ik(int r2) {
        return this.d.m(r2);
    }

    @Override // com.yy.hiyo.sticker.a
    public void Qg(int r2, com.yy.hiyo.sticker.d r3) {
        n(p(r2), r3, ".ofeffect");
    }

    @Override // com.yy.hiyo.sticker.a
    public void gq(int r2, com.yy.hiyo.sticker.d r3) {
        n(l(r2), r3, ".ofeffect");
    }

    @Override // com.yy.hiyo.sticker.a
    public void sb(final String r5, final com.yy.hiyo.sticker.b r6) {
        this.a.execute(new o(this, r5, r6), 0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("StickerService", e);
        r6.a();
    }

    @Override // com.yy.hiyo.sticker.a
    public void um(final com.yy.hiyo.sticker.c r3) {
        if (this.b.isEmpty() == true) goto L5;
        r3.b(this.b);
        return;
    L5:
        this.d.s(new n(this, r3));
    }

    @Override // com.yy.hiyo.sticker.a
    public void v6(final com.yy.hiyo.sticker.c r3) {
        if (this.c.isEmpty() == true) goto L5;
        r3.b(this.c);
        return;
    L5:
        this.d.s(new m(this, r3));
    }

    public void y(d r5, String r6, int r7) {
        GetMasksReq.Builder r8 = new GetMasksReq.Builder().sequence(Long.valueOf(System.currentTimeMillis())).request_version("1").type(Integer.valueOf(r7)).uid(Long.valueOf(com.yy.appbase.account.b.n())).texture_support(r6).version(CommonHttpHeader.getHagoAppVerStr()).os("2");
        StringBuilder r0 = new StringBuilder();
        String r1 = Build.MANUFACTURER;
        r0.append(r1);
        r0.append(" ");
        String r3 = Build.MODEL;
        r0.append(r3);
        GetMasksReq.Builder r9 = r8.machine(r0.toString()).model(r1 + " " + r3).classify(Integer.valueOf(ExpressionClassify.ClassifyGame.getValue()));
        com.yy.base.logger.m.l("StickerService", "requestStickerData %s", new Object[]{Integer.valueOf(r7)});
        com.yy.hiyo.proto.r.o().M(r9.build(), new c(this, r5, r7));
    }
}
