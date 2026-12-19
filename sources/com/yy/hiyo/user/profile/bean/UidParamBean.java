package com.yy.hiyo.user.profile.bean;

import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class UidParamBean {
    public List<Long> uids;

    public UidParamBean() {
        this.uids = new ArrayList();
    }

    public UidParamBean(int r2) {
        this.uids = new ArrayList(r2);
    }
}
