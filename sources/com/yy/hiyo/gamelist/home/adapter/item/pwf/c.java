package com.yy.hiyo.gamelist.home.adapter.item.pwf;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import com.yy.base.utils.i;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.ui.widget.rotate.NewFriendsTipsView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class c extends com.yy.hiyo.gamelist.home.adapter.item.discovery.a<PwfItemData> {
    private static String y = "PwfItemViewHolder";
    private a x;

    static {
    }

    public c(View r1, a r2) {
        super(r1);
        this.x = r2;
        S(K(), true);
        a r3 = this.x;
        if (r3 == null) goto L6;
        S(r3.a(), true);
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        U((PwfItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void D(AItemData r1) {
        V((PwfItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.discovery.a
    public List<com.yy.hiyo.mixmodule.base.discover.b> K() {
        if (r.f(this.m) == false) goto L5;
        this.k = true;
    L7:
        if (this.k == false) goto L11;
        this.l.clear();
        com.yy.hiyo.mixmodule.base.discover.b r0 = new com.yy.hiyo.mixmodule.base.discover.b();
        r0.c = R.drawable.ico_share_whatsapp;
        this.l.add(r0);
        com.yy.hiyo.mixmodule.base.discover.b r1 = new com.yy.hiyo.mixmodule.base.discover.b();
        r1.c = R.drawable.ico_share_facebook;
        this.l.add(r1);
        com.yy.hiyo.mixmodule.base.discover.b r2 = new com.yy.hiyo.mixmodule.base.discover.b();
        r2.c = R.drawable.ico_share_line;
        this.l.add(r2);
        return this.l;
    L11:
        return super.K();
    L5:
        this.k = !this.k;
        goto L7
    }

    public void U(PwfItemData r4) {
        super.A(r4);
        if (r4 == null) goto L5;
        this.f.setLoadingColor(i.c(r4.bgColor));
        g.Q(this.f, r4.bgImgUrl + com.yy.hiyo.gamelist.home.adapter.item.discovery.a.w);
        this.g.setText(r4.title);
    L5:
        a r5 = this.x;
        if (r5 == null) goto L9;
        r5.b();
        return;
    }

    protected void V(PwfItemData r4) {
        super.D(r4);
        m.l(y, "onItemDataChanged", new Object[0]);
        if (r4 == null) goto L6;
        S(r4.rotateIconInfos, true);
        W(r4.newFriends);
        return;
    }

    public void W(List<UserInfoKS> r5) {
        String r0 = null;
        if (r5 != null) goto L5;
    L15:
        this.i.setAvatarUrlList(null);
        L();
        return;
    L5:
        if (r5.size() <= 0) goto L15;
        UserInfoKS r1 = r5.get(0);
        ArrayList r2 = new ArrayList();
        Iterator<UserInfoKS> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        r2.add(r6.next().avatar);
        goto L8
    L10:
        NewFriendsTipsView r7 = this.i;
        if (r1 == null) goto L14;
        r0 = r1.avatar;
    L14:
        r7.lc(r0);
        String r8 = x0.k(R.string.short_tips_new_friends_counts);
        this.i.setTips(r8);
        this.i.setAvatarUrlList(r2);
        R();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.discovery.a
    protected int getItemCount() {
        if (this.k == false) goto L11;
        if (r.f(this.l) == true) goto L7;
        int r0 = this.l.size();
    L8:
        this.j = r0;
        return r0;
    L7:
        r0 = 4;
        goto L8
    L11:
        return super.getItemCount();
    }
}
