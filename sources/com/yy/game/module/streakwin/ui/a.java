package com.yy.game.module.streakwin.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.toast.h;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.streakwin.StreakWinData;
import com.yy.hiyo.share.base.e;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends YYFrameLayout implements e, View.OnClickListener {
    private View a;
    private StreakWinShareView b;
    private LinearLayout c;
    private View d;
    private StreakWinDialogView f;
    private com.yy.game.module.streakwin.e g;
    private String h;
    private StreakWinData i;

    /* JADX INFO: renamed from: com.yy.game.module.streakwin.ui.a$a, reason: collision with other inner class name */
    class C0991a implements com.yy.game.module.streakwin.e.h {
        final /* synthetic */ a a;

        C0991a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.game.module.streakwin.e.h
        public void onFailed() {
            h.c(x0.k(R.string.save_to_album_failed_tips), 0);
        }

        @Override // com.yy.game.module.streakwin.e.h
        public void onSuccess() {
            h.e(x0.k(R.string.saved_to_album_tips), 0);
        }
    }

    public a(Context r1, com.yy.game.module.streakwin.e r2) {
        super(r1);
        this.h = "";
        this.g = r2;
        hc();
    }

    private void gc(Context r7) {
        List<com.yy.hiyo.share.base.a> r0 = this.g.h();
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<com.yy.hiyo.share.base.a> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L28;
        com.yy.hiyo.share.base.a r2 = r1.next();
        YYImageView r3 = new YYImageView(r7);
        int r4 = x0.d(R.dimen.winning_streak_share_icon_size);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(r4, r4);
        int r6 = w0.d(7.0f);
        r5.leftMargin = r6;
        r5.rightMargin = r6;
        int r8 = r2.b();
        int r9 = 0;
        if (r8 != 1) goto L11;
        r9 = R.id.share_platform_line;
        int r10 = R.drawable.ico_share_line;
    L27:
        r3.setId(r9);
        r3.setImageResource(r10);
        this.c.addView(r3, r5);
        r3.setOnClickListener(this);
        goto L7
    L11:
        if (r8 != 2) goto L13;
        r9 = R.id.share_platform_whatsapp;
        r10 = R.drawable.ico_share_whatsapp;
        goto L27
    L13:
        if (r8 != 3) goto L15;
        r9 = R.id.share_platform_instagram;
        r10 = R.drawable.ico_share_ins;
        goto L27
    L15:
        if (r8 != 5) goto L17;
        r9 = R.id.share_platform_facebook;
        r10 = R.drawable.ico_share_facebook;
        goto L27
    L17:
        if (r8 != 6) goto L19;
        r9 = R.id.share_platform_messenger;
        r10 = R.drawable.ico_share_messenger;
        goto L27
    L19:
        if (r8 == 9) goto L21;
        r10 = 0;
        goto L27
    L21:
        r9 = R.id.share_platform_vk;
        r10 = R.drawable.ico_share_vk;
        goto L27
    }

    @Override // com.yy.hiyo.share.base.e
    public View getContentView() {
        return this;
    }

    @Override // com.yy.hiyo.share.base.e
    public View getShareImage() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hc() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.game_streakwin_dialog_layout, this);
        this.a = r0;
        this.c = (LinearLayout) r0.findViewById(R.id.ll_share_container);
        this.d = this.a.findViewById(R.id.iv_save_album_btn);
        this.f = (StreakWinDialogView) this.a.findViewById(R.id.streakwin_view);
        gc(getContext());
        this.d.setOnClickListener(this);
        this.b = new StreakWinShareView(getContext());
    }

    public void jc(UserInfoKS r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.ver <= 0) goto L9;
        this.h = r6.nick;
        this.f.T(r6);
        this.b.updateUIMyselfInfo(r6);
        return;
    }

    public void lc(StreakWinData r2) {
        this.i = r2;
        this.f.U(r2);
        this.b.updateUIWinStreak(r2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r6) {
        StreakWinData r0 = this.i;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.getCount();
    L6:
        int r7 = r6.getId();
        if (r7 != R.id.share_platform_facebook) goto L10;
        this.g.l(this.h, r2, false);
        r1 = 1;
    L27:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "10").p("share_channel", String.valueOf(r1)));
        return;
    L10:
        if (r7 != R.id.share_platform_messenger) goto L13;
        this.g.o(this.h, r2, false);
        r1 = 7;
        goto L27
    L13:
        if (r7 != R.id.share_platform_instagram) goto L16;
        r1 = 4;
        this.g.m(this.b);
        goto L27
    L16:
        if (r7 != R.id.share_platform_whatsapp) goto L19;
        this.g.q(this.b, this.h, r2, false);
        r1 = 3;
        goto L27
    L19:
        if (r7 != R.id.share_platform_line) goto L22;
        this.g.n(this.h, r2, false);
        r1 = 2;
        goto L27
    L22:
        if (r7 != R.id.share_platform_vk) goto L25;
        this.g.p(this.h, r2, false);
        r1 = 6;
        goto L27
    L25:
        if (r7 != R.id.iv_save_album_btn) goto L27;
        r1 = 8;
        this.g.j(this.b, new C0991a(this));
        goto L27
    L5:
        r2 = 0;
        goto L6
    }
}
