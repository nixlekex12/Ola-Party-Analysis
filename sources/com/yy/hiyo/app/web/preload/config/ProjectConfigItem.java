package com.yy.hiyo.app.web.preload.config;

import androidx.annotation.NonNull;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class ProjectConfigItem implements Comparable<ProjectConfigItem> {
    public int length;
    public String name;
    public ArrayList<String> preRenderLanguages;
    public int priority;
    public int renderMode;
    public int type;
    public long version;
    public String webUrl;
    public String zipMd5;
    public String zipUrl;

    public ProjectConfigItem() {
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NonNull ProjectConfigItem r2) {
        if (r2 != null) goto L6;
        return 1;
    L6:
        return -(this.priority - r2.priority);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull ProjectConfigItem r1) {
        return compareTo2(r1);
    }

    public String getPreRenderLanguage(String r5) {
        if (p1.E(r5) == false) goto L5;
    L13:
        return null;
    L5:
        if (this.preRenderLanguages.size() <= 0) goto L13;
        Iterator<String> r0 = this.preRenderLanguages.iterator();
    L9:
        if (r0.hasNext() == false) goto L13;
        String r2 = r0.next();
        if (p1.n(r5, r2) == false) goto L9;
        return r2;
    }
}
