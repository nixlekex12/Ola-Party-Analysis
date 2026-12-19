package com.yy.hiyo.camera.album.activities;

import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.Context_storageKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
final class BaseSimpleActivity$copyMoveFilesTo$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function1<String, Unit> $callback;
    final /* synthetic */ boolean $copyHidden;
    final /* synthetic */ boolean $copyPhotoVideoOnly;
    final /* synthetic */ String $destination;
    final /* synthetic */ ArrayList<com.yy.hiyo.camera.album.models.b> $fileDirItems;
    final /* synthetic */ boolean $isCopyOperation;
    final /* synthetic */ String $source;
    final /* synthetic */ BaseSimpleActivity this$0;

    /* JADX WARN: Multi-variable type inference failed */
    BaseSimpleActivity$copyMoveFilesTo$1(BaseSimpleActivity r1, Function1<? super String, Unit> r2, ArrayList<com.yy.hiyo.camera.album.models.b> r3, boolean r4, String r5, boolean r6, boolean r7, String r8) {
        this.this$0 = r1;
        this.$callback = r2;
        this.$fileDirItems = r3;
        this.$isCopyOperation = r4;
        this.$destination = r5;
        this.$copyPhotoVideoOnly = r6;
        this.$copyHidden = r7;
        this.$source = r8;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r12) {
        this.this$0.z(this.$callback);
        final Ref$IntRef r13 = new Ref$IntRef();
        r13.element = this.$fileDirItems.size();
        boolean r4 = this.$isCopyOperation;
        if (r4 == false) goto L6;
        BaseSimpleActivity.g(this.this$0, this.$fileDirItems, this.$destination, r4, this.$copyPhotoVideoOnly, this.$copyHidden);
        return;
    L6:
        if (Context_storageKt.q(this.this$0, this.$source) == false) goto L8;
    L20:
        final BaseSimpleActivity r14 = this.this$0;
        String r0 = this.$source;
        final ArrayList<com.yy.hiyo.camera.album.models.b> r6 = this.$fileDirItems;
        final String r7 = this.$destination;
        final boolean r8 = this.$isCopyOperation;
        final boolean r9 = this.$copyPhotoVideoOnly;
        final boolean r10 = this.$copyHidden;
        r14.p(r0, new AnonymousClass1(r14, r6, r7, r8, r9, r10));
        return;
    L8:
        if (Context_storageKt.q(this.this$0, this.$destination) == true) goto L20;
        if (Context_storageKt.r(this.this$0, this.$source) == true) goto L20;
        if (Context_storageKt.r(this.this$0, this.$destination) == true) goto L20;
        if (((com.yy.hiyo.camera.album.models.b) r.h0(this.$fileDirItems)).w() == true) goto L20;
        BaseSimpleActivity r1 = this.this$0;     // Catch: Exception -> L18
        ArrayList<com.yy.hiyo.camera.album.models.b> r2 = this.$fileDirItems;     // Catch: Exception -> L18
        String r3 = this.$destination;     // Catch: Exception -> L18
        LinkedHashMap<String, Integer> r5 = new LinkedHashMap();     // Catch: Exception -> L18
        final BaseSimpleActivity r11 = this.this$0;     // Catch: Exception -> L18
        final ArrayList<com.yy.hiyo.camera.album.models.b> r15 = this.$fileDirItems;     // Catch: Exception -> L18
        final String r16 = this.$destination;     // Catch: Exception -> L18
        r1.h(r2, r3, 0, r5, new AnonymousClass2(r11, r15, r16, r13));     // Catch: Exception -> L18
        return;
    L18:
        e = move-exception;
        ContextKt.e0(this.this$0, e, 0, 2, null);
    }
}
