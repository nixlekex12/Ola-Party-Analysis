package com.yy.hiyo.gamelist.home.adapter.item.friend;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.im.r;
import com.yy.hiyo.im.session.base.data.h;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.image.CircleImageView;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class c extends com.yy.hiyo.gamelist.home.adapter.item.b<FriendItemData> {
    private static final String o = null;
    private View f;
    public CircleImageView g;
    public YYImageView h;
    public YYTextView i;
    private FollowView j;
    com.yy.appbase.kvo.a k;
    RelationInfo l;
    h m;
    private com.yy.base.event.kvo.helper.a n;

    class a implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(RelationInfo r4) {
            if (r4.isFollow() == true) goto L5;
            com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            String r2 = "follow_click";
        L6:
            i.O(r5.p("function_id", r2).p("follow_enter_type", c.J()));
            return false;
        L5:
            r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            r2 = "no_follow_click";
            goto L6
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            com.yy.appbase.kvo.a r0 = this.a.k;
            if (r0 == null) goto L8;
            com.yy.appbase.im.b r1 = new com.yy.appbase.im.b(r0.i(), 1);
            if (ServiceManagerProxy.getService(r.class) == null) goto L9;
            ((r) ServiceManagerProxy.getService(r.class)).cJ(r1);
            return;
        L9:
            return;
        }
    }

    static {
        o = String.valueOf(24);
    }

    public c(View r2) {
        super(r2);
        this.n = new com.yy.base.event.kvo.helper.a(this);
        this.f = r2;
        this.j = (FollowView) L(R.id.follow_view);
        this.g = (CircleImageView) L(R.id.iv_avatar);
        this.h = (YYImageView) L(R.id.iv_fb);
        this.i = (YYTextView) L(R.id.tv_name_on_pic);
        this.j.Cc();
    }

    public static /* synthetic */ void I(c r0, RelationInfo r1, Relation r2) {
        r0.N(r1, r2);
    }

    static /* synthetic */ String J() {
        return o;
    }

    private <T extends View> T L(int r2) {
        return (T) this.f.findViewById(r2);
    }

    private void M(FriendItemData r5) {
        if (r5 == null) goto L16;
        h r6 = r5.suggestFriendData;
        if (r6 == null) goto L16;
        this.m = r6;
        this.k = r6.a;
        this.l = r6.b;
        g.R(this.g, this.k.b() + x1.s(75), com.yy.appbase.ui.utils.b.a(this.k.f()));
        long r0 = this.k.h();
        if (r0 != 0) goto L10;
        YYImageView r7 = this.h;
        int r1 = R.drawable.ico_home_fb;
    L8:
        r7.setImageResource(r1);
    L15:
        this.i.setText(this.k.a());
        K(this.m.a.i());
        goto L16
    L10:
        if (r0 != 1) goto L13;
        r7 = this.h;
        r1 = R.drawable.ico_home_contact;
        goto L8
    L13:
        if (r0 != 2) goto L15;
        r7 = this.h;
        r1 = R.drawable.ico_home_location;
    L16:
        this.g.setOnClickListener(new b(this));
        this.i.setText(this.k.c());
    }

    private /* synthetic */ void N(RelationInfo r1, Relation r2) {
        this.j.setEnabled(!r1.isFollow());
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        O((FriendItemData) r1);
    }

    public void K(long r4) {
        this.j.setFollowStatusListener(new com.yy.hiyo.gamelist.home.adapter.item.friend.b(this));
        this.j.setClickInterceptor(new a(this));
        this.j.lc(r4, com.yy.hiyo.relation.base.follow.c.a.b(o));
    }

    public void O(FriendItemData r1) {
        super.A(r1);
        M(r1);
    }
}
