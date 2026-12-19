package com.yy.hiyo.channel.module.recommend.v2.data;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class i extends TabDataRepository {

    @NotNull
    public static final a r = null;

    @Nullable
    private static String s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        r = new a(null);
    }

    public i(@NotNull com.yy.appbase.recommend.bean.p r3) {
        Intrinsics.checkNotNullParameter(r3, "tab");
        super(r3, null, 2, null);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.data.TabDataRepository
    @NotNull
    public List<com.yy.appbase.recommend.bean.c> B(@NotNull List<? extends com.yy.appbase.recommend.bean.c> r4, boolean r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r4, "channels");
        List<com.yy.appbase.recommend.bean.c> r7 = super.B(r4, r5, r6);
        String r8 = s;
        if (r8 != null) goto L5;
        r8 = "";
    L5:
        if (r5 == true) goto L7;
        return r7;
    L7:
        if ((!kotlin.text.h.C(r8)) == false) goto L27;
        ArrayList r9 = new ArrayList();
        ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r7.iterator();
    L10:
        if (r10.hasNext() == false) goto L17;
        com.yy.appbase.recommend.bean.c r1 = (com.yy.appbase.recommend.bean.c) r10.next();
        if ((r1 instanceof com.yy.appbase.recommend.bean.g) == false) goto L16;
        if (Intrinsics.c(((com.yy.appbase.recommend.bean.g) r1).getGid(), r8) == false) goto L16;
        r9.add(r1);
    L16:
        r0.add(r1);
        goto L10
    L17:
        s = null;
        r9.addAll(r0);
        return r9;
    L27:
        return r7;
    }
}
