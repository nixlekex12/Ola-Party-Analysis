package com.yy.pushsvc.template;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;

/* JADX INFO: loaded from: classes10.dex */
public class ViewEntity {
    public boolean isRemoteViews;
    public RemoteViews mRemoteView;
    public View mView;

    public ViewEntity(RemoteViews r1, View r2, boolean r3) {
        this.mRemoteView = r1;
        this.mView = r2;
        this.isRemoteViews = r3;
    }

    public void addView(int r2, ViewEntity r3) {
        if (this.isRemoteViews == false) goto L5;
        this.mRemoteView.addView(r2, r3.mRemoteView);
        return;
    L5:
        ((ViewGroup) this.mView.findViewById(r2)).addView(r3.mView);
    }
}
