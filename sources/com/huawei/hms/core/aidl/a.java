package com.huawei.hms.core.aidl;

import android.os.Bundle;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends MessageCodec {
    public a() {
    }

    @Override // com.huawei.hms.core.aidl.MessageCodec
    protected List<Object> readList(Type r8, Bundle r9) throws InstantiationException, IllegalAccessException {
        int r0 = r9.getInt("_list_size_");
        ArrayList r1 = new ArrayList(r0);
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L23;
        Object r4 = r9.get("_list_item_" + r3);
        if (r4.getClass().isPrimitive() == false) goto L7;
    L21:
        r1.add(r4);
    L22:
        r3 = r3 + 1;
        goto L3
    L7:
        if ((r4 instanceof String) == true) goto L21;
        if ((r4 instanceof Serializable) == true) goto L21;
        if ((r4 instanceof Bundle) == false) goto L22;
        Bundle r5 = (Bundle) r4;
        int r6 = r5.getInt("_val_type_", -1);
        if (r6 == 1) goto L20;
        if (r6 != 0) goto L18;
        r4 = decode(r5, (IMessageEntity) ((Class) ((ParameterizedType) r8).getActualTypeArguments()[0]).newInstance());
        goto L21
    L18:
        throw new InstantiationException("Unknown type can not be supported");
    L20:
        throw new InstantiationException("Nested List can not be supported");
    L23:
        return r1;
    }

    @Override // com.huawei.hms.core.aidl.MessageCodec
    protected void writeList(String r5, List r6, Bundle r7) {
        Bundle r0 = new Bundle();
        r0.putInt("_val_type_", 1);
        r0.putInt("_list_size_", r6.size());
        int r1 = 0;
    L4:
        if (r1 >= r6.size()) goto L6;
        writeValue("_list_item_" + r1, r6.get(r1), r0);
        r1 = r1 + 1;
        goto L4
    L6:
        r7.putBundle(r5, r0);
    }
}
