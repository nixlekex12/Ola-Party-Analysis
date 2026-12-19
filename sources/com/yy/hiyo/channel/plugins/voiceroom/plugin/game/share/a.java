package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a extends YYLinearLayout implements com.yy.hiyo.share.base.e, View.OnClickListener {
    private LinearLayout a;
    private RelativeLayout b;
    private RecycleImageView c;
    private TextView d;
    private RecycleImageView f;
    private TextView g;
    private b h;
    private c i;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.voiceroom.plugin.game.share.a$a, reason: collision with other inner class name */
    class C1670a implements a0 {
        final /* synthetic */ a a;

        C1670a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r3, List<UserInfoKS> r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.size() <= 0) goto L8;
            UserInfoKS r5 = r4.get(0);
            a.r(this.a).setText(r5.nick);
            com.yy.base.imageloader.g.S(a.s(this.a), r5.avatar + x1.s(75), 0, com.yy.appbase.ui.utils.b.a(r5.sex));
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public interface b {
        void b(int r1);
    }

    public interface c {
        void a();
    }

    public a(Context r1) {
        super(r1);
        z();
    }

    static /* synthetic */ TextView r(a r0) {
        return r0.d;
    }

    static /* synthetic */ RecycleImageView s(a r0) {
        return r0.f;
    }

    private void u(int r3, int r4) {
        RecycleImageView r0 = new RecycleImageView(getContext());
        r0.setId(r3);
        r0.setImageDrawable(x0.e(r4));
        r0.setOnClickListener(this);
        int r5 = w0.d(36.0f);
        int r6 = w0.d(10.0f);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(r5, r5);
        r1.leftMargin = r6;
        r1.rightMargin = r6;
        this.a.addView(r0, r1);
    }

    private void z() {
        setBackgroundColor(-1);
        setOrientation(1);
        LayoutInflater.from(getContext()).inflate(R.layout.layout_game_share_page_view_channel, this);
        this.a = (LinearLayout) findViewById(R.id.ll_share_platform);
        this.b = (RelativeLayout) findViewById(R.id.rl_share_view);
        this.c = (RecycleImageView) findViewById(R.id.iv_game_image);
        this.f = (RecycleImageView) findViewById(R.id.iv_user_avatar);
        this.d = (TextView) findViewById(R.id.tv_user_name);
        TextView r0 = (TextView) findViewById(R.id.tv_game_name);
        this.g = r0;
        FontUtils.d(r0, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
    }

    public void A(List<com.yy.hiyo.share.base.a> r5, GameInfo r6, i r7) {
        this.a.removeAllViews();
        u(R.id.share_save_album, R.drawable.ico_save_album);
        if (r5 != null) goto L5;
    L27:
        if (r7 != null) goto L29;
    L31:
        if (r6 == null) goto L33;
        this.g.setText(r6.getGname());
    L33:
        long r8 = -1;
        if (r.e(r7.a) == true) goto L40;
        r8 = Long.parseLong(r7.a);     // Catch: Exception -> L37
    L37:
        e = move-exception;
        m.d("GameImageSharePage", "param parse uid error, " + e.getMessage(), new Object[0]);
    L40:
        if (r8 != 0) goto L43;
        r8 = com.yy.appbase.account.b.n();
    L43:
        if (r8 <= 0) goto L53;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r8, new C1670a(this));
        return;
    L53:
        return;
    L29:
        if (r.e(r7.b) == true) goto L31;
        com.yy.base.imageloader.g.Q(this.c, r7.b);
        goto L31
    L5:
        if (r5.size() <= 3) goto L7;
        r5 = r5.subList(0, 3);
    L7:
        Iterator<com.yy.hiyo.share.base.a> r9 = r5.iterator();
    L9:
        if (r9.hasNext() == false) goto L27;
        int r1 = r9.next().b();
        if (r1 != 1) goto L13;
        int r2 = R.drawable.ico_share_line;
        int r3 = R.id.share_platform_line;
    L25:
        if (r3 <= 0) goto L9;
        u(r3, r2);
        goto L9
    L13:
        if (r1 == 2) goto L23;
        if (r1 != 3) goto L16;
        r2 = R.drawable.ico_share_ins;
        r3 = R.id.share_platform_instagram;
        goto L25
    L16:
        if (r1 != 5) goto L18;
        r2 = R.drawable.ico_share_facebook;
        r3 = R.id.share_platform_facebook;
        goto L25
    L18:
        if (r1 == 9) goto L20;
        r2 = 0;
        r3 = 0;
        goto L25
    L20:
        r2 = R.drawable.ico_share_vk;
        r3 = R.id.share_platform_vk;
        goto L25
    L23:
        r2 = R.drawable.ico_share_whatsapp;
        r3 = R.id.share_platform_whatsapp;
        goto L25
    }

    @Override // com.yy.hiyo.share.base.e
    public View getContentView() {
        return this;
    }

    @Override // com.yy.hiyo.share.base.e
    public View getShareImage() {
        return null;
    }

    public View getShareView() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        int r3 = r2.getId();
        if (r3 != R.id.share_save_album) goto L7;
        c r4 = this.i;
        if (r4 == null) goto L13;
        r4.a();
        return;
    L13:
        return;
    L7:
        int r5 = ShareChannelIdDef.b(r3);
        if (r5 == (-1)) goto L15;
        b r0 = this.h;
        if (r0 == null) goto L16;
        r0.b(r5);
        return;
    L16:
        return;
    }

    public void setPlatformClickListener(b r1) {
        this.h = r1;
    }

    public void setSaveAlbumClickListener(c r1) {
        this.i = r1;
    }
}
