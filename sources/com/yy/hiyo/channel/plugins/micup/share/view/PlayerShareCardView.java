package com.yy.hiyo.channel.plugins.micup.share.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.utils.b;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.plugins.micup.bean.d;
import com.yy.hiyo.share.base.s;
import com.yy.weight.image.CircleImageView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class PlayerShareCardView extends YYRelativeLayout {
    private CircleImageView a;
    private TextView b;
    private TextView c;
    private TextView d;
    private TextView f;
    private TextView g;

    class a implements g.f {
        final /* synthetic */ s a;
        final /* synthetic */ PlayerShareCardView b;

        a(PlayerShareCardView r1, s r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            s r4 = this.a;
            if (r4 == null) goto L6;
            r4.a();
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    public PlayerShareCardView(Context r1) {
        super(r1);
        S();
    }

    public PlayerShareCardView(Context r1, AttributeSet r2) {
        super(r1, r2);
        S();
    }

    public PlayerShareCardView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        S();
    }

    private void S() {
        View.inflate(getContext(), R.layout.view_player_share_card_channel, this);
        this.a = (CircleImageView) findViewById(R.id.iv_avatar);
        this.b = (TextView) findViewById(R.id.tv_nick);
        this.c = (TextView) findViewById(R.id.tv_desc);
        this.d = (TextView) findViewById(R.id.tv_ranking_num);
        this.f = (TextView) findViewById(R.id.tv_get_mic_num);
        this.g = (TextView) findViewById(R.id.tv_score_num);
        setBackgroundResource(R.drawable.bg_mic_up_player_share);
    }

    public void T(@NotNull UserInfoKS r4, s r5) {
        this.b.setText(r4.nick);
        g.T(this.a, r4.avatar + x1.s(75), 0, b.a(r4.sex), new a(this, r5));
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setResultData(d r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        this.d.setText("" + r5.b);
        this.f.setText("" + r5.e);
        this.g.setText("" + r5.f);
    }
}
