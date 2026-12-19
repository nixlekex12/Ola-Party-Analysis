package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class MB extends LinearLayout {
    public static int A00;

    public abstract void A04();

    public abstract void A05();

    public abstract void A06(C1P r1, boolean r2);

    public abstract boolean A07();

    public abstract View getDetailsContainer();

    public abstract int getToolbarActionMode();

    public abstract int getToolbarHeight();

    public abstract MA getToolbarListener();

    public abstract void setAdReportingVisible(boolean r1);

    public abstract void setCTAClickListener(View.OnClickListener r1);

    public abstract void setCTAClickListener(ViewOnClickListenerC3652Tl r1);

    public abstract void setFullscreen(boolean r1);

    public abstract void setPageDetails(C29551a r1, String r2, int r3, C29611g r4);

    public abstract void setPageDetailsVisible(boolean r1);

    public abstract void setProgress(float r1);

    public abstract void setProgressClickListener(View.OnClickListener r1);

    public abstract void setProgressImage(EnumC3455Lw r1);

    public abstract void setProgressImmediate(float r1);

    public abstract void setProgressSpinnerInvisible(boolean r1);

    public abstract void setToolbarActionMessage(String r1);

    public abstract void setToolbarActionMode(int r1);

    public abstract void setToolbarListener(MA r1);

    static {
        A00 = (int) (LD.A02 * 56.0f);
    }

    public MB(Context r1) {
        super(r1);
    }
}
