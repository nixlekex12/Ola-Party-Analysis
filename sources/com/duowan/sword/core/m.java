package com.duowan.sword.core;

import com.duowan.sword.plugin.Plugin;
import com.duowan.sword.plugin.s;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ServiceLoader;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class m implements l {
    public m() {
    }

    @Override // com.duowan.sword.core.l
    public Set<Plugin> a() {
        HashSet r0 = new HashSet();
        Iterator r1 = ServiceLoader.load(Plugin.class, getClass().getClassLoader()).iterator();     // Catch: Exception -> L8
    L5:
        if (r1.hasNext() == false) goto L10;
        r0.add((Plugin) r1.next());     // Catch: Exception -> L8
    L10:
        return r0;
    L8:
        e = move-exception;
        s.b("ServiceLoaderPluginSource", "getPlugins", new Object[]{e});
        goto L10
    }
}
