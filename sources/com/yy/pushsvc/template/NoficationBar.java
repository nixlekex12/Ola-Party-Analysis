package com.yy.pushsvc.template;

import android.R;
import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RemoteViews;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.yy.pushsvc.util.PushLog;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class NoficationBar {
    private static String DUMMY_TITLE = "DUMMY_TITLE";
    private int titleColor;

    interface Filter {
        void filter(View r1);
    }

    static {
    }

    public NoficationBar() {
    }

    static /* synthetic */ String access$000() {
        return DUMMY_TITLE;
    }

    static /* synthetic */ int access$102(NoficationBar r0, int r1) {
        r0.titleColor = r1;
        return r1;
    }

    private int getNotificationColorCompat(Context r7) {
        Notification r0 = new NotificationCompat.d(r7).b();
        if (r0 == null) goto L19;
        RemoteViews r1 = r0.contentView;
        if (r1 == null) goto L24;
        int r2 = r1.getLayoutId();
        ViewGroup r8 = (ViewGroup) LayoutInflater.from(r7).inflate(r2, null);
        TextView r3 = (TextView) r8.findViewById(R.id.title);
        if (r3 != null) goto L18;
        final ArrayList r4 = new ArrayList();
        iteratorView(r8, new AnonymousClass2(this, r4));
        float r9 = -2.1474836E9f;
        int r5 = r4.size();
        int r6 = 0;
        int r10 = 0;
    L10:
        if (r6 >= r5) goto L15;
        float r11 = ((TextView) r4.get(r6)).getTextSize();
        if (r11 <= r9) goto L14;
        r10 = r6;
        r9 = r11;
    L14:
        r6 = r6 + 1;
        goto L10
    L15:
        ((TextView) r4.get(r10)).setText(DUMMY_TITLE);
        return ((TextView) r4.get(r10)).getCurrentTextColor();
    L18:
        return r3.getCurrentTextColor();
    L24:
        return -16777216;
    L19:
        return -16777216;
    }

    private int getNotificationColorInternal(Context r6) {
        Notification.Builder r0 = new Notification.Builder(r6);
        r0.setContentTitle(DUMMY_TITLE);
        r0.setContentText(DUMMY_TITLE);
        if (Build.VERSION.SDK_INT < 24) goto L5;
        RemoteViews r1 = a.a(r0);
    L6:
        if (r1 != null) goto L9;
        return -16777216;
    L9:
        TextView r2 = null;
        ViewGroup r7 = (ViewGroup) r1.apply(r6, new FrameLayout(r6));     // Catch: Throwable -> L16
        r2 = (TextView) r7.findViewById(R.id.title);     // Catch: Throwable -> L14
    L19:
        if (r2 != null) goto L23;
        iteratorView(r7, new AnonymousClass1(this));
        return this.titleColor;
    L23:
        return r2.getCurrentTextColor();
    L14:
        th = th;
    L18:
        PushLog.inst().log("NoficationBar.getNotificationColorInternal() exception:" + Log.getStackTraceString(th));
    L16:
        th = th;
        r7 = null;
        goto L18
    L5:
        r1 = r0.build().contentView;
        goto L6
    }

    private int getNotificationTitleColor(Context r2) {
        if ((r2 instanceof Activity) == false) goto L6;
        return getNotificationColorCompat(r2);
    L6:
        return getNotificationColorInternal(r2);
    }

    private boolean isColorSimilar(int r4, int r5) {
        int r6 = r4 | (-16777216);
        int r7 = r5 | (-16777216);
        int r0 = Color.red(r6) - Color.red(r7);
        int r1 = Color.green(r6) - Color.green(r7);
        int r8 = Color.blue(r6) - Color.blue(r7);
        if (Math.sqrt(((r0 * r0) + (r1 * r1)) + (r8 * r8)) >= 180.0d) goto L5;
        return true;
    L5:
        return false;
    }

    private void iteratorView(View r4, Filter r5) {
        if (r4 == null) goto L10;
        if (r5 == null) goto L13;
        r5.filter(r4);
        if ((r4 instanceof ViewGroup) == false) goto L12;
        ViewGroup r6 = (ViewGroup) r4;
        int r0 = 0;
        int r1 = r6.getChildCount();
    L8:
        if (r0 >= r1) goto L14;
        iteratorView(r6.getChildAt(r0), r5);
        r0 = r0 + 1;
        goto L8
    L14:
        return;
    L12:
        return;
    L13:
        return;
    }

    public boolean isDarkNotificationBar(Context r4) {
        return !isColorSimilar(-16777216, getNotificationTitleColor(r4));
    L5:
        th = move-exception;
        PushLog.inst().log("NoficationBar.templateNotificationIntercept() exception:" + Log.getStackTraceString(th));
        return false;
    }
}
