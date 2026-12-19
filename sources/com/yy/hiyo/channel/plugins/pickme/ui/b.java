package com.yy.hiyo.channel.plugins.pickme.ui;

import android.text.TextUtils;
import android.util.LongSparseArray;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.dres.ResDownloadUtils;
import com.yy.hiyo.channel.plugins.pickme.common.MatchEffectLevel;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private final LinkedList<com.yy.hiyo.channel.plugins.pickme.bean.b> a;
    private final LongSparseArray<com.yy.hiyo.channel.plugins.pickme.ui.view.b> b;
    private boolean c;
    private String d;
    private ResDownloadUtils e;

    class a implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.ui.view.b a;
        final /* synthetic */ com.yy.appbase.callback.b b;
        final /* synthetic */ b c;

        a(b r1, com.yy.hiyo.channel.plugins.pickme.ui.view.b r2, com.yy.appbase.callback.b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            this.b.W8(r2, r3, new Object[0]);
        }

        public void a(String r2, Object... r3) {
            b.a(this.c, this.a.b().f(), this.b);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.pickme.ui.b$b, reason: collision with other inner class name */
    class C1624b implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.bean.b a;
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.ui.view.b b;
        final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.ui.callback.a c;
        final /* synthetic */ b d;

        C1624b(b r1, com.yy.hiyo.channel.plugins.pickme.bean.b r2, com.yy.hiyo.channel.plugins.pickme.ui.view.b r3, com.yy.hiyo.channel.plugins.pickme.ui.callback.a r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            com.yy.base.logger.m.d("FTPickMe#MatchEffectViewManager", "downloadRes error!", new Object[0]);
        }

        public void a(String r1, Object... r2) {
            this.a.k(this.b);
            b.b(this.d).addLast(this.a);
            this.c.a(this.a);
        }
    }

    public b() {
        LongSparseArray<com.yy.hiyo.channel.plugins.pickme.ui.view.b> r0 = new LongSparseArray();
        this.b = r0;
        this.c = false;
        com.yy.base.featurelog.d.b("FTPickMe#MatchEffectViewManager", "create MatchEffectViewManager", new Object[0]);
        this.a = new LinkedList();
        r0.append(MatchEffectLevel.LOWER.ordinal(), new com.yy.hiyo.channel.plugins.pickme.ui.view.b(com.yy.hiyo.channel.plugins.pickme.a.d, com.yy.hiyo.channel.plugins.pickme.a.c, R.drawable.icon_pickme_effect_lv1_head, R.drawable.icon_pickme_effect_lv1_head_bg, R.drawable.icon_pickme_effect_lv1_nick));
        r0.append(MatchEffectLevel.PRIMARY.ordinal(), new com.yy.hiyo.channel.plugins.pickme.ui.view.b(com.yy.hiyo.channel.plugins.pickme.a.f, com.yy.hiyo.channel.plugins.pickme.a.e, R.drawable.icon_pickme_effect_lv2_head, R.drawable.icon_pickme_effect_lv2_head_bg, R.drawable.icon_pickme_effect_lv2_nick));
        r0.append(MatchEffectLevel.MEDIUM.ordinal(), new com.yy.hiyo.channel.plugins.pickme.ui.view.b(com.yy.hiyo.channel.plugins.pickme.a.h, com.yy.hiyo.channel.plugins.pickme.a.g, R.drawable.icon_pickme_effect_lv3_head, R.drawable.icon_pickme_effect_lv3_head_bg, R.drawable.icon_pickme_effect_lv3_nick));
        r0.append(MatchEffectLevel.ULTIMATE.ordinal(), new com.yy.hiyo.channel.plugins.pickme.ui.view.b(com.yy.hiyo.channel.plugins.pickme.a.j, com.yy.hiyo.channel.plugins.pickme.a.i, R.drawable.icon_pickme_effect_lv4_head, R.drawable.icon_pickme_effect_lv4_head_bg, R.drawable.icon_pickme_effect_lv4_nick));
        String r1 = ResPersistUtils.h(ResPersistUtils.Dir.SUB_MODE_SCENE_VIDEO);
        this.d = r1;
        this.e = ResDownloadUtils.p(r1);
        if (com.yy.base.utils.network.g.G(com.yy.base.g.b) != 1) goto L6;
        j();
        return;
    }

    static /* synthetic */ void a(b r0, String r1, com.yy.appbase.callback.b r2) {
        r0.g(r1, r2);
    }

    static /* synthetic */ LinkedList b(b r0) {
        return r0.a;
    }

    private boolean d(com.yy.hiyo.channel.plugins.pickme.bean.b r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.e() != null) goto L8;
        return false;
    L8:
        if (r3.i() == null) goto L12;
        return true;
    L12:
        return false;
    }

    private void g(String r3, com.yy.appbase.callback.b<String> r4) {
        String r0 = this.e.y(r3);
        if (TextUtils.isEmpty(r0) == false) goto L5;
        this.e.v(r3, r4);
        return;
    L5:
        r4.O1(r0, new Object[0]);
    }

    private void h(com.yy.hiyo.channel.plugins.pickme.ui.view.b r4, com.yy.appbase.callback.b<String> r5) {
        if (TextUtils.isEmpty(this.e.y(r4.a().f())) == false) goto L5;
        this.e.v(r4.a().f(), new a(this, r4, r5));
        return;
    L5:
        g(r4.b().f(), r5);
    }

    private com.yy.hiyo.channel.plugins.pickme.ui.view.b i(com.yy.hiyo.channel.plugins.pickme.bean.b r4) {
        if (r4.f() == null) goto L7;
        com.yy.hiyo.channel.plugins.pickme.ui.view.b r5 = this.b.get(r4.f().ordinal());
    L6:
        return r5;
    L7:
        r5 = this.b.get(MatchEffectLevel.LOWER.ordinal());
        goto L6
    }

    private void j() {
        int r0 = 0;
    L4:
        if (r0 >= this.b.size()) goto L12;
        long r1 = this.b.keyAt(r0);
        com.yy.hiyo.channel.plugins.pickme.ui.view.b r2 = this.b.get(r1);
        if (TextUtils.isEmpty(this.e.y(r2.a().f())) == false) goto L9;
        this.e.v(r2.a().f(), null);
    L9:
        if (TextUtils.isEmpty(this.e.y(r2.b().f())) == false) goto L11;
        this.e.v(r2.b().f(), null);
    L11:
        r0 = r0 + 1;
        goto L4
    }

    private void k(com.yy.hiyo.channel.plugins.pickme.bean.b r3, com.yy.hiyo.channel.plugins.pickme.ui.callback.a r4) {
        if (this.c == false) goto L6;
        com.yy.base.featurelog.d.b("FTPickMe#MatchEffectViewManager", "realAddMatchSuccess but finish", new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.plugins.pickme.ui.view.b r0 = i(r3);
        h(r0, new C1624b(this, r3, r0, r4));
    }

    public void c(com.yy.hiyo.channel.plugins.pickme.bean.b r4, @NonNull com.yy.hiyo.channel.plugins.pickme.ui.callback.a r5) {
        if (d(r4) == true) goto L6;
        com.yy.base.featurelog.d.b("FTPickMe#MatchEffectViewManager", "queryUserInfo onSelected checkMatchUserInfoValid error: left: %s  right: %s", new Object[]{Long.valueOf(r4.d()), Long.valueOf(r4.h())});
        return;
    L6:
        k(r4, r5);
    }

    public void e() {
        com.yy.base.featurelog.d.b("FTPickMe#MatchEffectViewManager", "clearMatchUserInfoEffect", new Object[0]);
        this.c = true;
        this.a.clear();
    }

    public com.yy.hiyo.channel.plugins.pickme.bean.b f() {
        if (this.a.size() > 0) goto L7;
        return null;
    L7:
        return this.a.removeFirst();
    }
}
