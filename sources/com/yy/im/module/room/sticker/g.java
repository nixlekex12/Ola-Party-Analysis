package com.yy.im.module.room.sticker;

import com.live.party.R;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes9.dex */
public class g {
    public String a;
    public String b;
    public String c;
    public boolean d;
    public String e;

    public g(String r1, String r2, String r3, String r4) {
        this.b = r1;
        this.a = r2;
        this.c = r3;
        this.e = r4;
    }

    public g(boolean r1) {
        this.d = r1;
        this.b = "";
        this.a = "";
        this.c = "";
        this.e = x0.k(R.string.btn_im_install_whats_app_sticker);
    }

    public String toString() {
        return "StickerInfo{fileName='" + this.a + "', isInstallIcon=" + this.d + '}';
    }
}
