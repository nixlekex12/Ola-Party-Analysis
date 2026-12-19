package com.yy.hiyo.game.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.a;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class PokerGameDownloadViewBinding implements a {

    @NonNull
    public final YYProgressBar downloadProgressBar;

    @NonNull
    public final YYTextView downloadProgressTv;

    @NonNull
    private final View rootView;

    private PokerGameDownloadViewBinding(@NonNull View r1, @NonNull YYProgressBar r2, @NonNull YYTextView r3) {
        this.rootView = r1;
        this.downloadProgressBar = r2;
        this.downloadProgressTv = r3;
    }

    @NonNull
    public static PokerGameDownloadViewBinding bind(@NonNull View r3) {
        int r0 = R.id.download_progress_bar;
        YYProgressBar r1 = (YYProgressBar) b.a(r3, R.id.download_progress_bar);
        if (r1 == null) goto L9;
        r0 = R.id.download_progress_tv;
        YYTextView r2 = (YYTextView) b.a(r3, R.id.download_progress_tv);
        if (r2 == null) goto L9;
        return new PokerGameDownloadViewBinding(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static PokerGameDownloadViewBinding inflate(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.poker_game_download_view, r2);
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
