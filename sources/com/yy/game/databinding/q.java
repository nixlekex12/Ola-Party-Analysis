package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.game.gamemodule.cloudgame.widget.FunctionContainer;

/* JADX INFO: loaded from: classes5.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final FunctionContainer b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYTextView d;

    private q(@NonNull YYConstraintLayout r1, @NonNull FunctionContainer r2, @NonNull RecycleImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static q a(@NonNull View r4) {
        int r0 = R.id.fcFunctionContainer;
        FunctionContainer r1 = (FunctionContainer) androidx.viewbinding.b.a(r4, R.id.fcFunctionContainer);
        if (r1 == null) goto L11;
        r0 = R.id.imgReconnect;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.imgReconnect);
        if (r2 == null) goto L11;
        r0 = R.id.tvReconnect;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tvReconnect);
        if (r3 == null) goto L11;
        return new q((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_cloud_game_funcation, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
