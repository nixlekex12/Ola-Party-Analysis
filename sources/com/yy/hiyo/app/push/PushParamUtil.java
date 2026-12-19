package com.yy.hiyo.app.push;

import com.yy.pushsvc.grouping.GroupingEntity;
import com.yy.pushsvc.undisturb.UndisturbEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PushParamUtil {

    @NotNull
    public static final PushParamUtil a = null;

    @NotNull
    private static final kotlin.j b = null;

    static {
        a = new PushParamUtil();
        b = kotlin.k.b(PushParamUtil$pushGroupingEntity$2.INSTANCE);
    }

    private PushParamUtil() {
    }

    @JvmStatic
    @NotNull
    public static final UndisturbEntity b() {
        boolean r0 = com.yy.appbase.push.l.h();
        Map<Integer, Boolean> r1 = com.yy.appbase.push.l.i();
        LinkedHashMap r2 = new LinkedHashMap(j0.d(r1.size()));
        Iterator<T> r3 = r1.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L7;
        Map.Entry r4 = (Map.Entry) r3.next();
        r2.put(r4.getKey(), Boolean.valueOf(!((Boolean) r4.getValue()).booleanValue()));
        goto L4
    L7:
        return new UndisturbEntity(r0, r2);
    }

    @NotNull
    public final ArrayList<GroupingEntity> a() {
        return (ArrayList) b.getValue();
    }
}
