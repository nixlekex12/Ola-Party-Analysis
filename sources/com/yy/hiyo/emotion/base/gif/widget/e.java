package com.yy.hiyo.emotion.base.gif.widget;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends RecyclerView.v {

    @NotNull
    private final Context a;

    @NotNull
    private final a b;

    @Nullable
    private GestureDetector c;

    public interface a {
        void a(@NotNull View r1, int r2);

        void b(@NotNull View r1, int r2);
    }

    public static final class b extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ RecyclerView a;
        final /* synthetic */ e b;

        b(RecyclerView r1, e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(@NotNull MotionEvent r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            View r4 = this.a.findChildViewUnder(r3.getX(), r3.getY());
            if (r4 == null) goto L8;
            int r0 = this.a.getChildAdapterPosition(r4);
            if (r0 == (-1)) goto L9;
            this.b.a().b(r4, r0);
            return;
        L9:
            return;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            return true;
        }
    }

    public e(@NotNull Context r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "onItemClickListener");
        this.a = r2;
        this.b = r3;
    }

    private final void b(RecyclerView r4) {
        this.c = new GestureDetector(this.a, new b(r4, this));
    }

    @NotNull
    public final a a() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean onInterceptTouchEvent(@NotNull RecyclerView r3, @NotNull MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r3, "rv");
        Intrinsics.checkNotNullParameter(r4, "e");
        if (this.c != null) goto L5;
        b(r3);
    L5:
        View r0 = r3.findChildViewUnder(r4.getX(), r4.getY());
        if (r0 == null) goto L14;
        GestureDetector r1 = this.c;
        Intrinsics.e(r1);
        if (r1.onTouchEvent(r4) == false) goto L15;
        int r5 = r3.getChildAdapterPosition(r0);
        if (r5 == (-1)) goto L16;
        this.b.a(r0, r5);
        return false;
    L16:
        return false;
    L15:
        return false;
    L14:
        return false;
    }
}
