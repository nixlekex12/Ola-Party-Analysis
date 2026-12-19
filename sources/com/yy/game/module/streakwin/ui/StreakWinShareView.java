package com.yy.game.module.streakwin.ui;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.module.streakwin.d;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.streakwin.StreakWinData;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;
import ikxd.gameresult.PKWinStreakContext;
import ikxd.gameresult.PKWinStreakGameInfo;
import ikxd.gameresult.PKWinStreakPush;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class StreakWinShareView extends YYLinearLayout {
    View mBanner;
    CircleImageView mHead;
    RoundConerImageView[] mIcons;
    private boolean mInit;
    View mShareContainer;
    View mShareLogo;
    TextView mStreakCount;
    RecycleImageView mStreakRemark;
    TextView[] mTexts;

    public StreakWinShareView(Context r2) {
        super(r2);
        this.mIcons = new RoundConerImageView[3];
        this.mTexts = new TextView[3];
        initView();
    }

    public StreakWinShareView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mIcons = new RoundConerImageView[3];
        this.mTexts = new TextView[3];
        initView();
    }

    public StreakWinShareView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mIcons = new RoundConerImageView[3];
        this.mTexts = new TextView[3];
        initView();
    }

    public static CharSequence getSpanString(String r4, int r5, boolean r6) {
        if (p1.E(r4) == false) goto L5;
        return "";
    L5:
        String r0 = "3";
        int r2 = r4.indexOf(String.valueOf(r5));
        int r3 = r4.indexOf("3");
        if (r2 >= 0) goto L11;
        if (r3 < 0) goto L10;
        r2 = r3;
        goto L11
    L10:
        r2 = -1;
    L11:
        if (r2 < 0) goto L13;
        r0 = String.valueOf(r5);
    L13:
        if (r2 >= 0) goto L15;
        return "";
    L15:
        String r7 = String.valueOf(r5);
        SpannableString r1 = new SpannableString(r4.replaceFirst(r0, r7));
        r1.setSpan(new ForegroundColorSpan(Color.parseColor("#ffffea00")), r2, r7.length() + r2, 17);
        r1.setSpan(new AbsoluteSizeSpan(w0.d(26.0f)), r2, r7.length() + r2, 17);
        if (r6 == false) goto L18;
        r1.setSpan(new StyleSpan(1), r2, r7.length() + r2, 17);
    L18:
        return r1;
    }

    private void initView() {
        if (this.mInit == false) goto L5;
        return;
    L5:
        this.mInit = true;
        setOrientation(1);
        View.inflate(getContext(), R.layout.game_streakwin_share_layout, this);
        this.mShareLogo = findViewById(R.id.streak_win_share_logo);
        this.mShareContainer = findViewById(R.id.share_container);
        this.mBanner = findViewById(R.id.ll_banner);
        this.mHead = (CircleImageView) findViewById(R.id.share_head_icon);
        this.mStreakRemark = (RecycleImageView) findViewById(R.id.share_remark);
        this.mStreakCount = (TextView) findViewById(R.id.streak_count);
        this.mIcons[0] = (RoundConerImageView) findViewById(R.id.streak_win_icon1);
        this.mIcons[1] = (RoundConerImageView) findViewById(R.id.streak_win_icon2);
        this.mIcons[2] = (RoundConerImageView) findViewById(R.id.streak_win_icon3);
        this.mTexts[0] = (TextView) findViewById(R.id.streak_win_gamename1);
        this.mTexts[1] = (TextView) findViewById(R.id.streak_win_gamename2);
        this.mTexts[2] = (TextView) findViewById(R.id.streak_win_gamename3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    public void updateThreeWin(int r5, List<GameInfo> r6) {
        if (r6 != null) goto L4;
    L14:
        this.mShareContainer.setBackgroundResource(R.drawable.new_register_three_win);
        this.mStreakRemark.setImageResource(R.drawable.icon_new_register_tag_good);
        this.mBanner.setBackgroundResource(R.drawable.bg_newuser_win_3_banner);
        this.mHead.setVisibility(4);
        this.mStreakCount.setText(getSpanString(x0.k(R.string.title_won_3_crowns), r5, true));
        return;
    L4:
        if (r6.isEmpty() == true) goto L14;
        int r0 = 0;
    L7:
        if (r0 >= r6.size()) goto L14;
        if (r0 >= 3) goto L13;
        GameInfo r1 = r6.get(r0);
        if (r1 == null) goto L13;
        this.mTexts[r0].setText(r1.getGname());
        g.Q(this.mIcons[r0], r1.getIconUrl());
    L13:
        r0 = r0 + 1;
        goto L7
    }

    public void updateUIMyselfInfo(UserInfoKS r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.ver <= 0) goto L9;
        g.Q(this.mHead, r6.avatar + x1.s(75));
        return;
    }

    public void updateUIWinStreak(StreakWinData r6) {
        String r0 = r6.getRemarkIconUrl();
        if (r.e(r0) == false) goto L5;
        this.mStreakRemark.setVisibility(8);
    L6:
        List<StreakWinData.StreakGameInfo> r1 = r6.getStreakGameInfoList();
        if (r1 == null) goto L14;
        int r2 = 0;
    L10:
        if (r2 >= r1.size()) goto L14;
        RoundConerImageView[] r3 = this.mIcons;
        if (r2 >= r3.length) goto L14;
        g.Q(r3[r2], r1.get(r2).getIconUrl());
        this.mTexts[r2].setText(r1.get(r2).getName());
        r2 = r2 + 1;
    L14:
        int r7 = r6.getCount();
        this.mStreakCount.setText(getSpanString(r7 + " " + x0.k(R.string.winning_streak), r7, false));
        this.mShareContainer.setBackgroundResource(d.e(r7));
        this.mBanner.setVisibility(0);
        this.mBanner.setBackgroundResource(d.b(r7));
        this.mHead.setVisibility(0);
        this.mHead.setBorderColor(x0.b(d.a(r7)));
        return;
    L5:
        g.Q(this.mStreakRemark, r0);
        goto L6
    }

    public void updateUIWinStreak(PKWinStreakPush r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        int r1 = (int) (r10.win_streak_count.longValue() + 1);
        this.mStreakCount.setText(getSpanString(r1 + " " + x0.k(R.string.winning_streak), r1, false));
        this.mStreakCount.setVisibility(0);
        List<PKWinStreakContext> r0 = r10.win_streak_context;
        if (r0 == null) goto L17;
        int r2 = r0.size() - 1;
    L7:
        if (r2 < 0) goto L17;
        if (r2 != (r0.size() - 1)) goto L14;
        if (r1 < r0.get(r2).win_streak_count.longValue()) goto L16;
    L15:
        String r3 = r0.get(r2).win_streak_context;
    L19:
        if (r.e(r3) == false) goto L21;
        this.mStreakRemark.setVisibility(8);
    L22:
        List<PKWinStreakGameInfo> r11 = r10.win_streak_game_infos;
        int r4 = 0;
    L24:
        if (r4 >= r11.size()) goto L28;
        RoundConerImageView[] r5 = this.mIcons;
        if (r4 >= r5.length) goto L28;
        g.Q(r5[r4], r11.get(r4).game_icon_url);
        this.mTexts[r4].setText(r11.get(r4).game_name);
        r4 = r4 + 1;
    L28:
        this.mShareContainer.setBackgroundResource(d.e(r1));
        this.mBanner.setVisibility(0);
        this.mBanner.setBackgroundResource(d.b(r1));
        this.mHead.setVisibility(0);
        this.mHead.setBorderColor(x0.b(d.a(r1)));
        return;
    L21:
        g.Q(this.mStreakRemark, r3);
    L16:
        r2 = r2 - 1;
        goto L7
    L14:
        if (r1 != r0.get(r2).win_streak_count.longValue()) goto L16;
    L17:
        r3 = "";
        goto L19
    }
}
