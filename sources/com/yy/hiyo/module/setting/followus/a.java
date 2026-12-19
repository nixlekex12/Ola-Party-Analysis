package com.yy.hiyo.module.setting.followus;

import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import com.yy.base.utils.p1;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.yylite.commonbase.hiido.i;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes8.dex */
public class a extends l implements b {
    private FollowUsWindow a;

    public a(m r1) {
        super(r1);
    }

    private void tO() {
        String r1 = "https://www.facebook.com/HagoID/";
        Intent r2 = new Intent("android.intent.action.VIEW");
        if (this.mContext.getPackageManager().getPackageInfo("com.facebook.katana", 0).versionCode < 3002850) goto L6;
        String r3 = "fb://facewebmodal/f?href=https://www.facebook.com/HagoID/";
    L7:
        String r6 = r3;
        String r4 = "https://www.facebook.com/HagoID/";
        r1 = r6;
    L21:
        r2.setData(Uri.parse(r1));     // Catch: Exception -> L12
        this.mContext.startActivity(r2);     // Catch: Exception -> L12
        return;
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("FollowUsWindowControlle", e);
        return;
    L13:
        if (p1.G(r4) == false) goto L24;
        r2.setData(Uri.parse(r4));     // Catch: Exception -> L16
        this.mContext.startActivity(r2);     // Catch: Exception -> L16
        return;
    L24:
        return;
    L6:
        r3 = "fb://page/HagoID";
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("FollowUsWindowControlle", e);
        r4 = "";
        goto L21
    }

    private void uO() {
        Intent r1 = new Intent("android.intent.action.VIEW", Uri.parse("http://instagram.com/_u/hagoid"));
        r1.setPackage("com.instagram.android");
        this.mContext.startActivity(r1);     // Catch: Exception -> L5
        return;
    L5:
        this.mContext.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://instagram.com/hagoid")));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.l("FollowUsWindowController", "jumpToIns:%s", new Object[]{e});
    }

    private void vO() {
    L11:
        e = move-exception;
        e.printStackTrace();
        return;
    L14:
        this.mContext.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(new String("https://chat.whatsapp.com/invite/98Ypt5zCt5o7NYjOv1IwaE".getBytes("gbk"), "utf-8"))));     // Catch: Exception -> L6
        return;
    L6:
        this.mContext.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://chat.whatsapp.com/invite/98Ypt5zCt5o7NYjOv1IwaE")));     // Catch: Exception -> L8
    L20:
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.l("FollowUsWindowController", "jumpToWhatsApp:%s", new Object[]{e});     // Catch: UnsupportedEncodingException -> L11
    }

    @Override // com.yy.hiyo.module.setting.followus.b
    public void H5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027991").p("follow_chanel", "2"));
        uO();
    }

    @Override // com.yy.hiyo.module.setting.followus.b
    public void fN() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027991").p("follow_chanel", "1"));
        tO();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        if (r3.what != com.yy.hiyo.main.msg.a.B) goto L9;
        FollowUsWindow r4 = this.a;
        if (r4 == null) goto L7;
        this.mWindowMgr.p(false, r4);
    L7:
        FollowUsWindow r5 = new FollowUsWindow(this.mContext, this, this);
        this.a = r5;
        this.mWindowMgr.r(r5, true);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027991").p("follow_chanel", "show"));
        return;
    }

    @Override // com.yy.hiyo.module.setting.followus.b
    public void onBack() {
        this.mWindowMgr.p(false, this.a);
        this.a = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        if (r2 != this.a) goto L6;
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.module.setting.followus.b
    public void re() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027991").p("follow_chanel", "3"));
        vO();
    }
}
