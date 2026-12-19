package com.squareup.picasso;

import android.app.Notification;
import android.app.NotificationManager;
import android.appwidget.AppWidgetManager;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes4.dex */
abstract class RemoteViewsAction extends Action<RemoteViewsTarget> {
    Callback callback;
    final RemoteViews remoteViews;
    private RemoteViewsTarget target;
    final int viewId;

    static class AppWidgetAction extends RemoteViewsAction {
        private final int[] appWidgetIds;

        AppWidgetAction(Picasso r12, Request r13, RemoteViews r14, int r15, int[] r16, int r17, int r18, String r19, Object r20, int r21, Callback r22) {
            super(r12, r13, r14, r15, r21, r17, r18, r20, r19, r22);
            this.appWidgetIds = r16;
        }

        @Override // com.squareup.picasso.RemoteViewsAction, com.squareup.picasso.Action
        /* bridge */ /* synthetic */ RemoteViewsTarget getTarget() {
            return super.getTarget();
        }

        @Override // com.squareup.picasso.RemoteViewsAction
        void update() {
            AppWidgetManager.getInstance(this.picasso.context).updateAppWidget(this.appWidgetIds, this.remoteViews);
        }
    }

    static class NotificationAction extends RemoteViewsAction {
        private final Notification notification;
        private final int notificationId;
        private final String notificationTag;

        NotificationAction(Picasso r13, Request r14, RemoteViews r15, int r16, int r17, Notification r18, String r19, int r20, int r21, String r22, Object r23, int r24, Callback r25) {
            super(r13, r14, r15, r16, r24, r20, r21, r23, r22, r25);
            this.notificationId = r17;
            this.notificationTag = r19;
            this.notification = r18;
        }

        @Override // com.squareup.picasso.RemoteViewsAction, com.squareup.picasso.Action
        /* bridge */ /* synthetic */ RemoteViewsTarget getTarget() {
            return super.getTarget();
        }

        @Override // com.squareup.picasso.RemoteViewsAction
        void update() {
            ((NotificationManager) Utils.getService(this.picasso.context, RemoteMessageConst.NOTIFICATION)).notify(this.notificationTag, this.notificationId, this.notification);
        }
    }

    static class RemoteViewsTarget {
        final RemoteViews remoteViews;
        final int viewId;

        RemoteViewsTarget(RemoteViews r1, int r2) {
            this.remoteViews = r1;
            this.viewId = r2;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L17:
            return false;
        L8:
            if (getClass() != r5.getClass()) goto L17;
            RemoteViewsTarget r6 = (RemoteViewsTarget) r5;
            if (this.viewId == r6.viewId) goto L13;
        L15:
            return false;
        L13:
            if (this.remoteViews.equals(r6.remoteViews) == false) goto L15;
            return true;
        }

        public int hashCode() {
            return (this.remoteViews.hashCode() * 31) + this.viewId;
        }
    }

    RemoteViewsAction(Picasso r13, Request r14, RemoteViews r15, int r16, int r17, int r18, int r19, Object r20, String r21, Callback r22) {
        super(r13, null, r14, r18, r19, r17, null, r21, r20, false);
        this.remoteViews = r15;
        this.viewId = r16;
        this.callback = r22;
    }

    @Override // com.squareup.picasso.Action
    void cancel() {
        super.cancel();
        if (this.callback == null) goto L6;
        this.callback = null;
        return;
    }

    @Override // com.squareup.picasso.Action
    void complete(Bitmap r2, Picasso.LoadedFrom r3) {
        this.remoteViews.setImageViewBitmap(this.viewId, r2);
        update();
        Callback r4 = this.callback;
        if (r4 == null) goto L6;
        r4.onSuccess();
        return;
    }

    @Override // com.squareup.picasso.Action
    public void error(Exception r2) {
        int r0 = this.errorResId;
        if (r0 == 0) goto L5;
        setImageResource(r0);
    L5:
        Callback r1 = this.callback;
        if (r1 == null) goto L9;
        r1.onError(r2);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.picasso.Action
    RemoteViewsTarget getTarget() {
        if (this.target != null) goto L6;
        this.target = new RemoteViewsTarget(this.remoteViews, this.viewId);
    L6:
        return this.target;
    }

    @Override // com.squareup.picasso.Action
    /* bridge */ /* synthetic */ RemoteViewsTarget getTarget() {
        return getTarget();
    }

    void setImageResource(int r3) {
        this.remoteViews.setImageViewResource(this.viewId, r3);
        update();
    }

    abstract void update();
}
