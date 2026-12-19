package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.ui.widget.MutipleAvatarView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c1 extends ViewDataBinding {

    @NonNull
    public final YYView A;

    @NonNull
    public final MutipleAvatarView B;

    @NonNull
    public final YYTextView C;

    @NonNull
    public final YYTextView D;

    @NonNull
    public final YYTextView E;

    @Bindable
    protected ChatSession F;

    protected c1(Object r1, View r2, int r3, YYView r4, MutipleAvatarView r5, YYTextView r6, YYTextView r7, YYTextView r8) {
        super(r1, r2, r3);
        this.A = r4;
        this.B = r5;
        this.C = r6;
        this.D = r7;
        this.E = r8;
    }
}
