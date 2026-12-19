package com.yy.hiyo.game.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.a;
import com.live.party.R;
import com.yy.hiyo.game.base.widget.GameDownloadingView;

/* JADX INFO: loaded from: classes8.dex */
public final class GameDownloadViewStubBinding implements a {

    @NonNull
    private final GameDownloadingView rootView;

    private GameDownloadViewStubBinding(@NonNull GameDownloadingView r1) {
        this.rootView = r1;
    }

    @NonNull
    public static GameDownloadViewStubBinding bind(@NonNull View r1) {
        if (r1 == null) goto L6;
        return new GameDownloadViewStubBinding((GameDownloadingView) r1);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static GameDownloadViewStubBinding inflate(@NonNull LayoutInflater r2) {
        return inflate(r2, null, false);
    }

    @NonNull
    public static GameDownloadViewStubBinding inflate(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.game_download_view_stub, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return bind(r5);
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return getRoot();
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public GameDownloadingView getRoot() {
        return this.rootView;
    }
}
