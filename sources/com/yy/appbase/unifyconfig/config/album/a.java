package com.yy.appbase.unifyconfig.config.album;

import android.os.Build;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.yylite.commonbase.hiido.l;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final C0782a c = null;

    @Nullable
    private b a;

    @NotNull
    private String b;

    /* JADX INFO: renamed from: com.yy.appbase.unifyconfig.config.album.a$a, reason: collision with other inner class name */
    public static final class C0782a {
        private C0782a() {
        }

        public /* synthetic */ C0782a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C0782a(null);
    }

    public a() {
        this.b = "";
    }

    private final void a(String r5) {
        this.a = (b) com.yy.base.utils.json.a.j(r5, b.class);     // Catch: Exception -> L9
        Object[] r3 = new Object[1];     // Catch: Exception -> L9
        if (r5 == null) goto L6;
        Integer r6 = Integer.valueOf(r5.length());     // Catch: Exception -> L9
    L7:
        r3[0] = r6;     // Catch: Exception -> L9
        m.l("AlbumConfig", "innerParseConfig:%d", r3);     // Catch: Exception -> L9
        return;
    L6:
        r6 = null;
    L9:
        e = move-exception;
        m.d("AlbumConfig", "parseConfig error, " + e, new Object[0]);
    }

    private final boolean b(c r5) {
        String r0 = Build.MANUFACTURER + '_' + Build.MODEL;
        if (CommonExtensionsKt.k(r5.a()) == false) goto L8;
        if (h.z(r5.a(), r0, true) == true) goto L8;
        return false;
    L8:
        if (r5.c() <= 0) goto L13;
        if (r5.c() == Build.VERSION.SDK_INT) goto L13;
        return false;
    L13:
        if (r5.b() <= 0) goto L18;
        if (r5.b() == g.e) goto L18;
        return false;
    L18:
        if (CommonExtensionsKt.k(r5.a()) == false) goto L20;
        return true;
    L20:
        if (r5.b() <= 0) goto L22;
        return true;
    L22:
        if (r5.c() > 0) goto L28;
        return false;
    L28:
        return true;
    }

    public final boolean c() {
        if (CommonExtensionsKt.k(this.b) == true) goto L5;
        b r0 = this.a;
        Object r3 = null;
        if (r0 == null) goto L26;
        List<String> r1 = r0.b();
        if (r1 == null) goto L26;
        Iterator<T> r2 = r1.iterator();
    L12:
        if (r2.hasNext() == false) goto L21;
        Object r6 = r2.next();
        String r7 = (String) r6;
        if (CommonExtensionsKt.k(r7) == true) goto L16;
    L18:
        boolean r8 = false;
    L19:
        if (r8 == false) goto L12;
    L23:
        if (((String) r6) == null) goto L26;
        this.b = "0";
        return false;
    L16:
        if (h.z(r7, l.a(), true) == false) goto L18;
        r8 = true;
        goto L19
    L21:
        r6 = null;
    L26:
        b r4 = this.a;
        if (r4 == null) goto L40;
        List<c> r5 = r4.a();
        if (r5 == null) goto L40;
        Iterator<T> r9 = r5.iterator();
    L32:
        if (r9.hasNext() == false) goto L36;
        Object r10 = r9.next();
        if (b((c) r10) == false) goto L32;
        r3 = r10;
    L36:
        c r11 = (c) r3;
        if (r11 == null) goto L40;
        this.b = "0";
        m.l("AlbumConfig", "isUserHagoAlbum false " + r11 + " deviceType " + (Build.MANUFACTURER + '_' + Build.MODEL) + " hdid " + l.a() + " sPhoneType " + g.e, new Object[0]);
        return false;
    L40:
        this.b = "1";
        return true;
    L5:
        return Intrinsics.c(this.b, "1");
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.HAGO_ALBUM_BLACK_LIST;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        m.l("AlbumConfig", "parseConfig configs null", new Object[0]);
        return;
    L12:
        a(r3);
        return;
    L5:
        if (h.C(r3) == true) goto L8;
        r1 = false;
        goto L9
    }
}
