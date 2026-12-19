package com.yy.hiyo.channel.component.invite.voiceroom;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class b extends com.yy.hiyo.channel.component.invite.online.handler.a {
    private static final int f = 0;
    private static final int g = 0;
    private final j b;
    private int c;
    private boolean d;
    private com.yy.base.callback.a<Boolean> e;

    class a implements Comparator<com.yy.hiyo.channel.component.invite.base.b> {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        public int a(com.yy.hiyo.channel.component.invite.base.b r1, com.yy.hiyo.channel.component.invite.base.b r2) {
            return r2.f - r1.f;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.yy.hiyo.channel.component.invite.base.b r1, com.yy.hiyo.channel.component.invite.base.b r2) {
            return a(r1, r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.voiceroom.b$b, reason: collision with other inner class name */
    class C1320b implements z0 {
        final /* synthetic */ com.yy.hiyo.channel.component.invite.base.b a;
        final /* synthetic */ b b;

        C1320b(b r1, com.yy.hiyo.channel.component.invite.base.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r3) {
            m.d("MultiVideoSeatInviteHandler", "onInviteClick makeSitDown fail reason = " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            com.yy.hiyo.channel.component.invite.base.b r0 = this.a;
            r0.f = 1;
            this.b.i(r0);
        }
    }

    static {
        int r0 = Color.parseColor("#999999");
        f = r0;
        g = r0;
    }

    public b(j r2, boolean r3) {
        this.c = -1;
        this.b = r2;
        this.d = r3;
    }

    public static /* synthetic */ void j(b r0, com.yy.hiyo.channel.component.invite.base.b r1, View r2) {
        r0.k(r1, r2);
    }

    private /* synthetic */ void k(com.yy.hiyo.channel.component.invite.base.b r1, View r2) {
        c(r1);
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.a, com.yy.hiyo.channel.component.invite.online.handler.d
    public String b() {
        return x0.k(R.string.short_title_channel_invite_to_seat);
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.a, com.yy.hiyo.channel.component.invite.online.handler.d
    public void c(com.yy.hiyo.channel.component.invite.base.b r6) {
        if (r6.x == false) goto L5;
        String r0 = "4";
    L7:
        if (this.b.v() == null) goto L11;
        h1 r1 = (h1) this.b.v().getExtra("from_recommend_info", null);
        if (r1 == null) goto L11;
        String r2 = r1.a();
    L12:
        SeatTrack.INSTANCE.upVoiceClick(this.b.e(), r0, r2);
        this.b.T2().Z1(this.c, r6.a, new C1320b(this, r6));
        return;
    L11:
        r2 = "";
        goto L12
    L5:
        r0 = "3";
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.a, com.yy.hiyo.channel.component.invite.online.handler.d
    public void g(final com.yy.hiyo.channel.component.invite.base.b r7, TextView r8) {
        if (r7.a != com.yy.appbase.account.b.n()) goto L5;
    L4:
        r8.setVisibility(8);
        return;
    L5:
        int r0 = r7.f;
        if (r0 != 3) goto L10;
        r8.setVisibility(0);
        r8.setTextColor(f);
        int r9 = R.string.btn_room_user_sitted;
    L8:
        r8.setText(r9);
        r8.setBackgroundResource(0);
        r8.setOnClickListener(null);
        return;
    L10:
        if (r0 != 1) goto L12;
        r8.setVisibility(0);
        r8.setTextColor(g);
        r9 = R.string.invited;
        goto L8
    L12:
        if (r0 != 0) goto L4;
        r8.setVisibility(0);
        r8.setTextColor(-1);
        r8.setText(R.string.invite);
        r8.setBackgroundResource(R.drawable.bg_multi_video_sit_profile_card);
        r8.setOnClickListener(new com.yy.hiyo.channel.component.invite.voiceroom.a(this, r7));
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.a, com.yy.hiyo.channel.component.invite.online.handler.d
    public List<com.yy.hiyo.channel.component.invite.base.b> h(List<com.yy.hiyo.channel.component.invite.base.b> r7) {
        List<Long> r0 = this.b.T2().d6();
        if (r.f(r0) == true) goto L17;
        if (r7 == null) goto L17;
        Iterator<com.yy.hiyo.channel.component.invite.base.b> r1 = r7.iterator();
    L7:
        if (r1.hasNext() == false) goto L17;
        com.yy.hiyo.channel.component.invite.base.b r2 = r1.next();
        if (r0.contains(Long.valueOf(r2.a)) == false) goto L11;
        r2.f = 3;
        r2.p = true;
    L13:
        if (this.d == false) goto L15;
        r2.k = 15;
    L15:
        m.l("MultiVideoSeatInviteHandler", "onlineBean pluginMode:" + r2.k, new Object[0]);
        goto L7
    L11:
        r2.p = false;
    L17:
        if (this.d == false) goto L20;
        if (r7 == null) goto L20;
        Collections.sort(r7, new a(this));
    L20:
        return r7;
    }

    @Override // com.yy.hiyo.channel.component.invite.online.handler.a
    protected void i(com.yy.hiyo.channel.component.invite.base.b r2) {
        super.i(r2);
        com.yy.base.callback.a<Boolean> r3 = this.e;
        if (r3 == null) goto L6;
        r3.onResponse(Boolean.TRUE);
        return;
    }

    public void l(com.yy.base.callback.a<Boolean> r1) {
        this.e = r1;
    }
}
