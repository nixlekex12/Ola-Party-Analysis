package com.yy.hiyo.bbs.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.core.widget.TextViewCompat;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class PostTextView extends YYTextView {
    private int a;

    public static final class a implements ActionMode.Callback {
        final /* synthetic */ PostTextView a;

        a(PostTextView r1) {
            this.a = r1;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(@Nullable ActionMode r1, @Nullable MenuItem r2) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(@Nullable ActionMode r1, @Nullable Menu r2) {
            PostTextView r3 = this.a;
            r3.setHighlightColor(PostTextView.b(r3));
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(@Nullable ActionMode r2) {
            this.a.setHighlightColor(0);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(@Nullable ActionMode r1, @Nullable Menu r2) {
            return false;
        }
    }

    public PostTextView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.a = getHighlightColor();
        d();
    }

    public PostTextView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.a = getHighlightColor();
        d();
    }

    public static final /* synthetic */ int b(PostTextView r0) {
        return r0.a;
    }

    private final void d() {
        this.a = getHighlightColor();
        setHighlightColor(0);
        TextViewCompat.l(this, new a(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
