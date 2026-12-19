package com.yy.appbase.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.handmark.pulltorefresh.library.internal.BallRotationProgressBar;
import com.live.party.R;
import com.scwang.smartrefresh.layout.api.f;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.b;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes5.dex */
public class BallRecyclerHeader extends b implements f {
    private BallRotationProgressBar c;
    private int d;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RefreshState.values().length];
            a = r0;
            r0[RefreshState.ReleaseToRefresh.ordinal()] = 1;     // Catch: NoSuchFieldError -> L5
            return;
        }
    }

    public BallRecyclerHeader(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    public BallRecyclerHeader(@NonNull View r4) {
        super(r4);
        int r0 = w0.d(70.0f);
        this.d = r0;
        if ((r4 instanceof LinearLayout) == false) goto L6;
        LinearLayout r1 = (LinearLayout) r4;
        r1.setMinimumHeight(r0);
        this.c = new BallRotationProgressBar(r4.getContext());
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-1, w0.d(40.0f));
        r5.gravity = 80;
        this.c.setId(R.id.smart_refresh_header_ball_view);
        r1.addView(this.c, r5);
        this.c.setIsVibrator(true);
        return;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void g(@NonNull i r1, int r2, int r3) {
        BallRotationProgressBar r4 = this.c;
        if (r4 == null) goto L6;
        r4.i();
        return;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    @NonNull
    public SpinnerStyle getSpinnerStyle() {
        return SpinnerStyle.Scale;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public int h(@NonNull i r1, boolean r2) {
        BallRotationProgressBar r3 = this.c;
        if (r3 == null) goto L7;
        r3.k();
        return 0;
    L7:
        return 0;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.listener.f
    public void i(@NonNull i r1, @NonNull RefreshState r2, @NonNull RefreshState r3) {
        super.i(r1, r2, r3);
        if (a.a[r3.ordinal()] != 1) goto L10;
        BallRotationProgressBar r4 = this.c;
        if (r4 == null) goto L9;
        r4.j();
        return;
    L9:
        return;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void j(@NonNull i r1, int r2, int r3) {
        super.j(r1, r2, r3);
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void k(boolean r1, float r2, int r3, int r4, int r5) {
        super.k(r1, r2, r3, r4, r5);
    }

    public void setIsVibrator(boolean r2) {
        BallRotationProgressBar r0 = this.c;
        if (r0 == null) goto L6;
        r0.setIsVibrator(r2);
        return;
    }
}
