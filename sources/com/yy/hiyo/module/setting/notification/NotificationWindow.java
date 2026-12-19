package com.yy.hiyo.module.setting.notification;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;

/* JADX INFO: loaded from: classes8.dex */
public class NotificationWindow extends DefaultWindow {
    private NotificationSwitchPage a;

    public NotificationWindow(Context r2, a r3) {
        super(r2, r3, "Notification");
        this.a = new NotificationSwitchPage(r2, r3, this);
        getBarLayer().addView(this.a);
    }

    public NotificationSwitchPage getPager() {
        return this.a;
    }
}
