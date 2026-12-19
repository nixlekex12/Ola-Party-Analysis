package kmm.com.hummer.im._internals.shared;

import android.content.Context;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
class g {
    private static String[] a;

    public interface a {
        boolean a(String r1);
    }

    static {
        a = new String[]{"kmm.com.hummer.im._internals.SPCoreModuleLoader", "com.hummer.im._internals.SPChatStoreModuleLoader", "com.hummer.im.chatroom._internals.SPChatRoomModuleLoader", "com.hummer.im.db._internals.SPDBModuleLoader", "com.hummer.im.channel._internals.SPChannelModuleLoader", "com.hummer.im.signal._internals.SPSignalModuleLoader"};
    }

    static Set<Class<?>> a(Context r4, String r5, String r6, Class<?> r7, a r8) {
        HashSet r9 = new HashSet();
        String[] r10 = a;
        int r0 = r10.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L16;
        String r2 = r10[r1];
        if (r2.startsWith(r6) == false) goto L15;
        if (r8.a(r2) == false) goto L15;
        Class<?> r3 = Class.forName(r2);     // Catch: Exception -> L14
        if (r3.isInterface() == true) goto L15;
        if (r7.isAssignableFrom(r3) == false) goto L15;
        r9.add(r3);     // Catch: Exception -> L14
    L14:
        kmm.com.hummer.im._internals.bridge.h.b("ReflectionExt", kmm.com.hummer.im._internals.log.trace.a.d("loadClasses").e("error"));
    L15:
        r1 = r1 + 1;
        goto L3
    L16:
        return r9;
    }
}
