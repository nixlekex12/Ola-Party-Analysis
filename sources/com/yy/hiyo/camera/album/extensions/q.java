package com.yy.hiyo.camera.album.extensions;

import com.yy.hiyo.camera.base.ablum.models.Medium;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class q {
    public static final int a(@NotNull ArrayList<Medium> r6) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        boolean r0 = r6 instanceof Collection;
        boolean r1 = true;
        if (r0 == true) goto L5;
    L7:
        Iterator<T> r3 = r6.iterator();
    L9:
        if (r3.hasNext() == false) goto L6;
        if (((Medium) r3.next()).isImage() == false) goto L9;
        int r4 = 1;
    L13:
        if (r0 == true) goto L15;
    L17:
        Iterator<T> r5 = r6.iterator();
    L19:
        if (r5.hasNext() == false) goto L16;
        if (((Medium) r5.next()).isVideo() == false) goto L19;
        boolean r7 = true;
    L23:
        if (r7 == false) goto L25;
        r4 = r4 + 2;
    L25:
        if (r0 == true) goto L27;
    L29:
        Iterator<T> r8 = r6.iterator();
    L31:
        if (r8.hasNext() == false) goto L28;
        if (((Medium) r8.next()).isGIF() == false) goto L31;
        boolean r9 = true;
    L35:
        if (r9 == false) goto L37;
        r4 = r4 + 4;
    L37:
        if (r0 == true) goto L39;
    L41:
        Iterator<T> r10 = r6.iterator();
    L43:
        if (r10.hasNext() == false) goto L40;
        if (((Medium) r10.next()).isRaw() == false) goto L43;
        boolean r11 = true;
    L47:
        if (r11 == false) goto L49;
        r4 = r4 + 8;
    L49:
        if (r0 == true) goto L51;
    L53:
        Iterator<T> r12 = r6.iterator();
    L55:
        if (r12.hasNext() == false) goto L52;
        if (((Medium) r12.next()).isSVG() == false) goto L55;
    L58:
        if (r1 == true) goto L60;
        return r4;
    L60:
        return r4 + 16;
    L52:
        r1 = false;
        goto L58
    L51:
        if (r6.isEmpty() == false) goto L53;
    L40:
        r11 = false;
        goto L47
    L39:
        if (r6.isEmpty() == false) goto L41;
    L28:
        r9 = false;
        goto L35
    L27:
        if (r6.isEmpty() == false) goto L29;
    L16:
        r7 = false;
        goto L23
    L15:
        if (r6.isEmpty() == false) goto L17;
    L6:
        r4 = 0;
        goto L13
    L5:
        if (r6.isEmpty() == false) goto L7;
        goto L6
    }
}
