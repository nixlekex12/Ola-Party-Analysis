package com.yy.hiidostatis.defs.obj;

import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.hiidostatis.inner.util.n;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class PropertyPair implements Serializable {
    private static final long serialVersionUID = 807395322993363767L;
    private String key;
    private int type;
    private String value;

    public PropertyPair(String r1, double r2) {
        this.key = r1;
        this.value = String.valueOf(r2);
        this.type = 0;
    }

    public PropertyPair(String r1, String r2) {
        this.key = r1;
        this.value = r2;
        this.type = 1;
    }

    public String getConnectedPair() {
        return n.o(this.key, ContainerUtils.KEY_VALUE_DELIMITER) + ContainerUtils.KEY_VALUE_DELIMITER + n.o(this.value, ContainerUtils.KEY_VALUE_DELIMITER) + ContainerUtils.KEY_VALUE_DELIMITER + this.type;
    }

    public String toString() {
        return this.key + ContainerUtils.KEY_VALUE_DELIMITER + this.value + ContainerUtils.KEY_VALUE_DELIMITER + this.type;
    }
}
