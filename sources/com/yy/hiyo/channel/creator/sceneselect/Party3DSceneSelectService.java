package com.yy.hiyo.channel.creator.sceneselect;

import android.os.Message;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.framework.core.v;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3DSceneSelectService implements com.yy.hiyo.channel.creator.service.b {

    @NotNull
    private final CopyOnWriteArrayList<WeakReference<com.yy.hiyo.channel.creator.service.b.a>> a;

    public Party3DSceneSelectService() {
        this.a = new CopyOnWriteArrayList();
    }

    public static final /* synthetic */ CopyOnWriteArrayList b(Party3DSceneSelectService r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.channel.creator.service.b
    public void Fu(@NotNull final com.yy.hiyo.channel.creator.service.b.a r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        r.H(this.a, new Party3DSceneSelectService$removeOnSelectResultListener$1(r3));
    }

    @Override // com.yy.hiyo.channel.creator.service.b
    public void hN(@Nullable VirtualSceneListItemInfo r3, boolean r4) {
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.hiyo.channel.creator.service.b.a r1 = (com.yy.hiyo.channel.creator.service.b.a) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L4;
        r1.a(r3, r4);
        goto L4
    }

    @Override // com.yy.hiyo.channel.creator.service.b
    public void jq(@Nullable String r7, @Nullable final com.yy.hiyo.channel.creator.service.b.a r8) {
        if (r8 == null) goto L19;
        Iterator<T> r0 = this.a.iterator();
    L4:
        boolean r2 = true;
        if (r0.hasNext() == false) goto L14;
        Object r1 = r0.next();
        WeakReference r4 = (WeakReference) r1;
        if (r4.get() != null) goto L9;
    L11:
        boolean r5 = false;
    L12:
        if (r5 == false) goto L4;
    L15:
        if (r1 == null) goto L18;
        r2 = false;
    L18:
        CommonExtensionsKt.m(Boolean.valueOf(r2), new Party3DSceneSelectService$openSceneSelectPage$1$2(this, r8));
        goto L19
    L9:
        if (Intrinsics.c(r4.get(), r8) == false) goto L11;
        r5 = true;
        goto L12
    L14:
        r1 = null;
    L19:
        Message r9 = Message.obtain();
        r9.what = com.yy.hiyo.channel.creator.b.a.a();
        r9.obj = r7;
        v.r().v(r9);
    }
}
