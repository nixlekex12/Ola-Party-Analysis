package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.imageloader.q;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.share.base.n;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class h implements com.yy.hiyo.share.base.f, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.a.b, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.a.c {
    private Context a;
    private com.yy.hiyo.share.base.c b;
    private com.yy.framework.core.ui.dialog.frame.h c;
    private com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.a d;
    private com.yy.hiyo.share.base.template.d f;
    private c g;

    class a implements com.yy.hiyo.share.base.dataprovider.b {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.base.dataprovider.b
        public void a() {
            h.g(this.a).a();
        }

        @Override // com.yy.hiyo.share.base.dataprovider.b
        public void onStart() {
            h.g(this.a).x(new m0());
        }
    }

    public h(@NotNull Context r1, @NotNull com.yy.hiyo.share.base.c r2) {
        this.a = r1;
        this.b = r2;
        this.c = new com.yy.framework.core.ui.dialog.frame.h(r1);
        this.f = new com.yy.hiyo.share.base.template.d();
        this.g = new c();
    }

    public static /* synthetic */ void c(h r0) {
        r0.k();
    }

    public static /* synthetic */ void d(h r0, n r1) {
        r0.l(r1);
    }

    public static /* synthetic */ void e(h r0, int r1, n r2) {
        r0.j(r1, r2);
    }

    public static /* synthetic */ void f(h r0, n r1) {
        r0.m(r1);
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h g(h r0) {
        return r0.c;
    }

    private void h() {
        if (this.g.A() != null) goto L6;
        this.g.b(new a(this));
        return;
    }

    private List<com.yy.hiyo.share.base.a> i() {
        com.yy.hiyo.share.base.c r0 = this.b;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.r0(this);
    }

    private /* synthetic */ void j(int r3, n r4) {
        com.yy.hiyo.share.base.c r0 = this.b;
        if (r0 == null) goto L6;
        r0.Bl(r3, r4, this.f);
        return;
    }

    private /* synthetic */ void k() {
        ToastUtils.q(this.a, x0.k(R.string.saved_to_album_tips), 0);
    }

    private /* synthetic */ void l(n r1) {
        q.e(r1.c());
        u.W(new g(this));
    }

    private /* synthetic */ void m(final n r2) {
        u.q(new f(this, r2));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.a.c
    public void a() {
        h();
        this.g.d(new d(this));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.a.b
    public void b(final int r3) {
        if (r3 != (-1)) goto L5;
        return;
    L5:
        com.yy.hiyo.share.base.c r0 = this.b;
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.sj(r3) == true) goto L11;
        return;
    L11:
        h();
        this.g.d(new e(this, r3));
    }

    @Override // com.yy.hiyo.share.base.f
    public String cE() {
        return "voice_room_game_image_share";
    }

    public void n(GameInfo r3, i r4) {
        this.d = new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.a(this.a);
        List<com.yy.hiyo.share.base.a> r0 = i();
        this.d.A(r0, r3, r4);
        this.d.setPlatformClickListener(this);
        this.d.setSaveAlbumClickListener(this);
        this.b.yN(this.d, null);
        this.g.Q(this.d.getShareView());
    }
}
