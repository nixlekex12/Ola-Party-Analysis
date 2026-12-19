package com.yy.hiyo.camera.album.extensions;

import android.content.Context;
import com.live.party.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class ContextKt$getCachedDirectories$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<ArrayList<com.yy.hiyo.camera.base.ablum.models.a>, Unit> $callback;
    final /* synthetic */ com.yy.hiyo.camera.base.ablum.interfaces.a $directoryDao;
    final /* synthetic */ boolean $forceShowHidden;
    final /* synthetic */ boolean $getImagesOnly;
    final /* synthetic */ boolean $getVideosOnly;
    final /* synthetic */ Context $this_getCachedDirectories;

    /* JADX WARN: Multi-variable type inference failed */
    ContextKt$getCachedDirectories$1(com.yy.hiyo.camera.base.ablum.interfaces.a r1, Context r2, boolean r3, boolean r4, boolean r5, Function1<? super ArrayList<com.yy.hiyo.camera.base.ablum.models.a>, Unit> r6) {
        this.$directoryDao = r1;
        this.$this_getCachedDirectories = r2;
        this.$forceShowHidden = r3;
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

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        List<com.yy.hiyo.camera.base.ablum.models.a> r1 = this.$directoryDao.getAll();     // Catch: Exception -> L5
        Intrinsics.f(r1, "null cannot be cast to non-null type java.util.ArrayList<com.yy.hiyo.camera.base.ablum.models.Directory>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yy.hiyo.camera.base.ablum.models.Directory> }");     // Catch: Exception -> L5
        ArrayList r2 = (ArrayList) r1;     // Catch: Exception -> L5
    L7:
        if (ContextKt.m(this.$this_getCachedDirectories).r0() == true) goto L9;
    L10:
        kotlin.collections.r.H(r2, AnonymousClass1.INSTANCE);
    L12:
        if (ContextKt.m(this.$this_getCachedDirectories).l0() == false) goto L14;
    L17:
        boolean r3 = true;
    L18:
        Set<String> r5 = ContextKt.m(this.$this_getCachedDirectories).X();
        Set<String> r6 = ContextKt.m(this.$this_getCachedDirectories).g0();
        ArrayList r7 = new ArrayList();
        Iterator r4 = r2.iterator();
    L20:
        if (r4.hasNext() == false) goto L24;
        Object r8 = r4.next();
        if (c0.I(((com.yy.hiyo.camera.base.ablum.models.a) r8).g(), r5, r6, r3) == false) goto L20;
        r7.add(r8);
        goto L20
    L24:
        int r9 = ContextKt.m(this.$this_getCachedDirectories).b0();
        if (this.$getVideosOnly == false) goto L36;
        ArrayList r10 = new ArrayList();
        Iterator r11 = r7.iterator();
    L28:
        if (r11.hasNext() == false) goto L74;
        Object r12 = r11.next();
        if ((((com.yy.hiyo.camera.base.ablum.models.a) r12).k() & 2) == 0) goto L32;
        boolean r13 = true;
    L33:
        if (r13 == false) goto L28;
        r10.add(r12);
        goto L28
    L32:
        r13 = false;
    L74:
        String r14 = this.$this_getCachedDirectories.getResources().getString(R.string.hidden);
        Intrinsics.checkNotNullExpressionValue(r14, "resources.getString(R.string.hidden)");
        Iterator r15 = r10.iterator();
    L76:
        if (r15.hasNext() == false) goto L84;
        com.yy.hiyo.camera.base.ablum.models.a r16 = (com.yy.hiyo.camera.base.ablum.models.a) r15.next();
        if (c0.b(r16.g()) == true) goto L80;
    L82:
        String r17 = r16.f();
    L83:
        r16.p(r17);
        goto L76
    L80:
        if (c0.F(r16.g(), r6) == true) goto L82;
        r17 = kotlin.text.h.f1(kotlin.text.h.A0(r16.f(), r14)).toString() + ' ' + r14;
        goto L83
    L84:
        Object r18 = r10.clone();
        Intrinsics.f(r18, "null cannot be cast to non-null type java.util.ArrayList<com.yy.hiyo.camera.base.ablum.models.Directory>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yy.hiyo.camera.base.ablum.models.Directory> }");
        Function1<ArrayList<com.yy.hiyo.camera.base.ablum.models.a>, Unit> r0 = this.$callback;
        HashSet r19 = new HashSet();
        ArrayList r20 = new ArrayList();
        Iterator r21 = ((ArrayList) r18).iterator();
    L86:
        if (r21.hasNext() == false) goto L90;
        Object r22 = r21.next();
        if (r19.add(c0.f(((com.yy.hiyo.camera.base.ablum.models.a) r22).g())) == false) goto L86;
        r20.add(r22);
        goto L86
    L90:
        r0.invoke((ArrayList<com.yy.hiyo.camera.base.ablum.models.a>) r20);
        ContextKt.Z(this.$this_getCachedDirectories, r10, this.$directoryDao);
        return;
    L36:
        if (this.$getImagesOnly == false) goto L46;
        r10 = new ArrayList();
        Iterator r23 = r7.iterator();
    L39:
        if (r23.hasNext() == false) goto L74;
        Object r24 = r23.next();
        if ((((com.yy.hiyo.camera.base.ablum.models.a) r24).k() & 1) == 0) goto L43;
        boolean r25 = true;
    L44:
        if (r25 == false) goto L39;
        r10.add(r24);
        goto L39
    L43:
        r25 = false;
        goto L44
    L46:
        ArrayList r26 = new ArrayList();
        Iterator r27 = r7.iterator();
    L48:
        if (r27.hasNext() == false) goto L73;
        Object r28 = r27.next();
        com.yy.hiyo.camera.base.ablum.models.a r29 = (com.yy.hiyo.camera.base.ablum.models.a) r28;
        if ((r9 & 1) == 0) goto L54;
        if ((r29.k() & 1) == 0) goto L54;
    L69:
        boolean r30 = true;
    L71:
        if (r30 == false) goto L48;
        r26.add(r28);
    L54:
        if ((r9 & 2) == 0) goto L58;
        if ((r29.k() & 2) != 0) goto L69;
    L58:
        if ((r9 & 4) == 0) goto L62;
        if ((r29.k() & 4) != 0) goto L69;
    L62:
        if ((r9 & 8) == 0) goto L66;
        if ((r29.k() & 8) != 0) goto L69;
    L66:
        if ((r9 & 16) != 0) goto L68;
    L70:
        r30 = false;
        goto L71
    L68:
        if ((r29.k() & 16) == 0) goto L70;
    L73:
        r10 = r26;
        goto L74
    L14:
        if (this.$forceShowHidden == true) goto L17;
        r3 = false;
        goto L18
    L9:
        if (ContextKt.m(this.$this_getCachedDirectories).C0() == true) goto L12;
    L5:
        r2 = new ArrayList();
        goto L7
    }
}
