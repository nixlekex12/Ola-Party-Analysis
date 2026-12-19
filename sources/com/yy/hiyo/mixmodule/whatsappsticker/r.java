package com.yy.hiyo.mixmodule.whatsappsticker;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.mixmodule.base.whatsappsticker.WhatsAppStickerCode$InstallStickerResult;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.StickerPack;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes8.dex */
public class r extends com.yy.framework.core.k {
    private com.yy.hiyo.mixmodule.base.whatsappsticker.bean.c a;
    private com.yy.hiyo.mixmodule.base.whatsappsticker.bean.b b;

    class a implements com.yy.hiyo.mixmodule.whatsappsticker.download.a {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.mixmodule.whatsappsticker.download.a
        public void a(int r3, int r4, int r5) {
            com.yy.base.logger.m.l("WhatsAppStickerController", "handlerGetStickerRes DownLoad total: %s sucNum: %s  errNum: %s", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4), Integer.valueOf(r5)});
        }

        @Override // com.yy.hiyo.mixmodule.whatsappsticker.download.a
        public void b(StickerPack r3) {
            com.yy.base.logger.m.l("WhatsAppStickerController", "handlerGetStickerRes DownLoad onFailed", new Object[0]);
            if (r.GO(this.a) == null) goto L5;
            r.GO(this.a).b.onFailed();
        L5:
            r.HO(this.a, null);
        }

        @Override // com.yy.hiyo.mixmodule.whatsappsticker.download.a
        public void c(StickerPack r4) {
            com.yy.base.logger.m.l("WhatsAppStickerController", "handlerGetStickerRes DownLoad completed", new Object[0]);
            if (r.GO(this.a) == null) goto L5;
            r.GO(this.a).b.a(com.yy.hiyo.mixmodule.whatsappsticker.utils.b.a(r4.identifier));
        L5:
            r.HO(this.a, null);
        }
    }

    class b implements com.yy.hiyo.mixmodule.whatsappsticker.download.a {
        final /* synthetic */ r a;

        b(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.mixmodule.whatsappsticker.download.a
        public void a(int r3, int r4, int r5) {
            com.yy.base.logger.m.l("WhatsAppStickerController", "handlerAddSticker DownLoad total: %s sucNum: %s  errNum: %s", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4), Integer.valueOf(r5)});
        }

        @Override // com.yy.hiyo.mixmodule.whatsappsticker.download.a
        public void b(StickerPack r3) {
            com.yy.base.logger.m.l("WhatsAppStickerController", "handlerAddSticker DownLoad onFailed", new Object[0]);
            r.LO(this.a, 5);
        }

        @Override // com.yy.hiyo.mixmodule.whatsappsticker.download.a
        public void c(StickerPack r5) {
            Object[] r1 = new Object[1];
            if (r.IO(this.a) != null) goto L5;
            boolean r2 = true;
        L6:
            r1[0] = Boolean.valueOf(r2);
            com.yy.base.logger.m.l("WhatsAppStickerController", "handlerAddSticker DownLoad completed， start import sticker to whatsApp mInstallStickerData == null: %s", r1);
            if (r.IO(this.a) != null) goto L9;
            return;
        L9:
            com.yy.hiyo.mixmodule.whatsappsticker.a.c().a(r5);
            r.JO(this.a, true);
            r.KO(this.a, r5);
            return;
        L5:
            r2 = false;
            goto L6
        }
    }

    public r(com.yy.framework.core.m r1) {
        super(r1);
    }

    public static /* synthetic */ void AO(r r0, int r1) {
        r0.WO(r1);
    }

    public static /* synthetic */ void BO(r r0) {
        r0.UO();
    }

    public static /* synthetic */ void CO(com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r0) {
        aP(r0);
    }

    public static /* synthetic */ void DO(r r0) {
        r0.SO();
    }

    public static /* synthetic */ void EO(r r0, boolean r1) {
        r0.TO(r1);
    }

    public static /* synthetic */ void FO(com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r0) {
        dP(r0);
    }

    static /* synthetic */ com.yy.hiyo.mixmodule.base.whatsappsticker.bean.b GO(r r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.mixmodule.base.whatsappsticker.bean.b HO(r r0, com.yy.hiyo.mixmodule.base.whatsappsticker.bean.b r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.mixmodule.base.whatsappsticker.bean.c IO(r r0) {
        return r0.a;
    }

    static /* synthetic */ void JO(r r0, boolean r1) {
        r0.gP(r1);
    }

    static /* synthetic */ void KO(r r0, StickerPack r1) {
        r0.fP(r1);
    }

    static /* synthetic */ void LO(r r0, int r1) {
        r0.hP(r1);
    }

    private Intent MO(String r3, String r4) {
        Intent r0 = new Intent();
        r0.setAction("com.whatsapp.intent.action.ENABLE_STICKER_PACK");
        r0.putExtra("sticker_pack_id", r3);
        r0.putExtra("sticker_pack_authority", "com.yy.hiyo.stickercontentprovider");
        r0.putExtra("sticker_pack_name", r4);
        return r0;
    }

    private void NO(@WhatsAppStickerCode$InstallStickerResult final int r2) {
        u.W(new l(this, r2));
    }

    private synchronized void OO() {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.a != null) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (RO() == true) goto L12;
        com.yy.base.logger.m.l("WhatsAppStickerController", "handlerAddSticker not install whatsapp", new Object[0]);     // Catch: Throwable -> L20
        hP(2);     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L12:
        com.yy.base.logger.m.l("WhatsAppStickerController", "handlerAddSticker install data param: %s", new Object[]{this.a.a});     // Catch: Throwable -> L20
        StickerPack r0 = com.yy.hiyo.mixmodule.whatsappsticker.utils.b.d(this.a.a);     // Catch: Throwable -> L20
        if (com.yy.hiyo.mixmodule.whatsappsticker.utils.a.a(r0) == true) goto L17;
        com.yy.base.logger.m.l("WhatsAppStickerController", "StickerContentValidator stickerPack is error!!!!!: %s", new Object[]{r0});     // Catch: Throwable -> L20
        hP(3);     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L17:
        com.yy.hiyo.mixmodule.whatsappsticker.download.f.h().e(r0, new b(this));     // Catch: Throwable -> L20
        monitor-exit(this);
    }

    private void PO(final com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r2) {
        u.q(new k(this, r2));
    }

    private void QO() {
        if (com.yy.hiyo.mixmodule.whatsappsticker.utils.a.a(this.b.a) == true) goto L6;
        com.yy.base.logger.m.l("WhatsAppStickerController", "handlerGetStickerRes pack is error", new Object[0]);
        this.b.b.onFailed();
        this.b = null;
        return;
    L6:
        com.yy.base.logger.m.l("WhatsAppStickerController", "handlerGetStickerRes data: %s", new Object[]{this.b.a.identifier});
        com.yy.hiyo.mixmodule.whatsappsticker.download.f.h().e(this.b.a, new a(this));
    }

    private boolean RO() {
        if (getEnvironment().getContext().getPackageManager().getPackageInfo(c.a, 0) == null) goto L10;
        return true;
    L10:
        return false;
    L11:
        return false;
    }

    private /* synthetic */ void SO() {
        OO();
    }

    private /* synthetic */ void TO(boolean r5) {
        int r0 = 1;
        com.yy.base.logger.m.l("WhatsAppStickerController", "handleMessage result updateStickPackData: %s", new Object[]{Boolean.valueOf(r5)});
        if (r5 == true) goto L6;
        r0 = 9;
    L6:
        NO(r0);
    }

    private /* synthetic */ void UO() {
        d.b().f(new m(this));
    }

    private /* synthetic */ void VO(Message r2) {
        Object r3 = r2.obj;
        if ((r3 instanceof com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a) == false) goto L6;
        PO((com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a) r3);
        return;
    }

    private /* synthetic */ void WO(int r1) {
        hP(r1);
        gP(false);
    }

    private /* synthetic */ void XO(final com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r11) {
        Object[] r0 = new Object[2];
        r0[0] = r11.a;
        if (r11.b != null) goto L5;
        boolean r1 = true;
    L6:
        r0[1] = Boolean.valueOf(r1);
        com.yy.base.logger.m.l("WhatsAppStickerController", "handlerCheckStickerState identifier: %s  callback is null: %s", r0);
        if (r11.b != null) goto L10;
        return;
    L10:
        if (com.yy.base.utils.r.e(r11.a) == false) goto L15;
        Runnable r2 = new o(r11);
    L12:
        u.W(r2);
        return;
    L15:
        if (RO() == true) goto L17;
        r2 = new p(r11);
        goto L12
    L17:
        PackageManager r3 = getEnvironment().getContext().getPackageManager();
        String r4 = c.a + ".provider.sticker_whitelist_check";
        if (r3.resolveContentProvider(r4, TJ.FLAG_FORCESSE3) != null) goto L20;
        r2 = new q(r11);
        goto L12
    L20:
        Cursor r5 = null;
        r5 = getEnvironment().getContext().getContentResolver().query(new Uri.Builder().scheme(RemoteMessageConst.Notification.CONTENT).authority(r4).appendPath("is_whitelisted").appendQueryParameter("authority", "com.yy.hiyo.stickercontentprovider").appendQueryParameter("identifier", r11.a).build(), null, null, null, null);     // Catch: Throwable -> L35 Exception -> L37
        if (r5 != null) goto L24;
    L31:
        com.yy.base.logger.m.l("WhatsAppStickerController", "handlerCheckStickerState check result cursor is empty!!!", new Object[0]);     // Catch: Throwable -> L35 Exception -> L37
        Runnable r6 = new g(r11);     // Catch: Throwable -> L35 Exception -> L37
    L30:
        u.W(r6);     // Catch: Throwable -> L35 Exception -> L37
        if (r5 == null) goto L48;
    L40:
        r5.close();
        return;
    L48:
        return;
    L24:
        if (r5.moveToFirst() == false) goto L31;
        int r7 = r5.getInt(r5.getColumnIndexOrThrow("result"));     // Catch: Throwable -> L35 Exception -> L37
        if (r7 != 1) goto L28;
        final int r8 = 0;
    L29:
        com.yy.base.logger.m.l("WhatsAppStickerController", "handlerCheckStickerState check result: %s", new Object[]{Integer.valueOf(r7)});     // Catch: Throwable -> L35 Exception -> L37
        r6 = new f(r11, r8);     // Catch: Throwable -> L35 Exception -> L37
        goto L30
    L28:
        r8 = 1;
    L37:
        e = move-exception;
        com.yy.base.logger.m.l("WhatsAppStickerController", "handlerCheckStickerState ex: %s", new Object[]{e});     // Catch: Throwable -> L35
        u.W(new h(r11));     // Catch: Throwable -> L35
        if (r5 != null) goto L40;
        return;
    L35:
        th = move-exception;
        if (r5 == null) goto L44;
        r5.close();
    L44:
        throw th;
    L5:
        r1 = false;
        goto L6
    }

    private static /* synthetic */ void YO(com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r1) {
        r1.b.a(3);
    }

    private static /* synthetic */ void ZO(com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r2) {
        r2.b.a(2);
        com.yy.base.logger.m.l("WhatsAppStickerController", "handlerCheckStickerState check not install whatsApp!!", new Object[0]);
    }

    private static /* synthetic */ void aP(com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r2) {
        r2.b.a(3);
        com.yy.base.logger.m.l("WhatsAppStickerController", "handlerCheckStickerState providerInfo == null", new Object[0]);
    }

    private static /* synthetic */ void bP(com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r0, int r1) {
        r0.b.a(r1);
    }

    private static /* synthetic */ void cP(com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r1) {
        r1.b.a(3);
    }

    private static /* synthetic */ void dP(com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r1) {
        r1.b.a(3);
    }

    private /* synthetic */ void eP(int r2) {
        com.yy.hiyo.mixmodule.base.whatsappsticker.bean.c r0 = this.a;
        if (r0 == null) goto L7;
        com.yy.hiyo.mixmodule.base.whatsappsticker.callback.c r1 = r0.b;
        if (r1 == null) goto L7;
        r1.a(r2);
    L7:
        this.a = null;
    }

    private void fP(StickerPack r3) {
        Intent r4 = MO(r3.identifier, r3.name);
        r4.setPackage(c.a);
        getActivity().startActivityForResult(r4, AdError.INTERNAL_ERROR_CODE);     // Catch: ActivityNotFoundException -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.l("WhatsAppStickerController", "launchIntentToAddStickToWhatsApp ActivityNotFoundException: %s", new Object[]{e});
        hP(6);
    }

    private void gP(boolean r5) {
        if (r5 == false) goto L4;
        String r6 = "notifyUpdateAddStickPackIng";
    L5:
        com.yy.base.logger.m.l("WhatsAppStickerController", "notifyContentProviderChangeData method: %s", new Object[]{r6});
        this.mContext.getContentResolver().call(Uri.parse("content://com.yy.hiyo.stickercontentprovider"), r6, "", null);
        return;
    L4:
        r6 = "notifyUpdateAddStickPackEnd";
        goto L5
    }

    private void hP(final int r2) {
        if (u.O() == false) goto L10;
        com.yy.hiyo.mixmodule.base.whatsappsticker.bean.c r0 = this.a;
        if (r0 == null) goto L9;
        com.yy.hiyo.mixmodule.base.whatsappsticker.callback.c r1 = r0.b;
        if (r1 == null) goto L9;
        r1.a(r2);
    L9:
        this.a = null;
        return;
    L10:
        u.W(new n(this, r2));
    }

    public static /* synthetic */ void tO(r r0, int r1) {
        r0.eP(r1);
    }

    public static /* synthetic */ void uO(com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r0) {
        ZO(r0);
    }

    public static /* synthetic */ void vO(com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r0, int r1) {
        bP(r0, r1);
    }

    public static /* synthetic */ void wO(r r0, com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r1) {
        r0.XO(r1);
    }

    public static /* synthetic */ void xO(com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r0) {
        YO(r0);
    }

    public static /* synthetic */ void yO(com.yy.hiyo.mixmodule.base.whatsappsticker.bean.a r0) {
        cP(r0);
    }

    public static /* synthetic */ void zO(r r0, Message r1) {
        r0.VO(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(final Message r8) {
        int r0 = r8.what;
        if (r0 != com.yy.hiyo.mixmodule.base.whatsappsticker.a.a) goto L19;
        Object r9 = r8.obj;
        if (r9 != null) goto L7;
    L18:
        com.yy.base.logger.m.d("WhatsAppStickerController", "InstallStickerData data is error", new Object[0]);
        return;
    L7:
        if ((r9 instanceof com.yy.hiyo.mixmodule.base.whatsappsticker.bean.c) == false) goto L18;
        com.yy.hiyo.mixmodule.base.whatsappsticker.bean.c r10 = (com.yy.hiyo.mixmodule.base.whatsappsticker.bean.c) r9;
        com.yy.hiyo.mixmodule.base.whatsappsticker.callback.c r1 = r10.b;
        if (r1 != null) goto L13;
        com.yy.base.logger.m.d("WhatsAppStickerController", "InstallStickerData callback is null!!!!", new Object[0]);
        return;
    L13:
        if (this.a == null) goto L16;
        r1.a(4);
        com.yy.base.logger.m.l("WhatsAppStickerController", "handlerAddSticker error installing sticker", new Object[0]);
        return;
    L16:
        this.a = r10;
        u.q(new e(this));
        return;
    L19:
        String r4 = null;
        if (r0 != com.yy.hiyo.mixmodule.base.whatsappsticker.a.b) goto L35;
        com.yy.hiyo.mixmodule.whatsappsticker.stat.a.a();
        Bundle r11 = r8.getData();
        int r2 = r11.getInt("resultCode");
        com.yy.base.logger.m.l("WhatsAppStickerController", "add Sticker result handleMessage resultCode: %s  ", new Object[]{Integer.valueOf(r2)});
        if (r2 != (-1)) goto L24;
        u.q(new i(this));
        return;
    L24:
        if (r2 != 0) goto L27;
        com.yy.base.logger.m.l("WhatsAppStickerController", "handleMessage result is user cancel!!", new Object[0]);
        int r12 = 7;
    L26:
        NO(r12);
        return;
    L27:
        Intent r13 = (Intent) r11.getParcelable(RemoteMessageConst.DATA);
        if (r13 == null) goto L31;
        r4 = r13.getStringExtra("validation_error");
    L31:
        if (com.yy.base.utils.r.e(r4) == false) goto L33;
        r4 = "unknown error";
    L33:
        com.yy.base.logger.m.l("WhatsAppStickerController", "handleMessage result failed msg: %s", new Object[]{r4});
        r12 = 8;
        goto L26
    L35:
        if (r0 != com.yy.hiyo.mixmodule.base.whatsappsticker.a.c) goto L38;
        u.q(new j(this, r8));
        return;
    L38:
        if (r0 != com.yy.hiyo.mixmodule.base.whatsappsticker.a.d) goto L46;
        Object r14 = r8.obj;
        if ((r14 instanceof com.yy.hiyo.mixmodule.base.whatsappsticker.bean.b) == false) goto L53;
        com.yy.hiyo.mixmodule.base.whatsappsticker.bean.b r15 = (com.yy.hiyo.mixmodule.base.whatsappsticker.bean.b) r14;
        if (r15.b != null) goto L44;
        return;
    L44:
        this.b = r15;
        QO();
        return;
    L53:
        return;
    L46:
        if (r0 != com.yy.hiyo.mixmodule.base.whatsappsticker.a.e) goto L55;
        this.a = null;
        this.b = null;
        return;
    }
}
