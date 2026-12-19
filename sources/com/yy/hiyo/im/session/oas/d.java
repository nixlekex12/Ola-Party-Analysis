package com.yy.hiyo.im.session.oas;

import android.view.View;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    private final Set<com.yy.hiyo.im.session.oas.b<? extends com.yy.hiyo.im.session.oas.data.msg.a, ? extends com.yy.hiyo.im.session.oas.ui.holder.d<? extends com.yy.hiyo.im.session.oas.data.msg.a>>> a;

    public static final class a implements c<com.yy.hiyo.im.session.oas.data.msg.b, com.yy.hiyo.im.session.oas.ui.holder.e> {
        a() {
        }

        @Override // com.yy.hiyo.im.session.oas.c
        public /* bridge */ /* synthetic */ com.yy.hiyo.im.session.oas.ui.holder.d a(View r1, com.yy.hiyo.im.session.oas.ui.a r2) {
            return b(r1, r2);
        }

        @NotNull
        public com.yy.hiyo.im.session.oas.ui.holder.e b(@NotNull View r2, @NotNull com.yy.hiyo.im.session.oas.ui.a r3) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            Intrinsics.checkNotNullParameter(r3, "callback");
            return new com.yy.hiyo.im.session.oas.ui.holder.e(r2, r3);
        }
    }

    public static final class b implements c<com.yy.hiyo.im.session.oas.data.msg.c, com.yy.hiyo.im.session.oas.ui.holder.f> {
        b() {
        }

        @Override // com.yy.hiyo.im.session.oas.c
        public /* bridge */ /* synthetic */ com.yy.hiyo.im.session.oas.ui.holder.d a(View r1, com.yy.hiyo.im.session.oas.ui.a r2) {
            return b(r1, r2);
        }

        @NotNull
        public com.yy.hiyo.im.session.oas.ui.holder.f b(@NotNull View r2, @NotNull com.yy.hiyo.im.session.oas.ui.a r3) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            Intrinsics.checkNotNullParameter(r3, "callback");
            return new com.yy.hiyo.im.session.oas.ui.holder.f(r2, r3);
        }
    }

    public d() {
        this.a = s0.f(new com.yy.hiyo.im.session.oas.b[]{new com.yy.hiyo.im.session.oas.b(2, com.yy.hiyo.im.session.oas.data.msg.b.class, R.layout.layout_oa_msg_item_img_text, new a()), new com.yy.hiyo.im.session.oas.b(1, com.yy.hiyo.im.session.oas.data.msg.c.class, R.layout.layout_oa_msg_item_text, new b())});
    }

    @NotNull
    public final Set<com.yy.hiyo.im.session.oas.b<? extends com.yy.hiyo.im.session.oas.data.msg.a, ? extends com.yy.hiyo.im.session.oas.ui.holder.d<? extends com.yy.hiyo.im.session.oas.data.msg.a>>> a() {
        return this.a;
    }

    @WorkerThread
    @Nullable
    public final <T extends com.yy.hiyo.im.session.oas.data.msg.a> T b(int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        Iterator<T> r0 = this.a.iterator();
    L3:
        Class<T> r2 = null;
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (((com.yy.hiyo.im.session.oas.b) r1).e() != r5) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L3;
    L12:
        com.yy.hiyo.im.session.oas.b r4 = (com.yy.hiyo.im.session.oas.b) r1;
        if (r4 == null) goto L16;
        r2 = r4.b();
    L16:
        return (T) com.yy.base.utils.json.a.k(r6, r2);
    L8:
        r3 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }
}
