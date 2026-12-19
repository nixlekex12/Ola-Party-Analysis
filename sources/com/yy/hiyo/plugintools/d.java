package com.yy.hiyo.plugintools;

import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements com.yy.hiyo.plugintools.base.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private final List<Integer> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public d() {
        this.a = new ArrayList();
    }

    @Override // com.yy.hiyo.plugintools.base.a
    public boolean Ph(int r2) {
        return this.a.contains(Integer.valueOf(r2));
    }

    @Override // com.yy.hiyo.plugintools.base.a
    public void fm(int r3) {
        if (r3 > 0) goto L5;
        m.d("PlayToolsService", "onClose return, id is error: " + r3, new Object[0]);
        return;
    L5:
        this.a.remove(Integer.valueOf(r3));
    }

    @Override // com.yy.hiyo.plugintools.base.a
    public void iG(int r5) {
        if (r5 > 0) goto L7;
        m.d("PlayToolsService", "onStart return, id is error: " + r5, new Object[0]);
        return;
    L7:
        if (this.a.contains(Integer.valueOf(r5)) == false) goto L10;
        m.l("PlayToolsService", "onStart return id " + r5, new Object[0]);
        return;
    L10:
        this.a.add(Integer.valueOf(r5));
    }
}
