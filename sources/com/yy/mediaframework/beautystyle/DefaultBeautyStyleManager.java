package com.yy.mediaframework.beautystyle;

import com.yy.mediaframework.utils.YMFLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultBeautyStyleManager implements IBeautyStyleManager {
    protected IBeautyStyle mCurrentStyle;
    protected Map<Class<? extends IBeautyStyle>, IBeautyStyle> mMap;

    public DefaultBeautyStyleManager() {
        this.mMap = new HashMap();
    }

    @Override // com.yy.mediaframework.beautystyle.IBeautyStyleManager
    public IBeautyStyle changeStyle(Class<? extends IBeautyStyle> r3) {
        IBeautyStyle r0 = this.mMap.get(r3);
        if (r0 != null) goto L6;
        YMFLog.error(this, "[Beauty  ]", "Can not find beauty styleClass:" + r3);
        return null;
    L6:
        this.mCurrentStyle = r0;
        return r0;
    }

    @Override // com.yy.mediaframework.beautystyle.IBeautyStyleManager
    public IBeautyStyle getCurrentStyle() {
        return this.mCurrentStyle;
    }

    @Override // com.yy.mediaframework.beautystyle.IBeautyStyleManager
    public void registerStyle(IBeautyStyle r3) {
        if (this.mCurrentStyle != null) goto L5;
        this.mCurrentStyle = r3;
    L5:
        this.mMap.put((Class<? extends IBeautyStyle>) r3.getClass(), r3);
    }
}
