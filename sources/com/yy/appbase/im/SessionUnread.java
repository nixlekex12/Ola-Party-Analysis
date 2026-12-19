package com.yy.appbase.im;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class SessionUnread extends e {

    @KvoFieldAnnotation(name = "count")
    private int count;

    @KvoFieldAnnotation(name = "redPoints")
    private boolean redPoints;

    @KvoFieldAnnotation(name = "superUnread")
    private boolean superUnread;

    public SessionUnread() {
    }

    public int getCount() {
        return this.count;
    }

    public boolean getRedPoints() {
        return this.redPoints;
    }

    public boolean getSuperUnread() {
        return this.superUnread;
    }

    public void reset() {
        setCount(0);
        setRedPoints(false);
    }

    public void setCount(int r2) {
        setValue("count", Integer.valueOf(r2));
    }

    public void setRedPoints(boolean r2) {
        setValue("redPoints", Boolean.valueOf(r2));
    }

    public void setSuperUnread(boolean r2) {
        setValue("superUnread", Boolean.valueOf(r2));
    }
}
