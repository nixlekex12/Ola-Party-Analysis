package com.yy.hiyo.camera.album.extensions;

import android.content.Context;
import com.yy.hiyo.camera.base.ablum.models.Medium;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class ContextKt$getCachedMedia$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<ArrayList<com.yy.hiyo.camera.base.ablum.models.b>, Unit> $callback;
    final /* synthetic */ boolean $getImagesOnly;
    final /* synthetic */ boolean $getVideosOnly;
    final /* synthetic */ com.yy.hiyo.camera.base.ablum.interfaces.c $mediumDao;
    final /* synthetic */ String $path;
    final /* synthetic */ Context $this_getCachedMedia;

    /* JADX WARN: Multi-variable type inference failed */
    ContextKt$getCachedMedia$1(Context r1, String r2, com.yy.hiyo.camera.base.ablum.interfaces.c r3, boolean r4, boolean r5, Function1<? super ArrayList<com.yy.hiyo.camera.base.ablum.models.b>, Unit> r6) {
        this.$this_getCachedMedia = r1;
        this.$path = r2;
        this.$mediumDao = r3;
        this.$getVideosOnly = r4;
        this.$getImagesOnly = r5;
        this.$callback = r6;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        com.yy.hiyo.camera.album.helpers.h r0 = new com.yy.hiyo.camera.album.helpers.h(this.$this_getCachedMedia);
        if (this.$path.length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        ArrayList<String> r2 = r0.i();
    L9:
        ArrayList r4 = new ArrayList();
        if (Intrinsics.c(this.$path, "favorites") == false) goto L13;
        r4.addAll(this.$mediumDao.c());
    L13:
        if (Intrinsics.c(this.$path, "recycle_bin") == false) goto L15;
        r4.addAll(ContextKt.Q(this.$this_getCachedMedia, this.$mediumDao));
    L15:
        boolean r5 = ContextKt.m(this.$this_getCachedMedia).l0();
        String r6 = this.$path;
        Context r7 = this.$this_getCachedMedia;
        ArrayList r8 = new ArrayList();
        Iterator<T> r3 = r2.iterator();
    L17:
        if (r3.hasNext() == false) goto L30;
        Object r9 = r3.next();
        String r10 = (String) r9;
        if (r6.length() <= 0) goto L21;
        boolean r11 = true;
    L22:
        if (r11 == false) goto L24;
    L27:
        boolean r12 = true;
    L28:
        if (r12 == false) goto L17;
        r8.add(r9);
        goto L17
    L24:
        if (ContextKt.m(r7).z(r10) == false) goto L27;
        r12 = false;
        goto L28
    L21:
        r11 = false;
        goto L22
    L30:
        com.yy.hiyo.camera.base.ablum.interfaces.c r13 = this.$mediumDao;
        Iterator r14 = r8.iterator();
    L32:
        if (r14.hasNext() == false) goto L38;
        r4.addAll(r13.f((String) r14.next()));     // Catch: Exception -> L36
        goto L32
    L38:
        if (r5 == true) goto L46;
        ArrayList r15 = new ArrayList();
        Iterator r16 = r4.iterator();
    L41:
        if (r16.hasNext() == false) goto L45;
        Object r17 = r16.next();
        if ((!kotlin.text.h.U(((Medium) r17).getPath(), "/.", false, 2, null)) == false) goto L41;
        r15.add(r17);
        goto L41
    L45:
        r4 = r15;
    L46:
        int r18 = ContextKt.m(this.$this_getCachedMedia).b0();
        if (this.$getVideosOnly == false) goto L58;
        ArrayList r19 = new ArrayList();
        Iterator r20 = r4.iterator();
    L50:
        if (r20.hasNext() == false) goto L97;
        Object r21 = r20.next();
        if (((Medium) r21).getType() != 2) goto L54;
        boolean r22 = true;
    L55:
        if (r22 == false) goto L50;
        r19.add(r21);
        goto L50
    L54:
        r22 = false;
    L97:
        if (this.$path.length() != 0) goto L99;
        boolean r23 = true;
    L100:
        if (r23 == false) goto L102;
        String r24 = "show_all";
    L103:
        r0.q(r19, ContextKt.m(this.$this_getCachedMedia).a0(r24));
        ArrayList<com.yy.hiyo.camera.base.ablum.models.b> r25 = r0.o(r19, r24);
        Function1<ArrayList<com.yy.hiyo.camera.base.ablum.models.b>, Unit> r26 = this.$callback;
        Object r27 = r25.clone();
        Intrinsics.f(r27, "null cannot be cast to non-null type java.util.ArrayList<com.yy.hiyo.camera.base.ablum.models.ThumbnailItem>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yy.hiyo.camera.base.ablum.models.ThumbnailItem> }");
        r26.invoke((ArrayList) r27);
        ArrayList r28 = new ArrayList();
        ArrayList r29 = new ArrayList();
        Iterator r30 = r19.iterator();
    L105:
        if (r30.hasNext() == false) goto L109;
        Object r31 = r30.next();
        if ((!new File(((Medium) r31).getPath()).exists()) == false) goto L105;
        r29.add(r31);
        goto L105
    L109:
        Context r32 = this.$this_getCachedMedia;
        com.yy.hiyo.camera.base.ablum.interfaces.c r33 = this.$mediumDao;
        Iterator r34 = r29.iterator();
    L111:
        if (r34.hasNext() == false) goto L123;
        Medium r35 = (Medium) r34.next();
        if (kotlin.text.h.P(r35.getPath(), ContextKt.L(r32), false, 2, null) == true) goto L114;
        r28.add(r35);
        goto L111
    L114:
        ContextKt.e(r32, r33, r35.getPath());
        goto L111
    L123:
        if ((!r28.isEmpty()) == false) goto L164;
        com.yy.hiyo.camera.base.ablum.interfaces.c r36 = this.$mediumDao;     // Catch: Exception -> L120
        Medium[] r37 = (Medium[]) r28.toArray(new Medium[0]);     // Catch: Exception -> L120
        r36.g((Medium[]) Arrays.copyOf(r37, r37.length));     // Catch: Exception -> L120
        return;
    L164:
        return;
    L165:
        return;
    L102:
        r24 = this.$path;
        goto L103
    L99:
        r23 = false;
        goto L100
    L58:
        if (this.$getImagesOnly == false) goto L68;
        r19 = new ArrayList();
        Iterator r38 = r4.iterator();
    L61:
        if (r38.hasNext() == false) goto L97;
        Object r39 = r38.next();
        if (((Medium) r39).getType() != 1) goto L65;
        boolean r40 = true;
    L66:
        if (r40 == false) goto L61;
        r19.add(r39);
        goto L61
    L65:
        r40 = false;
        goto L66
    L68:
        ArrayList r41 = new ArrayList();
        Iterator r42 = r4.iterator();
    L70:
        if (r42.hasNext() == false) goto L95;
        Object r43 = r42.next();
        Medium r44 = (Medium) r43;
        if ((r18 & 1) == 0) goto L76;
        if (r44.getType() != 1) goto L76;
    L91:
        boolean r45 = true;
    L93:
        if (r45 == false) goto L70;
        r41.add(r43);
    L76:
        if ((r18 & 2) == 0) goto L80;
        if (r44.getType() == 2) goto L91;
    L80:
        if ((r18 & 4) == 0) goto L84;
        if (r44.getType() == 4) goto L91;
    L84:
        if ((r18 & 8) == 0) goto L88;
        if (r44.getType() == 8) goto L91;
    L88:
        if ((r18 & 16) != 0) goto L90;
    L92:
        r45 = false;
        goto L93
    L90:
        if (r44.getType() != 16) goto L92;
    L95:
        r19 = r41;
        goto L97
    L8:
        r2 = kotlin.collections.r.g(new String[]{this.$path});
        goto L9
    L5:
        r1 = false;
        goto L6
    }
}
