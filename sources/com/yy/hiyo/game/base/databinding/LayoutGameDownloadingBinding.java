package com.yy.hiyo.game.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.a;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class LayoutGameDownloadingBinding implements a {

    @NonNull
    public final YYRelativeLayout downloadAnimation;

    @NonNull
    public final YYImageView downloadFinishLight;

    @NonNull
    public final RoundImageView downloadMark;

    @NonNull
    public final YYProgressBar downloadProgressBar;

    @NonNull
    public final YYLinearLayout pauseContainer;

    @NonNull
    public final YYImageView pauseIcon;

    @NonNull
    public final YYTextView pauseText;

    @NonNull
    public final YYSvgaImageView progressBubble;

    @NonNull
    public final YYLinearLayout progressContainer;

    @NonNull
    public final YYTextView progressSizeText;

    @NonNull
    public final YYTextView progressText;

    @NonNull
    public final YYLinearLayout progressTextContainer;

    @NonNull
    private final View rootView;

    private LayoutGameDownloadingBinding(@NonNull View r1, @NonNull YYRelativeLayout r2, @NonNull YYImageView r3, @NonNull RoundImageView r4, @NonNull YYProgressBar r5, @NonNull YYLinearLayout r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull YYSvgaImageView r9, @NonNull YYLinearLayout r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYLinearLayout r13) {
        this.rootView = r1;
        this.downloadAnimation = r2;
        this.downloadFinishLight = r3;
        this.downloadMark = r4;
        this.downloadProgressBar = r5;
        this.pauseContainer = r6;
        this.pauseIcon = r7;
        this.pauseText = r8;
        this.progressBubble = r9;
        this.progressContainer = r10;
        this.progressSizeText = r11;
        this.progressText = r12;
        this.progressTextContainer = r13;
    }

    @NonNull
    public static LayoutGameDownloadingBinding bind(@NonNull View r15) {
        int r0 = R.id.download_animation;
        YYRelativeLayout r2 = (YYRelativeLayout) b.a(r15, R.id.download_animation);
        if (r2 == null) goto L29;
        r0 = R.id.download_finish_light;
        YYImageView r3 = (YYImageView) b.a(r15, R.id.download_finish_light);
        if (r3 == null) goto L29;
        r0 = R.id.download_mark;
        RoundImageView r4 = (RoundImageView) b.a(r15, R.id.download_mark);
        if (r4 == null) goto L29;
        r0 = R.id.download_progress_bar;
        YYProgressBar r5 = (YYProgressBar) b.a(r15, R.id.download_progress_bar);
        if (r5 == null) goto L29;
        r0 = R.id.pause_container;
        YYLinearLayout r6 = (YYLinearLayout) b.a(r15, R.id.pause_container);
        if (r6 == null) goto L29;
        r0 = R.id.pause_icon;
        YYImageView r7 = (YYImageView) b.a(r15, R.id.pause_icon);
        if (r7 == null) goto L29;
        r0 = R.id.pause_text;
        YYTextView r8 = (YYTextView) b.a(r15, R.id.pause_text);
        if (r8 == null) goto L29;
        r0 = R.id.progress_bubble;
        YYSvgaImageView r9 = (YYSvgaImageView) b.a(r15, R.id.progress_bubble);
        if (r9 == null) goto L29;
        r0 = R.id.progress_container;
        YYLinearLayout r10 = (YYLinearLayout) b.a(r15, R.id.progress_container);
        if (r10 == null) goto L29;
        r0 = R.id.progress_size_text;
        YYTextView r11 = (YYTextView) b.a(r15, R.id.progress_size_text);
        if (r11 == null) goto L29;
        r0 = R.id.progress_text;
        YYTextView r12 = (YYTextView) b.a(r15, R.id.progress_text);
        if (r12 == null) goto L29;
        r0 = R.id.progress_text_container;
        YYLinearLayout r13 = (YYLinearLayout) b.a(r15, R.id.progress_text_container);
        if (r13 == null) goto L29;
        return new LayoutGameDownloadingBinding(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static LayoutGameDownloadingBinding inflate(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_game_downloading, r2);
        return bind(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
