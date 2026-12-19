package com.yy.im.module.room.refactor.viewmodel;

import android.view.View;
import com.yy.im.chatim.IMViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class EmptyViewVM extends IMViewModel {

    @Nullable
    private View f;

    @NotNull
    private List<View.OnClickListener> g;

    public static final class a implements com.yy.im.module.room.refactor.callback.b {
        final /* synthetic */ EmptyViewVM a;

        a(EmptyViewVM r1) {
            this.a = r1;
        }

        @Override // com.yy.im.module.room.refactor.callback.b
        public void a(boolean r1, int r2) {
            if (this.a.getMvpContext().y().tf() == false) goto L5;
            return;
        L5:
            EmptyViewVM r3 = this.a;
            if (r1 == false) goto L8;
        L11:
            boolean r4 = true;
        L12:
            r3.ff(r4);
            return;
        L8:
            if (r3.getMvpContext().y().sf() == true) goto L11;
            r4 = false;
            goto L12
        }
    }

    public EmptyViewVM() {
        this.g = new ArrayList();
    }

    public static /* synthetic */ void bf(EmptyViewVM r0, View r1) {
        ef(r0, r1);
    }

    private static final void ef(EmptyViewVM r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.ff(false);
        Iterator<T> r1 = r3.g.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((View.OnClickListener) r1.next()).onClick(r4);
        goto L4
    L6:
        r3.getMvpContext().D().Cf(false);
    }

    public final void cf(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g.add(r2);
    }

    public final void df(@Nullable View r2) {
        this.f = r2;
        if (r2 == null) goto L5;
        r2.setOnClickListener(new b(this));
    L5:
        getMvpContext().g(new a(this));
    }

    public final void ff(boolean r2) {
        if (r2 == false) goto L7;
        View r3 = this.f;
        if (r3 == null) goto L13;
        int r0 = 0;
    L11:
        r3.setVisibility(r0);
        return;
    L13:
        return;
    L7:
        r3 = this.f;
        if (r3 == null) goto L14;
        r0 = 8;
        goto L11
    }
}
