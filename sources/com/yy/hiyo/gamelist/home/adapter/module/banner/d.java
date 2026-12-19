package com.yy.hiyo.gamelist.home.adapter.module.banner;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.live.party.R;
import com.yy.appbase.ui.widget.banner.Banner;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.ui.k;
import com.yy.hiyo.gamelist.home.ui.widget.FlagIconWrapper;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d extends com.yy.appbase.ui.widget.banner.b {
    private List<AItemData> b;
    private TimeInterpolator c;

    public d() {
        this.c = new AccelerateDecelerateInterpolator();
    }

    private void j(int r14, View r15) {
        AItemData r16 = this.b.get(r14);
        String r1 = "";
        if ((r16 instanceof AGameItemData) == false) goto L27;
        AGameItemData r0 = (AGameItemData) r16;
        com.yy.hiyo.gamelist.home.adapter.item.base.b r6 = null;
        if ((r15.getTag(R.id.downloadHolder) instanceof com.yy.hiyo.gamelist.home.adapter.item.base.b) == true) goto L7;
        r6 = new com.yy.hiyo.gamelist.home.adapter.item.base.b((YYPlaceHolderView) r15.findViewById(R.id.downloadHolder), false, false);
        r15.setTag(R.id.downloadHolder, r6);
    L7:
        if (r6 == null) goto L14;
        Object r17 = r16.getExt("download_text");
        r6.p(k.d() / 2);
        r6.l(true, true, true, true);
        if ((r17 instanceof String) == false) goto L11;
        String r18 = (String) r17;
    L12:
        r6.m(r18);
        r6.i(r0);
        goto L14
    L11:
        r18 = "";
    L14:
        if (Boolean.TRUE.equals(r0.getExt("is_banner")) == false) goto L17;
        r1 = (String) r0.getExt("banner_img");
    L17:
        if (r.e(r1) == true) goto L19;
    L23:
        com.yy.hiyo.gamelist.home.data.c r19 = r0.getFlagIcon();
        if (r19 == null) goto L29;
        long r4 = r19.b();
    L31:
        if (p1.G(r1) == false) goto L34;
        g.R((RecycleImageView) r15.findViewById(R.id.imageView), r1 + k(), R.drawable.icon_default_photo);
    L34:
        if (r4 == (-1)) goto L42;
        com.yy.hiyo.gamelist.home.data.c r7 = new com.yy.hiyo.gamelist.home.data.c(r4);
        View r2 = r15.findViewById(R.id.flagIconHolder);
        if ((r2 instanceof YYPlaceHolderView) == false) goto L39;
        FlagIconWrapper r3 = new FlagIconWrapper((YYPlaceHolderView) r2);
        r3.c(r7, true, w0.d(10.0f), 0.0f, 0.0f, w0.d(10.0f));
        r15.setTag(R.id.flagIconHolder, r3);
        return;
    L39:
        if ((r15.getTag(R.id.flagIconHolder) instanceof FlagIconWrapper) == false) goto L44;
        ((FlagIconWrapper) r15.getTag(R.id.flagIconHolder)).c(r7, true, w0.d(10.0f), 0.0f, 0.0f, w0.d(10.0f));
        return;
    L44:
        return;
    L42:
        return;
    L29:
        r4 = -1;
        goto L31
    L19:
        if (r.e(r0.rectangleCover) == true) goto L21;
        String r110 = r0.rectangleCover;
    L22:
        r1 = r110;
        goto L23
    L21:
        r110 = r0.squareCover;
        goto L22
    L27:
        if ((r16 instanceof BannerItemData) == false) goto L29;
        BannerItemData r111 = (BannerItemData) r16;
        r1 = r111.bannerUrl;
        r4 = r111.flagId;
        goto L31
    }

    private String k() {
        Banner r0 = this.a;
        if (r0 == null) goto L17;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        int r2 = this.a.getMeasuredHeight();
        int r3 = this.a.getMeasuredWidth();
        if (r1 == null) goto L9;
        int r4 = r1.width;
        if (r4 <= 0) goto L9;
        r3 = r4;
    L9:
        if (r1 == null) goto L13;
        int r5 = r1.height;
        if (r5 <= 0) goto L13;
        r2 = r5;
    L13:
        if (r2 <= 0) goto L19;
        if (r3 > 0) goto L16;
        return "";
    L16:
        return x1.v(r3, r2, true);
    L19:
        return "";
    L17:
        return "";
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public View b(Context r3, int r4) {
        View r5 = X2CUtils.inflate(r3, R.layout.item_home_page_banner, null);
        j(r4, r5);
        return r5;
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public int d() {
        List<AItemData> r0 = this.b;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.size();
    }

    @Override // com.yy.appbase.ui.widget.banner.b
    public boolean h(int r1, View r2, MotionEvent r3) {
        com.yy.weight.press.d.f(r2, r3, this.c);
        return false;
    }

    public void l(List<AItemData> r2) {
        if (r.k(this.b, r2) == true) goto L6;
        this.b = r2;
        f();
        return;
    }
}
