package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.videorecord.video.view.e;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Video_Bbs_View implements IViewGenerator {
    public X2C_Layout_Video_Bbs_View() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r14, ViewGroup r15) {
        Resources r0 = r14.getResources();
        ViewGroup r16 = (e) r15;
        r16.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View r1 = new YYFrameLayout(r14);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -1);
        r1.setId(R.id.container);
        r3.gravity = 17;
        r1.setLayoutParams(r3);
        r16.addView(r1);
        RecycleImageView r2 = new RecycleImageView(r14);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-1, -1);
        r2.setId(R.id.imageIv);
        r4.gravity = 17;
        r2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r2.setLayoutParams(r4);
        r16.addView(r2);
        View r5 = new YYImageView(r14);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-2, -2);
        r5.setId(R.id.imPause);
        r6.gravity = 17;
        r5.setVisibility(8);
        r5.setLayoutParams(r6);
        r16.addView(r5);
        View r7 = new YYFrameLayout(r14);
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 120.0f, r0.getDisplayMetrics()));
        r7.setId(R.id.videoBottomShadow);
        r8.gravity = 80;
        r7.setBackgroundResource(R.drawable.bbs_video_shadow_bottom);
        r7.setVisibility(8);
        r7.setLayoutParams(r8);
        r16.addView(r7);
        YYTextView r9 = new YYTextView(r14);
        FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams(-2, -2);
        r9.setId(R.id.tvProgress);
        r10.gravity = 80;
        r10.bottomMargin = (int) r0.getDimension(R.dimen.dist_55dp);
        r9.setTextColor(r0.getColor(R.color.white));
        r9.setTextSize(0, (int) r0.getDimension(R.dimen.size_18sp));
        r9.setVisibility(8);
        r9.setLayoutParams(r10);
        r16.addView(r9);
        YYLinearLayout r11 = new YYLinearLayout(r14);
        FrameLayout.LayoutParams r12 = new FrameLayout.LayoutParams(-1, -2);
        r11.setId(R.id.llProgress);
        r12.gravity = 80;
        r12.bottomMargin = (int) r0.getDimension(R.dimen.emotion_span_size);
        r11.setVisibility(8);
        r11.setLayoutParams(r12);
        r16.addView(r11);
        r11.setPaddingRelative((int) r0.getDimension(R.dimen.toast_styles2_text_top_image_size), 0, (int) r0.getDimension(R.dimen.toast_styles2_text_top_image_size), 0);
        YYTextView r13 = new YYTextView(r14);
        LinearLayout.LayoutParams r17 = new LinearLayout.LayoutParams(-2, -2);
        r13.setId(R.id.tvVideoStart);
        r13.setTextColor(r0.getColor(R.color.white));
        r13.setTextSize(0, (int) r0.getDimension(R.dimen.channel_chat_name_fnt));
        r13.setLayoutParams(r17);
        r11.addView(r13);
        SeekBar r18 = new SeekBar(r14, null, 0, R.style.CustomSeekbarStyle);
        LinearLayout.LayoutParams r19 = new LinearLayout.LayoutParams(-1, -2);
        r18.setId(R.id.videoProgress);
        r19.gravity = 17;
        r19.weight = 1.0f;
        r18.setProgress(0);
        r18.setLayoutParams(r19);
        r11.addView(r18);
        r18.setPaddingRelative((int) r0.getDimension(R.dimen.commom_titlebar_iconpadding), 0, (int) r0.getDimension(R.dimen.commom_titlebar_iconpadding), 0);
        YYTextView r20 = new YYTextView(r14);
        LinearLayout.LayoutParams r21 = new LinearLayout.LayoutParams(-2, -2);
        r20.setId(R.id.tvVideoEnd);
        r20.setTextColor(r0.getColor(R.color.white));
        r20.setTextSize(0, (int) r0.getDimension(R.dimen.channel_chat_name_fnt));
        r20.setLayoutParams(r21);
        r11.addView(r20);
        View r22 = new X2C_Video_View_Error_include_BBSVideoView().createView(r14, r16);
        ViewGroup.LayoutParams r23 = new FrameLayout.LayoutParams(-1, -2);
        r22.setId(R.id.video_error);
        r22.setVisibility(8);
        r22.setLayoutParams(r23);
        r16.addView(r22);
        View r24 = new X2C_Video_View_Loading_include_BBSVideoView().createView(r14, r16);
        r24.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        r16.addView(r24);
        RecycleImageView r25 = new RecycleImageView(r14);
        FrameLayout.LayoutParams r26 = new FrameLayout.LayoutParams(-2, -2);
        r25.setId(R.id.playIv);
        r26.gravity = 17;
        r25.setImageResource(R.drawable.video_small_play);
        r25.setLayoutParams(r26);
        r16.addView(r25);
        YYImageView r27 = new YYImageView(r14);
        FrameLayout.LayoutParams r110 = new FrameLayout.LayoutParams(-2, -2);
        r27.setId(R.id.imageMute);
        r110.gravity = 80;
        r27.setImageResource(R.drawable.btn_mute_off);
        r27.setVisibility(8);
        r27.setLayoutParams(r110);
        r16.addView(r27);
        r27.setPaddingRelative((int) r0.getDimension(R.dimen.dist_5dp), (int) r0.getDimension(R.dimen.dist_5dp), (int) r0.getDimension(R.dimen.dist_5dp), (int) r0.getDimension(R.dimen.dist_5dp));
        return r16;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return true;
    }
}
