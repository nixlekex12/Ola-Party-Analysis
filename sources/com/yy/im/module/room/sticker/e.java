package com.yy.im.module.room.sticker;

import android.content.Context;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.g1;
import com.yy.base.utils.r;
import com.yy.framework.core.v;
import com.yy.hiyo.mixmodule.base.whatsappsticker.WhatsAppStickerCode$CheckInstallStickerState;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.Sticker;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.StickerPack;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class e {
    private boolean a;
    private com.yy.im.module.room.sticker.view.e b;
    private boolean c;
    private StickerPack d;
    private List<g> e;

    @WhatsAppStickerCode$CheckInstallStickerState
    private int f;
    private com.yy.im.module.room.sticker.c g;
    private com.yy.hiyo.mixmodule.base.whatsappsticker.callback.a h;
    private com.yy.hiyo.mixmodule.base.whatsappsticker.callback.b i;
    private boolean j;
    private com.yy.im.module.room.sticker.b k;

    class a implements com.yy.hiyo.mixmodule.base.whatsappsticker.callback.a {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.mixmodule.base.whatsappsticker.callback.a
        public void a(int r5) {
            m.l("ImWhatsAppStickerPresenter", "checkWhatsAppStickerState state: %s", new Object[]{Integer.valueOf(r5)});
            if (e.b(this.a) == (-1)) goto L5;
            return;
        L5:
            e.c(this.a, r5);
            if (r.f(e.d(this.a)) == false) goto L8;
            return;
        L8:
            if (e.e(this.a) != null) goto L10;
            return;
        L10:
            if (e.b(this.a) == 0) goto L12;
            return;
        L12:
            if (((g) e.d(this.a).get(0)).d == false) goto L18;
            e.d(this.a).add((g) e.d(this.a).remove(0));
            e.e(this.a).setStickList(e.d(this.a));
            m.l("ImWhatsAppStickerPresenter", "mCheckStickerStateCallback need move entrance to end", new Object[0]);
            return;
        }
    }

    class b implements com.yy.hiyo.mixmodule.base.whatsappsticker.callback.b {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.mixmodule.base.whatsappsticker.callback.b
        public void a(String r4) {
            m.l("ImWhatsAppStickerPresenter", "mGetResCallback path: %s", new Object[]{r4});
            e.f(this.a, r4);
        }

        @Override // com.yy.hiyo.mixmodule.base.whatsappsticker.callback.b
        public void onFailed() {
            m.l("ImWhatsAppStickerPresenter", "mGetResCallback onFailed!!!", new Object[0]);
            e.e(this.a).setStickList(Collections.EMPTY_LIST);
        }
    }

    class c implements com.yy.im.module.room.sticker.b {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(c r0) {
            r0.c();
        }

        private /* synthetic */ void c() {
            String r0 = com.yy.base.utils.json.a.o(e.h(this.a));
            e.k(this.a, r0);
        }

        @Override // com.yy.im.module.room.sticker.b
        public void a(g r6) {
            m.l("ImWhatsAppStickerPresenter", "onItemClick info: %s", new Object[]{r6});
            if (r6.d == true) goto L8;
            if (e.g(this.a) == null) goto L16;
            e.g(this.a).a(r6);
            return;
        L16:
            return;
        L8:
            if (e.h(this.a) != null) goto L12;
            m.l("ImWhatsAppStickerPresenter", "onItemClick mStickerPack is null!", new Object[0]);
            ToastUtils.m(com.yy.base.g.b, R.string.tips_add_whatsapp_sticker_failed, 0);
            i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "texture_fail"));
            return;
        L12:
            if (e.i(this.a) == false) goto L14;
            return;
        L14:
            e.j(this.a, true);
            u.q(new f(this));
            i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "texture_down"));
        }
    }

    public e(com.yy.im.module.room.sticker.c r5) {
        this.h = new a(this);
        this.i = new b(this);
        this.j = false;
        this.k = new c(this);
        com.yy.appbase.abtest.newab.a r1 = com.yy.appbase.abtest.newab.a.d;
        ABConfig<com.yy.appbase.abtest.i> r2 = com.yy.appbase.abtest.newab.d.w;
        boolean r3 = r1.equals(r2.getTest());
        this.a = r3;
        m.l("ImWhatsAppStickerPresenter", "isNeedShowStickerEntrance: %s  plane: %s", new Object[]{Boolean.valueOf(r3), r2.getTest()});
        this.f = -1;
        this.g = r5;
    }

    public static /* synthetic */ void a(e r0, int r1) {
        r0.p(r1);
    }

    static /* synthetic */ int b(e r0) {
        return r0.f;
    }

    static /* synthetic */ int c(e r0, int r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ List d(e r0) {
        return r0.e;
    }

    static /* synthetic */ com.yy.im.module.room.sticker.view.e e(e r0) {
        return r0.b;
    }

    static /* synthetic */ void f(e r0, String r1) {
        r0.l(r1);
    }

    static /* synthetic */ com.yy.im.module.room.sticker.c g(e r0) {
        return r0.g;
    }

    static /* synthetic */ StickerPack h(e r0) {
        return r0.d;
    }

    static /* synthetic */ boolean i(e r0) {
        return r0.j;
    }

    static /* synthetic */ boolean j(e r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ void k(e r0, String r1) {
        r0.n(r1);
    }

    private void l(String r8) {
        this.e = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= this.d.stickers.size()) goto L9;
        Sticker r2 = this.d.stickers.get(r1);
        String r3 = r8 + File.separator + r2.imageFile;
        if (new File(r3).exists() == false) goto L8;
        String r5 = r2.imageFile;
        this.e.add(new g(r3, r5, r2.downloadUrl, com.yy.im.module.room.sticker.a.b(r5)));
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        g r9 = new g(true);
        int r4 = this.f;
        if (r4 == (-1)) goto L13;
        if (r4 != 0) goto L13;
        this.e.add(r9);
    L14:
        com.yy.im.module.room.sticker.view.e r10 = this.b;
        if (r10 == null) goto L21;
        r10.setStickList(this.e);
        return;
    L21:
        return;
    L13:
        this.e.add(0, r9);
        goto L14
    }

    private void n(String r3) {
        com.yy.hiyo.mixmodule.base.whatsappsticker.bean.c r1 = new com.yy.hiyo.mixmodule.base.whatsappsticker.bean.c(r3, new d(this));
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.mixmodule.base.whatsappsticker.a.a;
        r4.obj = r1;
        v.r().v(r4);
    }

    private /* synthetic */ void p(int r6) {
        m.l("ImWhatsAppStickerPresenter", "installStickerCallback code: %s", new Object[]{Integer.valueOf(r6)});
        if (r6 != 1) goto L5;
        this.f = 0;
        q();
    L13:
        this.j = false;
        return;
    L5:
        if (r6 != 2) goto L9;
        ToastUtils.m(com.yy.base.g.b, R.string.tips_add_whatsapp_sticker_not_install, 0);
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("20023799");
        String r0 = "texture_nowhatsapp";
    L7:
        i.P(r7.p("function_id", r0));
        goto L13
    L9:
        if (r6 != 7) goto L11;
        r7 = com.yy.yylite.commonbase.hiido.a.o().d("20023799");
        r0 = "texture_back";
        goto L7
    L11:
        ToastUtils.m(com.yy.base.g.b, R.string.tips_add_whatsapp_sticker_failed, 0);
        r7 = com.yy.yylite.commonbase.hiido.a.o().d("20023799");
        r0 = "texture_fail";
        goto L7
    }

    private void q() {
        if (r.f(this.e) == false) goto L6;
        m.l("ImWhatsAppStickerPresenter", "modifyStickerListToInstall mStickerInfoList is empty", new Object[0]);
        return;
    L6:
        List<g> r0 = this.e;
        if (r0.get(r0.size() - 1).d == false) goto L9;
        return;
    L9:
        this.e.add(this.e.remove(0));
        this.b.setStickList(this.e);
    }

    public com.yy.im.module.room.sticker.view.e m(Context r3) {
        if (this.a == true) goto L7;
        return null;
    L7:
        if (this.b != null) goto L10;
        this.b = new com.yy.im.module.room.sticker.view.e(r3, this, this.k);
    L10:
        return this.b;
    }

    public boolean o() {
        if (this.a == true) goto L6;
        return false;
    L6:
        boolean r0 = g1.d().getBoolean("key_whatsApp_show_tip", true);
        this.c = r0;
        return r0;
    }

    public void r() {
        if (this.b != null) goto L7;
        m.d("ImWhatsAppStickerPresenter", "onPanelShow but panel is null!!!", new Object[0]);
        return;
    L7:
        if (this.d != null) goto L9;
        this.d = com.yy.im.module.room.sticker.a.a();
        t();
        com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r0 = new com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a(this.d.identifier, this.h);
        Message r1 = Message.obtain();
        r1.what = com.yy.hiyo.mixmodule.base.whatsappsticker.a.c;
        r1.obj = r0;
        v.r().v(r1);
        com.yy.hiyo.mixmodule.base.whatsappsticker.bean.b r2 = new com.yy.hiyo.mixmodule.base.whatsappsticker.bean.b(this.d, this.i);
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.mixmodule.base.whatsappsticker.a.d;
        r3.obj = r2;
        v.r().v(r3);
    L9:
        i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "texture_show"));
    }

    public void s() {
        v.r().a(com.yy.hiyo.mixmodule.base.whatsappsticker.a.e);
    }

    public void t() {
        if (this.c == true) goto L5;
        return;
    L5:
        this.c = false;
        m.l("ImWhatsAppStickerPresenter", "updateShowRedPointTips!!", new Object[0]);
        g1.d().edit().putBoolean("key_whatsApp_show_tip", false).apply();
    }
}
