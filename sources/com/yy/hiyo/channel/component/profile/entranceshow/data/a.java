package com.yy.hiyo.channel.component.profile.entranceshow.data;

import com.yy.appbase.account.b;
import com.yy.hiyo.channel.base.bean.u1;
import com.yy.hiyo.channel.component.profile.entranceshow.EntranceShowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.family.CallEffectStyle;
import net.ihago.money.api.family.FamilyCallNotify;
import net.ihago.money.api.inshow.InshowStartNotify;
import net.ihago.money.api.usercard.SimpleCardInfo;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public long a;
    public String b;
    public String c;
    public int d;
    public int e;
    public boolean f;
    public String g;
    public List<u1> h;
    public int i;
    private int j;
    public int k;

    public a() {
        this.i = CallEffectStyle.CALL_EFFECT_STYLE_SMALL.getValue();
        this.j = -1;
        this.k = 0;
    }

    public static a a(String r2) {
        a r0 = new a();
        r0.k = 2;
        r0.g = r2;
        return r0;
    }

    public static a b(FamilyCallNotify r2) {
        a r0 = new a();
        r0.f = true;
        r0.k = 1;
        r0.c = r2.family_avatar;
        r0.b = r2.family_name;
        r0.g = r2.new_effect_url;
        r0.i = r2.effect_style.getValue();
        return r0;
    }

    public static a c(InshowStartNotify r10) {
        a r0 = new a();
        r0.f = false;
        r0.a = r10.uid.longValue();
        r0.b = r10.name;
        r0.d = r10.inshow_id.intValue();
        r0.e = r10.medal_id.intValue();
        r0.c = r10.avatar;
        ArrayList r1 = new ArrayList();
        Iterator<SimpleCardInfo> r11 = r10.cards.iterator();
    L4:
        if (r11.hasNext() == false) goto L6;
        SimpleCardInfo r2 = r11.next();
        r1.add(new u1(r2.card_type.intValue(), r2.level.intValue(), r2.name, r2.fid, r2.sub_type));
        goto L4
    L6:
        r0.h = r1;
        return r0;
    }

    public static a d(InshowStartNotify r3) {
        a r0 = new a();
        r0.k = 3;
        r0.a = r3.uid.longValue();
        return r0;
    }

    public int e() {
        int r0 = this.j;
        if (r0 < 0) goto L6;
        return r0;
    L6:
        if (this.f == true) goto L8;
        EntranceShowConfigBean.ShowType r1 = EntranceShowManager.INSTANCE.getShowType(this.d);
        if (r1 != EntranceShowConfigBean.ShowType.ShowTypeSide) goto L21;
        this.j = 1;
    L30:
        if (this.a != b.n()) goto L33;
        this.j += 100;
    L33:
        return this.j;
    L21:
        if (r1 != EntranceShowConfigBean.ShowType.ShowTypeBigArea) goto L24;
    L9:
        this.j = 2;
        goto L30
    L24:
        if (r1 != EntranceShowConfigBean.ShowType.ShowTypeMount) goto L27;
    L12:
        this.j = 3;
        goto L30
    L27:
        if (r1 == EntranceShowConfigBean.ShowType.ShowTypeBigMount) goto L15;
    L16:
        this.j = 0;
    L15:
        this.j = 4;
        goto L30
    L8:
        if (this.i == CallEffectStyle.CALL_EFFECT_STYLE_SMALL.getValue()) goto L9;
        if (this.i == CallEffectStyle.CALL_EFFECT_STYLE_MIDDLE.getValue()) goto L12;
        if (this.i != CallEffectStyle.CALL_EFFECT_STYLE_BIG.getValue()) goto L16;
        goto L15
    }

    public String toString() {
        return "EntranceShowNotify{uid=" + this.a + ", inShowIds=" + this.d + ", medalIds=" + this.e + ", isFamily=" + this.f + ", effectUrl='" + this.g + "', familyEffectStyle=" + this.i + ", businessType=" + this.k + '}';
    }
}
