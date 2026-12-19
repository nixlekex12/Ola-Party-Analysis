package com.bytedance.sdk.component.NB;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.ats.ATSApi;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.huawei.hms.api.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
@ATSApi
public interface Wyp {
    @ATSMethod(18)
    Wyp Jd(int r1);

    @ATSMethod(ConnectionResult.SERVICE_MISSING_PERMISSION)
    Wyp NB(int r1);

    @ATSMethod(11)
    Wyp icD(int r1);

    @ATSMethod(7)
    Wyp icD(String r1);

    @ATSMethod(3)
    Mxy pvs(ImageView r1);

    @ATSMethod(2)
    Mxy pvs(mnm r1);

    @ATSMethod(1)
    Mxy pvs(mnm r1, int r2);

    @ATSMethod(10)
    Wyp pvs(int r1);

    @ATSMethod(9)
    Wyp pvs(Bitmap.Config r1);

    @ATSMethod(8)
    Wyp pvs(ImageView.ScaleType r1);

    @ATSMethod(17)
    Wyp pvs(so r1);

    @ATSMethod(13)
    Wyp pvs(uc r1);

    @ATSMethod(5)
    Wyp pvs(String r1);

    @ATSMethod(15)
    Wyp pvs(boolean r1);

    @ATSMethod(12)
    Wyp vG(int r1);
}
