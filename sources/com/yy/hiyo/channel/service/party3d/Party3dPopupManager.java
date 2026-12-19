package com.yy.hiyo.channel.service.party3d;

import android.util.SparseArray;
import com.yy.appbase.popmanager.PopupManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Party3dPopupManager extends PopupManager {

    @NotNull
    public static final a h = null;
    private static final int i = 0;
    private static final int j = 0;
    private static final int k = 0;
    private static final int l = 0;
    private static final int m = 0;
    private static final int n = 0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return Party3dPopupManager.n();
        }

        public final int b() {
            return Party3dPopupManager.o();
        }
    }

    static {
        h = new a(null);
        i = 1;
        j = 2;
        k = 3;
        l = 4;
        m = 5;
        n = 6;
    }

    public Party3dPopupManager() {
        SparseArray<Boolean> r0 = f();
        int r1 = i;
        Boolean r2 = Boolean.FALSE;
        r0.put(r1, r2);
        f().put(j, r2);
        f().put(k, r2);
        f().put(l, r2);
        f().put(m, r2);
    }

    public static final /* synthetic */ int n() {
        return n;
    }

    public static final /* synthetic */ int o() {
        return i;
    }

    @Override // com.yy.appbase.popmanager.PopupManager
    @NotNull
    public com.yy.appbase.popmanager.d g() {
        return new com.yy.appbase.popmanager.d(Party3dPopupManager$getPopupManagerHelper$1.INSTANCE);
    }
}
