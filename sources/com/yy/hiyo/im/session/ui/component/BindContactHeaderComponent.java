package com.yy.hiyo.im.session.ui.component;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class BindContactHeaderComponent implements com.yy.hiyo.im.session.interfaces.c {

    @NotNull
    public static final a c = null;

    @NotNull
    private final Context a;

    @NotNull
    private final com.yy.hiyo.im.session.databinding.f b;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface FuncState {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public BindContactHeaderComponent(@NotNull Context r3, @NotNull ViewGroup r4, @NotNull ChatSessionViewModel r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "root");
        Intrinsics.checkNotNullParameter(r5, "vm");
        this.a = r3;
        ViewDataBinding r6 = androidx.databinding.g.e(LayoutInflater.from(r3), R.layout.im_bind_contact_header_big, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(LayoutInflater.f…_header_big, root, false)");
        com.yy.hiyo.im.session.databinding.f r7 = (com.yy.hiyo.im.session.databinding.f) r6;
        this.b = r7;
        r7.P(r5);
    }

    @NotNull
    public final BindContactHeaderComponent a(int r2) {
        this.b.M(Integer.valueOf(r2));
        return this;
    }

    @NotNull
    public final BindContactHeaderComponent b(@Nullable String r2) {
        this.b.N(r2);
        return this;
    }

    @NotNull
    public final BindContactHeaderComponent c(@Nullable String r2) {
        this.b.O(r2);
        return this;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    @NotNull
    public View getRoot() {
        View r0 = this.b.getRoot();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        return r0;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i1() {
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i3() {
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public /* synthetic */ void setPageCallback(LiveData r1) {
        com.yy.hiyo.im.session.interfaces.b.a(this, r1);
    }
}
