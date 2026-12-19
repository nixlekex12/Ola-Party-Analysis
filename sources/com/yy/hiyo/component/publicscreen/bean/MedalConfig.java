package com.yy.hiyo.component.publicscreen.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class MedalConfig extends e {
    private boolean isFamily;

    @KvoFieldAnnotation(name = "showActivity")
    private boolean showActivity;

    @KvoFieldAnnotation(name = "showGrade")
    private boolean showGrade;

    public MedalConfig() {
        this.showGrade = true;
        this.showActivity = true;
    }

    public boolean getShowActivity() {
        return this.showActivity;
    }

    public boolean getShowGrade() {
        return this.showGrade;
    }

    public boolean isFamily() {
        return this.isFamily;
    }

    public void setFamily(boolean r1) {
        this.isFamily = r1;
    }

    public void setShowActivity(boolean r2) {
        setValue("showActivity", Boolean.valueOf(r2));
    }

    public void setShowGrade(boolean r2) {
        setValue("showGrade", Boolean.valueOf(r2));
    }
}
