package com.tp.adx.sdk.ui.views;

import com.tp.adx.sdk.common.InnerTaskManager;

/* JADX INFO: loaded from: classes4.dex */
public class g implements Runnable {
    public final /* synthetic */ InnerSecondEndCardView a;

    public class a implements Runnable {
        public final /* synthetic */ g a;

        public a(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a.b.setVisibility(0);
        }
    }

    public g(InnerSecondEndCardView r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        InnerTaskManager.getInstance().runOnMainThread(new a(this));
    }
}
