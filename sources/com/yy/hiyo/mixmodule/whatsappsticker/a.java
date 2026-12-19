package com.yy.hiyo.mixmodule.whatsappsticker;

import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.Sticker;
import com.yy.hiyo.mixmodule.base.whatsappsticker.bean.StickerPack;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private List<StickerPack> a;

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.whatsappsticker.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C2110a {
    }

    private static class b {
        private static a a;

        static {
            a = new a(null);
        }

        static /* synthetic */ a a() {
            return a;
        }
    }

    private a() {
    }

    /* synthetic */ a(C2110a r1) {
        this();
    }

    public static a c() {
        return b.a();
    }

    private List<Sticker> d(List<Sticker> r8, List<Sticker> r9) {
        if (com.yy.base.utils.r.f(r9) == false) goto L7;
        com.yy.base.logger.m.l("AddStickerPackManager", "mergeStickPackList localSticker is empty", new Object[0]);
        return r8;
    L7:
        if (com.yy.base.utils.r.f(r8) == false) goto L10;
        com.yy.base.logger.m.l("AddStickerPackManager", "mergeStickPackList mAddStickers is empty", new Object[0]);
        return r9;
    L10:
        ArrayList r0 = new ArrayList();
        r0.addAll(r9);
        int r1 = 0;
    L12:
        if (r1 >= r8.size()) goto L32;
        Sticker r3 = r8.get(r1);
        if (r3 == null) goto L31;
        if (com.yy.base.utils.r.e(r3.imageFile) == true) goto L31;
        int r4 = 0;
    L20:
        if (r4 >= r9.size()) goto L28;
        Sticker r5 = r9.get(r4);
        if (r5 == null) goto L27;
        if (r3.imageFile.equals(r5.imageFile) == false) goto L27;
        boolean r6 = true;
    L29:
        if (r6 == true) goto L31;
        r0.add(r3);
    L27:
        r4 = r4 + 1;
        goto L20
    L28:
        r6 = false;
    L31:
        r1 = r1 + 1;
        goto L12
    L32:
        return r0;
    }

    public void a(StickerPack r10) {
        ArrayList r0 = new ArrayList();
        List<StickerPack> r1 = d.b().e();
        if (com.yy.base.utils.r.f(r1) == false) goto L5;
        com.yy.base.logger.m.l("AddStickerPackManager", "createFutureStickPackList add stickPack: %s", new Object[]{r10.name});
        r0.add(r10);
    L18:
        this.a = r0;
        return;
    L5:
        r0.addAll(r1);
        int r2 = 0;
    L7:
        if (r2 >= r0.size()) goto L15;
        StickerPack r3 = (StickerPack) r0.get(r2);
        if (r3 == null) goto L14;
        if (r10.identifier.equals(r3.identifier) == false) goto L14;
        com.yy.base.logger.m.l("AddStickerPackManager", "createFutureStickPackList update old stickPack: %s", new Object[]{r10.name});
        r10.stickers = d(r10.stickers, r3.stickers);
        r0.set(r2, r10);
        boolean r4 = true;
    L16:
        if (r4 == true) goto L18;
        r0.add(r10);
        com.yy.base.logger.m.l("AddStickerPackManager", "createFutureStickPackList add stickPack: %s", new Object[]{r10.name});
    L14:
        r2 = r2 + 1;
        goto L7
    L15:
        r4 = false;
        goto L16
    }

    public List<StickerPack> b() {
        return this.a;
    }
}
